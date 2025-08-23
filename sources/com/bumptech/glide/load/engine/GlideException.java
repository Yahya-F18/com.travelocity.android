package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import ce0.InterfaceC8013e;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes17.dex */
public final class GlideException extends Exception {

    /* renamed from: j */
    public static final StackTraceElement[] f44103j = new StackTraceElement[0];
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final List<Throwable> f44104d;

    /* renamed from: e */
    public InterfaceC8013e f44105e;

    /* renamed from: f */
    public EnumC8009a f44106f;

    /* renamed from: g */
    public Class<?> f44107g;

    /* renamed from: h */
    public String f44108h;

    /* renamed from: i */
    public Exception f44109i;

    public GlideException(String str) {
        this(str, (List<Throwable>) Collections.EMPTY_LIST);
    }

    /* renamed from: b */
    public static void m35294b(List<Throwable> list, Appendable appendable) {
        try {
            m35295c(list, appendable);
        } catch (IOException e14) {
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: c */
    public static void m35295c(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i14 = 0;
        while (i14 < size) {
            int i15 = i14 + 1;
            appendable.append("Cause (").append(String.valueOf(i15)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th4 = list.get(i14);
            if (th4 instanceof GlideException) {
                ((GlideException) th4).m35301h(appendable);
            } else {
                m35296d(th4, appendable);
            }
            i14 = i15;
        }
    }

    /* renamed from: d */
    public static void m35296d(Throwable th4, Appendable appendable) throws IOException {
        try {
            appendable.append(th4.getClass().toString()).append(": ").append(th4.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th4);
        }
    }

    /* renamed from: a */
    public final void m35297a(Throwable th4, List<Throwable> list) {
        if (!(th4 instanceof GlideException)) {
            list.add(th4);
            return;
        }
        Iterator<Throwable> it = ((GlideException) th4).m35298e().iterator();
        while (it.hasNext()) {
            m35297a(it.next(), list);
        }
    }

    /* renamed from: e */
    public List<Throwable> m35298e() {
        return this.f44104d;
    }

    /* renamed from: f */
    public List<Throwable> m35299f() {
        ArrayList arrayList = new ArrayList();
        m35297a(this, arrayList);
        return arrayList;
    }

    /* renamed from: g */
    public void m35300g(String str) {
        List<Throwable> listM35299f = m35299f();
        int size = listM35299f.size();
        int i14 = 0;
        while (i14 < size) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Root cause (");
            int i15 = i14 + 1;
            sb4.append(i15);
            sb4.append(" of ");
            sb4.append(size);
            sb4.append(")");
            Log.i(str, sb4.toString(), listM35299f.get(i14));
            i14 = i15;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb4 = new StringBuilder(71);
        sb4.append(this.f44108h);
        sb4.append(this.f44107g != null ? ", " + this.f44107g : "");
        sb4.append(this.f44106f != null ? ", " + this.f44106f : "");
        sb4.append(this.f44105e != null ? ", " + this.f44105e : "");
        List<Throwable> listM35299f = m35299f();
        if (listM35299f.isEmpty()) {
            return sb4.toString();
        }
        if (listM35299f.size() == 1) {
            sb4.append("\nThere was 1 root cause:");
        } else {
            sb4.append("\nThere were ");
            sb4.append(listM35299f.size());
            sb4.append(" root causes:");
        }
        for (Throwable th4 : listM35299f) {
            sb4.append('\n');
            sb4.append(th4.getClass().getName());
            sb4.append('(');
            sb4.append(th4.getMessage());
            sb4.append(')');
        }
        sb4.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb4.toString();
    }

    /* renamed from: h */
    public final void m35301h(Appendable appendable) throws IOException {
        m35296d(this, appendable);
        m35294b(m35298e(), new C8808a(appendable));
    }

    /* renamed from: i */
    public void m35302i(InterfaceC8013e interfaceC8013e, EnumC8009a enumC8009a) {
        m35303j(interfaceC8013e, enumC8009a, null);
    }

    /* renamed from: j */
    public void m35303j(InterfaceC8013e interfaceC8013e, EnumC8009a enumC8009a, Class<?> cls) {
        this.f44105e = interfaceC8013e;
        this.f44106f = enumC8009a;
        this.f44107g = cls;
    }

    /* renamed from: l */
    public void m35304l(Exception exc) {
        this.f44109i = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() throws IOException {
        printStackTrace(System.err);
    }

    public GlideException(String str, Throwable th4) {
        this(str, (List<Throwable>) Collections.singletonList(th4));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) throws IOException {
        m35301h(printStream);
    }

    public GlideException(String str, List<Throwable> list) {
        this.f44108h = str;
        setStackTrace(f44103j);
        this.f44104d = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) throws IOException {
        m35301h(printWriter);
    }

    /* renamed from: com.bumptech.glide.load.engine.GlideException$a */
    public static final class C8808a implements Appendable {

        /* renamed from: d */
        public final Appendable f44110d;

        /* renamed from: e */
        public boolean f44111e = true;

        public C8808a(Appendable appendable) {
            this.f44110d = appendable;
        }

        @NonNull
        /* renamed from: a */
        public final CharSequence m35305a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c14) throws IOException {
            if (this.f44111e) {
                this.f44111e = false;
                this.f44110d.append("  ");
            }
            this.f44111e = c14 == '\n';
            this.f44110d.append(c14);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) throws IOException {
            CharSequence charSequenceM35305a = m35305a(charSequence);
            return append(charSequenceM35305a, 0, charSequenceM35305a.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i14, int i15) throws IOException {
            CharSequence charSequenceM35305a = m35305a(charSequence);
            boolean z14 = false;
            if (this.f44111e) {
                this.f44111e = false;
                this.f44110d.append("  ");
            }
            if (charSequenceM35305a.length() > 0 && charSequenceM35305a.charAt(i15 - 1) == '\n') {
                z14 = true;
            }
            this.f44111e = z14;
            this.f44110d.append(charSequenceM35305a, i14, i15);
            return this;
        }
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
