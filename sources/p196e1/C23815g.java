package p196e1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ColorSpaces.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010 \u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010#\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u0017\u0010%\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0017\u0010'\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b&\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010*\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010\u0019R\u0017\u0010,\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b)\u0010\u0017\u001a\u0004\b+\u0010\u0019R\u0017\u0010.\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b+\u0010\u0017\u001a\u0004\b-\u0010\u0019R\u0017\u00100\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b/\u0010\u0019R\u0017\u00101\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u00103\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b2\u0010\u0019R\u0017\u00104\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b-\u0010\u0017\u001a\u0004\b\u0013\u0010\u0019R\u0017\u00105\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010:\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b&\u00109R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b$\u00109R\u001a\u0010=\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010\u0017\u001a\u0004\b<\u0010\u0019R\u0017\u0010>\u001a\u0002068\u0006¢\u0006\f\n\u0004\b\u0018\u00108\u001a\u0004\b7\u00109R \u0010B\u001a\b\u0012\u0004\u0012\u0002060?8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\b(\u0010A¨\u0006C"}, m122960d2 = {"Le1/g;", "", "<init>", "()V", "", "b", "[F", "x", "()[F", "SrgbPrimaries", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "s", "Ntsc1953Primaries", "Le1/y;", "d", "Le1/y;", "getSrgbTransferParameters$ui_graphics_release", "()Le1/y;", "SrgbTransferParameters", "e", "NoneTransferParameters", "Le1/x;", PhoneLaunchActivity.TAG, "Le1/x;", "w", "()Le1/x;", "Srgb", "g", "q", "LinearSrgb", "h", "o", "ExtendedSrgb", "i", "p", "LinearExtendedSrgb", "j", "Bt709", "k", "Bt2020", "l", "m", "DciP3", "n", "DisplayP3", "r", "Ntsc1953", Defaults.ABLY_VERSION_PARAM, "SmpteC", "AdobeRgb", "u", "ProPhotoRgb", "Aces", "Acescg", "Le1/c;", "t", "Le1/c;", "()Le1/c;", "CieXyz", "CieLab", "y", "Unspecified", "Oklab", "", "[Le1/c;", "()[Le1/c;", "ColorSpacesArray", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: e1.g */
/* loaded from: classes.dex */
public final class C23815g {

