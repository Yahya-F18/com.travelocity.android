package lg3;

import ah1.ChoreographyConfig;
import android.content.Context;
import android.location.Location;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.InterfaceC29957b;
import h12.C31233z0;
import ke.ClientSideAnalytics;
import kg3.C40467a;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.EnumC45615c;
import ly1.InterfaceC45644m0;
import ma.AbstractC46506w0;
import md0.CoordinatesInput;
import md0.bm2;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: DipItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Llg3/b;", "Lgg3/b;", "Lkg3/a;", "destinationTravelGuideActionHandler", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "locationProvider", "<init>", "(Lkg3/a;Lcom/expedia/bookings/androidcommon/location/LocationProvider;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "Lkg3/a;", "b", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "Law3/i;", "", "getFlow", "()Law3/i;", CancelUrlParams.flow, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lg3.b */
/* loaded from: classes6.dex */
public final class C43976b implements InterfaceC29957b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C40467a destinationTravelGuideActionHandler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LocationProvider locationProvider;

    public C43976b(@NotNull C40467a destinationTravelGuideActionHandler, @NotNull LocationProvider locationProvider) {
        Intrinsics.checkNotNullParameter(destinationTravelGuideActionHandler, "destinationTravelGuideActionHandler");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        this.destinationTravelGuideActionHandler = destinationTravelGuideActionHandler;
        this.locationProvider = locationProvider;
    }

    /* renamed from: c */
    public static final Unit m138278c(InterfaceC45644m0 interfaceC45644m0, InterfaceC74590v interfaceC74590v, String uri, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        interfaceC45644m0.onLinkClicked(EnumC45615c.f183201f, uri);
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(-914521138);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-914521138, i14, -1, "com.experiences.discover.item.dip.DipItem.Composable (DipItem.kt:40)");
        }
        final InterfaceC45644m0 interfaceC45644m0M121497b = this.destinationTravelGuideActionHandler.m121497b((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        InterfaceC5625s0<Location> lastLocation = this.locationProvider.getLastLocation();
        AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(bm2.f188621g);
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M138279a = C43977c.m138279a(C53493s2.m167615b(lastLocation, null, interfaceC3048a, 0, 1));
        ChoreographyConfig choreographyConfig = new ChoreographyConfig(z14, false, null, null, 14, null);
        interfaceC3048a.mo12271u(919372204);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC45644m0M121497b) | interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: lg3.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43976b.m138278c(interfaceC45644m0M121497b, tracking, (String) obj, (ClientSideAnalytics) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C31233z0.m93122b(abstractC46506w0M138279a, null, presentM146518b, null, null, null, false, choreographyConfig, null, null, null, modifier, (Function2) objMo12199O, interfaceC3048a, ChoreographyConfig.f4220e << 21, (i14 << 3) & 112, 1914);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // gg3.InterfaceC29957b
    @NotNull
    public InterfaceC5604i<Object> getFlow() {
        return C5608k.m25661L(Unit.f159932a);
    }
}
