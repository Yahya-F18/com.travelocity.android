package ld3;

import android.content.res.Configuration;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.configuration.DefaultConfiguration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSWindowSize.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lld3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lld3/c;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ld3.d */
/* loaded from: classes7.dex */
public final class C43635d {
    @Deprecated
    @NotNull
    /* renamed from: a */
    public static final EnumC43634c m137068a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1817760279);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1817760279, i14, -1, "com.expediagroup.egds.components.core.model.template.getEGDSWindowSizeClass (EGDSWindowSize.kt:21)");
        }
        Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        interfaceC3048a.mo12271u(-1798727779);
        boolean zMo12268t = interfaceC3048a.mo12268t(configuration);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C42759h.m134760k(C42759h.m134762p(configuration.screenWidthDp));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        float fM134769v = ((C42759h) objMo12199O).m134769v();
        interfaceC3048a.mo12262r();
        float f14 = 300;
        EnumC43634c enumC43634c = C42759h.m134761m(fM134769v, C42759h.m134762p(f14)) <= 0 ? EnumC43634c.f174738d : (C42759h.m134761m(fM134769v, C42759h.m134762p(f14)) <= 0 || C42759h.m134761m(fM134769v, C42759h.m134762p((float) 600)) > 0) ? (C42759h.m134761m(fM134769v, C42759h.m134762p((float) 600)) <= 0 || C42759h.m134761m(fM134769v, C42759h.m134762p((float) 900)) > 0) ? (C42759h.m134761m(fM134769v, C42759h.m134762p((float) 900)) <= 0 || C42759h.m134761m(fM134769v, C42759h.m134762p((float) DefaultConfiguration.navigationWalkingLimit)) > 0) ? EnumC43634c.f174742h : EnumC43634c.f174741g : EnumC43634c.f174740f : EnumC43634c.f174739e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC43634c;
    }
}