    /* renamed from: a */
    @NotNull
    public static final C23815g f83478a = new C23815g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final float[] SrgbPrimaries;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final float[] Ntsc1953Primaries;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final TransferParameters SrgbTransferParameters;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final TransferParameters NoneTransferParameters;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C23832x Srgb;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final C23832x LinearSrgb;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final C23832x ExtendedSrgb;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final C23832x LinearExtendedSrgb;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final C23832x Bt709;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final C23832x Bt2020;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final C23832x DciP3;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final C23832x DisplayP3;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final C23832x Ntsc1953;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final C23832x SmpteC;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final C23832x AdobeRgb;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final C23832x ProPhotoRgb;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final C23832x Aces;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final C23832x Acescg;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC23811c CieXyz;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC23811c CieLab;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final C23832x Unspecified;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC23811c Oklab;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC23811c[] ColorSpacesArray;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        SrgbPrimaries = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        Ntsc1953Primaries = fArr2;
        TransferParameters transferParameters = new TransferParameters(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null);
        SrgbTransferParameters = transferParameters;
        TransferParameters transferParameters2 = new TransferParameters(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null);
        NoneTransferParameters = transferParameters2;
        C23819k c23819k = C23819k.f83513a;
        C23832x c23832x = new C23832x("sRGB IEC61966-2.1", fArr, c23819k.m70024e(), transferParameters, 0);
        Srgb = c23832x;
        C23832x c23832x2 = new C23832x("sRGB IEC61966-2.1 (Linear)", fArr, c23819k.m70024e(), 1.0d, 0.0f, 1.0f, 1);
        LinearSrgb = c23832x2;
        C23832x c23832x3 = new C23832x("scRGB-nl IEC 61966-2-2:2003", fArr, c23819k.m70024e(), null, new InterfaceC23818j() { // from class: e1.e
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23815g.m69991c(d14);
            }
        }, new InterfaceC23818j() { // from class: e1.f
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23815g.m69992d(d14);
            }
        }, -0.799f, 2.399f, transferParameters, 2);
        ExtendedSrgb = c23832x3;
        C23832x c23832x4 = new C23832x("scRGB IEC 61966-2-2:2003", fArr, c23819k.m70024e(), 1.0d, -0.5f, 7.499f, 3);
        LinearExtendedSrgb = c23832x4;
        C23832x c23832x5 = new C23832x("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c23819k.m70024e(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null), 4);
        Bt709 = c23832x5;
        C23832x c23832x6 = new C23832x("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c23819k.m70024e(), new TransferParameters(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null), 5);
        Bt2020 = c23832x6;
        C23832x c23832x7 = new C23832x("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new WhitePoint(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        DciP3 = c23832x7;
        C23832x c23832x8 = new C23832x("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c23819k.m70024e(), transferParameters, 7);
        DisplayP3 = c23832x8;
        C23832x c23832x9 = new C23832x("NTSC (1953)", fArr2, c23819k.m70020a(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null), 8);
        Ntsc1953 = c23832x9;
        C23832x c23832x10 = new C23832x("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c23819k.m70024e(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null), 9);
        SmpteC = c23832x10;
        C23832x c23832x11 = new C23832x("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c23819k.m70024e(), 2.2d, 0.0f, 1.0f, 10);
        AdobeRgb = c23832x11;
        C23832x c23832x12 = new C23832x("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, c23819k.m70021b(), new TransferParameters(1.8d, 1.0d, MapConstants.DEFAULT_COORDINATE, 0.0625d, 0.031248d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null), 11);
        ProPhotoRgb = c23832x12;
        C23832x c23832x13 = new C23832x("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c23819k.m70023d(), 1.0d, -65504.0f, 65504.0f, 12);
        Aces = c23832x13;
        C23832x c23832x14 = new C23832x("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c23819k.m70023d(), 1.0d, -65504.0f, 65504.0f, 13);
        Acescg = c23832x14;
        C23809a0 c23809a0 = new C23809a0("Generic XYZ", 14);
        CieXyz = c23809a0;
        C23820l c23820l = new C23820l("Generic L*a*b*", 15);
        CieLab = c23820l;
        C23832x c23832x15 = new C23832x("None", fArr, c23819k.m70024e(), transferParameters2, 16);
        Unspecified = c23832x15;
        C23821m c23821m = new C23821m("Oklab", 17);
        Oklab = c23821m;
        ColorSpacesArray = new AbstractC23811c[]{c23832x, c23832x2, c23832x3, c23832x4, c23832x5, c23832x6, c23832x7, c23832x8, c23832x9, c23832x10, c23832x11, c23832x12, c23832x13, c23832x14, c23809a0, c23820l, c23832x15, c23821m};
    }

    /* renamed from: c */
    public static final double m69991c(double d14) {
        return C23812d.m69971a(d14, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    /* renamed from: d */
    public static final double m69992d(double d14) {
        return C23812d.m69972b(d14, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    @NotNull
    /* renamed from: e */
    public final C23832x m69993e() {
        return Aces;
    }

    @NotNull
    /* renamed from: f */
    public final C23832x m69994f() {
        return Acescg;
    }

    @NotNull
    /* renamed from: g */
    public final C23832x m69995g() {
        return AdobeRgb;
    }

    @NotNull
    /* renamed from: h */
    public final C23832x m69996h() {
        return Bt2020;
    }

    @NotNull
    /* renamed from: i */
    public final C23832x m69997i() {
        return Bt709;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC23811c m69998j() {
        return CieLab;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC23811c m69999k() {
        return CieXyz;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC23811c[] m70000l() {
        return ColorSpacesArray;
    }

    @NotNull
    /* renamed from: m */
    public final C23832x m70001m() {
        return DciP3;
    }

    @NotNull
    /* renamed from: n */
    public final C23832x m70002n() {
        return DisplayP3;
    }

    @NotNull
    /* renamed from: o */
    public final C23832x m70003o() {
        return ExtendedSrgb;
    }

    @NotNull
    /* renamed from: p */
    public final C23832x m70004p() {
        return LinearExtendedSrgb;
    }

    @NotNull
    /* renamed from: q */
    public final C23832x m70005q() {
        return LinearSrgb;
    }

    @NotNull
    /* renamed from: r */
    public final C23832x m70006r() {
        return Ntsc1953;
    }

    @NotNull
    /* renamed from: s */
    public final float[] m70007s() {
        return Ntsc1953Primaries;
    }

    @NotNull
    /* renamed from: t */
    public final AbstractC23811c m70008t() {
        return Oklab;
    }

    @NotNull
    /* renamed from: u */
    public final C23832x m70009u() {
        return ProPhotoRgb;
    }

    @NotNull
    /* renamed from: v */
    public final C23832x m70010v() {
        return SmpteC;
    }

    @NotNull
    /* renamed from: w */
    public final C23832x m70011w() {
        return Srgb;
    }

    @NotNull
    /* renamed from: x */
    public final float[] m70012x() {
        return SrgbPrimaries;
    }

    @NotNull
    /* renamed from: y */
    public final C23832x m70013y() {
        return Unspecified;
    }
}
