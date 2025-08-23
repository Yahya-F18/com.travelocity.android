package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Button.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u001a\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u001d\u0010#\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b!\u0010\"R\u001d\u0010%\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b\u001d\u0010\"R\u001d\u0010(\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\"R\u001d\u0010*\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b)\u0010\"R\u001d\u0010,\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b+\u0010\"R\u001a\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b-\u0010\u0018R\u0017\u00100\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b&\u0010\u001fR\u0011\u00103\u001a\u0002018G¢\u0006\u0006\u001a\u0004\b$\u00102\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Landroidx/compose/material/p;", "", "<init>", "()V", "Ll2/h;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "Landroidx/compose/material/q;", "b", "(FFFFFLandroidx/compose/runtime/a;II)Landroidx/compose/material/q;", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "Landroidx/compose/material/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJJLandroidx/compose/runtime/a;II)Landroidx/compose/material/o;", "h", "(JJJLandroidx/compose/runtime/a;II)Landroidx/compose/material/o;", "i", "F", "ButtonHorizontalPadding", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/f1;", "d", "Landroidx/compose/foundation/layout/f1;", "()Landroidx/compose/foundation/layout/f1;", "ContentPadding", "e", "()F", "MinWidth", PhoneLaunchActivity.TAG, "MinHeight", "g", "getIconSize-D9Ej5fM", "IconSize", "getIconSpacing-D9Ej5fM", "IconSpacing", "getOutlinedBorderSize-D9Ej5fM", "OutlinedBorderSize", "j", "TextButtonHorizontalPadding", "k", "TextButtonContentPadding", "Landroidx/compose/foundation/j;", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "outlinedBorder", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.p */
/* loaded from: classes.dex */
public final class C2790p {

    /* renamed from: a */
    @NotNull
    public static final C2790p f15262a = new C2790p();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float ButtonHorizontalPadding;

    /* renamed from: c, reason: from kotlin metadata */
    public static final float ButtonVerticalPadding;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC2006f1 ContentPadding;

    /* renamed from: e, reason: from kotlin metadata */
    public static final float MinWidth;

    /* renamed from: f, reason: from kotlin metadata */
    public static final float MinHeight;

    /* renamed from: g, reason: from kotlin metadata */
    public static final float IconSize;

    /* renamed from: h, reason: from kotlin metadata */
    public static final float IconSpacing;

    /* renamed from: i, reason: from kotlin metadata */
    public static final float OutlinedBorderSize;

    /* renamed from: j, reason: from kotlin metadata */
    public static final float TextButtonHorizontalPadding;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC2006f1 TextButtonContentPadding;

    /* renamed from: l */
    public static final int f15273l = 0;

    static {
        float fM134762p = C42759h.m134762p(16);
        ButtonHorizontalPadding = fM134762p;
        float f14 = 8;
        float fM134762p2 = C42759h.m134762p(f14);
        ButtonVerticalPadding = fM134762p2;
        InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(fM134762p, fM134762p2, fM134762p, fM134762p2);
        ContentPadding = interfaceC2006f1M7341d;
        MinWidth = C42759h.m134762p(64);
        MinHeight = C42759h.m134762p(36);
        IconSize = C42759h.m134762p(18);
        IconSpacing = C42759h.m134762p(f14);
        OutlinedBorderSize = C42759h.m134762p(1);
        float fM134762p3 = C42759h.m134762p(f14);
        TextButtonHorizontalPadding = fM134762p3;
        TextButtonContentPadding = C1998d1.m7341d(fM134762p3, interfaceC2006f1M7341d.getTop(), fM134762p3, interfaceC2006f1M7341d.getBottom());
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC2785o m11093a(long j14, long j15, long j16, long j17, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM279780compositeOverOWjLjI;
        long jM11284j = (i15 & 1) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j() : j14;
        long jM11332b = (i15 & 2) != 0 ? C2838y.m11332b(jM11284j, interfaceC3048a, i14 & 14) : j15;
        if ((i15 & 4) != 0) {
            C2835x1 c2835x1 = C2835x1.f15803a;
            jM279780compositeOverOWjLjI = ColorKt.m279780compositeOverOWjLjI(Color.m13120n(c2835x1.m11305a(interfaceC3048a, 6).m11283i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), c2835x1.m11305a(interfaceC3048a, 6).m11288n());
        } else {
            jM279780compositeOverOWjLjI = j16;
        }
        long jM13120n = (i15 & 8) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1870371134, i14, -1, "androidx.compose.material.ButtonDefaults.buttonColors (Button.kt:413)");
        }
        C2751i0 c2751i0 = new C2751i0(jM11284j, jM11332b, jM279780compositeOverOWjLjI, jM13120n, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2751i0;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC2795q m11094b(float f14, float f15, float f16, float f17, float f18, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            f14 = C42759h.m134762p(2);
        }
        float f19 = f14;
        if ((i15 & 2) != 0) {
            f15 = C42759h.m134762p(8);
        }
        float f24 = f15;
        if ((i15 & 4) != 0) {
            f16 = C42759h.m134762p(0);
        }
        float f25 = f16;
        if ((i15 & 8) != 0) {
            f17 = C42759h.m134762p(4);
        }
        float f26 = f17;
        if ((i15 & 16) != 0) {
            f18 = C42759h.m134762p(4);
        }
        float f27 = f18;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-737170518, i14, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:378)");
        }
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12277w(f19)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12277w(f24)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12277w(f25)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12277w(f26)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12277w(f27)) || (i14 & 24576) == 16384);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C2761j0 c2761j0 = new C2761j0(f19, f24, f25, f26, f27, null);
            interfaceC3048a.mo12187I(c2761j0);
            objMo12199O = c2761j0;
        }
        C2761j0 c2761j02 = (C2761j0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2761j02;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC2006f1 m11095c() {
        return ContentPadding;
    }

    /* renamed from: d */
    public final float m11096d() {
        return MinHeight;
    }

    /* renamed from: e */
    public final float m11097e() {
        return MinWidth;
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public final BorderStroke m11098f(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2091313033, i14, -1, "androidx.compose.material.ButtonDefaults.<get-outlinedBorder> (Button.kt:477)");
        }
        BorderStroke borderStrokeM7183a = C1962k.m7183a(OutlinedBorderSize, Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return borderStrokeM7183a;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC2006f1 m11099g() {
        return TextButtonContentPadding;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC2785o m11100h(long j14, long j15, long j16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM11288n = (i15 & 1) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11288n() : j14;
        long jM11284j = (i15 & 2) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j() : j15;
        long jM13120n = (i15 & 4) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2124406093, i14, -1, "androidx.compose.material.ButtonDefaults.outlinedButtonColors (Button.kt:434)");
        }
        C2751i0 c2751i0 = new C2751i0(jM11288n, jM11284j, jM11288n, jM13120n, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2751i0;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC2785o m11101i(long j14, long j15, long j16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM13137g = (i15 & 1) != 0 ? Color.INSTANCE.m13137g() : j14;
        long jM11284j = (i15 & 2) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j() : j15;
        long jM13120n = (i15 & 4) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if (C3049b.m12463J()) {
            C3049b.m12472S(182742216, i14, -1, "androidx.compose.material.ButtonDefaults.textButtonColors (Button.kt:455)");
        }
        C2751i0 c2751i0 = new C2751i0(jM13137g, jM11284j, jM13137g, jM13120n, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2751i0;
    }
}
