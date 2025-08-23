package com.quantummetric.instrument.internal;

import com.quantummetric.instrument.internal.C19945bm;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.dh */
/* loaded from: classes11.dex */
public final class C19996dh {

    /* renamed from: a */
    boolean f67427a;

    /* renamed from: b */
    private List<a> f67428b;

    /* renamed from: com.quantummetric.instrument.internal.dh$a */
    public enum a {
        WHITE_TEXT_COLOR,
        BLACK_TEXT_COLOR,
        SINGLE_LINE,
        WHITE_BACKGROUND,
        BLACK_BACKGROUND,
        CLICKABLE_CLASS
    }

    /* renamed from: a */
    public final void m56900a(AbstractC19923as abstractC19923as) {
        a aVar;
        ArrayList arrayList;
        a aVar2;
        ArrayList arrayList2;
        if (abstractC19923as.mo56329e() == -1) {
            aVar = a.WHITE_BACKGROUND;
            if (this.f67428b == null) {
                arrayList = new ArrayList(3);
                this.f67428b = arrayList;
            }
            this.f67428b.add(aVar);
        } else if (abstractC19923as.mo56329e() == -16777216) {
            aVar = a.BLACK_BACKGROUND;
            if (this.f67428b == null) {
                arrayList = new ArrayList(3);
                this.f67428b = arrayList;
            }
            this.f67428b.add(aVar);
        }
        if (abstractC19923as.f66792u) {
            a aVar3 = a.CLICKABLE_CLASS;
            if (this.f67428b == null) {
                this.f67428b = new ArrayList(3);
            }
            this.f67428b.add(aVar3);
        }
        List<a> list = this.f67428b;
        this.f67427a = (list != null && list.size() > 0) || abstractC19923as.mo56334i();
        if (abstractC19923as instanceof C19946bn) {
            C19946bn c19946bn = (C19946bn) abstractC19923as;
            if (-1 == c19946bn.mo56368u()) {
                aVar2 = a.WHITE_TEXT_COLOR;
                if (this.f67428b == null) {
                    arrayList2 = new ArrayList(3);
                    this.f67428b = arrayList2;
                }
                this.f67428b.add(aVar2);
            } else if (-16777216 == c19946bn.mo56368u()) {
                aVar2 = a.BLACK_TEXT_COLOR;
                if (this.f67428b == null) {
                    arrayList2 = new ArrayList(3);
                    this.f67428b = arrayList2;
                }
                this.f67428b.add(aVar2);
            }
            if (c19946bn.f66982D == 1) {
                a aVar4 = a.SINGLE_LINE;
                if (this.f67428b == null) {
                    this.f67428b = new ArrayList(3);
                }
                this.f67428b.add(aVar4);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m56904b(AbstractC19923as abstractC19923as) {
        List<a> list = this.f67428b;
        if (list == null || list.size() <= 0) {
            return;
        }
        List<a> list2 = this.f67428b;
        a aVar = a.WHITE_BACKGROUND;
        if (list2.contains(aVar) && abstractC19923as.mo56329e() != -1) {
            this.f67428b.remove(aVar);
        }
        List<a> list3 = this.f67428b;
        a aVar2 = a.BLACK_BACKGROUND;
        if (list3.contains(aVar2) && abstractC19923as.mo56329e() != -16777216) {
            this.f67428b.remove(aVar2);
        }
        if (abstractC19923as instanceof C19945bm.a) {
            int iMo56368u = ((C19945bm.a) abstractC19923as).mo56368u();
            List<a> list4 = this.f67428b;
            a aVar3 = a.WHITE_TEXT_COLOR;
            if (list4.contains(aVar3) && iMo56368u != -1) {
                this.f67428b.remove(aVar3);
            }
            List<a> list5 = this.f67428b;
            a aVar4 = a.BLACK_TEXT_COLOR;
            if (!list5.contains(aVar4) || iMo56368u == -16777216) {
                return;
            }
            this.f67428b.remove(aVar4);
        }
    }

    public final String toString() {
        List<a> list = this.f67428b;
        return list != null ? list.toString() : super.toString();
    }

    /* renamed from: a */
    public final void m56901a(C20001dm c20001dm) {
        c20001dm.m57008a((C20001dm) "t");
        List<a> list = this.f67428b;
        if (list != null) {
            c20001dm.m57013a(" wtc", list.contains(a.WHITE_TEXT_COLOR)).m57013a(" btc", this.f67428b.contains(a.BLACK_TEXT_COLOR)).m57013a(" sl", this.f67428b.contains(a.SINGLE_LINE));
        }
    }

    /* renamed from: b */
    public final boolean m56905b() {
        List<a> list = this.f67428b;
        if (list != null) {
            return list.contains(a.WHITE_TEXT_COLOR) || this.f67428b.contains(a.BLACK_TEXT_COLOR);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56902a(com.quantummetric.instrument.internal.C20001dm r4, com.quantummetric.instrument.internal.InterfaceC20017ea r5) {
        /*
            r3 = this;
            boolean r5 = r5.mo56334i()
            java.lang.String r0 = " "
            if (r5 == 0) goto Lf
            java.lang.String r5 = "p"
            r4.m57008a(r5)
            r5 = r0
            goto L11
        Lf:
            java.lang.String r5 = ""
        L11:
            java.util.List<com.quantummetric.instrument.internal.dh$a> r1 = r3.f67428b
            if (r1 == 0) goto L4c
            com.quantummetric.instrument.internal.dh$a r2 = com.quantummetric.instrument.internal.C19996dh.a.BLACK_BACKGROUND
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L27
            com.quantummetric.instrument.internal.dm r5 = r4.m57008a(r5)
            java.lang.String r1 = "bbc"
        L23:
            r5.m57008a(r1)
            goto L39
        L27:
            java.util.List<com.quantummetric.instrument.internal.dh$a> r1 = r3.f67428b
            com.quantummetric.instrument.internal.dh$a r2 = com.quantummetric.instrument.internal.C19996dh.a.WHITE_BACKGROUND
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L38
            com.quantummetric.instrument.internal.dm r5 = r4.m57008a(r5)
            java.lang.String r1 = "wbc"
            goto L23
        L38:
            r0 = r5
        L39:
            java.util.List<com.quantummetric.instrument.internal.dh$a> r3 = r3.f67428b
            com.quantummetric.instrument.internal.dh$a r5 = com.quantummetric.instrument.internal.C19996dh.a.CLICKABLE_CLASS
            boolean r3 = r3.contains(r5)
            if (r3 == 0) goto L4c
            com.quantummetric.instrument.internal.dm r3 = r4.m57008a(r0)
            java.lang.String r4 = "cl"
            r3.m57008a(r4)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19996dh.m56902a(com.quantummetric.instrument.internal.dm, com.quantummetric.instrument.internal.ea):void");
    }

    /* renamed from: a */
    public final boolean m56903a() {
        List<a> list = this.f67428b;
        if (list != null) {
            return list.contains(a.WHITE_BACKGROUND) || this.f67428b.contains(a.BLACK_BACKGROUND);
        }
        return false;
    }
}
