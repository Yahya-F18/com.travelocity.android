package uq1;

import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42762k;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;

/* compiled from: ZoomState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u007f\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ll2/k;", "contentSize", "", "initialZoom", "minZoom", "maxZoom", "", "fling", "moveToBounds", "zoomable", "pannable", "rotatable", "limitPan", "", "key1", "Luq1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JFFFZZZZZZLjava/lang/Object;Landroidx/compose/runtime/a;III)Luq1/c;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uq1.u */
/* loaded from: classes18.dex */
public final class C76235u {
    @NotNull
    /* renamed from: a */
    public static final C76217c m238840a(long j14, float f14, float f15, float f16, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Object obj, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        interfaceC3048a.mo12271u(1642975171);
        long jM134798b = (i16 & 1) != 0 ? C42762k.INSTANCE.m134798b() : j14;
        float f17 = (i16 & 2) != 0 ? 1.0f : f14;
        float f18 = (i16 & 4) != 0 ? 1.0f : f15;
        float f19 = (i16 & 8) != 0 ? 5.0f : f16;
        boolean z24 = (i16 & 16) != 0 ? true : z14;
        boolean z25 = (i16 & 32) != 0 ? false : z15;
        boolean z26 = (i16 & 64) != 0 ? true : z16;
        boolean z27 = (i16 & 128) != 0 ? true : z17;
        boolean z28 = (i16 & 256) != 0 ? false : z18;
        boolean z29 = (i16 & 512) != 0 ? true : z19;
        Object obj2 = (i16 & 1024) != 0 ? Unit.f159932a : obj;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1642975171, i14, i15, "com.eg.shareduicomponents.common.composable.image.zoom.rememberAnimatedZoomState (ZoomState.kt:233)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        interfaceC3048a.mo12271u(1430854788);
        boolean zMo12268t = interfaceC3048a.mo12268t(obj2);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C76217c c76217c = new C76217c(C42762k.m134791h(jM134798b, C42762k.INSTANCE.m134798b()) ? C42769r.INSTANCE.m134850a() : C42770s.m134851a(interfaceC42755d.mo6757S0(C42762k.m134793j(jM134798b)), interfaceC42755d.mo6757S0(C42762k.m134792i(jM134798b))), f17, f18, f19, z24, z25, z26, z27, z28, z29, null);
            interfaceC3048a.mo12187I(c76217c);
            objMo12199O = c76217c;
        }
        C76217c c76217c2 = (C76217c) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c76217c2;
    }
}
