package ng3;

import ah1.ChoreographyConfig;
import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.InterfaceC29957b;
import j12.C35978m0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGMagazineItem.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lng3/b;", "Lgg3/b;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "<init>", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Law3/i;", "", "getFlow", "()Law3/i;", CancelUrlParams.flow, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ng3.b */
/* loaded from: classes6.dex */
public final class C55094b implements InterfaceC29957b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final INavUtilsWrapper navUtils;

    public C55094b(@NotNull INavUtilsWrapper navUtils) {
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        this.navUtils = navUtils;
    }

    /* renamed from: c */
    public static final Unit m171392c(C55094b c55094b, Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INavUtilsWrapper.DefaultImpls.startWebViewActivity$default(c55094b.navUtils, context, it, false, 4, null);
        return Unit.f159932a;
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(-1885473435);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1885473435, i14, -1, "com.experiences.discover.item.egmagazine.EGMagazineItem.Composable (EGMagazineItem.kt:31)");
        }
        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C42759h.m134762p(16), 0.0f, 0.0f, 13, null);
        ChoreographyConfig choreographyConfig = new ChoreographyConfig(z14, false, null, null, 14, null);
        interfaceC3048a.mo12271u(-575709466);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(context);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: ng3.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C55094b.m171392c(this.f218036d, context, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C35978m0.m107657b(null, null, null, null, null, false, choreographyConfig, null, null, null, modifierM7352o, (Function1) objMo12199O, interfaceC3048a, ChoreographyConfig.f4220e << 18, 6, 959);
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
