package p394l0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ColorLightTokens.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bp\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0019\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u0010\u001b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u001d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001d\u0010 \u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001d\u0010#\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u001d\u0010%\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001d\u0010'\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001d\u0010*\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u001d\u0010-\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u001d\u0010/\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b!\u0010\bR\u001d\u00101\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b$\u0010\bR\u001d\u00103\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b&\u0010\bR\u001d\u00105\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b(\u0010\bR\u001d\u00108\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\bR\u001d\u0010;\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\bR\u001d\u0010=\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b+\u0010\bR\u001d\u0010?\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b.\u0010\bR\u001d\u0010A\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b0\u0010\bR\u001d\u0010C\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\b2\u0010\bR\u001d\u0010F\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bE\u0010\bR\u001d\u0010I\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\bR\u001d\u0010K\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\b4\u0010\bR\u001d\u0010M\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bL\u0010\u0006\u001a\u0004\b6\u0010\bR\u001d\u0010O\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\b9\u0010\bR\u001d\u0010R\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bP\u0010\u0006\u001a\u0004\bQ\u0010\bR\u001d\u0010U\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bT\u0010\bR\u001d\u0010V\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\b<\u0010\bR\u001d\u0010X\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\b>\u0010\bR\u001d\u0010Z\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\b@\u0010\bR\u001d\u0010\\\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\bB\u0010\bR\u001d\u0010^\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\bD\u0010\bR\u001d\u0010`\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\bG\u0010\bR\u001d\u0010b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bJ\u0010\bR\u001d\u0010d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bc\u0010\u0006\u001a\u0004\bL\u0010\bR\u001d\u0010g\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\be\u0010\u0006\u001a\u0004\bf\u0010\bR\u001d\u0010i\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\bN\u0010\bR\u001d\u0010k\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bP\u0010\bR\u001d\u0010m\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\bS\u0010\bR\u001d\u0010p\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bn\u0010\u0006\u001a\u0004\bo\u0010\bR\u001d\u0010s\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\br\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006t"}, m122960d2 = {"Ll0/b;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "b", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "Background", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Error", "d", "ErrorContainer", "e", "InverseOnSurface", PhoneLaunchActivity.TAG, "InversePrimary", "g", "InverseSurface", "h", "OnBackground", "i", "OnError", "j", "OnErrorContainer", "k", "OnPrimary", "l", "OnPrimaryContainer", "m", "getOnPrimaryFixed-0d7_KjU", "OnPrimaryFixed", "n", "getOnPrimaryFixedVariant-0d7_KjU", "OnPrimaryFixedVariant", "o", "OnSecondary", "p", "OnSecondaryContainer", "q", "getOnSecondaryFixed-0d7_KjU", "OnSecondaryFixed", "r", "getOnSecondaryFixedVariant-0d7_KjU", "OnSecondaryFixedVariant", "s", "OnSurface", "t", "OnSurfaceVariant", "u", "OnTertiary", Defaults.ABLY_VERSION_PARAM, "OnTertiaryContainer", "w", "getOnTertiaryFixed-0d7_KjU", "OnTertiaryFixed", "x", "getOnTertiaryFixedVariant-0d7_KjU", "OnTertiaryFixedVariant", "y", "Outline", "z", "OutlineVariant", "A", "Primary", "B", "PrimaryContainer", "C", "getPrimaryFixed-0d7_KjU", "PrimaryFixed", "D", "getPrimaryFixedDim-0d7_KjU", "PrimaryFixedDim", "E", "Scrim", "F", "Secondary", "G", "SecondaryContainer", "H", "getSecondaryFixed-0d7_KjU", "SecondaryFixed", "I", "getSecondaryFixedDim-0d7_KjU", "SecondaryFixedDim", "Surface", "K", "SurfaceBright", "L", "SurfaceContainer", "M", "SurfaceContainerHigh", "N", "SurfaceContainerHighest", "O", "SurfaceContainerLow", "P", "SurfaceContainerLowest", "Q", "SurfaceDim", "R", "getSurfaceTint-0d7_KjU", "SurfaceTint", "S", "SurfaceVariant", "T", "Tertiary", "U", "TertiaryContainer", "V", "getTertiaryFixed-0d7_KjU", "TertiaryFixed", "W", "getTertiaryFixedDim-0d7_KjU", "TertiaryFixedDim", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l0.b */
/* loaded from: classes.dex */
public final class C42541b {

    /* renamed from: A, reason: from kotlin metadata */
    public static final long Primary;

    /* renamed from: B, reason: from kotlin metadata */
    public static final long PrimaryContainer;

    /* renamed from: C, reason: from kotlin metadata */
    public static final long PrimaryFixed;

    /* renamed from: D, reason: from kotlin metadata */
    public static final long PrimaryFixedDim;

    /* renamed from: E, reason: from kotlin metadata */
    public static final long Scrim;

    /* renamed from: F, reason: from kotlin metadata */
    public static final long Secondary;

