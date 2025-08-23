package vj3;

import bj3.AbstractC6655f;
import bj3.C6650a;
import bj3.C6651b;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import hj3.C32259c;
import ij3.AbstractC34812a0;
import java.io.IOException;

/* compiled from: TextNode.java */
/* renamed from: vj3.u */
/* loaded from: classes10.dex */
public class C77883u extends AbstractC77885w {

    /* renamed from: e */
    public static final C77883u f319034e = new C77883u("");
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final String f319035d;

    public C77883u(String str) {
        this.f319035d = str;
    }

    /* renamed from: F */
    public static C77883u m244852F(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? f319034e : new C77883u(str);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: D */
    public String mo104066D() {
        return this.f319035d;
    }

    /* renamed from: E */
    public byte[] m244853E(C6650a c6650a) throws IOException {
        String strTrim = this.f319035d.trim();
        C32259c c32259c = new C32259c(Math.max(16, Math.min(65536, ((strTrim.length() >> 2) * 3) + 4)));
        try {
            c6650a.m28826e(strTrim, c32259c);
            return c32259c.m95550v();
        } catch (IllegalArgumentException e14) {
            throw InvalidFormatException.m49496x(null, String.format("Cannot access contents of TextNode as binary due to broken Base64 encoding: %s", e14.getMessage()), strTrim, byte[].class);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77883u)) {
            return ((C77883u) obj).f319035d.equals(this.f319035d);
        }
        return false;
    }

    public int hashCode() {
        return this.f319035d.hashCode();
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_STRING;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        String str = this.f319035d;
        if (str == null) {
            abstractC6655f.mo4044C0();
        } else {
            abstractC6655f.mo4094s1(str);
        }
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return this.f319035d;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: p */
    public byte[] mo104069p() throws IOException {
        return m244853E(C6651b.m28847a());
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: v */
    public EnumC77875m mo104074v() {
        return EnumC77875m.STRING;
    }
}
