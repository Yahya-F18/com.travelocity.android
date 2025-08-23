package com.expedia.flights.rateDetails.priceSummary;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import b52.C6041o;
import b52.DisclaimersCollection;
import e52.C24064h;
import e52.InterfaceC24057e1;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p415lq.FlightsPriceSummary;
import p587rx.PricePresentation;
import p760y0.SnapshotStateMap;

/* compiled from: FlightsPriceSummaryDialogWrapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u000b\u001a\u00020\n2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Law3/s0;", "Llq/hd$q;", "flightsPriceSummaryData", "", "dialogId", "Ly0/x;", "", "dialogState", "Le52/e1;", "flightsLinkLauncher", "", "FlightsPriceSummaryDialogWrapper", "(Law3/s0;Ljava/lang/String;Ly0/x;Le52/e1;Landroidx/compose/runtime/a;I)V", "Lke/l;", "toClientSideAnalytics", "(Llq/hd$q;)Lke/l;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsPriceSummaryDialogWrapperKt {
    public static final void FlightsPriceSummaryDialogWrapper(@NotNull final InterfaceC5625s0<FlightsPriceSummary.OnFlightsLoadedPriceSummary> flightsPriceSummaryData, @NotNull final String dialogId, @NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull InterfaceC24057e1 flightsLinkLauncher, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC24057e1 interfaceC24057e1;
        FlightsPriceSummary.PricePresentation pricePresentation;
        Intrinsics.checkNotNullParameter(flightsPriceSummaryData, "flightsPriceSummaryData");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1083110541);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsPriceSummaryData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogId) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsLinkLauncher) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC24057e1 = flightsLinkLauncher;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1083110541, i16, -1, "com.expedia.flights.rateDetails.priceSummary.FlightsPriceSummaryDialogWrapper (FlightsPriceSummaryDialogWrapper.kt:20)");
            }
            FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary = (FlightsPriceSummary.OnFlightsLoadedPriceSummary) C53493s2.m167615b(flightsPriceSummaryData, null, interfaceC3048aMo12172C, i16 & 14, 1).getValue();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C24064h c24064h = new C24064h(context, flightsLinkLauncher, null, null, 4, null);
            interfaceC24057e1 = flightsLinkLauncher;
            PricePresentation pricePresentation2 = (onFlightsLoadedPriceSummary == null || (pricePresentation = onFlightsLoadedPriceSummary.getPricePresentation()) == null) ? null : pricePresentation.getPricePresentation();
            if (pricePresentation2 != null) {
                FlightsAnalytics flightsAnalytics = onFlightsLoadedPriceSummary.getDismiss().getAnalytics().getFlightsAnalytics();
                String title = onFlightsLoadedPriceSummary.getTitle();
                interfaceC3048aMo12172C.mo12271u(2062395319);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC24057e1) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.flights.rateDetails.priceSummary.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FlightsPriceSummaryDialogWrapperKt.FlightsPriceSummaryDialogWrapper$lambda$2$lambda$1$lambda$0(interfaceC24057e1, context, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                FlightsPriceSummary.SignInMessagingCard signInMessagingCard = onFlightsLoadedPriceSummary.getSignInMessagingCard();
                C6041o.m26850x(flightsAnalytics, title, dialogState, dialogId, pricePresentation2, function1, signInMessagingCard != null ? signInMessagingCard.getStandardMessagingCard() : null, c24064h, new DisclaimersCollection(onFlightsLoadedPriceSummary.m140860c()), toClientSideAnalytics(onFlightsLoadedPriceSummary), interfaceC3048aMo12172C, (C24064h.f84918e << 21) | ((i16 << 6) & 7168) | (i16 & 896), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC24057e1 interfaceC24057e12 = interfaceC24057e1;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.rateDetails.priceSummary.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsPriceSummaryDialogWrapperKt.FlightsPriceSummaryDialogWrapper$lambda$3(flightsPriceSummaryData, dialogId, dialogState, interfaceC24057e12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsPriceSummaryDialogWrapper$lambda$2$lambda$1$lambda$0(InterfaceC24057e1 interfaceC24057e1, Context context, String str) {
        if (str != null && !StringsKt.m130339n0(str)) {
            InterfaceC24057e1.a.m70876a(interfaceC24057e1, context, str, false, false, 4, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsPriceSummaryDialogWrapper$lambda$3(InterfaceC5625s0 interfaceC5625s0, String str, SnapshotStateMap snapshotStateMap, InterfaceC24057e1 interfaceC24057e1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightsPriceSummaryDialogWrapper(interfaceC5625s0, str, snapshotStateMap, interfaceC24057e1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final ClientSideAnalytics toClientSideAnalytics(@NotNull FlightsPriceSummary.OnFlightsLoadedPriceSummary onFlightsLoadedPriceSummary) {
        FlightsPriceSummary.DisplayAnalytic displayAnalytic;
        Intrinsics.checkNotNullParameter(onFlightsLoadedPriceSummary, "<this>");
        List<FlightsPriceSummary.DisplayAnalytic> listM140862e = onFlightsLoadedPriceSummary.m140862e();
        if (listM140862e == null || (displayAnalytic = (FlightsPriceSummary.DisplayAnalytic) CollectionsKt.firstOrNull(listM140862e)) == null) {
            return null;
        }
        return new ClientSideAnalytics(displayAnalytic.getClientSideAnalytics().getLinkName(), displayAnalytic.getClientSideAnalytics().getReferrerId(), displayAnalytic.getClientSideAnalytics().getEventType());
    }
}
