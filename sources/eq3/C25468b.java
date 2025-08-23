package eq3;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;

/* compiled from: Base256Encoder.java */
/* renamed from: eq3.b */
/* loaded from: classes11.dex */
public final class C25468b implements InterfaceC25473g {
    /* renamed from: c */
    public static char m75503c(char c14, int i14) {
        int i15 = c14 + ((i14 * 149) % SuggestionResultType.REGION) + 1;
        return i15 <= 255 ? (char) i15 : (char) (i15 - 256);
    }

    @Override // eq3.InterfaceC25473g
    /* renamed from: a */
    public void mo75501a(C25474h c25474h) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append((char) 0);
        while (true) {
            if (!c25474h.m75535i()) {
                break;
            }
            sb4.append(c25474h.m75529c());
            c25474h.f91859f++;
            if (C25476j.m75562n(c25474h.m75530d(), c25474h.f91859f, m75504b()) != m75504b()) {
                c25474h.m75541o(0);
                break;
            }
        }
        int length = sb4.length() - 1;
        int iM75527a = c25474h.m75527a() + length + 1;
        c25474h.m75543q(iM75527a);
        boolean z14 = c25474h.m75533g().m75565a() - iM75527a > 0;
        if (c25474h.m75535i() || z14) {
            if (length <= 249) {
                sb4.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb4.setCharAt(0, (char) ((length / Constants.SWIPE_THRESHOLD_VELOCITY) + 249));
                sb4.insert(1, (char) (length % Constants.SWIPE_THRESHOLD_VELOCITY));
            }
        }
        int length2 = sb4.length();
        for (int i14 = 0; i14 < length2; i14++) {
            c25474h.m75544r(m75503c(sb4.charAt(i14), c25474h.m75527a() + 1));
        }
    }

    /* renamed from: b */
    public int m75504b() {
        return 5;
    }
}
