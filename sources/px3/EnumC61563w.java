package px3;

/* compiled from: ValueType.java */
/* renamed from: px3.w */
/* loaded from: classes11.dex */
public enum EnumC61563w {
    NIL(false, false),
    BOOLEAN(false, false),
    INTEGER(true, false),
    FLOAT(true, false),
    STRING(false, true),
    BINARY(false, true),
    ARRAY(false, false),
    MAP(false, false),
    EXTENSION(false, false);


    /* renamed from: d */
    public final boolean f244745d;

    /* renamed from: e */
    public final boolean f244746e;

    EnumC61563w(boolean z14, boolean z15) {
        this.f244745d = z14;
        this.f244746e = z15;
    }

    /* renamed from: a */
    public boolean m192268a() {
        return this == ARRAY;
    }

    /* renamed from: b */
    public boolean m192269b() {
        return this == BINARY;
    }

    /* renamed from: i */
    public boolean m192270i() {
        return this == BOOLEAN;
    }

    /* renamed from: l */
    public boolean m192271l() {
        return this == EXTENSION;
    }

    /* renamed from: m */
    public boolean m192272m() {
        return this == FLOAT;
    }

    /* renamed from: p */
    public boolean m192273p() {
        return this == INTEGER;
    }

    /* renamed from: q */
    public boolean m192274q() {
        return this == MAP;
    }

    /* renamed from: r */
    public boolean m192275r() {
        return this == NIL;
    }

    /* renamed from: s */
    public boolean m192276s() {
        return this.f244746e;
    }

    /* renamed from: t */
    public boolean m192277t() {
        return this == STRING;
    }
}
