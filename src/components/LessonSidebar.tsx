import React from 'react';
import {
  ArrowLeftRight,
  Award,
  BookOpen,
  CheckCircle2,
  ChevronLeft,
  GraduationCap,
  Home,
  Languages,
  Layers,
  LayoutGrid,
  Smartphone,
  X,
} from 'lucide-react';
import { BOOK_META, getLessonsForBook } from '../data/booksCatalog';
import type { AppView, StudentProgress, SubjectBook } from '../types/curriculum';

interface LessonSidebarProps {
  isOpen: boolean;
  activeBook: SubjectBook;
  currentView: AppView;
  progress: StudentProgress;
  activeId?: number;
  onClose: () => void;
  onQuickSwitchBook: (book: SubjectBook) => void;
  onOpenBookSelector: () => void;
  onNavigate: (view: AppView) => void;
  onOpenLesson: (id: number) => void;
}

const MENU_VIEWS: { id: AppView; label: string; icon: React.ReactNode }[] = [
  { id: 'home', label: 'خانه و نقشه درس‌ها', icon: <Home className="h-4 w-4" /> },
  { id: 'vocabulary', label: 'واژگان و مرور هوشمند', icon: <Languages className="h-4 w-4" /> },
  { id: 'grammar', label: 'قواعد و گرامر گام‌به‌گام', icon: <GraduationCap className="h-4 w-4" /> },
  { id: 'review', label: 'گزارش و تحلیل پیشرفت', icon: <Award className="h-4 w-4" /> },
  { id: 'blueprint', label: 'مخاطب و خروجی APK', icon: <Smartphone className="h-4 w-4" /> },
];

