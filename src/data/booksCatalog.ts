import { ALL_LESSONS, PROSPECT2_VOCAB, getOfflineTutorReply } from './prospect2';
import { ARABIC8_LESSONS, ARABIC8_META, ARABIC8_VOCAB, getOfflineArabicTutorReply } from './arabic8';
import { LessonData, SubjectBook, VocabItem } from '../types/curriculum';

export const BOOK_META: Record<
  SubjectBook,
  {
    id: SubjectBook;
    titleFa: string;
    subtitleFa: string;
    badgeFa: string;
    descriptionFa: string;
    accentClass: string;
  }
> = {
  arabic8: {
    id: 'arabic8',
    titleFa: ARABIC8_META.titleFa,
    subtitleFa: ARABIC8_META.titleEn,
    badgeFa: 'عربی ۸',
    descriptionFa: 'پیش‌درآمد + درس ۱ و ۲ همراه با روخوانی حرکت‌دار، رادار اشاره، ماشین زمان ماضی/مضارع و واژه‌نامه',
    accentClass: 'amber',
  },
  english8: {
    id: 'english8',
    titleFa: 'انگلیسی پایه هشتم (Prospect 2)',
    subtitleFa: 'کتاب درسی رسمی — کد ۸۱۰',
    badgeFa: 'انگلیسی ۸',
    descriptionFa: '۷ درس اصلی + ۳ مرور جامع با تلفظ صوتی، گرامر گام‌به‌گام، دیکشنری تصویری و تمرین‌های کتاب',
    accentClass: 'teal',
  },
};

export function getLessonsForBook(book: SubjectBook): LessonData[] {
  return book === 'arabic8' ? ARABIC8_LESSONS : ALL_LESSONS;
}

export function getVocabForBook(book: SubjectBook): VocabItem[] {
  return book === 'arabic8' ? ARABIC8_VOCAB : PROSPECT2_VOCAB;
}

export function getLessonByIdAcrossBooks(id: number): LessonData {
  return (
    ARABIC8_LESSONS.find((l) => l.id === id) ??
    ALL_LESSONS.find((l) => l.id === id) ??
    ARABIC8_LESSONS[0]
  );
}

export function getTutorReplyForBook(question: string, lessonId: number, book: SubjectBook): string {
  return book === 'arabic8'
    ? getOfflineArabicTutorReply(question, lessonId)
    : getOfflineTutorReply(question, lessonId);
}
