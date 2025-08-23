package mm3;

/* compiled from: Ascii.java */
/* renamed from: mm3.c */
/* loaded from: classes10.dex */
public final class C52594c {
    /* renamed from: a */
    public static boolean m165217a(CharSequence charSequence, CharSequence charSequence2) {
        int iM165218b;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt = charSequence.charAt(i14);
            char cCharAt2 = charSequence2.charAt(i14);
            if (cCharAt != cCharAt2 && ((iM165218b = m165218b(cCharAt)) >= 26 || iM165218b != m165218b(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static int m165218b(char c14) {
        return (char) ((c14 | ' ') - 97);
    }

    /* renamed from: c */
    public static boolean m165219c(char c14) {
        return c14 >= 'a' && c14 <= 'z';
    }

    /* renamed from: d */
    public static boolean m165220d(char c14) {
        return c14 >= 'A' && c14 <= 'Z';
    }

    /* renamed from: e */
    public static String m165221e(String str) {
        int length = str.length();
        int i14 = 0;
        while (i14 < length) {
            if (m165220d(str.charAt(i14))) {
                char[] charArray = str.toCharArray();
                while (i14 < length) {
                    char c14 = charArray[i14];
                    if (m165220d(c14)) {
                        charArray[i14] = (char) (c14 ^ ' ');
                    }
                    i14++;
                }
                return String.valueOf(charArray);
            }
            i14++;
        }
        return str;
    }

    /* renamed from: f */
    public static String m165222f(String str) {
        int length = str.length();
        int i14 = 0;
        while (i14 < length) {
            if (m165219c(str.charAt(i14))) {
                char[] charArray = str.toCharArray();
                while (i14 < length) {
                    char c14 = charArray[i14];
                    if (m165219c(c14)) {
                        charArray[i14] = (char) (c14 ^ ' ');
                    }
                    i14++;
                }
                return String.valueOf(charArray);
            }
            i14++;
        }
        return str;
    }
}
