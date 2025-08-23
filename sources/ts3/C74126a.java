package ts3;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import java.util.concurrent.Callable;
import js3.AbstractC37961a;
import js3.AbstractC37964d;
import js3.AbstractC37965e;
import js3.InterfaceC37962b;
import js3.InterfaceC37967g;
import ms3.InterfaceC53125c;
import ms3.InterfaceC53126d;
import os3.C58328b;
import ss3.C69659a;

/* compiled from: RxJavaPlugins.java */
/* renamed from: ts3.a */
/* loaded from: classes11.dex */
public final class C74126a {

    /* renamed from: a */
    public static volatile InterfaceC53125c<? super Throwable> f299545a;

    /* renamed from: b */
    public static volatile InterfaceC53126d<? super Runnable, ? extends Runnable> f299546b;

    /* renamed from: c */
    public static volatile InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> f299547c;

    /* renamed from: d */
    public static volatile InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> f299548d;

    /* renamed from: e */
    public static volatile InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> f299549e;

    /* renamed from: f */
    public static volatile InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> f299550f;

    /* renamed from: g */
    public static volatile InterfaceC53126d<? super AbstractC37964d, ? extends AbstractC37964d> f299551g;

    /* renamed from: h */
    public static volatile InterfaceC53126d<? super AbstractC37965e, ? extends AbstractC37965e> f299552h;

    /* renamed from: i */
    public static volatile InterfaceC53126d<? super AbstractC37961a, ? extends AbstractC37961a> f299553i;

    /* renamed from: a */
    public static <T, R> R m233704a(InterfaceC53126d<T, R> interfaceC53126d, T t14) {
        try {
            return interfaceC53126d.apply(t14);
        } catch (Throwable th4) {
            throw C69659a.m217525a(th4);
        }
    }

    /* renamed from: b */
    public static AbstractC37964d m233705b(InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> interfaceC53126d, Callable<AbstractC37964d> callable) {
        return (AbstractC37964d) C58328b.m182548c(m233704a(interfaceC53126d, callable), "Scheduler Callable result can't be null");
    }

    /* renamed from: c */
    public static AbstractC37964d m233706c(Callable<AbstractC37964d> callable) {
        try {
            return (AbstractC37964d) C58328b.m182548c(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th4) {
            throw C69659a.m217525a(th4);
        }
    }

    /* renamed from: d */
    public static AbstractC37964d m233707d(Callable<AbstractC37964d> callable) {
        C58328b.m182548c(callable, "Scheduler Callable can't be null");
        InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> interfaceC53126d = f299547c;
        return interfaceC53126d == null ? m233706c(callable) : m233705b(interfaceC53126d, callable);
    }

    /* renamed from: e */
    public static AbstractC37964d m233708e(Callable<AbstractC37964d> callable) {
        C58328b.m182548c(callable, "Scheduler Callable can't be null");
        InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> interfaceC53126d = f299549e;
        return interfaceC53126d == null ? m233706c(callable) : m233705b(interfaceC53126d, callable);
    }

    /* renamed from: f */
    public static AbstractC37964d m233709f(Callable<AbstractC37964d> callable) {
        C58328b.m182548c(callable, "Scheduler Callable can't be null");
        InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> interfaceC53126d = f299550f;
        return interfaceC53126d == null ? m233706c(callable) : m233705b(interfaceC53126d, callable);
    }

    /* renamed from: g */
    public static AbstractC37964d m233710g(Callable<AbstractC37964d> callable) {
        C58328b.m182548c(callable, "Scheduler Callable can't be null");
        InterfaceC53126d<? super Callable<AbstractC37964d>, ? extends AbstractC37964d> interfaceC53126d = f299548d;
        return interfaceC53126d == null ? m233706c(callable) : m233705b(interfaceC53126d, callable);
    }

    /* renamed from: h */
    public static boolean m233711h(Throwable th4) {
        return (th4 instanceof OnErrorNotImplementedException) || (th4 instanceof MissingBackpressureException) || (th4 instanceof IllegalStateException) || (th4 instanceof NullPointerException) || (th4 instanceof IllegalArgumentException) || (th4 instanceof CompositeException);
    }

    /* renamed from: i */
    public static AbstractC37961a m233712i(AbstractC37961a abstractC37961a) {
        InterfaceC53126d<? super AbstractC37961a, ? extends AbstractC37961a> interfaceC53126d = f299553i;
        return interfaceC53126d != null ? (AbstractC37961a) m233704a(interfaceC53126d, abstractC37961a) : abstractC37961a;
    }

    /* renamed from: j */
    public static <T> AbstractC37965e<T> m233713j(AbstractC37965e<T> abstractC37965e) {
        InterfaceC53126d<? super AbstractC37965e, ? extends AbstractC37965e> interfaceC53126d = f299552h;
        return interfaceC53126d != null ? (AbstractC37965e) m233704a(interfaceC53126d, abstractC37965e) : abstractC37965e;
    }

    /* renamed from: k */
    public static void m233714k(Throwable th4) {
        InterfaceC53125c<? super Throwable> interfaceC53125c = f299545a;
        if (th4 == null) {
            th4 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m233711h(th4)) {
            th4 = new UndeliverableException(th4);
        }
        if (interfaceC53125c != null) {
            try {
                interfaceC53125c.accept(th4);
                return;
            } catch (Throwable th5) {
                th5.printStackTrace();
                m233719p(th5);
            }
        }
        th4.printStackTrace();
        m233719p(th4);
    }

    /* renamed from: l */
    public static AbstractC37964d m233715l(AbstractC37964d abstractC37964d) {
        InterfaceC53126d<? super AbstractC37964d, ? extends AbstractC37964d> interfaceC53126d = f299551g;
        return interfaceC53126d == null ? abstractC37964d : (AbstractC37964d) m233704a(interfaceC53126d, abstractC37964d);
    }

    /* renamed from: m */
    public static Runnable m233716m(Runnable runnable) {
        C58328b.m182548c(runnable, "run is null");
        InterfaceC53126d<? super Runnable, ? extends Runnable> interfaceC53126d = f299546b;
        return interfaceC53126d == null ? runnable : (Runnable) m233704a(interfaceC53126d, runnable);
    }

    /* renamed from: p */
    public static void m233719p(Throwable th4) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th4);
    }

    /* renamed from: n */
    public static InterfaceC37962b m233717n(AbstractC37961a abstractC37961a, InterfaceC37962b interfaceC37962b) {
        return interfaceC37962b;
    }

    /* renamed from: o */
    public static <T> InterfaceC37967g<? super T> m233718o(AbstractC37965e<T> abstractC37965e, InterfaceC37967g<? super T> interfaceC37967g) {
        return interfaceC37967g;
    }
}
