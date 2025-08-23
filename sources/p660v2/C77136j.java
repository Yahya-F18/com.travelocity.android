package p660v2;

import java.util.ArrayList;
import java.util.Arrays;
import p690w2.C78689i;
import p690w2.C78695o;

/* compiled from: HelperWidget.java */
/* renamed from: v2.j */
/* loaded from: classes.dex */
public class C77136j extends C77131e implements InterfaceC77135i {

    /* renamed from: L0 */
    public C77131e[] f313462L0 = new C77131e[4];

    /* renamed from: M0 */
    public int f313463M0 = 0;

    @Override // p660v2.InterfaceC77135i
    /* renamed from: a */
    public void mo242160a() {
        this.f313463M0 = 0;
        Arrays.fill(this.f313462L0, (Object) null);
    }

    @Override // p660v2.InterfaceC77135i
    /* renamed from: b */
    public void mo242161b(C77131e c77131e) {
        if (c77131e == this || c77131e == null) {
            return;
        }
        int i14 = this.f313463M0 + 1;
        C77131e[] c77131eArr = this.f313462L0;
        if (i14 > c77131eArr.length) {
            this.f313462L0 = (C77131e[]) Arrays.copyOf(c77131eArr, c77131eArr.length * 2);
        }
        C77131e[] c77131eArr2 = this.f313462L0;
        int i15 = this.f313463M0;
        c77131eArr2[i15] = c77131e;
        this.f313463M0 = i15 + 1;
    }

    /* renamed from: t1 */
    public void m242163t1(ArrayList<C78695o> arrayList, int i14, C78695o c78695o) {
        for (int i15 = 0; i15 < this.f313463M0; i15++) {
            c78695o.m247089a(this.f313462L0[i15]);
        }
        for (int i16 = 0; i16 < this.f313463M0; i16++) {
            C78689i.m247076a(this.f313462L0[i16], i14, arrayList, c78695o);
        }
    }

    /* renamed from: u1 */
    public int m242164u1(int i14) {
        int i15;
        int i16;
        for (int i17 = 0; i17 < this.f313463M0; i17++) {
            C77131e c77131e = this.f313462L0[i17];
            if (i14 == 0 && (i16 = c77131e.f313302I0) != -1) {
                return i16;
            }
            if (i14 == 1 && (i15 = c77131e.f313304J0) != -1) {
                return i15;
            }
        }
        return -1;
    }

    @Override // p660v2.InterfaceC77135i
    /* renamed from: c */
    public void mo242162c(C77132f c77132f) {
    }
}