    /* renamed from: G, reason: from kotlin metadata */
    public static final long SecondaryContainer;

    /* renamed from: H, reason: from kotlin metadata */
    public static final long SecondaryFixed;

    /* renamed from: I, reason: from kotlin metadata */
    public static final long SecondaryFixedDim;

    /* renamed from: J, reason: from kotlin metadata */
    public static final long Surface;

    /* renamed from: K, reason: from kotlin metadata */
    public static final long SurfaceBright;

    /* renamed from: L, reason: from kotlin metadata */
    public static final long SurfaceContainer;

    /* renamed from: M, reason: from kotlin metadata */
    public static final long SurfaceContainerHigh;

    /* renamed from: N, reason: from kotlin metadata */
    public static final long SurfaceContainerHighest;

    /* renamed from: O, reason: from kotlin metadata */
    public static final long SurfaceContainerLow;

    /* renamed from: P, reason: from kotlin metadata */
    public static final long SurfaceContainerLowest;

    /* renamed from: Q, reason: from kotlin metadata */
    public static final long SurfaceDim;

    /* renamed from: R, reason: from kotlin metadata */
    public static final long SurfaceTint;

    /* renamed from: S, reason: from kotlin metadata */
    public static final long SurfaceVariant;

    /* renamed from: T, reason: from kotlin metadata */
    public static final long Tertiary;

    /* renamed from: U, reason: from kotlin metadata */
    public static final long TertiaryContainer;

    /* renamed from: V, reason: from kotlin metadata */
    public static final long TertiaryFixed;

    /* renamed from: W, reason: from kotlin metadata */
    public static final long TertiaryFixedDim;

    /* renamed from: a */
    @NotNull
    public static final C42541b f169057a = new C42541b();

    /* renamed from: b, reason: from kotlin metadata */
    public static final long Background;

    /* renamed from: c, reason: from kotlin metadata */
    public static final long Error;

    /* renamed from: d, reason: from kotlin metadata */
    public static final long ErrorContainer;

    /* renamed from: e, reason: from kotlin metadata */
    public static final long InverseOnSurface;

    /* renamed from: f, reason: from kotlin metadata */
    public static final long InversePrimary;

    /* renamed from: g, reason: from kotlin metadata */
    public static final long InverseSurface;

    /* renamed from: h, reason: from kotlin metadata */
    public static final long OnBackground;

    /* renamed from: i, reason: from kotlin metadata */
    public static final long OnError;

    /* renamed from: j, reason: from kotlin metadata */
    public static final long OnErrorContainer;

    /* renamed from: k, reason: from kotlin metadata */
    public static final long OnPrimary;

    /* renamed from: l, reason: from kotlin metadata */
    public static final long OnPrimaryContainer;

    /* renamed from: m, reason: from kotlin metadata */
    public static final long OnPrimaryFixed;

    /* renamed from: n, reason: from kotlin metadata */
    public static final long OnPrimaryFixedVariant;

    /* renamed from: o, reason: from kotlin metadata */
    public static final long OnSecondary;

    /* renamed from: p, reason: from kotlin metadata */
    public static final long OnSecondaryContainer;

    /* renamed from: q, reason: from kotlin metadata */
    public static final long OnSecondaryFixed;

    /* renamed from: r, reason: from kotlin metadata */
    public static final long OnSecondaryFixedVariant;

    /* renamed from: s, reason: from kotlin metadata */
    public static final long OnSurface;

    /* renamed from: t, reason: from kotlin metadata */
    public static final long OnSurfaceVariant;

    /* renamed from: u, reason: from kotlin metadata */
    public static final long OnTertiary;

    /* renamed from: v, reason: from kotlin metadata */
    public static final long OnTertiaryContainer;

    /* renamed from: w, reason: from kotlin metadata */
    public static final long OnTertiaryFixed;

    /* renamed from: x, reason: from kotlin metadata */
    public static final long OnTertiaryFixedVariant;

    /* renamed from: y, reason: from kotlin metadata */
    public static final long Outline;

    /* renamed from: z, reason: from kotlin metadata */
    public static final long OutlineVariant;

