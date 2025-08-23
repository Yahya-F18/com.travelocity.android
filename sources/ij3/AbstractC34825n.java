package ij3;

import ak3.AbstractC1272q;
import bj3.AbstractC6655f;
import java.io.IOException;
import sj3.AbstractC68912h;

/* compiled from: JsonSerializer.java */
/* renamed from: ij3.n */
/* loaded from: classes10.dex */
public abstract class AbstractC34825n<T> {

    /* compiled from: JsonSerializer.java */
    /* renamed from: ij3.n$a */
    public static abstract class a extends AbstractC34825n<Object> {
    }

    /* renamed from: c */
    public Class<T> mo104078c() {
        return null;
    }

    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, T t14) {
        return t14 == null;
    }

    /* renamed from: e */
    public boolean mo104080e() {
        return false;
    }

    /* renamed from: f */
    public abstract void mo74322f(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public void mo74331g(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        Class clsMo104078c = mo104078c();
        if (clsMo104078c == null) {
            clsMo104078c = t14.getClass();
        }
        abstractC34812a0.m103910r(clsMo104078c, String.format("Type id handling not implemented for type %s (by serializer of type %s)", clsMo104078c.getName(), getClass().getName()));
    }

    /* renamed from: i */
    public boolean mo104082i() {
        return false;
    }

    /* renamed from: h */
    public AbstractC34825n<T> mo104081h(AbstractC1272q abstractC1272q) {
        return this;
    }
}
