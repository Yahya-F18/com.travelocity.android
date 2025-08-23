package p305i0;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;

/* compiled from: Ripple.android.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJF\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Li0/e;", "Li0/f;", "", "bounded", "Ll2/h;", "radius", "Ln0/d3;", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(ZFLn0/d3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "La0/j;", "interactionSource", "Li0/g;", "rippleAlpha", "Li0/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La0/j;ZFLn0/d3;Ln0/d3;Landroidx/compose/runtime/a;I)Li0/m;", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.e */
/* loaded from: classes.dex */
public final class C33424e extends AbstractC33425f {
    public /* synthetic */ C33424e(boolean z14, float f14, InterfaceC53426d3 interfaceC53426d3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, f14, interfaceC53426d3);
    }

    @Override // p305i0.AbstractC33425f
    @NotNull
    /* renamed from: c */
    public AbstractC33432m mo99047c(@NotNull InterfaceC0014j interfaceC0014j, boolean z14, float f14, @NotNull InterfaceC53426d3<Color> interfaceC53426d3, @NotNull InterfaceC53426d3<RippleAlpha> interfaceC53426d32, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(331259447);
        if (C3049b.m12463J()) {
            C3049b.m12472S(331259447, i14, -1, "androidx.compose.material.ripple.PlatformRipple.rememberUpdatedRippleInstance (Ripple.android.kt:92)");
        }
        ViewGroup viewGroupM99103e = C33437r.m99103e((View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k()));
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(interfaceC0014j)) || (i14 & 6) == 4) | ((((458752 & i14) ^ 196608) > 131072 && interfaceC3048a.mo12268t(this)) || (i14 & 196608) == 131072) | interfaceC3048a.mo12268t(viewGroupM99103e);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object c33420a = new C33420a(z14, f14, interfaceC53426d3, interfaceC53426d32, viewGroupM99103e, null);
            interfaceC3048a.mo12187I(c33420a);
            objMo12199O = c33420a;
        }
        C33420a c33420a2 = (C33420a) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c33420a2;
    }

    public C33424e(boolean z14, float f14, InterfaceC53426d3<Color> interfaceC53426d3) {
        super(z14, f14, interfaceC53426d3, null);
    }
}
