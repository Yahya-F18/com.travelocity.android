package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p305i0.RippleAlpha;

/* compiled from: Ripple.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m122960d2 = {"Landroidx/compose/material/r2;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "contentColor", "", "lightTheme", "b", "(JZ)J", "Li0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JZ)Li0/g;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.r2 */
/* loaded from: classes.dex */
public final class C2802r2 {

    /* renamed from: a */
    @NotNull
    public static final C2802r2 f15357a = new C2802r2();

    @NotNull
    /* renamed from: a */
    public final RippleAlpha m11143a(long contentColor, boolean lightTheme) {
        return lightTheme ? ((double) ColorKt.m279787luminance8_81llA(contentColor)) > 0.5d ? C2811s2.f15475e : C2811s2.f15476f : C2811s2.f15477g;
    }

    /* renamed from: b */
    public final long m11144b(long contentColor, boolean lightTheme) {
        return (lightTheme || ((double) ColorKt.m279787luminance8_81llA(contentColor)) >= 0.5d) ? contentColor : Color.INSTANCE.m13139i();
    }
}
