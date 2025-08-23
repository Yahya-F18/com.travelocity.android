package ej3;

import hj3.C32257a;
import hj3.C32271o;
import java.io.Writer;

/* compiled from: SegmentedStringWriter.java */
/* renamed from: ej3.j */
/* loaded from: classes9.dex */
public final class C24969j extends Writer {

    /* renamed from: d */
    public final C32271o f89830d;

    public C24969j(C32257a c32257a) {
        this.f89830d = new C32271o(c32257a);
    }

    /* renamed from: a */
    public String m74232a() {
        String strM95583l = this.f89830d.m95583l();
        this.f89830d.m95592v();
        return strM95583l;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        this.f89830d.m95574c(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i14, int i15) {
        this.f89830d.m95574c(cArr, i14, i15);
    }

    @Override // java.io.Writer
    public void write(int i14) {
        this.f89830d.m95572a((char) i14);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c14) {
        write(c14);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.f89830d.m95573b(str, 0, str.length());
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        String string = charSequence.toString();
        this.f89830d.m95573b(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i14, int i15) {
        this.f89830d.m95573b(str, i14, i15);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i14, int i15) {
        String string = charSequence.subSequence(i14, i15).toString();
        this.f89830d.m95573b(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }
}
