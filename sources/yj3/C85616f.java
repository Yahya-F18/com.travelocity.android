package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;

/* compiled from: ByteArraySerializer.java */
@InterfaceC37005a
/* renamed from: yj3.f */
/* loaded from: classes10.dex */
public class C85616f extends AbstractC85625j0<byte[]> {
    private static final long serialVersionUID = 1;

    public C85616f() {
        super(byte[].class);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, byte[] bArr) {
        return bArr.length == 0;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo74322f(byte[] bArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4080k0(abstractC34812a0.mo103761l().m121998h(), bArr, 0, bArr.length);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo74331g(byte[] bArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(bArr, EnumC6659j.VALUE_EMBEDDED_OBJECT));
        abstractC6655f.mo4080k0(abstractC34812a0.mo103761l().m121998h(), bArr, 0, bArr.length);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }
}
