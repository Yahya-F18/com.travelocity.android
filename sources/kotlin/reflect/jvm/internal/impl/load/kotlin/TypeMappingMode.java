package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeMappingMode.kt */
/* loaded from: classes11.dex */
public final class TypeMappingMode {

    /* renamed from: k */
    @NotNull
    public static final Companion f162032k = new Companion(null);

    /* renamed from: l */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162033l;

    /* renamed from: m */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162034m;

    /* renamed from: n */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162035n;

    /* renamed from: o */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162036o;

    /* renamed from: p */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162037p;

    /* renamed from: q */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162038q;

    /* renamed from: r */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162039r;

    /* renamed from: s */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162040s;

    /* renamed from: t */
    @JvmField
    @NotNull
    public static final TypeMappingMode f162041t;

    /* renamed from: a */
    public final boolean f162042a;

    /* renamed from: b */
    public final boolean f162043b;

    /* renamed from: c */
    public final boolean f162044c;

    /* renamed from: d */
    public final boolean f162045d;

    /* renamed from: e */
    public final boolean f162046e;

    /* renamed from: f */
    public final TypeMappingMode f162047f;

    /* renamed from: g */
    public final boolean f162048g;

    /* renamed from: h */
    public final TypeMappingMode f162049h;

    /* renamed from: i */
    public final TypeMappingMode f162050i;

    /* renamed from: j */
    public final boolean f162051j;

    /* compiled from: TypeMappingMode.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: TypeMappingMode.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f162052a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.f163860i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.f163859h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f162052a = iArr;
        }
    }

    static {
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        TypeMappingMode typeMappingMode = new TypeMappingMode(z14, z15, z16, z17, z18, null, false, null, null, z19, 1023, null);
        f162033l = typeMappingMode;
        TypeMappingMode typeMappingMode2 = new TypeMappingMode(false, false, z19, false, false, null, false, null, null, true, 511, null);
        f162034m = typeMappingMode2;
        f162035n = new TypeMappingMode(false, true, false, false, false, null, false, null, null, false, 1021, null);
        f162036o = new TypeMappingMode(z14, z15, z16, z17, z18, typeMappingMode, false, null, null, z19, 988, null);
        f162037p = new TypeMappingMode(false, false, z19, false, false, typeMappingMode2, false, null, null, true, 476, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z24 = false;
        TypeMappingMode typeMappingMode3 = null;
        TypeMappingMode typeMappingMode4 = null;
        f162038q = new TypeMappingMode(z14, true, z16, z17, z18, typeMappingMode, z24, typeMappingMode3, typeMappingMode4, z19, 988, defaultConstructorMarker);
        boolean z25 = false;
        boolean z26 = true;
        f162039r = new TypeMappingMode(z14, z25, z16, z26, z18, typeMappingMode, z24, typeMappingMode3, typeMappingMode4, z19, 983, defaultConstructorMarker);
        f162040s = new TypeMappingMode(z14, z25, z16, z26, z18, typeMappingMode, z24, typeMappingMode3, typeMappingMode4, z19, 919, defaultConstructorMarker);
        f162041t = new TypeMappingMode(z14, z25, true, false, z18, typeMappingMode, z24, typeMappingMode3, typeMappingMode4, z19, 984, defaultConstructorMarker);
    }

    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }

    /* renamed from: a */
    public final boolean m126443a() {
        return this.f162048g;
    }

    /* renamed from: b */
    public final boolean m126444b() {
        return this.f162051j;
    }

    /* renamed from: c */
    public final boolean m126445c() {
        return this.f162043b;
    }

    /* renamed from: d */
    public final boolean m126446d() {
        return this.f162042a;
    }

    /* renamed from: e */
    public final boolean m126447e() {
        return this.f162044c;
    }

    @NotNull
    /* renamed from: f */
    public final TypeMappingMode m126448f(@NotNull Variance effectiveVariance, boolean z14) {
        Intrinsics.checkNotNullParameter(effectiveVariance, "effectiveVariance");
        if (!z14 || !this.f162044c) {
            int i14 = WhenMappings.f162052a[effectiveVariance.ordinal()];
            if (i14 == 1) {
                TypeMappingMode typeMappingMode = this.f162049h;
                if (typeMappingMode != null) {
                    return typeMappingMode;
                }
            } else if (i14 != 2) {
                TypeMappingMode typeMappingMode2 = this.f162047f;
                if (typeMappingMode2 != null) {
                    return typeMappingMode2;
                }
            } else {
                TypeMappingMode typeMappingMode3 = this.f162050i;
                if (typeMappingMode3 != null) {
                    return typeMappingMode3;
                }
            }
        }
        return this;
    }

    @NotNull
    /* renamed from: g */
    public final TypeMappingMode m126449g() {
        return new TypeMappingMode(this.f162042a, true, this.f162044c, this.f162045d, this.f162046e, this.f162047f, this.f162048g, this.f162049h, this.f162050i, false, 512, null);
    }

    public TypeMappingMode(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, TypeMappingMode typeMappingMode, boolean z19, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z24) {
        this.f162042a = z14;
        this.f162043b = z15;
        this.f162044c = z16;
        this.f162045d = z17;
        this.f162046e = z18;
        this.f162047f = typeMappingMode;
        this.f162048g = z19;
        this.f162049h = typeMappingMode2;
        this.f162050i = typeMappingMode3;
        this.f162051j = z24;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypeMappingMode(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, TypeMappingMode typeMappingMode, boolean z19, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z24, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        z14 = (i14 & 1) != 0 ? true : z14;
        z15 = (i14 & 2) != 0 ? true : z15;
        z16 = (i14 & 4) != 0 ? false : z16;
        z17 = (i14 & 8) != 0 ? false : z17;
        z18 = (i14 & 16) != 0 ? false : z18;
        typeMappingMode = (i14 & 32) != 0 ? null : typeMappingMode;
        this(z14, z15, z16, z17, z18, typeMappingMode, (i14 & 64) != 0 ? true : z19, (i14 & 128) != 0 ? typeMappingMode : typeMappingMode2, (i14 & 256) != 0 ? typeMappingMode : typeMappingMode3, (i14 & 512) != 0 ? false : z24);
    }
}