    static {
        C42548i c42548i = C42548i.f169255a;
        Background = c42548i.m133991o();
        Error = c42548i.m133979c();
        ErrorContainer = c42548i.m133980d();
        InverseOnSurface = c42548i.m133989m();
        InversePrimary = c42548i.m134000x();
        InverseSurface = c42548i.m133984h();
        OnBackground = c42548i.m133982f();
        OnError = c42548i.m133978b();
        OnErrorContainer = c42548i.m133977a();
        OnPrimary = c42548i.m133997u();
        OnPrimaryContainer = c42548i.m133996t();
        OnPrimaryFixed = c42548i.m133996t();
        OnPrimaryFixedVariant = c42548i.m133998v();
        OnSecondary = c42548i.m133966A();
        OnSecondaryContainer = c42548i.m134002z();
        OnSecondaryFixed = c42548i.m134002z();
        OnSecondaryFixedVariant = c42548i.m133967B();
        OnSurface = c42548i.m133982f();
        OnSurfaceVariant = c42548i.m133992p();
        OnTertiary = c42548i.m133972G();
        OnTertiaryContainer = c42548i.m133971F();
        OnTertiaryFixed = c42548i.m133971F();
        OnTertiaryFixedVariant = c42548i.m133973H();
        Outline = c42548i.m133993q();
        OutlineVariant = c42548i.m133994r();
        long jM133999w = c42548i.m133999w();
        Primary = jM133999w;
        PrimaryContainer = c42548i.m134001y();
        PrimaryFixed = c42548i.m134001y();
        PrimaryFixedDim = c42548i.m134000x();
        Scrim = c42548i.m133981e();
        Secondary = c42548i.m133968C();
        SecondaryContainer = c42548i.m133970E();
        SecondaryFixed = c42548i.m133970E();
        SecondaryFixedDim = c42548i.m133969D();
        Surface = c42548i.m133991o();
        SurfaceBright = c42548i.m133991o();
        SurfaceContainer = c42548i.m133988l();
        SurfaceContainerHigh = c42548i.m133987k();
        SurfaceContainerHighest = c42548i.m133986j();
        SurfaceContainerLow = c42548i.m133990n();
        SurfaceContainerLowest = c42548i.m133983g();
        SurfaceDim = c42548i.m133985i();
        SurfaceTint = jM133999w;
        SurfaceVariant = c42548i.m133995s();
        Tertiary = c42548i.m133974I();
        TertiaryContainer = c42548i.m133976K();
        TertiaryFixed = c42548i.m133976K();
        TertiaryFixedDim = c42548i.m133975J();
    }

    /* renamed from: A */
    public final long m133914A() {
        return SurfaceContainer;
    }

    /* renamed from: B */
    public final long m133915B() {
        return SurfaceContainerHigh;
    }

    /* renamed from: C */
    public final long m133916C() {
        return SurfaceContainerHighest;
    }

    /* renamed from: D */
    public final long m133917D() {
        return SurfaceContainerLow;
    }

    /* renamed from: E */
    public final long m133918E() {
        return SurfaceContainerLowest;
    }

    /* renamed from: F */
    public final long m133919F() {
        return SurfaceDim;
    }

    /* renamed from: G */
    public final long m133920G() {
        return SurfaceVariant;
    }

    /* renamed from: H */
    public final long m133921H() {
        return Tertiary;
    }

    /* renamed from: I */
    public final long m133922I() {
        return TertiaryContainer;
    }

    /* renamed from: a */
    public final long m133923a() {
        return Background;
    }

    /* renamed from: b */
    public final long m133924b() {
        return Error;
    }

    /* renamed from: c */
    public final long m133925c() {
        return ErrorContainer;
    }

    /* renamed from: d */
    public final long m133926d() {
        return InverseOnSurface;
    }

    /* renamed from: e */
    public final long m133927e() {
        return InversePrimary;
    }

    /* renamed from: f */
    public final long m133928f() {
        return InverseSurface;
    }

    /* renamed from: g */
    public final long m133929g() {
        return OnBackground;
    }

    /* renamed from: h */
    public final long m133930h() {
        return OnError;
    }

    /* renamed from: i */
    public final long m133931i() {
        return OnErrorContainer;
    }

    /* renamed from: j */
    public final long m133932j() {
        return OnPrimary;
    }

    /* renamed from: k */
    public final long m133933k() {
        return OnPrimaryContainer;
    }

    /* renamed from: l */
    public final long m133934l() {
        return OnSecondary;
    }

    /* renamed from: m */
    public final long m133935m() {
        return OnSecondaryContainer;
    }

    /* renamed from: n */
    public final long m133936n() {
        return OnSurface;
    }

    /* renamed from: o */
    public final long m133937o() {
        return OnSurfaceVariant;
    }

    /* renamed from: p */
    public final long m133938p() {
        return OnTertiary;
    }

    /* renamed from: q */
    public final long m133939q() {
        return OnTertiaryContainer;
    }

    /* renamed from: r */
    public final long m133940r() {
        return Outline;
    }

    /* renamed from: s */
    public final long m133941s() {
        return OutlineVariant;
    }

    /* renamed from: t */
    public final long m133942t() {
        return Primary;
    }

    /* renamed from: u */
    public final long m133943u() {
        return PrimaryContainer;
    }

    /* renamed from: v */
    public final long m133944v() {
        return Scrim;
    }

    /* renamed from: w */
    public final long m133945w() {
        return Secondary;
    }

    /* renamed from: x */
    public final long m133946x() {
        return SecondaryContainer;
    }

    /* renamed from: y */
    public final long m133947y() {
        return Surface;
    }

    /* renamed from: z */
    public final long m133948z() {
        return SurfaceBright;
    }
}
