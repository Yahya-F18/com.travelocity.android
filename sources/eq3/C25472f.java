package eq3;

import com.expedia.bookings.data.SuggestionResultType;

/* compiled from: EdifactEncoder.java */
/* renamed from: eq3.f */
/* loaded from: classes11.dex */
public final class C25472f implements InterfaceC25473g {
    /* renamed from: b */
    public static void m75523b(char c14, StringBuilder sb4) {
        if (c14 >= ' ' && c14 <= '?') {
            sb4.append(c14);
        } else if (c14 < '@' || c14 > '^') {
            C25476j.m75553e(c14);
        } else {
            sb4.append((char) (c14 - '@'));
        }
    }

    /* renamed from: c */
    private static String m75524c(CharSequence charSequence, int i14) {
        int length = charSequence.length() - i14;
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(i14) << 18) + ((length >= 2 ? charSequence.charAt(i14 + 1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(i14 + 2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(i14 + 3) : (char) 0);
        char c14 = (char) ((iCharAt >> 16) & SuggestionResultType.REGION);
        char c15 = (char) ((iCharAt >> 8) & SuggestionResultType.REGION);
        char c16 = (char) (iCharAt & SuggestionResultType.REGION);
        StringBuilder sb4 = new StringBuilder(3);
        sb4.append(c14);
        if (length >= 2) {
            sb4.append(c15);
        }
        if (length >= 3) {
            sb4.append(c16);
        }
        return sb4.toString();
    }

    /* renamed from: e */
    public static void m75525e(C25474h c25474h, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                return;
            }
            boolean z14 = true;
            if (length == 1) {
                c25474h.m75542p();
                int iM75565a = c25474h.m75533g().m75565a() - c25474h.m75527a();
                int iM75532f = c25474h.m75532f();
                if (iM75532f > iM75565a) {
                    c25474h.m75543q(c25474h.m75527a() + 1);
                    iM75565a = c25474h.m75533g().m75565a() - c25474h.m75527a();
                }
                if (iM75532f <= iM75565a && iM75565a <= 2) {
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i14 = length - 1;
            String strM75524c = m75524c(charSequence, 0);
            if (c25474h.m75535i() || i14 > 2) {
                z14 = false;
            }
            if (i14 <= 2) {
                c25474h.m75543q(c25474h.m75527a() + i14);
                if (c25474h.m75533g().m75565a() - c25474h.m75527a() >= 3) {
                    c25474h.m75543q(c25474h.m75527a() + strM75524c.length());
                    z14 = false;
                }
            }
            if (z14) {
                c25474h.m75537k();
                c25474h.f91859f -= i14;
            } else {
                c25474h.m75545s(strM75524c);
            }
        } finally {
            c25474h.m75541o(0);
        }
    }

    @Override // eq3.InterfaceC25473g
    /* renamed from: a */
    public void mo75501a(C25474h c25474h) {
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            if (!c25474h.m75535i()) {
                break;
            }
            m75523b(c25474h.m75529c(), sb4);
            c25474h.f91859f++;
            if (sb4.length() >= 4) {
                c25474h.m75545s(m75524c(sb4, 0));
                sb4.delete(0, 4);
                if (C25476j.m75562n(c25474h.m75530d(), c25474h.f91859f, m75526d()) != m75526d()) {
                    c25474h.m75541o(0);
                    break;
                }
            }
        }
        sb4.append((char) 31);
        m75525e(c25474h, sb4);
    }

    /* renamed from: d */
    public int m75526d() {
        return 4;
    }
}
