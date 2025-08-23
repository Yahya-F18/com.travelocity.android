package androidx.compose.material;

import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ElevationOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"Landroidx/compose/material/l0;", "Landroidx/compose/material/e1;", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/h;", "elevation", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JFLandroidx/compose/runtime/a;I)J", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.l0 */
/* loaded from: classes.dex */
public final class C2771l0 implements InterfaceC2732e1 {

    /* renamed from: a */
    @NotNull
    public static final C2771l0 f14962a = new C2771l0();

    @Override // androidx.compose.material.InterfaceC2732e1
    /* renamed from: a */
    public long mo10769a(long j14, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1687113661);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1687113661, i14, -1, "androidx.compose.material.DefaultElevationOverlay.apply (ElevationOverlay.kt:68)");
        }
        Colors colorsM11305a = C2835x1.f15803a.m11305a(interfaceC3048a, 6);
        if (C42759h.m134761m(f14, C42759h.m134762p(0)) <= 0 || colorsM11305a.m11289o()) {
            interfaceC3048a.mo12271u(1169152471);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1169013963);
            j14 = ColorKt.m279780compositeOverOWjLjI(C2737f1.m10796b(j14, f14, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT), j14);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return j14;
    }
}
