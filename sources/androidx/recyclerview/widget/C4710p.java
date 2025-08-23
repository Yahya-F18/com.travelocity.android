package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C4695a;
import java.util.List;

/* compiled from: OpReorderer.java */
/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes12.dex */
public class C4710p {

    /* renamed from: a */
    public final a f26018a;

    /* compiled from: OpReorderer.java */
    /* renamed from: androidx.recyclerview.widget.p$a */
    public interface a {
        /* renamed from: a */
        C4695a.b mo22430a(int i14, int i15, int i16, Object obj);

        /* renamed from: b */
        void mo22431b(C4695a.b bVar);
    }

    public C4710p(a aVar) {
        this.f26018a = aVar;
    }

    /* renamed from: a */
    public final int m22564a(List<C4695a.b> list) {
        boolean z14 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f25851a != 8) {
                z14 = true;
            } else if (z14) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public void m22565b(List<C4695a.b> list) {
        while (true) {
            int iM22564a = m22564a(list);
            if (iM22564a == -1) {
                return;
            } else {
                m22567d(list, iM22564a, iM22564a + 1);
            }
        }
    }

    /* renamed from: c */
    public final void m22566c(List<C4695a.b> list, int i14, C4695a.b bVar, int i15, C4695a.b bVar2) {
        int i16 = bVar.f25854d;
        int i17 = bVar2.f25852b;
        int i18 = i16 < i17 ? -1 : 0;
        int i19 = bVar.f25852b;
        if (i19 < i17) {
            i18++;
        }
        if (i17 <= i19) {
            bVar.f25852b = i19 + bVar2.f25854d;
        }
        int i24 = bVar2.f25852b;
        if (i24 <= i16) {
            bVar.f25854d = i16 + bVar2.f25854d;
        }
        bVar2.f25852b = i24 + i18;
        list.set(i14, bVar2);
        list.set(i15, bVar);
    }

    /* renamed from: d */
    public final void m22567d(List<C4695a.b> list, int i14, int i15) {
        C4695a.b bVar = list.get(i14);
        C4695a.b bVar2 = list.get(i15);
        int i16 = bVar2.f25851a;
        if (i16 == 1) {
            m22566c(list, i14, bVar, i15, bVar2);
        } else if (i16 == 2) {
            m22568e(list, i14, bVar, i15, bVar2);
        } else {
            if (i16 != 4) {
                return;
            }
            m22569f(list, i14, bVar, i15, bVar2);
        }
    }

    /* renamed from: e */
    public void m22568e(List<C4695a.b> list, int i14, C4695a.b bVar, int i15, C4695a.b bVar2) {
        boolean z14;
        int i16 = bVar.f25852b;
        int i17 = bVar.f25854d;
        boolean z15 = false;
        if (i16 < i17) {
            if (bVar2.f25852b == i16 && bVar2.f25854d == i17 - i16) {
                z14 = false;
                z15 = true;
            } else {
                z14 = false;
            }
        } else if (bVar2.f25852b == i17 + 1 && bVar2.f25854d == i16 - i17) {
            z14 = true;
            z15 = true;
        } else {
            z14 = true;
        }
        int i18 = bVar2.f25852b;
        if (i17 < i18) {
            bVar2.f25852b = i18 - 1;
        } else {
            int i19 = bVar2.f25854d;
            if (i17 < i18 + i19) {
                bVar2.f25854d = i19 - 1;
                bVar.f25851a = 2;
                bVar.f25854d = 1;
                if (bVar2.f25854d == 0) {
                    list.remove(i15);
                    this.f26018a.mo22431b(bVar2);
                    return;
                }
                return;
            }
        }
        int i24 = bVar.f25852b;
        int i25 = bVar2.f25852b;
        C4695a.b bVarMo22430a = null;
        if (i24 <= i25) {
            bVar2.f25852b = i25 + 1;
        } else {
            int i26 = bVar2.f25854d;
            if (i24 < i25 + i26) {
                bVarMo22430a = this.f26018a.mo22430a(2, i24 + 1, (i25 + i26) - i24, null);
                bVar2.f25854d = bVar.f25852b - bVar2.f25852b;
            }
        }
        if (z15) {
            list.set(i14, bVar2);
            list.remove(i15);
            this.f26018a.mo22431b(bVar);
            return;
        }
        if (z14) {
            if (bVarMo22430a != null) {
                int i27 = bVar.f25852b;
                if (i27 > bVarMo22430a.f25852b) {
                    bVar.f25852b = i27 - bVarMo22430a.f25854d;
                }
                int i28 = bVar.f25854d;
                if (i28 > bVarMo22430a.f25852b) {
                    bVar.f25854d = i28 - bVarMo22430a.f25854d;
                }
            }
            int i29 = bVar.f25852b;
            if (i29 > bVar2.f25852b) {
                bVar.f25852b = i29 - bVar2.f25854d;
            }
            int i34 = bVar.f25854d;
            if (i34 > bVar2.f25852b) {
                bVar.f25854d = i34 - bVar2.f25854d;
            }
        } else {
            if (bVarMo22430a != null) {
                int i35 = bVar.f25852b;
                if (i35 >= bVarMo22430a.f25852b) {
                    bVar.f25852b = i35 - bVarMo22430a.f25854d;
                }
                int i36 = bVar.f25854d;
                if (i36 >= bVarMo22430a.f25852b) {
                    bVar.f25854d = i36 - bVarMo22430a.f25854d;
                }
            }
            int i37 = bVar.f25852b;
            if (i37 >= bVar2.f25852b) {
                bVar.f25852b = i37 - bVar2.f25854d;
            }
            int i38 = bVar.f25854d;
            if (i38 >= bVar2.f25852b) {
                bVar.f25854d = i38 - bVar2.f25854d;
            }
        }
        list.set(i14, bVar2);
        if (bVar.f25852b != bVar.f25854d) {
            list.set(i15, bVar);
        } else {
            list.remove(i15);
        }
        if (bVarMo22430a != null) {
            list.add(i14, bVarMo22430a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m22569f(java.util.List<androidx.recyclerview.widget.C4695a.b> r9, int r10, androidx.recyclerview.widget.C4695a.b r11, int r12, androidx.recyclerview.widget.C4695a.b r13) {
        /*
            r8 = this;
            int r0 = r11.f25854d
            int r1 = r13.f25852b
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.f25852b = r1
            goto L20
        Ld:
            int r5 = r13.f25854d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.f25854d = r5
            androidx.recyclerview.widget.p$a r0 = r8.f26018a
            int r1 = r11.f25852b
            java.lang.Object r5 = r13.f25853c
            androidx.recyclerview.widget.a$b r0 = r0.mo22430a(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.f25852b
            int r5 = r13.f25852b
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.f25852b = r5
            goto L41
        L2b:
            int r6 = r13.f25854d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.p$a r4 = r8.f26018a
            int r1 = r1 + r3
            java.lang.Object r3 = r13.f25853c
            androidx.recyclerview.widget.a$b r4 = r4.mo22430a(r2, r1, r5, r3)
            int r1 = r13.f25854d
            int r1 = r1 - r5
            r13.f25854d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f25854d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.p$a r8 = r8.f26018a
            r8.mo22431b(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C4710p.m22569f(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }
}
