package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jv\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/material/b3;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "thumbColor", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "Landroidx/compose/material/a3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJJJJJJJJLandroidx/compose/runtime/a;III)Landroidx/compose/material/a3;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.b3 */
/* loaded from: classes.dex */
public final class C2716b3 {

    /* renamed from: a */
    @NotNull
    public static final C2716b3 f14172a = new C2716b3();

    /* renamed from: b */
    public static final int f14173b = 0;

    @NotNull
    /* renamed from: a */
    public final InterfaceC2710a3 m10640a(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        long jM279780compositeOverOWjLjI;
        long j28;
        long jM13120n;
        long j29;
        long jM13120n2;
        long j34;
        long jM13120n3;
        long j35;
        long jM13120n4;
        long j36;
        long jM13120n5;
        long j37;
        long jM11284j = (i16 & 1) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j() : j14;
        if ((i16 & 2) != 0) {
            C2835x1 c2835x1 = C2835x1.f15803a;
            jM279780compositeOverOWjLjI = ColorKt.m279780compositeOverOWjLjI(Color.m13120n(c2835x1.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null), c2835x1.m11305a(interfaceC3048a, 6).m11288n());
        } else {
            jM279780compositeOverOWjLjI = j15;
        }
        long jM11284j2 = (i16 & 4) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11284j() : j16;
        if ((i16 & 8) != 0) {
            long j38 = jM11284j2;
            jM13120n = Color.m13120n(j38, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
            j28 = j38;
        } else {
            j28 = jM11284j2;
            jM13120n = j17;
        }
        long jM13120n6 = (i16 & 16) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null) : j18;
        if ((i16 & 32) != 0) {
            long j39 = jM13120n6;
            jM13120n2 = Color.m13120n(j39, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j29 = j39;
        } else {
            j29 = jM13120n6;
            jM13120n2 = j19;
        }
        long jM13120n7 = (i16 & 64) != 0 ? Color.m13120n(C2838y.m11332b(j28, interfaceC3048a, (i14 >> 6) & 14), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j24;
        if ((i16 & 128) != 0) {
            long j44 = j28;
            jM13120n3 = Color.m13120n(j44, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            j34 = j44;
        } else {
            j34 = j28;
            jM13120n3 = j25;
        }
        if ((i16 & 256) != 0) {
            long j45 = jM13120n7;
            jM13120n4 = Color.m13120n(j45, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j35 = j45;
        } else {
            j35 = jM13120n7;
            jM13120n4 = j26;
        }
        if ((i16 & 512) != 0) {
            long j46 = jM13120n2;
            jM13120n5 = Color.m13120n(j46, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j36 = j46;
        } else {
            j36 = jM13120n2;
            jM13120n5 = j27;
        }
        if (C3049b.m12463J()) {
            j37 = jM13120n5;
            C3049b.m12472S(436017687, i14, i15, "androidx.compose.material.SliderDefaults.colors (Slider.kt:500)");
        } else {
            j37 = jM13120n5;
        }
        C2791p0 c2791p0 = new C2791p0(jM11284j, jM279780compositeOverOWjLjI, j34, jM13120n, j29, j36, j35, jM13120n3, jM13120n4, j37, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2791p0;
    }
}
