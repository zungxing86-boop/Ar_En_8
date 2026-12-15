import React from 'react';
import { ArrowLeft, BookOpen, Moon, ShieldCheck, Sparkles, Sun } from 'lucide-react';
import { BOOK_META, getLessonsForBook, getVocabForBook } from '../data/booksCatalog';
import { StudentProgress, SubjectBook } from '../types/curriculum';

interface BookSelectorHubProps {
  progress: StudentProgress;
  onSelectBook: (book: SubjectBook) => void;
  onToggleDark: () => void;
}

function calcBookPercent(book: SubjectBook, progress: StudentProgress): number {
  const lessons = getLessonsForBook(book);
  const total = lessons.reduce((acc, l) => acc + (l.isReview ? 3 : 6), 0);
  const done = lessons.reduce(
    (acc, l) => acc + (progress.completedStages[String(l.id)] ?? []).length,
    0
  );
  return Math.min(100, Math.round((done / Math.max(1, total)) * 100));
}

export const BookSelectorHub: React.FC<BookSelectorHubProps> = ({
  progress,
  onSelectBook,
  onToggleDark,
}) => {
  const books: {
    id: SubjectBook;
    highlights: string[];
    badgeBg: string;
    btnBg: string;
    borderAccent: string;
    progressBar: string;
  }[] = [
    {
      id: 'arabic8',
      highlights: [
        'پیش‌درآمد کامل + درس ۱ و ۲ عربی هشتم',
        'روخوانی حرکت‌دار، رادار اسم اشاره و ماشین زمان ماضی/مضارع',
        'تمرین‌های تعاملی، واژه‌نامه و معلم هوشمند عربی',
      ],
      badgeBg: 'bg-amber-100 text-amber-900 dark:bg-amber-950/60 dark:text-amber-300',
      btnBg: 'bg-amber-600 hover:bg-amber-700 text-white',
      borderAccent: 'border-amber-200 dark:border-amber-900/60',
      progressBar: 'bg-amber-500',
    },
    {
      id: 'english8',
      highlights: [
        '۷ درس کامل + ۳ مرور جامع کتاب Prospect 2',
        'تلفظ آفلاین همراه با هایلایت همزمان کلمات و دیکشنری تصویری',
        'گرامر گام‌به‌گام، حل تمرین کتاب و آزمون پایان درس',
      ],
      badgeBg: 'bg-teal-100 text-teal-900 dark:bg-teal-950/60 dark:text-teal-300',
      btnBg: 'bg-teal-700 hover:bg-teal-800 text-white',
      borderAccent: 'border-teal-200 dark:border-teal-900/60',
      progressBar: 'bg-teal-600',
    },
  ];

  return (
    <div className="mx-auto w-full max-w-[1280px] px-4 sm:px-6 lg:px-8 py-6 sm:py-8 space-y-6">
      {/* Top Status & Theme Row */}
      <div className="flex flex-wrap items-center justify-between gap-3">
        <div className="inline-flex items-center gap-2 rounded-xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 px-3.5 py-2 text-xs text-slate-700 dark:text-slate-200 font-semibold">
          <ShieldCheck className="h-3.5 w-3.5 text-teal-600 dark:text-teal-400 shrink-0" />
          <span>۱۰۰٪ آفلاین · بدون نیاز به اینترنت</span>
        </div>

        <div className="flex flex-wrap items-center gap-2">
          <span className="rounded-xl bg-teal-50 dark:bg-teal-950/60 border border-teal-200 dark:border-teal-800 px-3.5 py-2 text-xs font-bold text-teal-800 dark:text-teal-300 tabular-nums">
            امتیاز کل: {progress.xp} XP
          </span>
          <button
            type="button"
            data-tv-focusable="true"
            onClick={onToggleDark}
            className="inline-flex items-center gap-2 rounded-xl border border-slate-200 dark:border-slate-700 bg-white dark:bg-slate-900 px-3.5 py-2 text-xs font-semibold text-slate-700 dark:text-slate-200 cursor-pointer"
          >
            {progress.darkMode ? (
              <>
                <Sun className="h-4 w-4 text-amber-500" />
                <span>حالت روز</span>
              </>
            ) : (
              <>
                <Moon className="h-4 w-4 text-slate-600" />
                <span>حالت شب تلویزیون</span>
              </>
            )}
          </button>
        </div>
      </div>

      {/* Compact Welcome Header */}
      <section className="rounded-2xl border border-slate-200 dark:border-slate-800 bg-white dark:bg-slate-900 p-5 sm:p-7 space-y-2">
        <div className="inline-flex items-center gap-2 rounded-full bg-slate-100 dark:bg-slate-800 px-3 py-1 text-xs font-bold text-teal-700 dark:text-teal-300">
          <Sparkles className="h-3.5 w-3.5" />
          <span>انتخاب کتاب درسی پایه هشتم</span>
        </div>
        <h1 className="text-xl sm:text-3xl font-extrabold text-slate-900 dark:text-white leading-snug">
          ابتدا کتاب مورد نظر خود را انتخاب کنید
        </h1>
        <p className="text-sm text-slate-600 dark:text-slate-300 max-w-3xl leading-relaxed">
          با انتخاب هر کتاب وارد محیط اختصاصی درس‌ها، واژگان، تمرین‌ها و معلم هوشمند همان درس می‌شوید.
          هر زمان خواستید از بخش «منو ← انتقال سریع میان کتاب‌ها» می‌توانید بین دو کتاب جابه‌جا شوید.
        </p>
      </section>

      {/* Two Balanced Book Cards */}
      <section className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {books.map((cfg) => {
          const meta = BOOK_META[cfg.id];
          const lessons = getLessonsForBook(cfg.id);
          const vocab = getVocabForBook(cfg.id);
          const pct = calcBookPercent(cfg.id, progress);

          return (
            <article
              key={cfg.id}
              className={`rounded-2xl border ${cfg.borderAccent} bg-white dark:bg-slate-900 p-6 flex flex-col justify-between gap-5 shadow-xs`}
            >
              <div className="space-y-4">
                <div className="flex flex-wrap items-center justify-between gap-2">
                  <span className={`rounded-lg px-3 py-1 text-xs font-extrabold ${cfg.badgeBg}`}>
                    {meta.badgeFa}
                  </span>
                  <span className="text-xs font-semibold text-slate-500 dark:text-slate-400 tabular-nums">
                    {lessons.length} بخش آموزشی · {vocab.length} واژه
                  </span>
                </div>

                <div className="space-y-1.5">
                  <h2 className="text-xl sm:text-2xl font-extrabold text-slate-900 dark:text-white">
                    {meta.titleFa}
                  </h2>
                  <p className="text-xs font-medium text-slate-500 dark:text-slate-400">
                    {meta.subtitleFa}
                  </p>
                  <p className="text-sm text-slate-600 dark:text-slate-300 leading-relaxed pt-1">
                    {meta.descriptionFa}
                  </p>
                </div>

                <ul className="space-y-2 text-xs sm:text-sm text-slate-700 dark:text-slate-300">
                  {cfg.highlights.map((h) => (
                    <li key={h} className="flex items-start gap-2">
                      <BookOpen className="h-4 w-4 text-teal-600 dark:text-teal-400 shrink-0 mt-0.5" />
                      <span>{h}</span>
                    </li>
                  ))}
                </ul>

                <div className="space-y-1.5 pt-1">
                  <div className="flex items-center justify-between text-xs">
                    <span className="text-slate-500 dark:text-slate-400">پیشرفت مطالعه در این کتاب</span>
                    <span className="font-bold text-slate-900 dark:text-white tabular-nums">{pct}٪</span>
                  </div>
                  <div className="h-2 w-full rounded-full bg-slate-100 dark:bg-slate-800 overflow-hidden">
                    <div className={`h-full ${cfg.progressBar}`} style={{ width: `${pct}%` }} />
                  </div>
                </div>
              </div>

              <button
                type="button"
                data-tv-focusable="true"
                onClick={() => onSelectBook(cfg.id)}
                className={`w-full inline-flex items-center justify-center gap-2 rounded-xl px-5 py-3.5 text-sm sm:text-base font-extrabold transition-colors cursor-pointer ${cfg.btnBg}`}
              >
                <span>ورود به {meta.titleFa}</span>
                <ArrowLeft className="h-4 w-4" />
              </button>
            </article>
          );
        })}
      </section>
    </div>
  );
};
