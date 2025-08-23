package og3;

import ah1.ChoreographyConfig;
import android.content.Context;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.InterfaceC29957b;
import kg3.C40467a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.EnumC45615c;
import ly1.InterfaceC45644m0;
import md0.bm2;
import org.jetbrains.annotations.NotNull;
import uy1.C76831r;

/* compiled from: DestinationHeroItem.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Log3/b;", "Lgg3/b;", "Lkg3/a;", "destinationTravelGuideActionHandler", "<init>", "(Lkg3/a;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "Lkg3/a;", "Law3/i;", "", "getFlow", "()Law3/i;", CancelUrlParams.flow, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: og3.b */
/* loaded from: classes6.dex */
public final class C57485b implements InterfaceC29957b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C40467a destinationTravelGuideActionHandler;

    public C57485b(@NotNull C40467a destinationTravelGuideActionHandler) {
        Intrinsics.checkNotNullParameter(destinationTravelGuideActionHandler, "destinationTravelGuideActionHandler");
        this.destinationTravelGuideActionHandler = destinationTravelGuideActionHandler;
    }

    /* renamed from: c */
    public static final Unit m179599c(InterfaceC45644m0 interfaceC45644m0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC45644m0.onLinkClicked(EnumC45615c.f183201f, it);
        return Unit.f159932a;
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(1919619699);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1919619699, i14, -1, "com.experiences.discover.item.hero.DestinationHeroItem.Composable (DestinationHeroItem.kt:30)");
        }
        final InterfaceC45644m0 interfaceC45644m0M121497b = this.destinationTravelGuideActionHandler.m121497b((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        String rawValue = bm2.f188621g.getRawValue();
        ChoreographyConfig choreographyConfig = new ChoreographyConfig(z14, false, null, null, 14, null);
        interfaceC3048a.mo12271u(416830035);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC45644m0M121497b);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: og3.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C57485b.m179599c(interfaceC45644m0M121497b, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C76831r.m240661b(rawValue, null, null, null, null, null, null, false, choreographyConfig, null, null, null, z14, (Function1) objMo12199O, interfaceC3048a, ChoreographyConfig.f4220e << 24, i14 & 896, 3838);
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
