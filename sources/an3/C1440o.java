package an3;

/* compiled from: Hex.java */
/* renamed from: an3.o */
/* loaded from: classes10.dex */
public final class C1440o {
    /* renamed from: a */
    public static byte[] m4569a(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = i14 * 2;
            int iDigit = Character.digit(str.charAt(i15), 16);
            int iDigit2 = Character.digit(str.charAt(i15 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i14] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }

    /* renamed from: b */
    public static String m4570b(byte[] bArr) {
        StringBuilder sb4 = new StringBuilder(bArr.length * 2);
        for (byte b14 : bArr) {
            int i14 = b14 & 255;
            sb4.append("0123456789abcdef".charAt(i14 / 16));
            sb4.append("0123456789abcdef".charAt(i14 % 16));
        }
        return sb4.toString();
    }
}
