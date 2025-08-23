package ed3;

import androidx.compose.material3.C2927b1;
import androidx.compose.material3.C2933d1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18525j;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSliderColors.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\t8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\t8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\t8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\t8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0014\u001a\u00020\t8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0016\u001a\u00020\t8AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Led3/b;", "", "<init>", "()V", "", "visibleTicks", "Landroidx/compose/material3/b1;", "e", "(ZLandroidx/compose/runtime/a;II)Landroidx/compose/material3/b1;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "labelColor", "g", "tickColor", "b", "inactiveTrackColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "activeTrackColor", PhoneLaunchActivity.TAG, "thumbColor", "d", "rippleColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ed3.b */
/* loaded from: classes7.dex */
public final class C24601b {

    /* renamed from: a */
    @NotNull
    public static final C24601b f87685a = new C24601b();

    @JvmName
    /* renamed from: a */
    public final long m72684a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(146416508);
        if (C3049b.m12463J()) {
            C3049b.m12472S(146416508, i14, -1, "com.expediagroup.egds.components.core.model.slider.EGDSSliderColors.<get-activeTrackColor> (EGDSSliderColors.kt:32)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM47356Xn = colorM13116j == null ? C18516a.f60310a.m47356Xn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47356Xn;
    }

    @JvmName
    /* renamed from: b */
    public final long m72685b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1132744420);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1132744420, i14, -1, "com.expediagroup.egds.components.core.model.slider.EGDSSliderColors.<get-inactiveTrackColor> (EGDSSliderColors.kt:27)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineVariant()) : null;
        long jM13120n = colorM13116j == null ? Color.m13120n(C18516a.f60310a.m47330Wn(interfaceC3048a, C18516a.f60311b), C18525j.f60330a.m48604l(interfaceC3048a, C18525j.f60331b), 0.0f, 0.0f, 0.0f, 14, null) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13120n;
    }

    @JvmName
    /* renamed from: c */
    public final long m72686c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1230048356);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1230048356, i14, -1, "com.expediagroup.egds.components.core.model.slider.EGDSSliderColors.<get-labelColor> (EGDSSliderColors.kt:18)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47382Yn = colorM13116j == null ? C18516a.f60310a.m47382Yn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47382Yn;
    }

    @JvmName
    /* renamed from: d */
    public final long m72687d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1272833470);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1272833470, i14, -1, "com.expediagroup.egds.components.core.model.slider.EGDSSliderColors.<get-rippleColor> (EGDSSliderColors.kt:42)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM47278Un = colorM13116j == null ? C18516a.f60310a.m47278Un(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47278Un;
    }

    @NotNull
    /* renamed from: e */
    public final C2927b1 m72688e(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1285469820);
        boolean z15 = (i15 & 1) == 0 ? z14 : true;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1285469820, i14, -1, "com.expediagroup.egds.components.core.model.slider.EGDSSliderColors.getSliderColors (EGDSSliderColors.kt:53)");
        }
        C2933d1 c2933d1 = C2933d1.f16675a;
        int i16 = (i14 >> 3) & 14;
        long jM72689f = m72689f(interfaceC3048a, i16);
        long jM72689f2 = m72689f(interfaceC3048a, i16);
        boolean z16 = z15;
        long jM72684a = m72684a(interfaceC3048a, i16);
        long jM72685b = m72685b(interfaceC3048a, i16);
        long jM72685b2 = m72685b(interfaceC3048a, i16);
        interfaceC3048a.mo12271u(-1074034857);
        long jM72690g = z16 ? m72690g(interfaceC3048a, i16) : Color.INSTANCE.m13137g();
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1074032169);
        long jM72690g2 = z16 ? m72690g(interfaceC3048a, i16) : Color.INSTANCE.m13137g();
        interfaceC3048a.mo12262r();
        C2927b1 c2927b1M11633g = c2933d1.m11633g(jM72689f, jM72684a, jM72690g, jM72685b, jM72690g2, jM72689f2, jM72685b2, 0L, 0L, 0L, interfaceC3048a, 0, 6, 896);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c2927b1M11633g;
    }

    @JvmName
    /* renamed from: f */
    public final long m72689f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1863772580);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1863772580, i14, -1, "com.expediagroup.egds.components.core.model.slider.EGDSSliderColors.<get-thumbColor> (EGDSSliderColors.kt:37)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM47252Tn = colorM13116j == null ? C18516a.f60310a.m47252Tn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47252Tn;
    }

    @JvmName
    /* renamed from: g */
    public final long m72690g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-480016612);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-480016612, i14, -1, "com.expediagroup.egds.components.core.model.slider.EGDSSliderColors.<get-tickColor> (EGDSSliderColors.kt:22)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutline()) : null;
        long jM47304Vn = colorM13116j == null ? C18516a.f60310a.m47304Vn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47304Vn;
    }
}
