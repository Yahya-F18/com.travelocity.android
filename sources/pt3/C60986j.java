package pt3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;

/* compiled from: ExceptionHelper.java */
/* renamed from: pt3.j */
/* loaded from: classes11.dex */
public final class C60986j {

    /* renamed from: a */
    public static final Throwable f242643a = new a();

    /* renamed from: a */
    public static boolean m190453a(AtomicReference<Throwable> atomicReference, Throwable th4) {
        Throwable th5;
        do {
            th5 = atomicReference.get();
            if (th5 == f242643a) {
                return false;
            }
        } while (!C76896e1.m240924a(atomicReference, th5, th5 == null ? th4 : new CompositeException(th5, th4)));
        return true;
    }

    /* renamed from: b */
    public static NullPointerException m190454b(String str) {
        return new NullPointerException(m190456d(str));
    }

    /* renamed from: c */
    public static <T> T m190455c(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw m190454b(str);
    }

    /* renamed from: d */
    public static String m190456d(String str) {
        return str + " Null values are generally not allowed in 3.x operators and sources.";
    }

    /* renamed from: e */
    public static Throwable m190457e(AtomicReference<Throwable> atomicReference) {
        Throwable th4 = atomicReference.get();
        Throwable th5 = f242643a;
        return th4 != th5 ? atomicReference.getAndSet(th5) : th4;
    }

    /* renamed from: f */
    public static String m190458f(long j14, TimeUnit timeUnit) {
        return "The source did not signal an event for " + j14 + " " + timeUnit.toString().toLowerCase() + " and has been terminated.";
    }

    /* renamed from: g */
    public static RuntimeException m190459g(Throwable th4) {
        if (th4 instanceof Error) {
            throw ((Error) th4);
        }
        return th4 instanceof RuntimeException ? (RuntimeException) th4 : new RuntimeException(th4);
    }

    /* compiled from: ExceptionHelper.java */
    /* renamed from: pt3.j$a */
    public static final class a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        public a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
