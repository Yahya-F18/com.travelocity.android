package fq3;

/* compiled from: UPCEReader.java */
/* renamed from: fq3.r */
/* loaded from: classes11.dex */
public final class C27904r extends AbstractC27902p {

    /* renamed from: f */
    public static final int[] f103283f = {1, 1, 1, 1, 1, 1};

    /* renamed from: g */
    public static final int[][] f103284g = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: c */
    public static String m83096c(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb4 = new StringBuilder(12);
        sb4.append(str.charAt(0));
        char c14 = cArr[5];
        switch (c14) {
            case '0':
            case '1':
            case '2':
                sb4.append(cArr, 0, 2);
                sb4.append(c14);
                sb4.append("0000");
                sb4.append(cArr, 2, 3);
                break;
            case '3':
                sb4.append(cArr, 0, 3);
                sb4.append("00000");
                sb4.append(cArr, 3, 2);
                break;
            case '4':
                sb4.append(cArr, 0, 4);
                sb4.append("00000");
                sb4.append(cArr[4]);
                break;
            default:
                sb4.append(cArr, 0, 5);
                sb4.append("0000");
                sb4.append(c14);
                break;
        }
        if (str.length() >= 8) {
            sb4.append(str.charAt(7));
        }
        return sb4.toString();
    }
}
