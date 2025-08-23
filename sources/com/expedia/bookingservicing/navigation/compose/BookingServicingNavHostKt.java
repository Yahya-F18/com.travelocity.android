package com.expedia.bookingservicing.navigation.compose;

import android.os.Bundle;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.view.AcceptConfirmScreenKt;
import com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.view.AcceptHeadsUpScreenKt;
import com.expedia.bookingservicing.acceptChanges.flight.screens.review.view.AcceptReviewScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.view.CancelConfirmationScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.CancelHeadsUpScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.screens.review.view.CancelReviewScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.cancelBooking.flight.utils.InputUtilsKt;
import com.expedia.bookingservicing.changeBooking.flight.view.ChangeYourFlightKt;
import com.expedia.bookingservicing.changeBooking.lodging.view.ChangeLandingScreenKt;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import com.expedia.bookingservicing.common.util.ActionMapperKt;
import com.expedia.bookingservicing.genericBooking.confirm.view.BookingServicingConfirmScreenKt;
import com.expedia.bookingservicing.genericBooking.headsUp.view.BookingServicingHeadsUpScreenKt;
import com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt;
import com.expedia.bookingservicing.navigation.compose.BookingServicingScreen;
import com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt;
import com.expedia.bookingservicing.shared.p104vm.BookingServicingVm;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33728f;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33743m0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BookingServicingAcceptFlightInput;
import md0.BookingServicingCancelCriteriaInput;
import md0.BookingServicingHeadsUpCriteriaInput;
import md0.BookingServicingStrategyInput;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import re.BookingChangeFlightInputType;
import vh3.C77805j;
import xf3.AbstractC82677d;

