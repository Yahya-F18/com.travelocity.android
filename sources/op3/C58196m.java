package op3;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19434l;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
import pp3.C60799o;
import up3.C76131a;
import up3.C76133c;

/* compiled from: Streams.java */
/* renamed from: op3.m */
/* loaded from: classes10.dex */
public final class C58196m {
    /* renamed from: a */
    public static AbstractC19433k m182076a(C76131a c76131a) throws JsonParseException {
        boolean z14;
        try {
            try {
                c76131a.mo189855I();
                z14 = false;
            } catch (EOFException e14) {
                e = e14;
                z14 = true;
            }
            try {
                return C60799o.f241983V.read(c76131a);
            } catch (EOFException e15) {
                e = e15;
                if (z14) {
                    return C19434l.f64291d;
                }
                throw new JsonSyntaxException(e);
            }
        } catch (MalformedJsonException e16) {
            throw new JsonSyntaxException(e16);
        } catch (IOException e17) {
            throw new JsonIOException(e17);
        } catch (NumberFormatException e18) {
            throw new JsonSyntaxException(e18);
        }
    }

    /* renamed from: b */
    public static void m182077b(AbstractC19433k abstractC19433k, C76133c c76133c) throws IOException {
        C60799o.f241983V.write(c76133c, abstractC19433k);
    }

    /* renamed from: c */
    public static Writer m182078c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    /* compiled from: Streams.java */
    /* renamed from: op3.m$b */
    public static final class b extends Writer {

        /* renamed from: d */
        public final Appendable f231498d;

        /* renamed from: e */
        public final a f231499e = new a();

        /* compiled from: Streams.java */
        /* renamed from: op3.m$b$a */
        public static class a implements CharSequence {

            /* renamed from: d */
            public char[] f231500d;

            /* renamed from: e */
            public String f231501e;

            public a() {
            }

            /* renamed from: a */
            public void m182079a(char[] cArr) {
                this.f231500d = cArr;
                this.f231501e = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i14) {
                return this.f231500d[i14];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f231500d.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i14, int i15) {
                return new String(this.f231500d, i14, i15 - i14);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f231501e == null) {
                    this.f231501e = new String(this.f231500d);
                }
                return this.f231501e;
            }
        }

        public b(Appendable appendable) {
            this.f231498d = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i14, int i15) throws IOException {
            this.f231499e.m182079a(cArr);
            this.f231498d.append(this.f231499e, i14, i15 + i14);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f231498d.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i14) throws IOException {
            this.f231498d.append((char) i14);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i14, int i15) throws IOException {
            this.f231498d.append(charSequence, i14, i15);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i14, int i15) throws IOException {
            Objects.requireNonNull(str);
            this.f231498d.append(str, i14, i15 + i14);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
