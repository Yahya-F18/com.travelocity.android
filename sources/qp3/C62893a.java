package qp3;

import java.util.TimeZone;

/* compiled from: ISO8601Utils.java */
/* renamed from: qp3.a */
/* loaded from: classes10.dex */
public class C62893a {

    /* renamed from: a */
    public static final TimeZone f250871a = TimeZone.getTimeZone("UTC");

    /* renamed from: a */
    public static boolean m195816a(String str, int i14, char c14) {
        return i14 < str.length() && str.charAt(i14) == c14;
    }

    /* renamed from: b */
    public static int m195817b(String str, int i14) {
        while (i14 < str.length()) {
            char cCharAt = str.charAt(i14);
            if (cCharAt < '0' || cCharAt > '9') {
                return i14;
            }
            i14++;
        }
        return str.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004e, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004e, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:19:0x0058, B:21:0x0068, B:22:0x006a, B:24:0x0076, B:25:0x0079, B:27:0x007f, B:31:0x0089, B:36:0x0099, B:38:0x00a1, B:49:0x00d6, B:51:0x00dc, B:53:0x00e2, B:77:0x018f, B:57:0x00ec, B:58:0x0107, B:59:0x0108, B:63:0x0124, B:65:0x0131, B:68:0x013a, B:70:0x0159, B:73:0x0168, B:74:0x018a, B:76:0x018d, B:62:0x0113, B:79:0x01c0, B:80:0x01c7, B:42:0x00b9, B:43:0x00bc), top: B:91:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c0 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004e, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004e, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:19:0x0058, B:21:0x0068, B:22:0x006a, B:24:0x0076, B:25:0x0079, B:27:0x007f, B:31:0x0089, B:36:0x0099, B:38:0x00a1, B:49:0x00d6, B:51:0x00dc, B:53:0x00e2, B:77:0x018f, B:57:0x00ec, B:58:0x0107, B:59:0x0108, B:63:0x0124, B:65:0x0131, B:68:0x013a, B:70:0x0159, B:73:0x0168, B:74:0x018a, B:76:0x018d, B:62:0x0113, B:79:0x01c0, B:80:0x01c7, B:42:0x00b9, B:43:0x00bc), top: B:91:0x0004 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Date m195818c(java.lang.String r18, java.text.ParsePosition r19) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qp3.C62893a.m195818c(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    /* renamed from: d */
    public static int m195819d(String str, int i14, int i15) throws NumberFormatException {
        int i16;
        int i17;
        if (i14 < 0 || i15 > str.length() || i14 > i15) {
            throw new NumberFormatException(str);
        }
        if (i14 < i15) {
            i17 = i14 + 1;
            int iDigit = Character.digit(str.charAt(i14), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i14, i15));
            }
            i16 = -iDigit;
        } else {
            i16 = 0;
            i17 = i14;
        }
        while (i17 < i15) {
            int i18 = i17 + 1;
            int iDigit2 = Character.digit(str.charAt(i17), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i14, i15));
            }
            i16 = (i16 * 10) - iDigit2;
            i17 = i18;
        }
        return -i16;
    }
}