export function LessonSidebar({
  isOpen,
  activeBook,
  currentView,
  progress,
  activeId,
  onClose,
  onQuickSwitchBook,
  onOpenBookSelector,
  onNavigate,
  onOpenLesson,
}: LessonSidebarProps) {
  if (!isOpen) return null;

  const lessons = getLessonsForBook(activeBook);
  const bookMeta = BOOK_META[activeBook];

  return (
    <div
      className="fixed inset-0 z-50 flex justify-start bg-black/55 backdrop-blur-xs"
      role="dialog"
      aria-modal="true"
      aria-label="منوی کتاب و انتقال سریع میان کتاب‌ها"
    >
      <aside className="w-full max-w-sm h-full bg-white dark:bg-slate-900 border-l border-slate-200 dark:border-slate-800 shadow-2xl flex flex-col overflow-hidden">
        {/* Drawer Header */}
        <div className="flex items-center justify-between gap-3 border-b border-slate-200 dark:border-slate-800 px-5 py-4 shrink-0">
          <div className="flex items-center gap-3 min-w-0">
            <span className="h-10 w-10 rounded-xl bg-teal-50 dark:bg-teal-950/60 border border-teal-200 dark:border-teal-800 flex items-center justify-center text-teal-700 dark:text-teal-300 shrink-0">
              <BookOpen className="h-5 w-5" />
            </span>
            <div className="min-w-0">
              <h2 className="text-base font-extrabold text-slate-900 dark:text-white truncate">
                منوی راهنما و درس‌ها
              </h2>
              <p className="text-xs text-slate-500 dark:text-slate-400 truncate">
                کتاب فعال: {bookMeta.titleFa}
              </p>
            </div>
          </div>

          <button
            type="button"
            data-tv-focusable="true"
            onClick={onClose}
            aria-label="بستن منو"
            className="rounded-xl border border-slate-200 dark:border-slate-700 p-2 text-slate-600 dark:text-slate-300 hover:bg-slate-100 dark:hover:bg-slate-800 cursor-pointer shrink-0"
          >
            <X className="h-5 w-5" />
          </button>
        </div>

        {/* Scrollable Drawer Content */}
        <div className="flex-1 overflow-y-auto p-4 space-y-5">
          {/* Quick Book Switcher Section */}
          <section className="rounded-2xl border border-amber-200 dark:border-amber-800/70 bg-amber-50/70 dark:bg-amber-950/30 p-3.5 space-y-2.5">
            <div className="flex items-center gap-2 text-xs font-extrabold text-amber-900 dark:text-amber-300">
              <ArrowLeftRight className="h-4 w-4 shrink-0" />
              <span>انتقال سریع میان کتاب‌ها</span>
            </div>

            <div className="grid grid-cols-1 gap-2">
              {(['arabic8', 'english8'] as SubjectBook[]).map((bookKey) => {
                const isSelected = activeBook === bookKey;
                return (
                  <button
                    key={bookKey}
                    type="button"
                    data-tv-focusable="true"
                    onClick={() => {
                      onQuickSwitchBook(bookKey);
                      onClose();
                    }}
                    className={`w-full flex items-center justify-between gap-2 rounded-xl border px-3.5 py-2.5 text-xs font-bold transition-colors cursor-pointer text-right ${
                      isSelected
                        ? 'border-teal-600 bg-teal-700 text-white'
                        : 'border-slate-200 dark:border-slate-700 bg-white dark:bg-slate-900 text-slate-800 dark:text-slate-200 hover:border-teal-500'
                    }`}
                  >
                    <span className="truncate">{BOOK_META[bookKey].titleFa}</span>
                    <span className="shrink-0 text-[11px] opacity-90">
                      {isSelected ? 'فعال' : 'انتقال'}
                    </span>
                  </button>
                );
              })}

              <button
                type="button"
                data-tv-focusable="true"
                onClick={() => {
                  onClose();
                  onOpenBookSelector();
                }}
                className="w-full inline-flex items-center justify-center gap-2 rounded-xl border border-slate-300 dark:border-slate-700 bg-white dark:bg-slate-900 px-3 py-2 text-xs font-semibold text-slate-700 dark:text-slate-200 hover:bg-slate-50 dark:hover:bg-slate-800 cursor-pointer"
              >
                <LayoutGrid className="h-3.5 w-3.5" />
                <span>بازگشت به صفحه انتخاب کتاب‌ها</span>
              </button>
            </div>
          </section>

          {/* Main Book Sections */}
          <section className="space-y-2">
            <h3 className="text-xs font-bold text-slate-500 dark:text-slate-400 px-1">
              بخش‌های آموزشی کتاب
            </h3>
            <div className="space-y-1.5">
              {MENU_VIEWS.map((item) => {
                const active =
                  currentView === item.id || (currentView === 'lesson' && item.id === 'home');
                return (
                  <button
                    key={item.id}
                    type="button"
                    data-tv-focusable="true"
                    onClick={() => {
                      onNavigate(item.id);
                      onClose();
                    }}
                    className={`w-full flex items-center gap-3 rounded-xl px-3.5 py-2.5 text-xs sm:text-sm font-semibold transition-colors cursor-pointer text-right ${
                      active
                        ? 'bg-teal-50 dark:bg-teal-950/60 text-teal-800 dark:text-teal-300 border border-teal-200 dark:border-teal-800'
                        : 'text-slate-700 dark:text-slate-300 hover:bg-slate-100 dark:hover:bg-slate-800 border border-transparent'
                    }`}
                  >
                    {item.icon}
                    <span>{item.label}</span>
                  </button>
                );
              })}
            </div>
          </section>

          {/* Active Book Lesson List */}
          <section className="space-y-2">
            <h3 className="text-xs font-bold text-slate-500 dark:text-slate-400 px-1">
              درس‌های {bookMeta.badgeFa}
            </h3>
            <nav className="space-y-2" aria-label="درس‌ها و مرورها">
              {lessons.map((lesson) => {
                const count = (progress.completedStages[String(lesson.id)] ?? []).length;
                const pct = Math.min(100, Math.round((count / (lesson.isReview ? 3 : 6)) * 100));
                const isActive = activeId === lesson.id && currentView === 'lesson';

                return (
                  <button
                    key={lesson.id}
                    type="button"
                    data-tv-focusable="true"
                    aria-current={isActive ? 'page' : undefined}
                    onClick={() => {
                      onOpenLesson(lesson.id);
                      onClose();
                    }}
                    className={`w-full flex items-center gap-3 rounded-xl border p-3 text-right transition-colors cursor-pointer ${
                      isActive
                        ? 'border-teal-500 bg-teal-50/70 dark:bg-teal-950/40'
                        : 'border-slate-200 dark:border-slate-800 bg-slate-50/60 dark:bg-slate-950/40 hover:border-teal-400'
                    }`}
                  >
                    <span
                      className="h-9 w-9 rounded-lg bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-700 flex items-center justify-center text-xs font-extrabold text-teal-700 dark:text-teal-300 shrink-0"
                      aria-hidden="true"
                    >
                      {pct === 100 ? (
                        <CheckCircle2 className="h-4 w-4 text-emerald-600" />
                      ) : lesson.isReview ? (
                        <Layers className="h-4 w-4" />
                      ) : (
                        lesson.code.replace(/\D/g, '') || '۱'
                      )}
                    </span>

                    <div className="flex-1 min-w-0 space-y-1">
                      <p className="text-xs font-bold text-slate-900 dark:text-white truncate">
                        {lesson.titleFa}
                      </p>
                      <p className="text-[11px] text-slate-500 dark:text-slate-400 truncate">
                        {lesson.titleEn}
                      </p>
                      <div className="h-1.5 w-full rounded-full bg-slate-200 dark:bg-slate-800 overflow-hidden">
                        <div className="h-full bg-teal-600" style={{ width: `${pct}%` }} />
                      </div>
                    </div>

                    <ChevronLeft className="h-4 w-4 text-slate-400 shrink-0" aria-hidden="true" />
                  </button>
                );
              })}
            </nav>
          </section>
        </div>

        <p className="border-t border-slate-200 dark:border-slate-800 px-4 py-2.5 text-[11px] text-slate-500 dark:text-slate-400 text-center shrink-0">
          جهت‌ها برای انتخاب · OK ورود · Back بستن منو
        </p>
      </aside>

      {/* Click-away backdrop */}
      <button
        type="button"
        aria-label="بستن منو"
        onClick={onClose}
        className="flex-1 h-full cursor-default"
      />
    </div>
  );
}
