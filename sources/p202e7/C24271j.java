package p202e7;

import android.util.SparseArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4184e;
import androidx.media3.common.util.C4212y;
import java.util.ArrayList;
import java.util.List;
import nm3.AbstractC55507l0;
import p202e7.InterfaceC24270i0;

/* compiled from: DefaultTsPayloadReaderFactory.java */
/* renamed from: e7.j */
/* loaded from: classes12.dex */
public final class C24271j implements InterfaceC24270i0.c {

    /* renamed from: a */
    public final int f85931a;

    /* renamed from: b */
    public final List<C4165a> f85932b;

    public C24271j(int i14) {
        this(i14, AbstractC55507l0.m172888A());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    @Override // p202e7.InterfaceC24270i0.c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p202e7.InterfaceC24270i0 mo71601a(int r5, p202e7.InterfaceC24270i0.b r6) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p202e7.C24271j.mo71601a(int, e7.i0$b):e7.i0");
    }

    @Override // p202e7.InterfaceC24270i0.c
    /* renamed from: b */
    public SparseArray<InterfaceC24270i0> mo71602b() {
        return new SparseArray<>();
    }

    /* renamed from: c */
    public final C24260d0 m71607c(InterfaceC24270i0.b bVar) {
        return new C24260d0(m71609e(bVar));
    }

    /* renamed from: d */
    public final C24274k0 m71608d(InterfaceC24270i0.b bVar) {
        return new C24274k0(m71609e(bVar));
    }

    /* renamed from: e */
    public final List<C4165a> m71609e(InterfaceC24270i0.b bVar) {
        String str;
        int i14;
        if (m71610f(32)) {
            return this.f85932b;
        }
        C4212y c4212y = new C4212y(bVar.f85925e);
        List<C4165a> arrayList = this.f85932b;
        while (c4212y.m19404a() > 0) {
            int iM19388H = c4212y.m19388H();
            int iM19409f = c4212y.m19409f() + c4212y.m19388H();
            if (iM19388H == 134) {
                arrayList = new ArrayList<>();
                int iM19388H2 = c4212y.m19388H() & 31;
                for (int i15 = 0; i15 < iM19388H2; i15++) {
                    String strM19385E = c4212y.m19385E(3);
                    int iM19388H3 = c4212y.m19388H();
                    boolean z14 = (iM19388H3 & 128) != 0;
                    if (z14) {
                        i14 = iM19388H3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i14 = 1;
                    }
                    byte bM19388H = (byte) c4212y.m19388H();
                    c4212y.m19402V(1);
                    arrayList.add(new C4165a.b().m18931i0(str).m18922Z(strM19385E).m18905I(i14).m18920X(z14 ? C4184e.m19124b((bM19388H & 64) != 0) : null).m18904H());
                }
            }
            c4212y.m19401U(iM19409f);
        }
        return arrayList;
    }

    /* renamed from: f */
    public final boolean m71610f(int i14) {
        return (this.f85931a & i14) != 0;
    }

    public C24271j(int i14, List<C4165a> list) {
        this.f85931a = i14;
        this.f85932b = list;
    }
}
