package com.quantummetric.instrument.internal;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.quantummetric.instrument.internal.C20005dq;

/* renamed from: com.quantummetric.instrument.internal.bm */
/* loaded from: classes11.dex */
public final class C19945bm {

    /* renamed from: a */
    public static float f66977a = 1.0f;

    /* renamed from: com.quantummetric.instrument.internal.bm$a */
    public interface a {
        /* renamed from: f */
        C20001dm mo56366f(C20001dm c20001dm);

        /* renamed from: g */
        void mo56367g(C20001dm c20001dm);

        /* renamed from: u */
        int mo56368u();

        /* renamed from: v */
        float mo56369v();

        /* renamed from: w */
        String mo56370w();

        /* renamed from: x */
        String mo56371x();
    }

    /* renamed from: com.quantummetric.instrument.internal.bm$b */
    public interface b {
        /* renamed from: a */
        void mo56508a(C20001dm c20001dm);

        /* renamed from: a */
        void mo56509a(boolean z14);

        /* renamed from: a */
        boolean mo56510a();

        /* renamed from: b */
        void mo56511b(boolean z14);

        /* renamed from: b */
        boolean mo56512b();

        /* renamed from: c */
        boolean mo56513c();

        /* renamed from: d */
        void mo56514d();

        /* renamed from: e */
        boolean mo56515e();

        /* renamed from: f */
        void mo56516f();

        /* renamed from: g */
        boolean mo56517g();

        /* renamed from: h */
        Object mo56518h();

        /* renamed from: i */
        short[] mo56519i();

        /* renamed from: j */
        boolean mo56520j();
    }

