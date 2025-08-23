package jq3;

/* compiled from: Mode.java */
/* renamed from: jq3.b */
/* loaded from: classes11.dex */
public enum EnumC37813b {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* renamed from: d */
    public final int[] f145285d;

    /* renamed from: e */
    public final int f145286e;

    EnumC37813b(int[] iArr, int i14) {
        this.f145285d = iArr;
        this.f145286e = i14;
    }

    /* renamed from: a */
    public int m113221a() {
        return this.f145286e;
    }

    /* renamed from: b */
    public int m113222b(C37814c c37814c) {
        int iM113228f = c37814c.m113228f();
        return this.f145285d[iM113228f <= 9 ? (char) 0 : iM113228f <= 26 ? (char) 1 : (char) 2];
    }
}