/* compiled from: BookingServicingNavHost.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001aM\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001aG\u0010\u0014\u001a\u00020\n*\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u0017\u001a\u00020\n*\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aG\u0010\u0019\u001a\u00020\n*\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aG\u0010\u001b\u001a\u00020\n*\u00020\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001a\u001a1\u0010\u001e\u001a\u00020\n*\u00020\u000e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u001e\u0010\u0018\u001a#\u0010!\u001a\u00020\n*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b!\u0010\"\u001a!\u0010%\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010,\u001a\u00020+2\b\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010/\u001a\u0004\u0018\u00010.2\b\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b/\u00100\u001a\u0019\u00102\u001a\u0004\u0018\u0001012\b\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b2\u00103\" \u00106\u001a\b\u0012\u0004\u0012\u000205048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109\" \u0010:\u001a\b\u0012\u0004\u0012\u000205048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00109¨\u0006<"}, m122960d2 = {"Li7/b0;", "composeNavController", "Landroidx/compose/ui/Modifier;", "modifier", "Landroid/os/Bundle;", "args", "Lcom/expedia/bookingservicing/shared/vm/BookingServicingVm;", "viewModel", "Lkotlin/Function1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "onAction", "BookingServicingNavHost", "(Li7/b0;Landroidx/compose/ui/Modifier;Landroid/os/Bundle;Lcom/expedia/bookingservicing/shared/vm/BookingServicingVm;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Li7/y;", "", "", "Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "screenQueryInput", "servicingUrl", "reshopSearchScreens", "(Li7/y;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Ljava/lang/String;)V", "url", "acceptScreens", "(Li7/y;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "cancelScreens", "(Li7/y;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/Map;)V", "sharedScreens", "Lxf3/d;", "onReshopAction", "experienceContainerScreens", "Li7/p;", PlaceTypes.ROUTE, "safeNavigate", "(Li7/p;Ljava/lang/String;Ljava/lang/String;)V", "", "useScreenQueryData", "getStartDestination", "(Ljava/lang/String;Z)Ljava/lang/String;", Condition.JSON_PROPERTY_ARGUMENTS, "Lmd0/so;", "queryDataFromArgs", "(Landroid/os/Bundle;)Lmd0/so;", "Lmd0/bo;", "acceptQueryDataFromArgs", "(Landroid/os/Bundle;)Lmd0/bo;", "Lmd0/jr;", "headsUpQueryDataFromArgs", "(Landroid/os/Bundle;)Lmd0/jr;", "Lmd0/nt;", "headsUpStrategyDataFromArgs", "(Landroid/os/Bundle;)Lmd0/nt;", "", "Li7/f;", "bookingServicingRouteArgList", "Ljava/util/List;", "getBookingServicingRouteArgList", "()Ljava/util/List;", "sharedServicingRouteArgList", "getSharedServicingRouteArgList", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BookingServicingNavHostKt {

    @NotNull
    private static final List<C33728f> bookingServicingRouteArgList = C41063f.m123530q(C33730g.m100094a(CancelUrlParams.airRecordLocatorParam, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.l
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.bookingServicingRouteArgList$lambda$12((C33742m) obj);
        }
    }), C33730g.m100094a(CancelUrlParams.cancelTypeParam, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.z
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.bookingServicingRouteArgList$lambda$13((C33742m) obj);
        }
    }), C33730g.m100094a(CancelUrlParams.obid, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.bookingServicingRouteArgList$lambda$14((C33742m) obj);
        }
    }), C33730g.m100094a("tripId", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.bookingServicingRouteArgList$lambda$15((C33742m) obj);
        }
    }), C33730g.m100094a("tripViewId", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.bookingServicingRouteArgList$lambda$16((C33742m) obj);
        }
    }), C33730g.m100094a("tripItemId", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.e
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.bookingServicingRouteArgList$lambda$17((C33742m) obj);
        }
    }));

    @NotNull
    private static final List<C33728f> sharedServicingRouteArgList = C41063f.m123530q(C33730g.m100094a(CancelUrlParams.airRecordLocatorParam, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$18((C33742m) obj);
        }
    }), C33730g.m100094a(CancelUrlParams.cancelTypeParam, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.g
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$19((C33742m) obj);
        }
    }), C33730g.m100094a(CancelUrlParams.obid, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.h
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$20((C33742m) obj);
        }
    }), C33730g.m100094a("tripId", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.i
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$21((C33742m) obj);
        }
    }), C33730g.m100094a("tripViewId", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.s
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$22((C33742m) obj);
        }
    }), C33730g.m100094a("tripItemId", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.t
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$23((C33742m) obj);
        }
    }), C33730g.m100094a("path", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.u
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$24((C33742m) obj);
        }
    }), C33730g.m100094a(CancelUrlParams.flow, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.v
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$25((C33742m) obj);
        }
    }), C33730g.m100094a("product", new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.w
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$26((C33742m) obj);
        }
    }), C33730g.m100094a(CancelUrlParams.orderNumber, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.x
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$27((C33742m) obj);
        }
    }), C33730g.m100094a(CancelUrlParams.orderLineGuid, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.y
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BookingServicingNavHostKt.sharedServicingRouteArgList$lambda$28((C33742m) obj);
        }
    }));

    /* JADX WARN: Removed duplicated region for block: B:100:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BookingServicingNavHost(@org.jetbrains.annotations.NotNull final kotlin.C33721b0 r19, androidx.compose.p019ui.Modifier r20, android.os.Bundle r21, com.expedia.bookingservicing.shared.p104vm.BookingServicingVm r22, kotlin.jvm.functions.Function1<? super com.expedia.bookingservicing.common.action.BookingServicingAction, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.BookingServicingNavHost(i7.b0, androidx.compose.ui.Modifier, android.os.Bundle, com.expedia.bookingservicing.shared.vm.BookingServicingVm, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingNavHost$lambda$1$lambda$0(BookingServicingAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingNavHost$lambda$6$lambda$5(BookingServicingVm bookingServicingVm, final String str, SnapshotStateMap snapshotStateMap, final Function1 function1, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, BookingServicingScreen.LoadingScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(-868531062, true, new BookingServicingNavHostKt$BookingServicingNavHost$2$1$1(function1)), 6, null);
        C36207i.m108290b(NavHost, BookingServicingScreen.LodgingChangeLandingPage.INSTANCE.getRoute(), null, null, C76975c.m241306c(666908211, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt$BookingServicingNavHost$2$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(666908211, i14, -1, "com.expedia.bookingservicing.navigation.compose.BookingServicingNavHost.<anonymous>.<anonymous>.<anonymous> (BookingServicingNavHost.kt:84)");
                }
                ChangeLandingScreenKt.ChangeLandingScreen(str, null, function1, interfaceC3048a, 0, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        if (bookingServicingVm.getUseScreenQueryData()) {
            if (bookingServicingVm.getUseExperienceContainer()) {
                NavGraphScreensKt.experienceContainerScreensV2(NavHost, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookingServicingNavHostKt.BookingServicingNavHost$lambda$6$lambda$5$lambda$3(function1, (AbstractC82677d) obj);
                    }
                }, str, snapshotStateMap);
            } else {
                NavGraphScreensKt.sharedScreensV2(NavHost, function1, str, snapshotStateMap);
            }
            NavGraphScreensKt.acceptScreensV2(NavHost, function1, str, snapshotStateMap);
            NavGraphScreensKt.cancelScreensV2(NavHost, function1, str, snapshotStateMap);
        } else {
            if (bookingServicingVm.getUseExperienceContainer()) {
                experienceContainerScreens(NavHost, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookingServicingNavHostKt.BookingServicingNavHost$lambda$6$lambda$5$lambda$4(function1, (AbstractC82677d) obj);
                    }
                }, str);
            } else {
                sharedScreens(NavHost, function1, str, snapshotStateMap);
            }
            acceptScreens(NavHost, function1, str);
            cancelScreens(NavHost, function1, str, snapshotStateMap);
        }
        reshopSearchScreens(NavHost, function1, snapshotStateMap, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingNavHost$lambda$6$lambda$5$lambda$3(Function1 function1, AbstractC82677d newAction) {
        Intrinsics.checkNotNullParameter(newAction, "newAction");
        function1.invoke(ActionMapperKt.toBookingServicingAction(newAction));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingNavHost$lambda$6$lambda$5$lambda$4(Function1 function1, AbstractC82677d newAction) {
        Intrinsics.checkNotNullParameter(newAction, "newAction");
        function1.invoke(ActionMapperKt.toBookingServicingAction(newAction));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingNavHost$lambda$7(C33721b0 c33721b0, Modifier modifier, Bundle bundle, BookingServicingVm bookingServicingVm, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        BookingServicingNavHost(c33721b0, modifier, bundle, bookingServicingVm, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final BookingServicingAcceptFlightInput acceptQueryDataFromArgs(Bundle bundle) {
        return InputUtilsKt.buildAcceptInput(bundle != null ? bundle.getString("tripId") : null, bundle != null ? bundle.getString("tripItemId") : null, bundle != null ? bundle.getString("tripViewId") : null, bundle != null ? bundle.getString(CancelUrlParams.airRecordLocatorParam) : null, bundle != null ? bundle.getString(CancelUrlParams.obid) : null);
    }

    public static final void acceptScreens(@NotNull C33756y c33756y, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, final String str) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightAcceptHeadsUp.INSTANCE.getRoute(), null, null, C76975c.m241306c(1530464304, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.acceptScreens.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1530464304, i14, -1, "com.expedia.bookingservicing.navigation.compose.acceptScreens.<anonymous> (BookingServicingNavHost.kt:152)");
                }
                AcceptHeadsUpScreenKt.AcceptHeadsUpScreen(str, onAction, null, interfaceC3048a, 0, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightAcceptReview.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getBookingServicingRouteArgs(), bookingServicingRouteArgList, null, C76975c.m241306c(-692416153, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.acceptScreens.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-692416153, i14, -1, "com.expedia.bookingservicing.navigation.compose.acceptScreens.<anonymous> (BookingServicingNavHost.kt:158)");
                }
                AcceptReviewScreenKt.AcceptReviewScreen(BookingServicingNavHostKt.acceptQueryDataFromArgs(it.getArguments()), null, null, onAction, interfaceC3048a, 0, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightAcceptConfirm.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getBookingServicingRouteArgs(), null, null, C76975c.m241306c(-770406424, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.acceptScreens.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-770406424, i14, -1, "com.expedia.bookingservicing.navigation.compose.acceptScreens.<anonymous> (BookingServicingNavHost.kt:166)");
                }
                AcceptConfirmScreenKt.AcceptConfirmScreen(null, BookingServicingNavHostKt.acceptQueryDataFromArgs(it.getArguments()), onAction, null, interfaceC3048a, 0, 9);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bookingServicingRouteArgList$lambda$12(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bookingServicingRouteArgList$lambda$13(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bookingServicingRouteArgList$lambda$14(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bookingServicingRouteArgList$lambda$15(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bookingServicingRouteArgList$lambda$16(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bookingServicingRouteArgList$lambda$17(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    public static final void cancelScreens(@NotNull C33756y c33756y, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, final String str, @NotNull final Map<String, BookingServicingInputs> screenQueryInput) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(screenQueryInput, "screenQueryInput");
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightCancelHeadsUp.INSTANCE.getRoute(), null, null, C76975c.m241306c(-605981842, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.cancelScreens.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-605981842, i14, -1, "com.expedia.bookingservicing.navigation.compose.cancelScreens.<anonymous> (BookingServicingNavHost.kt:181)");
                }
                String str2 = str;
                Function1<BookingServicingAction, Unit> function1 = onAction;
                BookingServicingInputs bookingServicingInputs = screenQueryInput.get(BookingServicingScreen.FlightCancelHeadsUp.INSTANCE.getRoute());
                CancelHeadsUpScreenKt.CancelHeadsUpScreen(str2, function1, null, bookingServicingInputs != null ? InputUtilsKt.toCancelInputs(bookingServicingInputs) : null, interfaceC3048a, 0, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightCancelReview.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getBookingServicingRouteArgs(), bookingServicingRouteArgList, null, C76975c.m241306c(1014860069, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.cancelScreens.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1014860069, i14, -1, "com.expedia.bookingservicing.navigation.compose.cancelScreens.<anonymous> (BookingServicingNavHost.kt:191)");
                }
                CancelReviewScreenKt.CancelReviewScreen(BookingServicingNavHostKt.queryDataFromArgs(it.getArguments()), null, onAction, interfaceC3048a, 0, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightCancelConfirmation.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getBookingServicingRouteArgs(), null, null, C76975c.m241306c(1963349798, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.cancelScreens.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1963349798, i14, -1, "com.expedia.bookingservicing.navigation.compose.cancelScreens.<anonymous> (BookingServicingNavHost.kt:199)");
                }
                CancelConfirmationScreenKt.CancelConfirmationScreen(BookingServicingNavHostKt.queryDataFromArgs(it.getArguments()), onAction, null, null, interfaceC3048a, 0, 12);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void experienceContainerScreens(@NotNull C33756y c33756y, @NotNull final Function1<? super AbstractC82677d, Unit> onReshopAction, final String str) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onReshopAction, "onReshopAction");
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getSharedServicingRouteArgs(), null, null, C76975c.m241306c(-1901609509, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.experienceContainerScreens.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1901609509, i14, -1, "com.expedia.bookingservicing.navigation.compose.experienceContainerScreens.<anonymous> (BookingServicingNavHost.kt:240)");
                }
                C77805j.m244661n(str, onReshopAction, BookingServicingNavHostKt.headsUpQueryDataFromArgs(it.getArguments()), BookingServicingNavHostKt.headsUpStrategyDataFromArgs(it.getArguments()), null, interfaceC3048a, 0, 16);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    @NotNull
    public static final List<C33728f> getBookingServicingRouteArgList() {
        return bookingServicingRouteArgList;
    }

    @NotNull
    public static final List<C33728f> getSharedServicingRouteArgList() {
        return sharedServicingRouteArgList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final String getStartDestination(String str, boolean z14) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1821192265:
                    if (str.equals("FLIGHT_ACCEPT")) {
                        return BookingServicingScreen.FlightAcceptHeadsUp.INSTANCE.getRoute();
                    }
                    break;
                case -1765455575:
                    if (str.equals("FLIGHT_CANCEL")) {
                        return BookingServicingScreen.FlightCancelHeadsUp.INSTANCE.getRoute();
                    }
                    break;
                case -1759367585:
                    if (str.equals("FLIGHT_CHANGE")) {
                        return BookingServicingScreen.ChangeYourFlight.INSTANCE.getRoute();
                    }
                    break;
                case -1141053293:
                    if (str.equals("LODGING_CHANGE")) {
                        return BookingServicingScreen.LodgingChangeLandingPage.INSTANCE.getRoute();
                    }
                    break;
                case 145767096:
                    if (str.equals("SHARED_SERVICING")) {
                        if (z14) {
                            return BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute();
                        }
                        return BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getSharedServicingRouteArgs();
                    }
                    break;
            }
        }
        return BookingServicingScreen.LoadingScreen.INSTANCE.getRoute();
    }

    public static final BookingServicingHeadsUpCriteriaInput headsUpQueryDataFromArgs(Bundle bundle) {
        String string = bundle != null ? bundle.getString(CancelUrlParams.obid) : null;
        String string2 = bundle != null ? bundle.getString("tripId") : null;
        String string3 = bundle != null ? bundle.getString("tripItemId") : null;
        String string4 = bundle != null ? bundle.getString("tripViewId") : null;
        String string5 = bundle != null ? bundle.getString(CancelUrlParams.airRecordLocatorParam) : null;
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0 || string3 == null || string3.length() == 0 || string4 == null || string4.length() == 0 || string5 == null || string5.length() == 0) {
            return null;
        }
        return InputUtilsKt.buildHeadsUpInput(string, string2, string3, string4, string5);
    }

    public static final BookingServicingStrategyInput headsUpStrategyDataFromArgs(Bundle bundle) {
        String string = bundle != null ? bundle.getString(CancelUrlParams.flow) : null;
        String string2 = bundle != null ? bundle.getString(CancelUrlParams.intent) : null;
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
            return null;
        }
        return InputUtilsKt.buildStrategyHeadsUp(string, string2);
    }

    @NotNull
    public static final BookingServicingCancelCriteriaInput queryDataFromArgs(Bundle bundle) {
        return InputUtilsKt.buildCancelInput(bundle != null ? bundle.getString("tripId") : null, bundle != null ? bundle.getString("tripItemId") : null, bundle != null ? bundle.getString("tripViewId") : null, bundle != null ? bundle.getString(CancelUrlParams.airRecordLocatorParam) : null, bundle != null ? bundle.getString(CancelUrlParams.cancelTypeParam) : null, bundle != null ? bundle.getString(CancelUrlParams.obid) : null);
    }

    public static final void reshopSearchScreens(@NotNull C33756y c33756y, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, @NotNull final Map<String, BookingServicingInputs> screenQueryInput, final String str) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(screenQueryInput, "screenQueryInput");
        C36207i.m108290b(c33756y, BookingServicingScreen.ChangeYourFlight.INSTANCE.getRoute(), null, null, C76975c.m241306c(1026521079, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.reshopSearchScreens.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1026521079, i14, -1, "com.expedia.bookingservicing.navigation.compose.reshopSearchScreens.<anonymous> (BookingServicingNavHost.kt:125)");
                }
                String str2 = str;
                BookingServicingInputs bookingServicingInputs = screenQueryInput.get(BookingServicingScreen.ChangeYourFlight.INSTANCE.getRoute());
                ChangeYourFlightKt.ChangeYourFlight(str2, bookingServicingInputs != null ? bookingServicingInputs.getBookingChangeFlightInputType() : null, null, onAction, interfaceC3048a, BookingChangeFlightInputType.f261109m << 3, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.SearchResultsScreen.INSTANCE.getRoute() + "?legNumber={legNumber}", C41062e.m123518e(C33730g.m100094a(FlightsConstants.LEG_NUMBER, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BookingServicingNavHostKt.reshopSearchScreens$lambda$8((C33742m) obj);
            }
        })), null, C76975c.m241306c(1815881838, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.reshopSearchScreens.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1815881838, i14, -1, "com.expedia.bookingservicing.navigation.compose.reshopSearchScreens.<anonymous> (BookingServicingNavHost.kt:136)");
                }
                Bundle arguments = it.getArguments();
                int i15 = arguments != null ? arguments.getInt(FlightsConstants.LEG_NUMBER) : 0;
                Function1<BookingServicingAction, Unit> function1 = onAction;
                BookingServicingInputs bookingServicingInputs = screenQueryInput.get(BookingServicingScreen.SearchResultsScreen.INSTANCE.getRoute() + i15);
                SearchResultsScreenKt.SearchResultsScreen(function1, bookingServicingInputs != null ? bookingServicingInputs.getFlightSearchInputs() : null, null, null, null, interfaceC3048a, 0, 28);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reshopSearchScreens$lambda$8(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127382d);
        return Unit.f159932a;
    }

    public static final void safeNavigate(@NotNull C33747p c33747p, @NotNull final String route, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        Intrinsics.checkNotNullParameter(route, "route");
        if (BookingServicingRoutes.INSTANCE.containsRoute(route)) {
            if (str != null) {
                try {
                    if (str.length() == 0) {
                        str2 = route;
                    } else {
                        str2 = route + "?" + str;
                    }
                } catch (IllegalArgumentException unused) {
                    return;
                }
            } else {
                str2 = route;
            }
            c33747p.m100279a0(str2, new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookingServicingNavHostKt.safeNavigate$lambda$11(route, (C33727e0) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeNavigate$lambda$11(String str, C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        if (Intrinsics.m123810e(str, BookingServicingScreen.FlightCancelConfirmation.INSTANCE.getRoute())) {
            navigate.m100085d(BookingServicingScreen.FlightCancelHeadsUp.INSTANCE.getRoute(), new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookingServicingNavHostKt.safeNavigate$lambda$11$lambda$9((C33743m0) obj);
                }
            });
        }
        if (Intrinsics.m123810e(str, BookingServicingScreen.FlightAcceptConfirm.INSTANCE.getRoute())) {
            navigate.m100085d(BookingServicingScreen.FlightAcceptHeadsUp.INSTANCE.getRoute(), new Function1() { // from class: com.expedia.bookingservicing.navigation.compose.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookingServicingNavHostKt.safeNavigate$lambda$11$lambda$10((C33743m0) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeNavigate$lambda$11$lambda$10(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeNavigate$lambda$11$lambda$9(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }

    public static final void sharedScreens(@NotNull C33756y c33756y, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, final String str, @NotNull final Map<String, BookingServicingInputs> screenQueryInput) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(screenQueryInput, "screenQueryInput");
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getSharedServicingRouteArgs(), null, null, C76975c.m241306c(1557539427, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.sharedScreens.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1557539427, i14, -1, "com.expedia.bookingservicing.navigation.compose.sharedScreens.<anonymous> (BookingServicingNavHost.kt:212)");
                }
                BookingServicingHeadsUpScreenKt.BookingServicingHeadsUpScreen(str, onAction, BookingServicingNavHostKt.headsUpQueryDataFromArgs(it.getArguments()), BookingServicingNavHostKt.headsUpStrategyDataFromArgs(it.getArguments()), null, interfaceC3048a, 0, 16);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedReview.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getSharedServicingRouteArgs(), sharedServicingRouteArgList, null, C76975c.m241306c(-1116585958, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.sharedScreens.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1116585958, i14, -1, "com.expedia.bookingservicing.navigation.compose.sharedScreens.<anonymous> (BookingServicingNavHost.kt:223)");
                }
                BookingServicingInputs bookingServicingInputs = screenQueryInput.get(BookingServicingScreen.SharedReview.INSTANCE.getRoute());
                BookingServicingReviewScreenKt.BookingServicingReviewScreen(bookingServicingInputs != null ? bookingServicingInputs.getFlightSearchInputs() : null, null, onAction, null, interfaceC3048a, 0, 10);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedConfirm.INSTANCE.getRoute() + "?" + BookingServicingScreenKt.getSharedServicingRouteArgs(), null, null, C76975c.m241306c(-168096229, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.BookingServicingNavHostKt.sharedScreens.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-168096229, i14, -1, "com.expedia.bookingservicing.navigation.compose.sharedScreens.<anonymous> (BookingServicingNavHost.kt:231)");
                }
                BookingServicingConfirmScreenKt.BookingServicingConfirmScreen(null, onAction, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$18(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$19(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$20(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        navArgument.m100203b(null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$21(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$22(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$23(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$24(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$25(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$26(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$27(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedServicingRouteArgList$lambda$28(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }
}
