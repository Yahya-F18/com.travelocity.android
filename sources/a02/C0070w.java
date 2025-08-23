package a02;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: DiscoveryCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "componentName", "Lmd0/nh0;", "contentSize", "La02/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd0/nh0;Landroidx/compose/runtime/a;I)La02/u;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a02.w */
/* loaded from: classes19.dex */
public final class C0070w {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC0068u m210a(@NotNull String componentName, @NotNull nh0 contentSize, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(contentSize, "contentSize");
        interfaceC3048a.mo12271u(2098785825);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2098785825, i14, -1, "com.eg.shareduicomponents.discovery.carousel.discoveryCarouselViewModel (DiscoveryCarouselViewModel.kt:23)");
        }
        String str = componentName + " " + contentSize;
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C0069v.class), interfaceC4101i1M258235a, str, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C0069v c0069v = (C0069v) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c0069v;
    }
}
