package o32;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import p32.FlightsSelectedJourneySection;
import p32.Pill;
import tz2.InterfaceC74590v;

/* compiled from: FlightDetailsPillsView.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lp32/q;", "flightsSelectedJourneySection", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function1;", "", "onPillClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lp32/q;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o32.y0 */
/* loaded from: classes19.dex */
public final class C56951y0 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m177578c(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final p32.FlightsSelectedJourneySection r24, int r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o32.C56951y0.m177578c(androidx.compose.ui.Modifier, p32.q, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m177579d(FlightsSelectedJourneySection flightsSelectedJourneySection, Function1 function1, InterfaceC74590v interfaceC74590v, int i14) {
        ClientSideAnalytics clientSideAnalytics;
        Pill pill = (Pill) CollectionsKt.m123365x0(flightsSelectedJourneySection.m185928c(), i14);
        if (pill != null && (clientSideAnalytics = pill.getClientSideAnalytics()) != null) {
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m177580e(Modifier modifier, FlightsSelectedJourneySection flightsSelectedJourneySection, int i14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m177578c(modifier, flightsSelectedJourneySection, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
