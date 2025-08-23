package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p305i0.InterfaceC33435p;
import p305i0.RippleAlpha;

/* compiled from: Ripple.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0005\u001a\u00020\u0004H\u0017ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"Landroidx/compose/material/z;", "Li0/p;", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)J", "Li0/g;", "b", "(Landroidx/compose/runtime/a;I)Li0/g;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.z */
/* loaded from: classes.dex */
public final class C2843z implements InterfaceC33435p {

    /* renamed from: b */
    @NotNull
    public static final C2843z f15990b = new C2843z();

    @Override // p305i0.InterfaceC33435p
    @Deprecated
    /* renamed from: a */
    public long mo11368a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1599906584);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1599906584, i14, -1, "androidx.compose.material.CompatRippleTheme.defaultColor (Ripple.kt:279)");
        }
        long jM11144b = C2802r2.f15357a.m11144b(((Color) interfaceC3048a.mo12231e(C2746h0.m10846a())).getValue(), C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11289o());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM11144b;
    }

    @Override // p305i0.InterfaceC33435p
    @Deprecated
    @NotNull
    /* renamed from: b */
    public RippleAlpha mo11369b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(112776173);
        if (C3049b.m12463J()) {
            C3049b.m12472S(112776173, i14, -1, "androidx.compose.material.CompatRippleTheme.rippleAlpha (Ripple.kt:286)");
        }
        RippleAlpha rippleAlphaM11143a = C2802r2.f15357a.m11143a(((Color) interfaceC3048a.mo12231e(C2746h0.m10846a())).getValue(), C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11289o());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return rippleAlphaM11143a;
    }
}
