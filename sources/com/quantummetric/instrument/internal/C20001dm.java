package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import com.expedia.p125lx.common.MapConstants;

/* renamed from: com.quantummetric.instrument.internal.dm */
/* loaded from: classes11.dex */
public final class C20001dm {

    /* renamed from: a */
    private final StringBuilder f67606a;

    public C20001dm() {
        this.f67606a = new StringBuilder();
    }

    /* renamed from: a */
    public final C20001dm m57007a(C20001dm c20001dm) {
        this.f67606a.append((CharSequence) c20001dm.f67606a);
        return this;
    }

    /* renamed from: b */
    public final <T> C20001dm m57024b(int... iArr) {
        for (int i14 = 0; i14 < iArr.length; i14++) {
            this.f67606a.append(iArr[i14]);
            if (iArr[i14] != 0) {
                this.f67606a.append("px");
            }
            if (i14 != iArr.length - 1) {
                this.f67606a.append(" ");
            }
        }
        return this;
    }

    @NonNull
    public final String toString() {
        return this.f67606a.toString();
    }

    public C20001dm(int i14) {
        this.f67606a = new StringBuilder(i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <T> C20001dm m57008a(T t14) {
        if (t14 instanceof CharSequence) {
            this.f67606a.append((CharSequence) t14);
            return this;
        }
        if (t14 instanceof C20001dm) {
            this.f67606a.append((CharSequence) ((C20001dm) t14).f67606a);
            return this;
        }
        this.f67606a.append(t14);
        return this;
    }

    /* renamed from: b */
    public final void m57025b(String str) {
        C19959c c19959cM56827m = C19985cy.m56806a().m56827m();
        m57008a((C20001dm) "<!DOCTYPE html><html ");
        m57006a("version", c19959cM56827m.mo56568a(), false);
        m57006a("build", c19959cM56827m.mo56573f(), true);
        m57008a((C20001dm) "\">");
        m57008a((C20001dm) "<head><title>");
        m57008a((C20001dm) str);
        m57008a((C20001dm) "</title><link href=\"https://fonts.googleapis.com/css?family=Roboto:400,700\" rel=\"stylesheet\"/><style>");
        if (C19985cy.m56806a().m56829o().m56459f()) {
            m57008a((C20001dm) C19984cx.m56770d().m56804i()).m57008a((C20001dm) C20027i.m57314a());
        }
        m57008a((C20001dm) "</style></head><body style=\"margin:0;font-family:'Roboto',sans-serif;\">");
    }

    /* renamed from: a */
    public final <T> C20001dm m57009a(String str, T t14) {
        StringBuilder sb4 = this.f67606a;
        sb4.append(str);
        sb4.append(":");
        sb4.append(t14);
        sb4.append(";");
        return this;
    }

    /* renamed from: a */
    public final <T> C20001dm m57010a(String str, T t14, String str2) {
        StringBuilder sb4 = this.f67606a;
        sb4.append(str);
        sb4.append(":");
        sb4.append(t14);
        sb4.append(str2);
        sb4.append(";");
        return this;
    }

    /* renamed from: a */
    public final <T> C20001dm m57011a(String str, T t14, String str2, boolean z14) {
        if (z14) {
            StringBuilder sb4 = this.f67606a;
            sb4.append(str);
            sb4.append(":");
            sb4.append(t14);
            sb4.append(str2);
            sb4.append(";");
        }
        return this;
    }

    /* renamed from: a */
    public final <T> C20001dm m57012a(String str, T t14, boolean z14) {
        if (z14) {
            StringBuilder sb4 = this.f67606a;
            sb4.append(str);
            sb4.append(":");
            sb4.append(t14);
            sb4.append(";");
        }
        return this;
    }

    /* renamed from: a */
    public final <T> C20001dm m57013a(String str, boolean z14) {
        if (z14) {
            m57008a((C20001dm) str);
        }
        return this;
    }

    /* renamed from: a */
    public final <T> C20001dm m57014a(String str, int... iArr) {
        StringBuilder sb4 = this.f67606a;
        sb4.append(str);
        sb4.append(":");
        if (iArr != null) {
            m57015a(iArr);
        }
        this.f67606a.append(";");
        return this;
    }

    /* renamed from: a */
    public final <T> C20001dm m57015a(int... iArr) {
        int i14;
        int i15;
        return (iArr.length == 4 && (i14 = iArr[0]) == iArr[2] && (i15 = iArr[1]) == iArr[3]) ? i14 == i15 ? m57024b(i14) : m57024b(i14, i15) : m57024b(iArr);
    }

    /* renamed from: a */
    public final void m57016a(float f14) {
        if (f14 != 0.0f) {
            String str = C19994df.f67390ac;
            Integer numValueOf = Integer.valueOf(C20020ed.m57222b(f14));
            StringBuilder sb4 = this.f67606a;
            sb4.append(str);
            sb4.append(":");
            sb4.append(numValueOf);
            sb4.append(";");
        }
    }

    /* renamed from: a */
    public final void m57017a(int i14, int[] iArr) {
        if (iArr != null) {
            StringBuilder sb4 = new StringBuilder("linear-gradient(");
            sb4.append(i14);
            sb4.append("deg");
            for (int i15 : iArr) {
                sb4.append(",");
                sb4.append(C20020ed.m57225b(i15));
            }
            sb4.append(")");
            StringBuilder sb5 = this.f67606a;
            sb5.append("background");
            sb5.append(":");
            sb5.append((Object) sb4);
            sb5.append(";");
        }
    }

    /* renamed from: a */
    public final void m57018a(AbstractC19923as abstractC19923as) {
        if (abstractC19923as instanceof C19968ch) {
            this.f67606a.append("</iframe>");
            return;
        }
        this.f67606a.append("</div>");
        abstractC19923as.mo56326c(this);
        if (abstractC19923as.f66789r || (abstractC19923as instanceof C19941bi) || (abstractC19923as instanceof C19927aw)) {
            this.f67606a.append("</div>");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m57019a(com.quantummetric.instrument.internal.C20001dm r5, @androidx.annotation.NonNull com.quantummetric.instrument.internal.AbstractC19923as r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.quantummetric.instrument.internal.C19968ch
            if (r0 == 0) goto Lc
            java.lang.StringBuilder r0 = r4.f67606a
            java.lang.String r1 = "<iframe style=\""
        L8:
            r0.append(r1)
            goto L11
        Lc:
            java.lang.StringBuilder r0 = r4.f67606a
            java.lang.String r1 = "<div style=\""
            goto L8
        L11:
            java.lang.StringBuilder r0 = r4.f67606a
            java.lang.StringBuilder r1 = r5.f67606a
            r0.append(r1)
            java.lang.String r1 = "\" id=\""
            r0.append(r1)
            java.lang.String r1 = com.quantummetric.instrument.internal.C19989da.m56851a(r6)
            r0.append(r1)
            java.lang.String r0 = "c"
            java.lang.String r1 = r6.f66778g
            r2 = 1
            r4.m57006a(r0, r1, r2)
            java.lang.StringBuilder r5 = r5.f67606a
            r0 = 0
            r5.setLength(r0)
            com.quantummetric.instrument.internal.dh r5 = r6.f66793v
            boolean r5 = r5.f67427a
            if (r5 == 0) goto L44
            java.lang.StringBuilder r5 = r4.f67606a
            java.lang.String r0 = "\" class=\""
            r5.append(r0)
            com.quantummetric.instrument.internal.dh r5 = r6.f66793v
            r5.m56902a(r4, r6)
        L44:
            com.quantummetric.instrument.internal.at r5 = r6.f66776e
            boolean r0 = r5 instanceof com.quantummetric.instrument.internal.C19949bq
            if (r0 == 0) goto L54
            com.quantummetric.instrument.internal.bq r5 = (com.quantummetric.instrument.internal.C19949bq) r5
            java.lang.String r5 = r5.f67043z
            java.lang.String r0 = "role"
        L50:
            r4.m57006a(r0, r5, r2)
            goto L93
        L54:
            boolean r0 = r5 instanceof com.quantummetric.instrument.internal.C19963cc
            if (r0 == 0) goto L93
            com.quantummetric.instrument.internal.cc r5 = (com.quantummetric.instrument.internal.C19963cc) r5
            int r0 = r6.f66777f
            java.lang.String r0 = com.quantummetric.instrument.internal.C19966cf.m56624b(r0)
            boolean r1 = com.quantummetric.instrument.internal.C20020ed.m57232b(r0)
            if (r1 != 0) goto L76
            int r1 = r6.f66777f
            java.lang.String r1 = com.quantummetric.instrument.internal.C19966cf.m56626c(r1)
            java.lang.String r3 = "activity"
            r4.m57006a(r3, r0, r2)
            java.lang.String r0 = "custom-page"
            r4.m57006a(r0, r1, r2)
        L76:
            int r0 = r6.f66777f
            java.lang.String r0 = com.quantummetric.instrument.internal.C19966cf.m56628d(r0)
            java.lang.String r1 = "fragment"
            r4.m57006a(r1, r0, r2)
            com.quantummetric.instrument.internal.e r0 = r5.f67125H
            if (r0 == 0) goto L88
            r0.m57174a(r4)
        L88:
            int r5 = r5.f67124G
            if (r5 < 0) goto L93
            java.lang.String r0 = "ind"
            java.lang.String r5 = java.lang.Integer.toString(r5)
            goto L50
        L93:
            boolean r5 = com.quantummetric.instrument.internal.C19994df.f67396d
            if (r5 == 0) goto La2
            com.quantummetric.instrument.internal.at r5 = r6.f66776e
            java.lang.String r5 = r5.mo56350a_()
            java.lang.String r0 = "id"
            r4.m57006a(r0, r5, r2)
        La2:
            boolean r5 = com.quantummetric.instrument.internal.C19994df.f67408p
            if (r5 == 0) goto Lb9
            com.quantummetric.instrument.internal.cy r5 = com.quantummetric.instrument.internal.C19985cy.m56806a()
            com.quantummetric.instrument.internal.dq r5 = r5.m56834t()
            int r0 = r6.f66777f
            java.lang.String r5 = r5.m57056a(r0)
            java.lang.String r0 = "applied-masking"
            r4.m57006a(r0, r5, r2)
        Lb9:
            java.lang.StringBuilder r5 = r4.f67606a
            java.lang.String r0 = "\">"
            r5.append(r0)
            r6.mo56324b(r4)
            r6.mo56320a(r4)
            boolean r5 = r6.m56343r()
            if (r5 != 0) goto Lcf
            r4.m57018a(r6)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20001dm.m57019a(com.quantummetric.instrument.internal.dm, com.quantummetric.instrument.internal.as):void");
    }

    /* renamed from: a */
    public final void m57020a(String str, String str2) {
        m57006a(str, str2, true);
    }

    /* renamed from: a */
    private void m57006a(String str, String str2, boolean z14) {
        if (C20020ed.m57232b(str2)) {
            return;
        }
        if (z14) {
            this.f67606a.append("\"");
        }
        StringBuilder sb4 = this.f67606a;
        sb4.append(" data-");
        sb4.append(str);
        sb4.append("=\"");
        sb4.append(str2);
    }

    /* renamed from: a */
    public final void m57021a(Float[] fArr, InterfaceC20017ea interfaceC20017ea) {
        boolean z14;
        int length = fArr.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                z14 = false;
                break;
            } else {
                if (fArr[i14].floatValue() > MapConstants.DEFAULT_COORDINATE) {
                    z14 = true;
                    break;
                }
                i14++;
            }
        }
        int i15 = 0;
        while (i15 < fArr.length - 1) {
            float fFloatValue = fArr[i15].floatValue();
            i15++;
            if (fFloatValue != fArr[i15].floatValue()) {
                m57014a("border-radius", C20020ed.m57222b(fArr[0].floatValue()), C20020ed.m57222b(fArr[1].floatValue()), C20020ed.m57222b(fArr[2].floatValue()), C20020ed.m57222b(fArr[3].floatValue()));
                return;
            }
        }
        if (z14) {
            interfaceC20017ea.mo56318a(fArr[0].floatValue());
        }
    }

    /* renamed from: a */
    public final boolean m57022a() {
        return this.f67606a.length() == 0;
    }

    /* renamed from: a */
    public final boolean m57023a(String str) {
        return this.f67606a.lastIndexOf(str) != -1;
    }
}
