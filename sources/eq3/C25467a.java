package eq3;

/* compiled from: ASCIIEncoder.java */
/* renamed from: eq3.a */
/* loaded from: classes11.dex */
public final class C25467a implements InterfaceC25473g {
    /* renamed from: b */
    public static char m75500b(char c14, char c15) {
        if (C25476j.m75554f(c14) && C25476j.m75554f(c15)) {
            return (char) (((c14 - '0') * 10) + (c15 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c14 + c15);
    }

    @Override // eq3.InterfaceC25473g
    /* renamed from: a */
    public void mo75501a(C25474h c25474h) {
        if (C25476j.m75549a(c25474h.m75530d(), c25474h.f91859f) >= 2) {
            c25474h.m75544r(m75500b(c25474h.m75530d().charAt(c25474h.f91859f), c25474h.m75530d().charAt(c25474h.f91859f + 1)));
            c25474h.f91859f += 2;
            return;
        }
        char cM75529c = c25474h.m75529c();
        int iM75562n = C25476j.m75562n(c25474h.m75530d(), c25474h.f91859f, m75502c());
        if (iM75562n == m75502c()) {
            if (!C25476j.m75555g(cM75529c)) {
                c25474h.m75544r((char) (cM75529c + 1));
                c25474h.f91859f++;
                return;
            } else {
                c25474h.m75544r((char) 235);
                c25474h.m75544r((char) (cM75529c - 127));
                c25474h.f91859f++;
                return;
            }
        }
        if (iM75562n == 1) {
            c25474h.m75544r((char) 230);
            c25474h.m75541o(1);
            return;
        }
        if (iM75562n == 2) {
            c25474h.m75544r((char) 239);
            c25474h.m75541o(2);
            return;
        }
        if (iM75562n == 3) {
            c25474h.m75544r((char) 238);
            c25474h.m75541o(3);
        } else if (iM75562n == 4) {
            c25474h.m75544r((char) 240);
            c25474h.m75541o(4);
        } else {
            if (iM75562n != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iM75562n)));
            }
            c25474h.m75544r((char) 231);
            c25474h.m75541o(5);
        }
    }

    /* renamed from: c */
    public int m75502c() {
        return 0;
    }
}
