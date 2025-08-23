package androidx.compose.material;

import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MaterialTextSelectionColors.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a2\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\"\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/material/x;", "colors", "Landroidx/compose/foundation/text/selection/t0;", "e", "(Landroidx/compose/material/x;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/text/selection/t0;", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_SELECTION_COLOR, OTUXParamsKeys.OT_UX_TEXT_COLOR, "backgroundColor", "d", "(JJJ)J", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJ)F", "selectionColorAlpha", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JFJJ)F", "foreground", "background", "b", "(JJ)F", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.w1 */
/* loaded from: classes.dex */
public final class C2830w1 {
    /* renamed from: a */
    public static final float m11252a(long j14, long j15, long j16) {
        int i14 = 0;
        float f14 = 0.2f;
        float f15 = 0.4f;
        float f16 = 0.4f;
        while (i14 < 7) {
            long j17 = j14;
            long j18 = j15;
            long j19 = j16;
            float fM11254c = (m11254c(j17, f15, j18, j19) / 4.5f) - 1.0f;
            if (0.0f <= fM11254c && fM11254c <= 0.01f) {
                return f15;
            }
            if (fM11254c < 0.0f) {
                f16 = f15;
            } else {
                f14 = f15;
            }
            f15 = (f16 + f14) / 2.0f;
            i14++;
            j14 = j17;
            j15 = j18;
            j16 = j19;
        }
        return f15;
    }

    /* renamed from: b */
    public static final float m11253b(long j14, long j15) {
        float fM279787luminance8_81llA = ColorKt.m279787luminance8_81llA(j14) + 0.05f;
        float fM279787luminance8_81llA2 = ColorKt.m279787luminance8_81llA(j15) + 0.05f;
        return Math.max(fM279787luminance8_81llA, fM279787luminance8_81llA2) / Math.min(fM279787luminance8_81llA, fM279787luminance8_81llA2);
    }

    /* renamed from: c */
    public static final float m11254c(long j14, float f14, long j15, long j16) {
        long jM279780compositeOverOWjLjI = ColorKt.m279780compositeOverOWjLjI(Color.m13120n(j14, f14, 0.0f, 0.0f, 0.0f, 14, null), j16);
        return m11253b(ColorKt.m279780compositeOverOWjLjI(j15, jM279780compositeOverOWjLjI), jM279780compositeOverOWjLjI);
    }

    /* renamed from: d */
    public static final long m11255d(long j14, long j15, long j16) {
        return Color.m13120n(j14, m11254c(j14, 0.4f, j15, j16) >= 4.5f ? 0.4f : m11254c(j14, 0.2f, j15, j16) < 4.5f ? 0.2f : m11252a(j14, j15, j16), 0.0f, 0.0f, 0.0f, 14, null);
    }

    @NotNull
    /* renamed from: e */
    public static final SelectionColors m11256e(@NotNull Colors colors, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-721696685, i14, -1, "androidx.compose.material.rememberTextSelectionColors (MaterialTextSelectionColors.kt:35)");
        }
        long jM11284j = colors.m11284j();
        long jM11277c = colors.m11277c();
        interfaceC3048a.mo12271u(1102762072);
        long jM11331a = C2838y.m11331a(colors, jM11277c);
        if (jM11331a == 16) {
            jM11331a = ((Color) interfaceC3048a.mo12231e(C2746h0.m10846a())).getValue();
        }
        long j14 = jM11331a;
        interfaceC3048a.mo12262r();
        long jM13120n = Color.m13120n(j14, C2736f0.f14579a.m10794d(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null);
        boolean zMo12286z = interfaceC3048a.mo12286z(jM11284j) | interfaceC3048a.mo12286z(jM11277c) | interfaceC3048a.mo12286z(jM13120n);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            SelectionColors selectionColors = new SelectionColors(colors.m11284j(), m11255d(jM11284j, jM13120n, jM11277c), null);
            interfaceC3048a.mo12187I(selectionColors);
            objMo12199O = selectionColors;
        }
        SelectionColors selectionColors2 = (SelectionColors) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return selectionColors2;
    }
}
