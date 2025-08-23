package eq3;

/* compiled from: C40Encoder.java */
/* renamed from: eq3.c */
/* loaded from: classes11.dex */
public class C25469c implements InterfaceC25473g {
    /* renamed from: d */
    public static String m75505d(CharSequence charSequence, int i14) {
        int iCharAt = (charSequence.charAt(i14) * 1600) + (charSequence.charAt(i14 + 1) * '(') + charSequence.charAt(i14 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    /* renamed from: g */
    public static void m75506g(C25474h c25474h, StringBuilder sb4) {
        c25474h.m75545s(m75505d(sb4, 0));
        sb4.delete(0, 3);
    }

    @Override // eq3.InterfaceC25473g
    /* renamed from: a */
    public void mo75501a(C25474h c25474h) {
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            if (!c25474h.m75535i()) {
                break;
            }
            char cM75529c = c25474h.m75529c();
            c25474h.f91859f++;
            int iMo75508c = mo75508c(cM75529c, sb4);
            int iM75527a = c25474h.m75527a() + ((sb4.length() / 3) << 1);
            c25474h.m75543q(iM75527a);
            int iM75565a = c25474h.m75533g().m75565a() - iM75527a;
            if (!c25474h.m75535i()) {
                StringBuilder sb5 = new StringBuilder();
                if (sb4.length() % 3 == 2 && (iM75565a < 2 || iM75565a > 2)) {
                    iMo75508c = m75507b(c25474h, sb4, sb5, iMo75508c);
                }
                while (sb4.length() % 3 == 1 && ((iMo75508c <= 3 && iM75565a != 1) || iMo75508c > 3)) {
                    iMo75508c = m75507b(c25474h, sb4, sb5, iMo75508c);
                }
            } else if (sb4.length() % 3 == 0 && C25476j.m75562n(c25474h.m75530d(), c25474h.f91859f, mo75509e()) != mo75509e()) {
                c25474h.m75541o(0);
                break;
            }
        }
        mo75510f(c25474h, sb4);
    }

    /* renamed from: b */
    public final int m75507b(C25474h c25474h, StringBuilder sb4, StringBuilder sb5, int i14) {
        int length = sb4.length();
        sb4.delete(length - i14, length);
        c25474h.f91859f--;
        int iMo75508c = mo75508c(c25474h.m75529c(), sb5);
        c25474h.m75537k();
        return iMo75508c;
    }

    /* renamed from: c */
    public int mo75508c(char c14, StringBuilder sb4) {
        if (c14 == ' ') {
            sb4.append((char) 3);
            return 1;
        }
        if (c14 >= '0' && c14 <= '9') {
            sb4.append((char) (c14 - ','));
            return 1;
        }
        if (c14 >= 'A' && c14 <= 'Z') {
            sb4.append((char) (c14 - '3'));
            return 1;
        }
        if (c14 < ' ') {
            sb4.append((char) 0);
            sb4.append(c14);
            return 2;
        }
        if (c14 >= '!' && c14 <= '/') {
            sb4.append((char) 1);
            sb4.append((char) (c14 - '!'));
            return 2;
        }
        if (c14 >= ':' && c14 <= '@') {
            sb4.append((char) 1);
            sb4.append((char) (c14 - '+'));
            return 2;
        }
        if (c14 >= '[' && c14 <= '_') {
            sb4.append((char) 1);
            sb4.append((char) (c14 - 'E'));
            return 2;
        }
        if (c14 < '`' || c14 > 127) {
            sb4.append("\u0001\u001e");
            return mo75508c((char) (c14 - 128), sb4) + 2;
        }
        sb4.append((char) 2);
        sb4.append((char) (c14 - '`'));
        return 2;
    }

    /* renamed from: e */
    public int mo75509e() {
        return 1;
    }

    /* renamed from: f */
    public void mo75510f(C25474h c25474h, StringBuilder sb4) {
        int length = (sb4.length() / 3) << 1;
        int length2 = sb4.length() % 3;
        int iM75527a = c25474h.m75527a() + length;
        c25474h.m75543q(iM75527a);
        int iM75565a = c25474h.m75533g().m75565a() - iM75527a;
        if (length2 == 2) {
            sb4.append((char) 0);
            while (sb4.length() >= 3) {
                m75506g(c25474h, sb4);
            }
            if (c25474h.m75535i()) {
                c25474h.m75544r((char) 254);
            }
        } else if (iM75565a == 1 && length2 == 1) {
            while (sb4.length() >= 3) {
                m75506g(c25474h, sb4);
            }
            if (c25474h.m75535i()) {
                c25474h.m75544r((char) 254);
            }
            c25474h.f91859f--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb4.length() >= 3) {
                m75506g(c25474h, sb4);
            }
            if (iM75565a > 0 || c25474h.m75535i()) {
                c25474h.m75544r((char) 254);
            }
        }
        c25474h.m75541o(0);
    }
}
