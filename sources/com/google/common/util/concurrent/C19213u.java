package com.google.common.util.concurrent;

import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: ThreadFactoryBuilder.java */
/* renamed from: com.google.common.util.concurrent.u */
/* loaded from: classes10.dex */
public final class C19213u {

    /* renamed from: a */
    public String f63414a = null;

    /* renamed from: b */
    public Boolean f63415b = null;

    /* renamed from: c */
    public Integer f63416c = null;

    /* renamed from: d */
    public Thread.UncaughtExceptionHandler f63417d = null;

    /* renamed from: e */
    public ThreadFactory f63418e = null;

    /* compiled from: ThreadFactoryBuilder.java */
    /* renamed from: com.google.common.util.concurrent.u$a */
    public class a implements ThreadFactory {

        /* renamed from: d */
        public final /* synthetic */ ThreadFactory f63419d;

        /* renamed from: e */
        public final /* synthetic */ String f63420e;

        /* renamed from: f */
        public final /* synthetic */ AtomicLong f63421f;

        /* renamed from: g */
        public final /* synthetic */ Boolean f63422g;

        /* renamed from: h */
        public final /* synthetic */ Integer f63423h;

        /* renamed from: i */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f63424i;

        public a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f63419d = threadFactory;
            this.f63420e = str;
            this.f63421f = atomicLong;
            this.f63422g = bool;
            this.f63423h = num;
            this.f63424i = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f63419d.newThread(runnable);
            Objects.requireNonNull(threadNewThread);
            String str = this.f63420e;
            if (str != null) {
                AtomicLong atomicLong = this.f63421f;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(C19213u.m52287d(str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.f63422g;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f63423h;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f63424i;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    /* renamed from: c */
    public static ThreadFactory m52286c(C19213u c19213u) {
        String str = c19213u.f63414a;
        Boolean bool = c19213u.f63415b;
        Integer num = c19213u.f63416c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c19213u.f63417d;
        ThreadFactory threadFactoryDefaultThreadFactory = c19213u.f63418e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }

    /* renamed from: d */
    public static String m52287d(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    /* renamed from: b */
    public ThreadFactory m52288b() {
        return m52286c(this);
    }

    /* renamed from: e */
    public C19213u m52289e(boolean z14) {
        this.f63415b = Boolean.valueOf(z14);
        return this;
    }

    /* renamed from: f */
    public C19213u m52290f(String str) {
        m52287d(str, 0);
        this.f63414a = str;
        return this;
    }
}
