import React from 'react';
import { ArrowLeftRight, LayoutGrid, Menu, Sparkles } from 'lucide-react';
import { BOOK_META } from '../data/booksCatalog';
import { AppView, SubjectBook } from '../types/curriculum';

interface TopBarProps {
  activeBook: SubjectBook;
  currentView: AppView;
  onOpenMenu: () => void;
  onOpenBookSelector: () => void;
  onQuickSwitchBook: (book: SubjectBook) => void;
  onNavigate: (view: AppView) => void;
  onOpenTutor: () => void;
}

const COMPACT_NAV: { id: AppView; label: string }[] = [
  { id: 'home', label: 'خانه و درس‌ها' },
  { id: 'vocabulary', label: 'واژگان' },
  { id: 'grammar', label: 'گرامر' },
  { id: 'review', label: 'گزارش' },
];

export const TopBar: React.FC<TopBarProps> = ({
  activeBook,
  currentView,
  onOpenMenu,
  onOpenBookSelector,
  onQuickSwitchBook,
  onNavigate,
  onOpenTutor,
}) => {
  const meta = BOOK_META[activeBook];
  const otherBook: SubjectBook = activeBook === 'arabic8' ? 'english8' : 'arabic8';
  const otherLabel = activeBook === 'arabic8' ? 'انگلیسی ۸' : 'عربی ۸';

  return (
    <header className="sticky top-0 z-40 border-b border-slate-200 dark:border-slate-800 bg-white/95 dark:bg-slate-950/95 backdrop-blur">
      <div className="mx-auto flex max-w-[1440px] items-center justify-between gap-3 px-4 sm:px-6 py-3">
        {/* Right side: Menu Button + Active Book Title */}
        <div className="flex items-center gap-2.5 min-w-0">
          <button
            type="button"
            data-tv-focusable="true"
            onClick={onOpenMenu}
            aria-label="باز کردن منو و انتقال سریع میان کتاب‌ها"
            className="inline-flex items-center gap-1.5 rounded-xl border border-slate-200 dark:border-slate-700 bg-slate-50 dark:bg-slate-900 px-3 py-2 text-xs sm:text-sm font-bold text-slate-800 dark:text-slate-100 hover:border-teal-500 cursor-pointer shrink-0"
          >
            <Menu className="h-4 w-4 text-teal-700 dark:text-teal-400" />
            <span>منو</span>
          </button>

          <button
            type="button"
            data-tv-focusable="true"
            onClick={onOpenBookSelector}
            title="تغییر کتاب درسی"
            className="inline-flex items-center gap-1.5 rounded-xl px-2.5 py-1.5 text-sm sm:text-base font-extrabold text-teal-700 dark:text-teal-400 hover:bg-teal-50 dark:hover:bg-teal-950/50 cursor-pointer min-w-0 truncate"
          >
            <LayoutGrid className="h-4 w-4 shrink-0 hidden sm:inline" />
            <span className="truncate">{meta.titleFa}</span>
          </button>
        </div>

        {/* Center: Only on xl+ wide displays to keep 720p TV & phones clean */}
        <nav className="hidden xl:flex items-center gap-5 text-sm font-medium shrink-0">
          {COMPACT_NAV.map((item) => {
            const active =
              currentView === item.id || (currentView === 'lesson' && item.id === 'home');
            return (
              <button
                key={item.id}
                type="button"
                data-tv-focusable="true"
                onClick={() => onNavigate(item.id)}
                className={`whitespace-nowrap shrink-0 cursor-pointer py-1 transition-colors border-b-2 ${
                  active
                    ? 'border-teal-600 text-teal-700 dark:border-teal-400 dark:text-teal-300 font-semibold'
                    : 'border-transparent text-slate-600 hover:text-slate-900 dark:text-slate-300 dark:hover:text-white'
                }`}
              >
                {item.label}
              </button>
            );
          })}
        </nav>

        {/* Left side: Quick Book Switch + Smart Tutor CTA */}
        <div className="flex items-center gap-2 shrink-0">
          <button
            type="button"
            data-tv-focusable="true"
            onClick={() => onQuickSwitchBook(otherBook)}
            className="inline-flex items-center gap-1.5 rounded-xl border border-amber-300 dark:border-amber-800 bg-amber-50 dark:bg-amber-950/40 px-3 py-2 text-xs font-bold text-amber-900 dark:text-amber-300 hover:bg-amber-100 dark:hover:bg-amber-900/60 cursor-pointer whitespace-nowrap"
          >
            <ArrowLeftRight className="h-3.5 w-3.5" />
            <span>{otherLabel}</span>
          </button>

          <button
            type="button"
            data-tv-focusable="true"
            onClick={onOpenTutor}
            className="inline-flex items-center gap-1.5 whitespace-nowrap shrink-0 cursor-pointer rounded-xl bg-teal-700 hover:bg-teal-800 dark:bg-teal-600 dark:hover:bg-teal-500 px-3.5 sm:px-4 py-2 text-xs sm:text-sm font-semibold text-white transition-colors"
          >
            <Sparkles className="h-3.5 w-3.5" />
            <span>معلم هوشمند</span>
          </button>
        </div>
      </div>
    </header>
  );
};
