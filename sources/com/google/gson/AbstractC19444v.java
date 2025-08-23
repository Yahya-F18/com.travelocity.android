package com.google.gson;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import pp3.C60790f;
import pp3.C60791g;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: TypeAdapter.java */
/* renamed from: com.google.gson.v */
/* loaded from: classes10.dex */
public abstract class AbstractC19444v<T> {

    /* compiled from: TypeAdapter.java */
    /* renamed from: com.google.gson.v$a */
    public class a extends AbstractC19444v<T> {
        public a() {
        }

        @Override // com.google.gson.AbstractC19444v
        public T read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return (T) AbstractC19444v.this.read(c76131a);
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, T t14) throws IOException {
            if (t14 == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v.this.write(c76133c, t14);
            }
        }
    }

    public final T fromJson(Reader reader) throws IOException {
        return read(new C76131a(reader));
    }

    public final T fromJsonTree(AbstractC19433k abstractC19433k) {
        try {
            return read(new C60790f(abstractC19433k));
        } catch (IOException e14) {
            throw new JsonIOException(e14);
        }
    }

    public final AbstractC19444v<T> nullSafe() {
        return new a();
    }

    public abstract T read(C76131a c76131a) throws IOException;

    public final void toJson(Writer writer, T t14) throws IOException {
        write(new C76133c(writer), t14);
    }

    public final AbstractC19433k toJsonTree(T t14) {
        try {
            C60791g c60791g = new C60791g();
            write(c60791g, t14);
            return c60791g.m189880q0();
        } catch (IOException e14) {
            throw new JsonIOException(e14);
        }
    }

    public abstract void write(C76133c c76133c, T t14) throws IOException;

    public final T fromJson(String str) throws IOException {
        return fromJson(new StringReader(str));
    }

    public final String toJson(T t14) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, t14);
            return stringWriter.toString();
        } catch (IOException e14) {
            throw new JsonIOException(e14);
        }
    }
}
