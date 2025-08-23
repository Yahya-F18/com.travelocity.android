package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioButton.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/material/n2;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unselectedColor", "disabledColor", "Landroidx/compose/material/m2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJLandroidx/compose/runtime/a;II)Landroidx/compose/material/m2;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.n2 */
/* loaded from: classes.dex */
public final class C2783n2 {

    /* renamed from: a */
    @NotNull
    public static final C2783n2 f15121a = new C2783n2();

    /* renamed from: b */
    public static final int f15122b = 0;

    @NotNull
    /* renamed from: a */
    public final InterfaceC2778m2 m11029a(long j14, long j15, long j16, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM11286l = (i15 & 1) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11286l() : j14;
        long jM13120n = (i15 & 2) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : j15;
        long jM13120n2 = (i15 & 4) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10792b(interfaceC3048a, 6), 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1370708026, i14, -1, "androidx.compose.material.RadioButtonDefaults.colors (RadioButton.kt:165)");
        }
        boolean z14 = (((6 ^ (i14 & 14)) > 4 && interfaceC3048a.mo12286z(jM11286l)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12286z(jM13120n)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12286z(jM13120n2)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C2786o0 c2786o0 = new C2786o0(jM11286l, jM13120n, jM13120n2, null);
            interfaceC3048a.mo12187I(c2786o0);
            objMo12199O = c2786o0;
        }
        C2786o0 c2786o02 = (C2786o0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2786o02;
    }
}
