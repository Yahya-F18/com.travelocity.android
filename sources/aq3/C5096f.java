package aq3;

import bq3.C6899a;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: State.java */
/* renamed from: aq3.f */
/* loaded from: classes11.dex */
public final class C5096f {

    /* renamed from: e */
    public static final C5096f f27642e = new C5096f(AbstractC5097g.f27647b, 0, 0, 0);

    /* renamed from: a */
    public final int f27643a;

    /* renamed from: b */
    public final AbstractC5097g f27644b;

    /* renamed from: c */
    public final int f27645c;

    /* renamed from: d */
    public final int f27646d;

    public C5096f(AbstractC5097g abstractC5097g, int i14, int i15, int i16) {
        this.f27644b = abstractC5097g;
        this.f27643a = i14;
        this.f27645c = i15;
        this.f27646d = i16;
    }

    /* renamed from: a */
    public C5096f m24068a(int i14) {
        AbstractC5097g abstractC5097gM24077a = this.f27644b;
        int i15 = this.f27643a;
        int i16 = this.f27646d;
        if (i15 == 4 || i15 == 2) {
            int i17 = C5094d.f27635c[i15][0];
            int i18 = 65535 & i17;
            int i19 = i17 >> 16;
            abstractC5097gM24077a = abstractC5097gM24077a.m24077a(i18, i19);
            i16 += i19;
            i15 = 0;
        }
        int i24 = this.f27645c;
        C5096f c5096f = new C5096f(abstractC5097gM24077a, i15, i24 + 1, i16 + ((i24 == 0 || i24 == 31) ? 18 : i24 == 62 ? 9 : 8));
        return c5096f.f27645c == 2078 ? c5096f.m24069b(i14 + 1) : c5096f;
    }

    /* renamed from: b */
    public C5096f m24069b(int i14) {
        int i15 = this.f27645c;
        return i15 == 0 ? this : new C5096f(this.f27644b.m24078b(i14 - i15, i15), this.f27643a, 0, this.f27646d);
    }

    /* renamed from: c */
    public int m24070c() {
        return this.f27645c;
    }

    /* renamed from: d */
    public int m24071d() {
        return this.f27646d;
    }

    /* renamed from: e */
    public int m24072e() {
        return this.f27643a;
    }

    /* renamed from: f */
    public boolean m24073f(C5096f c5096f) {
        int i14;
        int i15 = this.f27646d + (C5094d.f27635c[this.f27643a][c5096f.f27643a] >> 16);
        int i16 = c5096f.f27645c;
        if (i16 > 0 && ((i14 = this.f27645c) == 0 || i14 > i16)) {
            i15 += 10;
        }
        return i15 <= c5096f.f27646d;
    }

    /* renamed from: g */
    public C5096f m24074g(int i14, int i15) {
        int i16 = this.f27646d;
        AbstractC5097g abstractC5097gM24077a = this.f27644b;
        int i17 = this.f27643a;
        if (i14 != i17) {
            int i18 = C5094d.f27635c[i17][i14];
            int i19 = 65535 & i18;
            int i24 = i18 >> 16;
            abstractC5097gM24077a = abstractC5097gM24077a.m24077a(i19, i24);
            i16 += i24;
        }
        int i25 = i14 == 2 ? 4 : 5;
        return new C5096f(abstractC5097gM24077a.m24077a(i15, i25), i14, 0, i16 + i25);
    }

    /* renamed from: h */
    public C5096f m24075h(int i14, int i15) {
        AbstractC5097g abstractC5097g = this.f27644b;
        int i16 = this.f27643a;
        int i17 = i16 == 2 ? 4 : 5;
        return new C5096f(abstractC5097g.m24077a(C5094d.f27637e[i16][i14], i17).m24077a(i15, 5), this.f27643a, 0, this.f27646d + i17 + 5);
    }

    /* renamed from: i */
    public C6899a m24076i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (AbstractC5097g abstractC5097gM24079d = m24069b(bArr.length).f27644b; abstractC5097gM24079d != null; abstractC5097gM24079d = abstractC5097gM24079d.m24079d()) {
            linkedList.addFirst(abstractC5097gM24079d);
        }
        C6899a c6899a = new C6899a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((AbstractC5097g) it.next()).mo24051c(c6899a, bArr);
        }
        return c6899a;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", C5094d.f27634b[this.f27643a], Integer.valueOf(this.f27646d), Integer.valueOf(this.f27645c));
    }
}
