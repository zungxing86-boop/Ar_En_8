import React, { useState } from 'react';
import {
  ArrowLeft,
  BookOpen,
  CheckCircle2,
  Download,
  Layers,
  LayoutGrid,
  Moon,
  Play,
  RotateCcw,
  ShieldCheck,
  Sun,
  Volume2,
} from 'lucide-react';
import { ARABIC8_META } from '../data/arabic8';
import { TEXTBOOK_META } from '../data/prospect2';
import { BOOK_META, getLessonsForBook, getVocabForBook } from '../data/booksCatalog';
import { AppView, LessonStage, StudentProgress, SubjectBook } from '../types/curriculum';
import { getDueVocabIds, getWeakVocabIds } from '../utils/storage';
import { usePWAInstall } from '../hooks/usePWAInstall';

interface HomeHubProps {
  activeBook: SubjectBook;
  progress: StudentProgress;
  onOpenLesson: (lessonId: number, stage?: LessonStage) => void;
  onOpenBookSelector: () => void;
  onNavigate: (view: AppView) => void;
  onToggleDark: () => void;
  onToggleSpeechRate: () => void;
}

const STAGE_LABELS: Record<LessonStage, string> = {
  conversation: 'مکالمه و خواندن همزمان',
  vocabulary: 'واژگان و دیکشنری',
  grammar: 'گرامر و قواعد گام‌به‌گام',
  phonics: 'تلفظ، قرائت و املا',
  exercises: 'حل تمرین کتاب',
  quiz: 'آزمون پایان درس',
};

