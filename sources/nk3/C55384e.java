package nk3;

/* compiled from: StringMerger.java */
/* renamed from: nk3.e */
/* loaded from: classes10.dex */
public final class C55384e {
    /* renamed from: a */
    public static String m172505a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb4 = new StringBuilder(str.length() + str2.length());
        for (int i14 = 0; i14 < str.length(); i14++) {
            sb4.append(str.charAt(i14));
            if (str2.length() > i14) {
                sb4.append(str2.charAt(i14));
            }
        }
        return sb4.toString();
    }
}
