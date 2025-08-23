package io.reactivex.rxjava3.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes11.dex */
public final class CompositeException extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;

    /* renamed from: d */
    public final List<Throwable> f134180d;

    /* renamed from: e */
    public final String f134181e;

    /* renamed from: f */
    public Throwable f134182f;

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$a */
    public static final class C35173a extends RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        public C35173a(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$b */
    public static abstract class AbstractC35174b {
        /* renamed from: a */
        public abstract AbstractC35174b mo105284a(Object obj);
    }

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$c */
    public static final class C35175c extends AbstractC35174b {

        /* renamed from: a */
        public final PrintStream f134183a;

        public C35175c(PrintStream printStream) {
            this.f134183a = printStream;
        }

        @Override // io.reactivex.rxjava3.exceptions.CompositeException.AbstractC35174b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C35175c mo105284a(Object obj) {
            this.f134183a.print(obj);
            return this;
        }
    }

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$d */
    public static final class C35176d extends AbstractC35174b {

        /* renamed from: a */
        public final PrintWriter f134184a;

        public C35176d(PrintWriter printWriter) {
            this.f134184a = printWriter;
        }

        @Override // io.reactivex.rxjava3.exceptions.CompositeException.AbstractC35174b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C35176d mo105284a(Object obj) {
            this.f134184a.print(obj);
            return this;
        }
    }

    public CompositeException(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    /* renamed from: a */
    public final void m105281a(AbstractC35174b abstractC35174b, Throwable th4, String str) {
        abstractC35174b.mo105284a(str).mo105284a(th4).mo105284a('\n');
        for (StackTraceElement stackTraceElement : th4.getStackTrace()) {
            abstractC35174b.mo105284a("\t\tat ").mo105284a(stackTraceElement).mo105284a('\n');
        }
        if (th4.getCause() != null) {
            abstractC35174b.mo105284a("\tCaused by: ");
            m105281a(abstractC35174b, th4.getCause(), "");
        }
    }

    /* renamed from: b */
    public List<Throwable> m105282b() {
        return this.f134180d;
    }

    /* renamed from: c */
    public final void m105283c(AbstractC35174b abstractC35174b) {
        abstractC35174b.mo105284a(this).mo105284a("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            abstractC35174b.mo105284a("\tat ").mo105284a(stackTraceElement).mo105284a("\n");
        }
        int i14 = 1;
        for (Throwable th4 : this.f134180d) {
            abstractC35174b.mo105284a("  ComposedException ").mo105284a(Integer.valueOf(i14)).mo105284a(" :\n");
            m105281a(abstractC35174b, th4, "\t");
            i14++;
        }
        abstractC35174b.mo105284a("\n");
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        int i14;
        try {
            if (this.f134182f == null) {
                String property = System.getProperty("line.separator");
                if (this.f134180d.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Multiple exceptions (");
                    sb4.append(this.f134180d.size());
                    sb4.append(")");
                    sb4.append(property);
                    for (Throwable cause : this.f134180d) {
                        int i15 = 0;
                        while (true) {
                            if (cause != null) {
                                for (int i16 = 0; i16 < i15; i16++) {
                                    sb4.append("  ");
                                }
                                sb4.append("|-- ");
                                sb4.append(cause.getClass().getCanonicalName());
                                sb4.append(": ");
                                String message = cause.getMessage();
                                if (message == null || !message.contains(property)) {
                                    sb4.append(message);
                                    sb4.append(property);
                                } else {
                                    sb4.append(property);
                                    for (String str : message.split(property)) {
                                        for (int i17 = 0; i17 < i15 + 2; i17++) {
                                            sb4.append("  ");
                                        }
                                        sb4.append(str);
                                        sb4.append(property);
                                    }
                                }
                                int i18 = 0;
                                while (true) {
                                    i14 = i15 + 2;
                                    if (i18 >= i14) {
                                        break;
                                    }
                                    sb4.append("  ");
                                    i18++;
                                }
                                StackTraceElement[] stackTrace = cause.getStackTrace();
                                if (stackTrace.length > 0) {
                                    sb4.append("at ");
                                    sb4.append(stackTrace[0]);
                                    sb4.append(property);
                                }
                                if (identityHashMap.containsKey(cause)) {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 != null) {
                                        for (int i19 = 0; i19 < i14; i19++) {
                                            sb4.append("  ");
                                        }
                                        sb4.append("|-- ");
                                        sb4.append("(cause not expanded again) ");
                                        sb4.append(cause2.getClass().getCanonicalName());
                                        sb4.append(": ");
                                        sb4.append(cause2.getMessage());
                                        sb4.append(property);
                                    }
                                } else {
                                    identityHashMap.put(cause, Boolean.TRUE);
                                    cause = cause.getCause();
                                    i15++;
                                }
                            }
                        }
                    }
                    this.f134182f = new C35173a(sb4.toString().trim());
                } else {
                    this.f134182f = this.f134180d.get(0);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f134182f;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f134181e;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m105283c(new C35175c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m105283c(new C35176d(printWriter));
    }

    public CompositeException(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (iterable != null) {
            for (Throwable th4 : iterable) {
                if (th4 instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th4).m105282b());
                } else if (th4 != null) {
                    linkedHashSet.add(th4);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            List<Throwable> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
            this.f134180d = listUnmodifiableList;
            this.f134181e = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }
}