    /* renamed from: a */
    public static float m56500a(C19946bn c19946bn) {
        return ((int) ((C20020ed.m57222b(c19946bn.mo56369v()) - f66977a) * 10.0d)) / 10.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m56507b(b bVar, String str) {
        if (C20020ed.m57232b(str) || bVar.mo56510a() || bVar.mo56512b()) {
            return;
        }
        AbstractC19924at abstractC19924at = (AbstractC19924at) bVar;
        C20005dq.b bVarM57053a = C19985cy.m56806a().m56834t().m57053a(abstractC19924at, str, abstractC19924at.mo56350a_());
        if (bVarM57053a != null) {
            bVar.mo56511b(bVarM57053a.f67654g);
            if (!bVarM57053a.f67654g) {
                bVar.mo56509a(true);
            }
        } else if (C19973cm.f67149e && !bVar.mo56513c() && C19985cy.m56806a().m56834t().m57073c()) {
            if (C19985cy.m56806a().m56834t().m57072b(abstractC19924at, str, abstractC19924at.mo56350a_())) {
                bVar.mo56514d();
            }
        }
        C19997di c19997diM56831q = C19985cy.m56806a().m56831q();
        c19997diM56831q.m56922a(str, bVar);
        c19997diM56831q.m56926b(str, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static C20001dm m56501a(a aVar, C20001dm c20001dm) {
        c20001dm.m57012a(C19994df.f67367G, C20020ed.m57225b(aVar.mo56368u()), !((AbstractC19923as) aVar).f66793v.m56905b()).m57009a(C19994df.f67369I, (String) Float.valueOf(((int) ((C20020ed.m57222b(aVar.mo56369v()) - f66977a) * 10.0d)) / 10.0f)).m57012a(C19994df.f67370J, aVar.mo56370w(), !TextUtils.isEmpty(aVar.mo56370w()));
        return c20001dm;
    }

    /* renamed from: a */
    public static String m56502a(b bVar, String str) {
        if (!bVar.mo56517g() || C19973cm.f67149e) {
            if (bVar.mo56510a()) {
                if (bVar instanceof C19962cb) {
                    m56506a((C19962cb) bVar, str);
                }
                return C20020ed.m57257h(str);
            }
            if (bVar.mo56512b()) {
                return C19995dg.m56891a(str);
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m56503a(java.lang.String r6, com.quantummetric.instrument.internal.C19945bm.b r7, com.quantummetric.instrument.internal.C20001dm r8, com.quantummetric.instrument.internal.C19946bn.a r9) {
        /*
            java.lang.String r0 = "<span "
            r8.m57008a(r0)
            r7.mo56508a(r8)
            java.lang.String r0 = "class=\""
            com.quantummetric.instrument.internal.dm r0 = r8.m57008a(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            short[] r2 = r7.mo56519i()
            r3 = 0
            short r2 = r2[r3]
            r4 = 2
            r5 = 1
            if (r2 != 0) goto L24
            java.lang.String r2 = "tat"
        L20:
            r1.append(r2)
            goto L3a
        L24:
            short[] r2 = r7.mo56519i()
            short r2 = r2[r3]
            if (r2 != r5) goto L2f
            java.lang.String r2 = "tavc"
            goto L20
        L2f:
            short[] r2 = r7.mo56519i()
            short r2 = r2[r3]
            if (r2 != r4) goto L3a
            java.lang.String r2 = "tab"
            goto L20
        L3a:
            java.lang.String r2 = " "
            r1.append(r2)
            short[] r2 = r7.mo56519i()
            short r2 = r2[r5]
            if (r2 != 0) goto L4d
            java.lang.String r2 = "tal"
        L49:
            r1.append(r2)
            goto L63
        L4d:
            short[] r2 = r7.mo56519i()
            short r2 = r2[r5]
            if (r2 != r5) goto L58
            java.lang.String r2 = "tahc"
            goto L49
        L58:
            short[] r2 = r7.mo56519i()
            short r2 = r2[r5]
            if (r2 != r4) goto L63
            java.lang.String r2 = "tar"
            goto L49
        L63:
            com.quantummetric.instrument.internal.dm r0 = r0.m57008a(r1)
            java.lang.String r1 = "\""
            r0.m57008a(r1)
            boolean r0 = r7.mo56517g()
            if (r0 != 0) goto L7f
            boolean r0 = r7.mo56512b()
            if (r0 == 0) goto L7f
            boolean r0 = r7.mo56510a()
            if (r0 != 0) goto L7f
            r3 = r5
        L7f:
            java.lang.String r0 = " encrypted-text-children='true'"
            com.quantummetric.instrument.internal.dm r0 = r8.m57013a(r0, r3)
            java.lang.String r1 = ">"
            r0.m57008a(r1)
            java.lang.String r6 = m56502a(r7, r6)
            if (r9 == 0) goto La0
            boolean r0 = r7.mo56510a()
            if (r0 != 0) goto La0
            boolean r7 = r7.mo56512b()
            if (r7 != 0) goto La0
            r9.m56526a(r8, r6)
            goto Lb1
        La0:
            boolean r7 = com.quantummetric.instrument.internal.C20020ed.m57232b(r6)
            if (r7 != 0) goto Lb1
            java.lang.String r7 = "\n"
            java.lang.String r9 = "</br>"
            java.lang.String r7 = r6.replace(r7, r9)
            r8.m57008a(r7)
        Lb1:
            java.lang.String r7 = "</span>"
            r8.m57008a(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19945bm.m56503a(java.lang.String, com.quantummetric.instrument.internal.bm$b, com.quantummetric.instrument.internal.dm, com.quantummetric.instrument.internal.bn$a):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m56504a(AbstractC19923as abstractC19923as, C20001dm c20001dm) {
        a aVar = (a) abstractC19923as;
        c20001dm.m57008a((C20001dm) "<div style=\"");
        aVar.mo56366f(c20001dm).m57008a((C20001dm) "\" class=\"");
        abstractC19923as.f66793v.m56901a(c20001dm);
        c20001dm.m57008a((C20001dm) "\" id=\"").m57008a((C20001dm) C19989da.m56874d(abstractC19923as.f66777f)).m57008a((C20001dm) "-text\">");
        aVar.mo56367g(c20001dm);
        c20001dm.m57008a((C20001dm) "</div>");
    }

    /* renamed from: a */
    public static void m56505a(b bVar, boolean z14, boolean z15, boolean z16) {
        String str;
        if (z14) {
            bVar.mo56509a(z14);
        } else if (z15 && !bVar.mo56510a()) {
            bVar.mo56511b(true);
        } else if (z16) {
            bVar.mo56514d();
        }
        if (!bVar.mo56510a() && !bVar.mo56513c() && C19973cm.f67149e) {
            if (!bVar.mo56512b()) {
                bVar.mo56516f();
            }
            bVar.mo56509a(true);
            bVar.mo56511b(false);
            C19985cy.m56806a().m56834t().m57058a(bVar.mo56518h(), "block_everything");
        }
        if (z16) {
            if (bVar.mo56510a() && bVar.mo56515e()) {
                bVar.mo56514d();
                bVar.mo56509a(false);
                bVar.mo56511b(false);
                return;
            }
            return;
        }
        if (bVar.mo56520j()) {
            if (C19973cm.f67147c) {
                bVar.mo56509a(true);
                str = "input_masking_everything";
            } else if (bVar.mo56510a() || !C19973cm.f67148d) {
                str = "";
            } else {
                bVar.mo56511b(true);
                str = "input_enc_everything";
            }
            C19985cy.m56806a().m56834t().m57058a(bVar.mo56518h(), str);
        }
    }

    /* renamed from: a */
    private static void m56506a(C19962cb c19962cb, String str) {
        View view = c19962cb.f67122E.get();
        if ((view instanceof EditText) && C19985cy.m56806a().m56816b()) {
            if (c19962cb.f67113u || (C20008dt.m57084a() && c19962cb.f67108p)) {
                C19985cy.m56806a().m56822h().m57098a(str, view.hashCode());
            }
        }
    }
}