export const HomeHub: React.FC<HomeHubProps> = ({
  activeBook,
  progress,
  onOpenLesson,
  onOpenBookSelector,
  onNavigate,
  onToggleDark,
  onToggleSpeechRate,
}) => {
  const { isInstallable, isInstalled, isIOS, install } = usePWAInstall();
  const [heroImgError, setHeroImgError] = useState(false);
  const [showIOSModal, setShowIOSModal] = useState(false);

  const isArabic = activeBook === 'arabic8';
  const meta = BOOK_META[activeBook];
  const bookDetails = isArabic ? ARABIC8_META : TEXTBOOK_META;
  const lessons = getLessonsForBook(activeBook);
  const vocab = getVocabForBook(activeBook);

  const preferredLessonId = isArabic ? (progress.lastArabicLessonId ?? 201) : progress.lastLessonId;
  const lastLesson = lessons.find((l) => l.id === preferredLessonId) ?? lessons[0];

  const bookVocabIds = new Set(vocab.map((v) => v.id));
  const masteredVocabCount = Object.entries(progress.vocabSRS).filter(
    ([id, s]) => bookVocabIds.has(id) && s.box >= 4
  ).length;
  const weakVocabCount = getWeakVocabIds(progress.vocabSRS, vocab).length;
  const dueVocabCount = getDueVocabIds(progress.vocabSRS, vocab).length;

  const totalStagesPossible = lessons.reduce((acc, l) => acc + (l.isReview ? 3 : 6), 0);
  const completedStagesCount = lessons.reduce(
    (acc, l) => acc + (progress.completedStages[String(l.id)] ?? []).length,
    0
  );
  const bookProgressPct = Math.min(
    100,
    Math.round((completedStagesCount / Math.max(1, totalStagesPossible)) * 100)
  );

  return (
    <div className="mx-auto max-w-[1440px] px-4 sm:px-6 py-5 sm:py-6 space-y-6">
      {/* Workspace Utility Toolbar */}
      <div className="flex flex-wrap items-center justify-between gap-3 border-b border-slate-200 dark:border-slate-800 pb-4">
        <div className="flex flex-wrap items-center gap-2.5 text-xs text-slate-600 dark:text-slate-400">
          <span className="font-semibold text-slate-800 dark:text-slate-200">
            {bookDetails.gradeFa}
          </span>
          <span aria-hidden="true">·</span>
          <span>{bookDetails.bookCode}</span>
          <span aria-hidden="true">·</span>
          <span className="inline-flex items-center gap-1.5 font-semibold text-teal-700 dark:text-teal-400">
            <ShieldCheck className="h-3.5 w-3.5 shrink-0" />
            <span>۱۰۰٪ آفلاین و کامل</span>
          </span>
        </div>

        <div className="flex flex-wrap items-center gap-2">
          <button
            type="button"
            data-tv-focusable="true"
            onClick={onOpenBookSelector}
            className="inline-flex items-center gap-1.5 rounded-lg border border-slate-200 dark:border-slate-700 bg-white dark:bg-slate-900 px-3 py-2 text-xs font-semibold text-slate-700 dark:text-slate-200 hover:border-teal-500 cursor-pointer"
          >
            <LayoutGrid className="h-3.5 w-3.5 text-teal-600" />
            <span>تغییر کتاب</span>
          </button>

          {!isArabic && (
            <button
              type="button"
              data-tv-focusable="true"
              onClick={onToggleSpeechRate}
              className="inline-flex items-center gap-1.5 rounded-lg border border-slate-200 dark:border-slate-700 bg-white dark:bg-slate-900 px-3 py-2 text-xs font-medium text-slate-700 dark:text-slate-200 hover:bg-slate-50 dark:hover:bg-slate-800 transition-colors cursor-pointer"
            >
              <Volume2 className="h-3.5 w-3.5 text-teal-600 dark:text-teal-400" />
              <span>تلفظ: {progress.speechRate < 0.85 ? 'آهسته' : 'عادی'}</span>
            </button>
          )}

          <button
            type="button"
            data-tv-focusable="true"
            onClick={onToggleDark}
            className="inline-flex items-center gap-1.5 rounded-lg border border-slate-200 dark:border-slate-700 bg-white dark:bg-slate-900 px-3 py-2 text-xs font-medium text-slate-700 dark:text-slate-200 hover:bg-slate-50 dark:hover:bg-slate-800 transition-colors cursor-pointer"
          >
            {progress.darkMode ? (
              <>
                <Sun className="h-3.5 w-3.5 text-amber-500" />
                <span>حالت روز</span>
              </>
            ) : (
              <>
                <Moon className="h-3.5 w-3.5 text-slate-600" />
                <span>حالت شب</span>
              </>
            )}
          </button>

          <button
            type="button"
            data-tv-focusable="true"
            onClick={() => onNavigate('blueprint')}
            className="inline-flex items-center gap-1.5 rounded-lg border border-teal-300 dark:border-teal-800 bg-teal-50 dark:bg-teal-950/40 hover:bg-teal-100 dark:hover:bg-teal-900/60 px-3 py-2 text-xs font-semibold text-teal-800 dark:text-teal-300 transition-colors cursor-pointer"
          >
            <Download className="h-3.5 w-3.5" />
            <span>خروجی APK</span>
          </button>

          {!isInstalled && isInstallable && (
            <button
              type="button"
              data-tv-focusable="true"
              onClick={install}
              className="inline-flex items-center gap-1.5 rounded-lg bg-amber-600 hover:bg-amber-700 px-3.5 py-2 text-xs font-semibold text-white transition-colors cursor-pointer"
            >
              <Download className="h-3.5 w-3.5" />
              <span>نصب نسخه آفلاین</span>
            </button>
          )}

          {!isInstalled && isIOS && (
            <button
              type="button"
              data-tv-focusable="true"
              onClick={() => setShowIOSModal(true)}
              className="inline-flex items-center gap-1.5 rounded-lg border border-slate-300 dark:border-slate-700 px-3 py-2 text-xs font-medium text-slate-700 dark:text-slate-200 cursor-pointer"
            >
              <Download className="h-3.5 w-3.5" />
              <span>نصب iOS</span>
            </button>
          )}
        </div>
      </div>

      {/* Hero Split Section */}
      <section className="grid grid-cols-1 lg:grid-cols-12 gap-6 items-stretch rounded-2xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 p-5 sm:p-6">
        <div className="lg:col-span-7 flex flex-col justify-between space-y-5 min-w-0">
          <div className="space-y-3">
            <p className="text-xs font-bold text-teal-700 dark:text-teal-400">
              {meta.titleFa} · {bookDetails.edition}
            </p>
            <h1 className="text-xl sm:text-3xl font-extrabold leading-tight text-slate-900 dark:text-white [text-wrap:balance]">
              {isArabic
                ? 'کلاس هوشمند عربی پایه هشتم برای موبایل و تلویزیون'
                : 'معلم هوشمند و تعاملی انگلیسی پایه هشتم (Prospect 2)'}
            </h1>
            <p className="text-sm leading-relaxed text-slate-600 dark:text-slate-300 max-w-2xl">
              {meta.descriptionFa}
            </p>
          </div>

          <div className="flex flex-wrap items-center gap-3 pt-1">
            <button
              type="button"
              data-tv-focusable="true"
              onClick={() => onOpenLesson(lastLesson.id, progress.lastStage)}
              className="resume-lesson inline-flex items-center gap-2.5 rounded-xl bg-teal-700 hover:bg-teal-800 dark:bg-teal-600 dark:hover:bg-teal-500 px-5 py-3 text-sm sm:text-base font-bold text-white transition-colors cursor-pointer"
            >
              <Play className="h-4 w-4 fill-current shrink-0" />
              <span>
                ادامه از {lastLesson.titleFa} ({STAGE_LABELS[progress.lastStage]})
              </span>
            </button>

            <button
              type="button"
              data-tv-focusable="true"
              onClick={() => onNavigate('vocabulary')}
              className="inline-flex items-center gap-2 rounded-xl border border-slate-300 dark:border-slate-700 bg-slate-50 dark:bg-slate-800 hover:bg-slate-100 dark:hover:bg-slate-700 px-4 py-3 text-xs sm:text-sm font-semibold text-slate-800 dark:text-slate-100 transition-colors cursor-pointer"
            >
              <RotateCcw className="h-4 w-4 text-amber-600 dark:text-amber-400 shrink-0" />
              <span>مرور واژگان ({dueVocabCount} آماده تمرین)</span>
            </button>
          </div>
        </div>

        <div className="lg:col-span-5">
          {!heroImgError ? (
            <img
              src="/src/assets/images/hero_prospect_tv_classroom_1794855364370.jpg"
              alt={meta.titleFa}
              referrerPolicy="no-referrer"
              onError={() => setHeroImgError(true)}
              className="w-full h-52 lg:h-full max-h-[280px] object-cover rounded-xl border border-slate-200 dark:border-slate-800"
            />
          ) : (
            <div className="flex h-52 lg:h-full items-center justify-center rounded-xl bg-gradient-to-br from-teal-700 to-slate-900 p-6 text-white">
              <div className="text-center space-y-2">
                <BookOpen className="h-10 w-10 mx-auto text-amber-400" />
                <p className="font-bold text-base">{meta.titleFa}</p>
              </div>
            </div>
          )}
        </div>
      </section>

      {/* 4-Column KPI Progress Strip (2x2 on tablets/720p TV, 4 across on xl) */}
      <section className="grid grid-cols-2 xl:grid-cols-4 gap-4">
        <div className="rounded-xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 p-4 sm:p-5">
          <p className="text-xs text-slate-500 dark:text-slate-400">پیشرفت در این کتاب</p>
          <p className="mt-2 text-2xl font-extrabold text-slate-900 dark:text-white tabular-nums">
            {bookProgressPct}٪
          </p>
          <div className="mt-3 h-2 w-full rounded-full bg-slate-100 dark:bg-slate-800 overflow-hidden">
            <div
              className="h-full bg-teal-600 transition-all duration-300"
              style={{ width: `${bookProgressPct}%` }}
            />
          </div>
        </div>

        <div className="rounded-xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 p-4 sm:p-5">
          <p className="text-xs text-slate-500 dark:text-slate-400">واژگان تثبیت‌شده</p>
          <p className="mt-2 text-2xl font-extrabold text-slate-900 dark:text-white tabular-nums">
            {masteredVocabCount}{' '}
            <span className="text-sm font-normal text-slate-500">/ {vocab.length}</span>
          </p>
          <p className="mt-2 text-xs text-slate-500 dark:text-slate-400">تسلط در جعبه ۴ و ۵</p>
        </div>

        <div className="rounded-xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 p-4 sm:p-5">
          <p className="text-xs text-slate-500 dark:text-slate-400">نیازمند مرور و تقویت</p>
          <p className="mt-2 text-2xl font-extrabold text-amber-600 dark:text-amber-400 tabular-nums">
            {weakVocabCount} واژه
          </p>
          <p className="mt-2 text-xs text-slate-500 dark:text-slate-400">تکرار خودکار لایتنر</p>
        </div>

        <div className="rounded-xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 p-4 sm:p-5">
          <p className="text-xs text-slate-500 dark:text-slate-400">امتیاز و استمرار</p>
          <p className="mt-2 text-2xl font-extrabold text-teal-700 dark:text-teal-400 tabular-nums">
            {progress.xp} XP
          </p>
          <p className="mt-2 text-xs text-slate-500 dark:text-slate-400 tabular-nums">
            {progress.streakDays} روز مطالعه متوالی
          </p>
        </div>
      </section>

      {/* Active Book Lesson Roadmap Grid (replaces permanently open sidebar) */}
      <section className="space-y-4">
        <div className="flex flex-wrap items-center justify-between gap-2">
          <h2 className="text-lg sm:text-xl font-extrabold text-slate-900 dark:text-white">
            فهرست درس‌های {meta.titleFa}
          </h2>
          <span className="text-xs text-slate-500 dark:text-slate-400">
            برای ورود به کلاس هر درس را انتخاب کنید
          </span>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 xl:grid-cols-3 gap-4">
          {lessons.map((lesson) => {
            const doneCount = (progress.completedStages[String(lesson.id)] ?? []).length;
            const totalCount = lesson.isReview ? 3 : 6;
            const pct = Math.min(100, Math.round((doneCount / totalCount) * 100));

            return (
              <button
                key={lesson.id}
                type="button"
                data-tv-focusable="true"
                onClick={() => onOpenLesson(lesson.id)}
                className="rounded-2xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 p-5 text-right flex flex-col justify-between gap-4 hover:border-teal-500 transition-colors cursor-pointer"
              >
                <div className="space-y-2 w-full">
                  <div className="flex items-center justify-between gap-2">
                    <span className="inline-flex items-center gap-1.5 rounded-lg bg-teal-50 dark:bg-teal-950/60 px-2.5 py-1 text-xs font-bold text-teal-800 dark:text-teal-300">
                      {lesson.isReview && <Layers className="h-3.5 w-3.5" />}
                      <span>{lesson.code}</span>
                    </span>
                    <span className="text-xs font-bold text-slate-500 dark:text-slate-400 tabular-nums">
                      {pct === 100 ? (
                        <span className="inline-flex items-center gap-1 text-emerald-600 dark:text-emerald-400">
                          <CheckCircle2 className="h-3.5 w-3.5" />
                          تکمیل شده
                        </span>
                      ) : (
                        `${pct}٪ تکمیل`
                      )}
                    </span>
                  </div>

                  <h3 className="text-base font-extrabold text-slate-900 dark:text-white leading-snug">
                    {lesson.titleFa}
                  </h3>
                  <p className="text-xs text-slate-500 dark:text-slate-400 line-clamp-2">
                    {lesson.functionFa}
                  </p>
                </div>

                <div className="w-full space-y-2">
                  <div className="h-1.5 w-full rounded-full bg-slate-100 dark:bg-slate-800 overflow-hidden">
                    <div className="h-full bg-teal-600" style={{ width: `${pct}%` }} />
                  </div>
                  <div className="flex items-center justify-between text-xs font-bold text-teal-700 dark:text-teal-400">
                    <span>{lesson.pages}</span>
                    <span className="inline-flex items-center gap-1">
                      <span>ورود به درس</span>
                      <ArrowLeft className="h-3.5 w-3.5" />
                    </span>
                  </div>
                </div>
              </button>
            );
          })}
        </div>
      </section>

      {/* TV Remote Control Shortcut Footer */}
      <footer className="rounded-xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 px-4 py-3 flex flex-wrap items-center justify-between gap-3 text-xs text-slate-500 dark:text-slate-400">
        <div className="flex flex-wrap items-center gap-3">
          <span className="font-semibold text-slate-700 dark:text-slate-300">کنترل تلویزیون:</span>
          <span>جهت‌ها: جابجایی</span>
          <span aria-hidden="true">·</span>
          <span>OK: انتخاب</span>
          <span aria-hidden="true">·</span>
          <span>Back: بستن منو / بازگشت</span>
        </div>
        <span>ذخیره‌سازی خودکار پیشرفت فعال است</span>
      </footer>

      {showIOSModal && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50 p-4">
          <div className="w-full max-w-sm rounded-2xl bg-white dark:bg-slate-900 p-6 border border-slate-200 dark:border-slate-800 space-y-4">
            <h3 className="text-lg font-bold text-slate-900 dark:text-white">نصب برنامه روی iOS</h3>
            <p className="text-sm text-slate-600 dark:text-slate-300 leading-relaxed">
              ۱. دکمه Share در نوار ابزار Safari را بزنید.
              <br />
              ۲. گزینه Add to Home Screen را انتخاب کنید تا نسخه آفلاین نصب شود.
            </p>
            <button
              type="button"
              onClick={() => setShowIOSModal(false)}
              className="w-full rounded-xl bg-teal-700 py-2.5 text-sm font-semibold text-white cursor-pointer"
            >
              متوجه شدم
            </button>
          </div>
        </div>
      )}
    </div>
  );
};
