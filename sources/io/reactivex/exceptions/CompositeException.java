package io.reactivex.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes11.dex */
public final class CompositeException extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;

    /* renamed from: d */
    public final List<Throwable> f134175d;

    /* renamed from: e */
    public final String f134176e;

    /* renamed from: f */
    public Throwable f134177f;

    /* renamed from: io.reactivex.exceptions.CompositeException$a */
    public static final class C35168a extends RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        @Override // java.lang.Throwable
        public String getMessage() {
            return "Chain of Causes for CompositeException In Order Received =>";
        }
    }

    /* renamed from: io.reactivex.exceptions.CompositeException$b */
    public static abstract class AbstractC35169b {
        /* renamed from: a */
        public abstract void mo105280a(Object obj);
    }

    /* renamed from: io.reactivex.exceptions.CompositeException$c */
    public static final class C35170c extends AbstractC35169b {

        /* renamed from: a */
        public final PrintStream f134178a;

        public C35170c(PrintStream printStream) {
            this.f134178a = printStream;
        }

        @Override // io.reactivex.exceptions.CompositeException.AbstractC35169b
        /* renamed from: a */
        public void mo105280a(Object obj) {
            this.f134178a.println(obj);
        }
    }

    /* renamed from: io.reactivex.exceptions.CompositeException$d */
    public static final class C35171d extends AbstractC35169b {

        /* renamed from: a */
        public final PrintWriter f134179a;

        public C35171d(PrintWriter printWriter) {
            this.f134179a = printWriter;
        }

        @Override // io.reactivex.exceptions.CompositeException.AbstractC35169b
        /* renamed from: a */
        public void mo105280a(Object obj) {
            this.f134179a.println(obj);
        }
    }

    public CompositeException(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            for (Throwable th4 : iterable) {
                if (th4 instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th4).m105276b());
                } else if (th4 != null) {
                    linkedHashSet.add(th4);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (linkedHashSet.isEmpty()) {
            throw new IllegalArgumentException("errors is empty");
        }
        arrayList.addAll(linkedHashSet);
        List<Throwable> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.f134175d = listUnmodifiableList;
        this.f134176e = listUnmodifiableList.size() + " exceptions occurred. ";
    }

    /* renamed from: a */
    public final void m105275a(StringBuilder sb4, Throwable th4, String str) {
        sb4.append(str);
        sb4.append(th4);
        sb4.append('\n');
        for (StackTraceElement stackTraceElement : th4.getStackTrace()) {
            sb4.append("\t\tat ");
            sb4.append(stackTraceElement);
            sb4.append('\n');
        }
        if (th4.getCause() != null) {
            sb4.append("\tCaused by: ");
            m105275a(sb4, th4.getCause(), "");
        }
    }

    /* renamed from: b */
    public List<Throwable> m105276b() {
        return this.f134175d;
    }

    /* renamed from: c */
    public final List<Throwable> m105277c(Throwable th4) {
        ArrayList arrayList = new ArrayList();
        Throwable cause = th4.getCause();
        if (cause != null && cause != th4) {
            while (true) {
                arrayList.add(cause);
                Throwable cause2 = cause.getCause();
                if (cause2 == null || cause2 == cause) {
                    break;
                }
                cause = cause2;
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public Throwable m105278d(Throwable th4) {
        Throwable cause = th4.getCause();
        if (cause == null || th4 == cause) {
            return th4;
        }
        while (true) {
            Throwable cause2 = cause.getCause();
            if (cause2 == null || cause2 == cause) {
                break;
            }
            cause = cause2;
        }
        return cause;
    }

    /* renamed from: e */
    public final void m105279e(AbstractC35169b abstractC35169b) {
        StringBuilder sb4 = new StringBuilder(128);
        sb4.append(this);
        sb4.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb4.append("\tat ");
            sb4.append(stackTraceElement);
            sb4.append('\n');
        }
        int i14 = 1;
        for (Throwable th4 : this.f134175d) {
            sb4.append("  ComposedException ");
            sb4.append(i14);
            sb4.append(" :\n");
            m105275a(sb4, th4, "\t");
            i14++;
        }
        abstractC35169b.mo105280a(sb4.toString());
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        try {
            if (this.f134177f == null) {
                C35168a c35168a = new C35168a();
                HashSet hashSet = new HashSet();
                Iterator<Throwable> it = this.f134175d.iterator();
                Throwable thM105278d = c35168a;
                while (it.hasNext()) {
                    Throwable next = it.next();
                    if (!hashSet.contains(next)) {
                        hashSet.add(next);
                        for (Throwable th4 : m105277c(next)) {
                            if (hashSet.contains(th4)) {
                                next = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            } else {
                                hashSet.add(th4);
                            }
                        }
                        try {
                            thM105278d.initCause(next);
                        } catch (Throwable unused) {
                        }
                        thM105278d = m105278d(thM105278d);
                    }
                }
                this.f134177f = c35168a;
            }
        } catch (Throwable th5) {
            throw th5;
        }
        return this.f134177f;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f134176e;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m105279e(new C35170c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m105279e(new C35171d(printWriter));
    }
}
