/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import { useEffect, useState } from 'react';
import { AppView, LessonStage, QuizQuestion, StudentProgress, SubjectBook } from './types/curriculum';
import { getLessonByIdAcrossBooks } from './data/booksCatalog';
import {
  getDefaultProgress,
  loadProgress,
  markStageCompleted,
  saveProgress,
  updateVocabSRS,
} from './utils/storage';
import { useTVNavigation } from './hooks/useTVNavigation';
import { BookSelectorHub } from './components/BookSelectorHub';
import { LessonSidebar } from './components/LessonSidebar';
import { TopBar } from './components/TopBar';
import { HomeHub } from './components/HomeHub';
import { LessonWorkspace } from './components/LessonWorkspace';
import { VocabularyLab } from './components/VocabularyLab';
import { GrammarAcademy } from './components/GrammarAcademy';
import { SmartReviewAnalytics } from './components/SmartReviewAnalytics';
import { TechnicalBlueprintView } from './components/TechnicalBlueprintView';
import { SmartTutorDrawer } from './components/SmartTutorDrawer';

export default function App() {
  const [progress, setProgress] = useState<StudentProgress>(() => loadProgress());
  const [selectedBook, setSelectedBook] = useState<SubjectBook | null>(null);
  const [view, setView] = useState<AppView>('home');
  const [menuOpen, setMenuOpen] = useState(false);
  const [activeLessonId, setActiveLessonId] = useState<number>(() => progress.lastLessonId || 1);
  const [activeStage, setActiveStage] = useState<LessonStage>(() => progress.lastStage || 'conversation');
  const [speechError, setSpeechError] = useState(false);

  useEffect(() => {
    const handler = () => setSpeechError(true);
    window.addEventListener('speech-error', handler);
    return () => window.removeEventListener('speech-error', handler);
  }, []);

  const [tutorOpen, setTutorOpen] = useState(false);
  const [tutorPrefill, setTutorPrefill] = useState<string | undefined>(undefined);

  useEffect(() => {
    const root = document.documentElement;
    if (progress.darkMode) {
      root.classList.add('dark');
    } else {
      root.classList.remove('dark');
    }
  }, [progress.darkMode]);

  useEffect(() => {
    saveProgress(progress);
  }, [progress]);

  // Android TV Remote D-Pad & Back button handler
  useTVNavigation(() => {
    if (tutorOpen) {
      setTutorOpen(false);
    } else if (menuOpen) {
      setMenuOpen(false);
    } else if (selectedBook !== null && view !== 'home') {
      setView('home');
    } else if (selectedBook !== null) {
      setSelectedBook(null);
    }
  });

  const enterBook = (book: SubjectBook) => {
    const nextLessonId =
      book === 'arabic8' ? (progress.lastArabicLessonId ?? 201) : (progress.lastLessonId || 1);
    setSelectedBook(book);
    setActiveLessonId(nextLessonId);
    setView('home');
    setMenuOpen(false);
  };

  const handleOpenLesson = (lessonId: number, stage: LessonStage = 'conversation') => {
    const targetLesson = getLessonByIdAcrossBooks(lessonId);
    const bookForLesson: SubjectBook = targetLesson.subject ?? 'english8';
    setSelectedBook(bookForLesson);
    setActiveLessonId(lessonId);
    setActiveStage(stage);
    setView('lesson');
    setProgress((prev) => ({
      ...prev,
      lastLessonId: bookForLesson === 'english8' ? lessonId : prev.lastLessonId,
      lastArabicLessonId: bookForLesson === 'arabic8' ? lessonId : prev.lastArabicLessonId,
      lastStage: stage,
    }));
  };

  const handleCompleteStage = (lessonId: number, stage: LessonStage) => {
    setProgress((prev) => markStageCompleted(prev, lessonId, stage));
  };

  const handleRecordVocabAttempt = (vocabId: string, isCorrect: boolean) => {
    setProgress((prev) => ({
      ...prev,
      xp: prev.xp + (isCorrect ? 10 : 2),
      totalCorrect: prev.totalCorrect + (isCorrect ? 1 : 0),
      totalWrong: prev.totalWrong + (isCorrect ? 0 : 1),
      vocabSRS: updateVocabSRS(prev.vocabSRS, vocabId, isCorrect),
    }));
  };

  const handleRecordQuizAnswer = (question: QuizQuestion, isCorrect: boolean) => {
    setProgress((prev) => {
      const nextWeak = { ...prev.weakGrammarIds };
      if (isCorrect) {
        if (nextWeak[question.id] && nextWeak[question.id] > 0) {
          nextWeak[question.id] = nextWeak[question.id] - 1;
        }
      } else {
        nextWeak[question.id] = (nextWeak[question.id] ?? 0) + 1;
      }

      return {
        ...prev,
        xp: prev.xp + (isCorrect ? 15 : 2),
        totalCorrect: prev.totalCorrect + (isCorrect ? 1 : 0),
        totalWrong: prev.totalWrong + (isCorrect ? 0 : 1),
        weakGrammarIds: nextWeak,
      };
    });
  };

  const handleSaveLessonExam = (lessonId: number, score: number, total: number) => {
    setProgress((prev) => {
      const existing = prev.lessonQuizScores[lessonId];
      return {
        ...prev,
        xp: prev.xp + score * 20,
        lessonQuizScores: {
          ...prev.lessonQuizScores,
          [lessonId]: {
            bestScore: Math.max(existing?.bestScore ?? 0, score),
            total,
            attempts: (existing?.attempts ?? 0) + 1,
          },
        },
      };
    });
  };

  const handleMarkExerciseSolved = (exerciseId: string) => {
    setProgress((prev) => {
      if (prev.solvedExerciseIds.includes(exerciseId)) return prev;
      return {
        ...prev,
        xp: prev.xp + 15,
        solvedExerciseIds: [...prev.solvedExerciseIds, exerciseId],
      };
    });
  };

  const activeLesson = getLessonByIdAcrossBooks(activeLessonId);

  return (
    <div className="tv-frame bg-slate-50 text-slate-900 dark:bg-slate-950 dark:text-slate-100 transition-colors">
      <div className="tv-scroll">
        {speechError && (
          <div role="alert" className="p-4 bg-amber-100 text-slate-900 flex items-center justify-between gap-3">
            <span>پخش صدا ممکن نشد. صدای تلویزیون یا دستگاه را بررسی کنید و دوباره تلاش کنید.</span>
            <button
              type="button"
              data-tv-focusable="true"
              onClick={() => setSpeechError(false)}
              className="rounded-lg bg-slate-900 text-white px-3 py-1 text-xs font-bold cursor-pointer"
            >
              بستن
            </button>
          </div>
        )}

        {selectedBook === null ? (
          <main className="pb-12">
            <BookSelectorHub
              progress={progress}
              onSelectBook={enterBook}
              onToggleDark={() =>
                setProgress((prev) => ({ ...prev, darkMode: !prev.darkMode }))
              }
            />
          </main>
        ) : (
          <>
            <TopBar
              activeBook={selectedBook}
              currentView={view}
              onOpenMenu={() => setMenuOpen(true)}
              onOpenBookSelector={() => {
                setMenuOpen(false);
                setSelectedBook(null);
              }}
              onQuickSwitchBook={enterBook}
              onNavigate={(v) => setView(v)}
              onOpenTutor={() => {
                setTutorPrefill(undefined);
                setTutorOpen(true);
              }}
            />

            <LessonSidebar
              isOpen={menuOpen}
              activeBook={selectedBook}
              currentView={view}
              progress={progress}
              activeId={view === 'lesson' ? activeLessonId : undefined}
              onClose={() => setMenuOpen(false)}
              onQuickSwitchBook={enterBook}
              onOpenBookSelector={() => setSelectedBook(null)}
              onNavigate={(v) => setView(v)}
              onOpenLesson={(id) => handleOpenLesson(id)}
            />

            <main className="pb-12">
              {view === 'home' && (
                <HomeHub
                  activeBook={selectedBook}
                  progress={progress}
                  onOpenLesson={handleOpenLesson}
                  onOpenBookSelector={() => setSelectedBook(null)}
                  onNavigate={(v) => setView(v)}
                  onToggleDark={() =>
                    setProgress((prev) => ({ ...prev, darkMode: !prev.darkMode }))
                  }
                  onToggleSpeechRate={() =>
                    setProgress((prev) => ({
                      ...prev,
                      speechRate: prev.speechRate < 0.85 ? 0.95 : 0.75,
                    }))
                  }
                />
              )}

              {view === 'lesson' && (
                <LessonWorkspace
                  lesson={activeLesson}
                  initialStage={activeStage}
                  progress={progress}
                  onStageChange={(s) => {
                    setActiveStage(s);
                    setProgress((prev) => ({ ...prev, lastStage: s }));
                  }}
                  onCompleteStage={handleCompleteStage}
                  onRecordVocabAttempt={handleRecordVocabAttempt}
                  onRecordQuizAnswer={handleRecordQuizAnswer}
                  onSaveLessonExam={handleSaveLessonExam}
                  onMarkExerciseSolved={handleMarkExerciseSolved}
                  onBackHome={() => setView('home')}
                  onAskTutor={(prompt) => {
                    setTutorPrefill(prompt);
                    setTutorOpen(true);
                  }}
                />
              )}

              {view === 'vocabulary' && (
                <VocabularyLab
                  activeBook={selectedBook}
                  progress={progress}
                  onRecordAttempt={handleRecordVocabAttempt}
                />
              )}

              {view === 'grammar' && (
                <GrammarAcademy
                  activeBook={selectedBook}
                  progress={progress}
                  onRecordQuizAnswer={handleRecordQuizAnswer}
                />
              )}

              {view === 'review' && (
                <SmartReviewAnalytics
                  activeBook={selectedBook}
                  progress={progress}
                  onOpenLesson={handleOpenLesson}
                  onGoToVocabReview={() => setView('vocabulary')}
                  onResetProgress={() => setProgress(getDefaultProgress())}
                />
              )}

              {view === 'blueprint' && <TechnicalBlueprintView />}
            </main>

            <SmartTutorDrawer
              isOpen={tutorOpen}
              activeBook={selectedBook}
              lessonId={activeLessonId}
              prefillPrompt={tutorPrefill}
              onClose={() => setTutorOpen(false)}
            />
          </>
        )}
      </div>
    </div>
  );
}
