package vj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import ij3.AbstractC34812a0;
import java.io.IOException;

/* compiled from: BooleanNode.java */
/* renamed from: vj3.e */
/* loaded from: classes10.dex */
public class C77867e extends AbstractC77885w {

    /* renamed from: e */
    public static final C77867e f318987e = new C77867e(true);

    /* renamed from: f */
    public static final C77867e f318988f = new C77867e(false);
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final boolean f318989d;

    public C77867e(boolean z14) {
        this.f318989d = z14;
    }

    /* renamed from: E */
    public static C77867e m244812E() {
        return f318988f;
    }

    /* renamed from: F */
    public static C77867e m244813F() {
        return f318987e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C77867e) && this.f318989d == ((C77867e) obj).f318989d;
    }

    public int hashCode() {
        return this.f318989d ? 3 : 1;
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return this.f318989d ? EnumC6659j.VALUE_TRUE : EnumC6659j.VALUE_FALSE;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4085n0(this.f318989d);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return this.f318989d ? InterfaceC20301b.a.f69438p : "false";
    }

    public Object readResolve() {
        return this.f318989d ? f318987e : f318988f;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: v */
    public EnumC77875m mo104074v() {
        return EnumC77875m.BOOLEAN;
    }
}
