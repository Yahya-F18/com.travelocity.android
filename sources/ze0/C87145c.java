package ze0;

/* compiled from: IntegerParser.java */
/* renamed from: ze0.c */
/* loaded from: classes17.dex */
public class C87145c {

    /* renamed from: a */
    public int f360310a;

    /* renamed from: b */
    public long f360311b;

    public C87145c(long j14, int i14) {
        this.f360311b = j14;
        this.f360310a = i14;
    }

    /* renamed from: b */
    public static C87145c m273508b(String str, int i14, int i15) {
        long j14;
        int i16;
        if (i14 >= i15) {
            return null;
        }
        long j15 = 0;
        int i17 = i14;
        while (i17 < i15) {
            char cCharAt = str.charAt(i17);
            if (cCharAt < '0' || cCharAt > '9') {
                if (cCharAt >= 'A' && cCharAt <= 'F') {
                    j14 = j15 * 16;
                    i16 = cCharAt - 'A';
                } else {
                    if (cCharAt < 'a' || cCharAt > 'f') {
                        break;
                    }
                    j14 = j15 * 16;
                    i16 = cCharAt - 'a';
                }
                j15 = j14 + i16 + 10;
            } else {
                j15 = (j15 * 16) + (cCharAt - '0');
            }
            if (j15 > 4294967295L) {
                return null;
            }
            i17++;
        }
        if (i17 == i14) {
            return null;
        }
        return new C87145c(j15, i17);
    }

    /* renamed from: c */
    public static C87145c m273509c(String str, int i14, int i15, boolean z14) {
        if (i14 >= i15) {
            return null;
        }
        boolean z15 = false;
        if (z14) {
            char cCharAt = str.charAt(i14);
            if (cCharAt == '+') {
                i14++;
            } else if (cCharAt == '-') {
                z15 = true;
                i14++;
            }
        }
        long j14 = 0;
        int i16 = i14;
        while (i16 < i15) {
            char cCharAt2 = str.charAt(i16);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            if (z15) {
                j14 = (j14 * 10) - (cCharAt2 - '0');
                if (j14 < -2147483648L) {
                    return null;
                }
            } else {
                j14 = (j14 * 10) + (cCharAt2 - '0');
                if (j14 > 2147483647L) {
                    return null;
                }
            }
            i16++;
        }
        if (i16 == i14) {
            return null;
        }
        return new C87145c(j14, i16);
    }

    /* renamed from: a */
    public int m273510a() {
        return this.f360310a;
    }

    /* renamed from: d */
    public int m273511d() {
        return (int) this.f360311b;
    }
}
