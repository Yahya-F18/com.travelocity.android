package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.util.TimeZone;
import sj3.AbstractC68912h;

/* compiled from: TimeZoneSerializer.java */
/* renamed from: yj3.l0 */
/* loaded from: classes10.dex */
public class C85629l0 extends AbstractC85623i0<TimeZone> {
    public C85629l0() {
        super(TimeZone.class);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo74322f(TimeZone timeZone, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4094s1(timeZone.getID());
    }

    @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo74331g(TimeZone timeZone, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215324f(timeZone, TimeZone.class, EnumC6659j.VALUE_STRING));
        mo74322f(timeZone, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }
}
