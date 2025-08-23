package eq3;

/* compiled from: X12Encoder.java */
/* renamed from: eq3.n */
/* loaded from: classes11.dex */
public final class C25480n extends C25469c {
    @Override // eq3.C25469c, eq3.InterfaceC25473g
    /* renamed from: a */
    public void mo75501a(C25474h c25474h) {
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            if (!c25474h.m75535i()) {
                break;
            }
            char cM75529c = c25474h.m75529c();
            c25474h.f91859f++;
            mo75508c(cM75529c, sb4);
            if (sb4.length() % 3 == 0) {
                C25469c.m75506g(c25474h, sb4);
                if (C25476j.m75562n(c25474h.m75530d(), c25474h.f91859f, mo75509e()) != mo75509e()) {
                    c25474h.m75541o(0);
                    break;
                }
            }
        }
        mo75510f(c25474h, sb4);
    }

    @Override // eq3.C25469c
    /* renamed from: c */
    public int mo75508c(char c14, StringBuilder sb4) {
        if (c14 == '\r') {
            sb4.append((char) 0);
        } else if (c14 == ' ') {
            sb4.append((char) 3);
        } else if (c14 == '*') {
            sb4.append((char) 1);
        } else if (c14 == '>') {
            sb4.append((char) 2);
        } else if (c14 >= '0' && c14 <= '9') {
            sb4.append((char) (c14 - ','));
        } else if (c14 < 'A' || c14 > 'Z') {
            C25476j.m75553e(c14);
        } else {
            sb4.append((char) (c14 - '3'));
        }
        return 1;
    }

    @Override // eq3.C25469c
    /* renamed from: e */
    public int mo75509e() {
        return 3;
    }

    @Override // eq3.C25469c
    /* renamed from: f */
    public void mo75510f(C25474h c25474h, StringBuilder sb4) {
        c25474h.m75542p();
        int iM75565a = c25474h.m75533g().m75565a() - c25474h.m75527a();
        c25474h.f91859f -= sb4.length();
        if (c25474h.m75532f() > 1 || iM75565a > 1 || c25474h.m75532f() != iM75565a) {
            c25474h.m75544r((char) 254);
        }
        if (c25474h.m75531e() < 0) {
            c25474h.m75541o(0);
        }
    }
}
