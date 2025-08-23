package com.expedia.bookingservicing.navigation.compose;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.view.AcceptConfirmScreenKt;
import com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.view.AcceptHeadsUpScreenKt;
import com.expedia.bookingservicing.acceptChanges.flight.screens.review.view.AcceptReviewScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.view.CancelConfirmationScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.view.CancelHeadsUpScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.screens.review.view.CancelReviewScreenKt;
import com.expedia.bookingservicing.cancelBooking.flight.utils.InputUtilsKt;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import com.expedia.bookingservicing.genericBooking.confirm.view.BookingServicingConfirmScreenKt;
import com.expedia.bookingservicing.genericBooking.headsUp.view.BookingServicingHeadsUpScreenKt;
import com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt;
import com.expedia.bookingservicing.navigation.compose.BookingServicingScreen;
import java.util.Map;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p658v0.C76975c;
import vh3.C77805j;
import xf3.AbstractC82677d;

/* compiled from: NavGraphScreens.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aG\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001aG\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001aG\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m122960d2 = {"Li7/y;", "Lkotlin/Function1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "onAction", "", "url", "", "Lcom/expedia/bookingservicing/common/action/BookingServicingInputs;", "screenQueryInput", "cancelScreensV2", "(Li7/y;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/Map;)V", "acceptScreensV2", "sharedScreensV2", "Lxf3/d;", "onReshopAction", "experienceContainerScreensV2", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NavGraphScreensKt {
    public static final void acceptScreensV2(@NotNull C33756y c33756y, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, final String str, @NotNull final Map<String, BookingServicingInputs> screenQueryInput) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(screenQueryInput, "screenQueryInput");
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightAcceptHeadsUp.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1804462670, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.acceptScreensV2.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1804462670, i14, -1, "com.expedia.bookingservicing.navigation.compose.acceptScreensV2.<anonymous> (NavGraphScreens.kt:62)");
                }
                AcceptHeadsUpScreenKt.AcceptHeadsUpScreen(str, onAction, null, interfaceC3048a, 0, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightAcceptReview.INSTANCE.getRoute(), BookingServicingNavHostKt.getBookingServicingRouteArgList(), null, C76975c.m241306c(-899514199, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.acceptScreensV2.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-899514199, i14, -1, "com.expedia.bookingservicing.navigation.compose.acceptScreensV2.<anonymous> (NavGraphScreens.kt:68)");
                }
                AcceptReviewScreenKt.AcceptReviewScreen(InputUtilsKt.toAcceptInputs(screenQueryInput.get(BookingServicingScreen.FlightAcceptReview.INSTANCE.getRoute())), null, null, onAction, interfaceC3048a, 0, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightAcceptConfirm.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1793449110, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.acceptScreensV2.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1793449110, i14, -1, "com.expedia.bookingservicing.navigation.compose.acceptScreensV2.<anonymous> (NavGraphScreens.kt:76)");
                }
                AcceptConfirmScreenKt.AcceptConfirmScreen(null, InputUtilsKt.toAcceptInputs(screenQueryInput.get(BookingServicingScreen.FlightAcceptConfirm.INSTANCE.getRoute())), onAction, null, interfaceC3048a, 0, 9);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void cancelScreensV2(@NotNull C33756y c33756y, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, final String str, @NotNull final Map<String, BookingServicingInputs> screenQueryInput) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(screenQueryInput, "screenQueryInput");
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightCancelHeadsUp.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1676336640, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.cancelScreensV2.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1676336640, i14, -1, "com.expedia.bookingservicing.navigation.compose.cancelScreensV2.<anonymous> (NavGraphScreens.kt:30)");
                }
                CancelHeadsUpScreenKt.CancelHeadsUpScreen(str, onAction, null, InputUtilsKt.toCancelInputs(screenQueryInput.get(BookingServicingScreen.FlightCancelReview.INSTANCE.getRoute())), interfaceC3048a, 0, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightCancelReview.INSTANCE.getRoute(), null, null, C76975c.m241306c(-771388169, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.cancelScreensV2.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-771388169, i14, -1, "com.expedia.bookingservicing.navigation.compose.cancelScreensV2.<anonymous> (NavGraphScreens.kt:39)");
                }
                CancelReviewScreenKt.CancelReviewScreen(InputUtilsKt.toCancelInputs(screenQueryInput.get(BookingServicingScreen.FlightCancelReview.INSTANCE.getRoute())), null, onAction, interfaceC3048a, 0, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.FlightCancelConfirmation.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1665323080, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.cancelScreensV2.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1665323080, i14, -1, "com.expedia.bookingservicing.navigation.compose.cancelScreensV2.<anonymous> (NavGraphScreens.kt:47)");
                }
                CancelConfirmationScreenKt.CancelConfirmationScreen(InputUtilsKt.toCancelInputs(screenQueryInput.get(BookingServicingScreen.FlightCancelConfirmation.INSTANCE.getRoute())), onAction, null, null, interfaceC3048a, 0, 12);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void experienceContainerScreensV2(@NotNull C33756y c33756y, @NotNull final Function1<? super AbstractC82677d, Unit> onReshopAction, final String str, @NotNull final Map<String, BookingServicingInputs> screenQueryInput) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onReshopAction, "onReshopAction");
        Intrinsics.checkNotNullParameter(screenQueryInput, "screenQueryInput");
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute(), null, null, C76975c.m241306c(1222130205, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.experienceContainerScreensV2.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1222130205, i14, -1, "com.expedia.bookingservicing.navigation.compose.experienceContainerScreensV2.<anonymous> (NavGraphScreens.kt:118)");
                }
                BookingServicingInputs bookingServicingInputs = screenQueryInput.get(BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute());
                C77805j.m244661n(str, onReshopAction, bookingServicingInputs != null ? InputUtilsKt.toHeadsUpInputs(bookingServicingInputs) : null, bookingServicingInputs != null ? InputUtilsKt.toStrategyHeadsUp(bookingServicingInputs) : null, null, interfaceC3048a, 0, 16);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void sharedScreensV2(@NotNull C33756y c33756y, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, final String str, @NotNull final Map<String, BookingServicingInputs> screenQueryInput) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(screenQueryInput, "screenQueryInput");
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute(), null, null, C76975c.m241306c(-993561419, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.sharedScreensV2.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-993561419, i14, -1, "com.expedia.bookingservicing.navigation.compose.sharedScreensV2.<anonymous> (NavGraphScreens.kt:89)");
                }
                BookingServicingInputs bookingServicingInputs = screenQueryInput.get(BookingServicingScreen.SharedHeadsUp.INSTANCE.getRoute());
                BookingServicingHeadsUpScreenKt.BookingServicingHeadsUpScreen(str, onAction, bookingServicingInputs != null ? InputUtilsKt.toHeadsUpInputs(bookingServicingInputs) : null, bookingServicingInputs != null ? InputUtilsKt.toStrategyHeadsUp(bookingServicingInputs) : null, null, interfaceC3048a, 0, 16);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedReview.INSTANCE.getRoute(), null, null, C76975c.m241306c(-88612948, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.sharedScreensV2.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-88612948, i14, -1, "com.expedia.bookingservicing.navigation.compose.sharedScreensV2.<anonymous> (NavGraphScreens.kt:100)");
                }
                BookingServicingInputs bookingServicingInputs = screenQueryInput.get(BookingServicingScreen.SharedReview.INSTANCE.getRoute());
                BookingServicingReviewScreenKt.BookingServicingReviewScreen(bookingServicingInputs != null ? bookingServicingInputs.getFlightSearchInputs() : null, null, onAction, null, interfaceC3048a, 0, 10);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
        C36207i.m108290b(c33756y, BookingServicingScreen.SharedConfirm.INSTANCE.getRoute(), null, null, C76975c.m241306c(-982547859, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.navigation.compose.NavGraphScreensKt.sharedScreensV2.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-982547859, i14, -1, "com.expedia.bookingservicing.navigation.compose.sharedScreensV2.<anonymous> (NavGraphScreens.kt:108)");
                }
                BookingServicingConfirmScreenKt.BookingServicingConfirmScreen(null, onAction, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }
}
