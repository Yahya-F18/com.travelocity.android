package com.expedia.bookingservicing.common.p100di;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookingservicing.acceptChanges.flight.screens.confirm.tracking.AcceptConfirmationTracking;
import com.expedia.bookingservicing.acceptChanges.flight.screens.headsUp.tracking.AcceptHeadsUpTracking;
import com.expedia.bookingservicing.acceptChanges.flight.screens.review.tracking.AcceptReviewTracking;
import com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.tracking.CancelConfirmationTracking;
import com.expedia.bookingservicing.cancelBooking.flight.screens.headsUp.tracking.CancelHeadsUpTracking;
import com.expedia.bookingservicing.cancelBooking.flight.screens.review.tracking.CancelReviewTracking;
import com.expedia.bookingservicing.changeBooking.lodging.tracking.ChangeLandingTracking;
import com.expedia.bookingservicing.changeBooking.lodging.tracking.ChangeLandingTrackingKt;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactoryImpl;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.bookingservicing.search.reshop.tracking.SearchScreenTracking;
import com.expedia.bookingservicing.search.reshop.tracking.SearchScreenTrackingKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: BookingServicingModule.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookingservicing/common/di/BookingServicingModule;", "", "<init>", "()V", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactoryImpl;", "impl", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "provideBookingServicingActionFactory", "(Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactoryImpl;)Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "Ltz2/v;", "bexTracking", "Lcom/expedia/bookingservicing/cancelBooking/flight/screens/review/tracking/CancelReviewTracking;", "provideReviewCancelTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/cancelBooking/flight/screens/review/tracking/CancelReviewTracking;", "Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/tracking/CancelHeadsUpTracking;", "provideCancelHeadsUpTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/cancelBooking/flight/screens/headsUp/tracking/CancelHeadsUpTracking;", "Lcom/expedia/bookingservicing/cancelBooking/flight/screens/confirmation/tracking/CancelConfirmationTracking;", "provideCancelConfirmationTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/cancelBooking/flight/screens/confirmation/tracking/CancelConfirmationTracking;", "Lcom/expedia/bookingservicing/acceptChanges/flight/screens/headsUp/tracking/AcceptHeadsUpTracking;", "provideAcceptHeadsUpTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/acceptChanges/flight/screens/headsUp/tracking/AcceptHeadsUpTracking;", "Lcom/expedia/bookingservicing/acceptChanges/flight/screens/review/tracking/AcceptReviewTracking;", "provideReviewAcceptTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/acceptChanges/flight/screens/review/tracking/AcceptReviewTracking;", "Lcom/expedia/bookingservicing/acceptChanges/flight/screens/confirm/tracking/AcceptConfirmationTracking;", "provideConfirmAcceptTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/acceptChanges/flight/screens/confirm/tracking/AcceptConfirmationTracking;", "Lcom/expedia/bookingservicing/search/reshop/tracking/SearchScreenTracking;", "provideSearchScreenTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/search/reshop/tracking/SearchScreenTracking;", "Lcom/expedia/bookingservicing/changeBooking/lodging/tracking/ChangeLandingTracking;", "provideChangeLandingTracking", "(Ltz2/v;)Lcom/expedia/bookingservicing/changeBooking/lodging/tracking/ChangeLandingTracking;", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingModule {
    public static final int $stable = 0;

    @NotNull
    public static final BookingServicingModule INSTANCE = new BookingServicingModule();

    private BookingServicingModule() {
    }

    @NotNull
    public final AcceptHeadsUpTracking provideAcceptHeadsUpTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new AcceptHeadsUpTracking(bexTracking, new UISPrimeData.PageIdentity(80, "F", TrackingConstantsKt.BOOKING_SERVICING_ACCEPT_SCREEN_PAGE_ID));
    }

    @NotNull
    public final BookingServicingActionFactory provideBookingServicingActionFactory(@NotNull BookingServicingActionFactoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final CancelConfirmationTracking provideCancelConfirmationTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new CancelConfirmationTracking(bexTracking, new UISPrimeData.PageIdentity(70, "F", TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_PAGE_ID));
    }

    @NotNull
    public final CancelHeadsUpTracking provideCancelHeadsUpTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new CancelHeadsUpTracking(bexTracking, new UISPrimeData.PageIdentity(10, "F", TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_PAGE_ID));
    }

    @NotNull
    public final ChangeLandingTracking provideChangeLandingTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new ChangeLandingTracking(bexTracking, new UISPrimeData.PageIdentity(10, "H", ChangeLandingTrackingKt.BOOKING_SERVICING_CHANGE_LANDING_PAGE_ID));
    }

    @NotNull
    public final AcceptConfirmationTracking provideConfirmAcceptTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new AcceptConfirmationTracking(bexTracking, new UISPrimeData.PageIdentity(80, "F", TrackingConstantsKt.BOOKING_SERVICING_ACCEPT_CONFIRM_SCREEN_PAGE_ID));
    }

    @NotNull
    public final AcceptReviewTracking provideReviewAcceptTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new AcceptReviewTracking(bexTracking, new UISPrimeData.PageIdentity(80, "F", TrackingConstantsKt.BOOKING_SERVICING_ACCEPT_REVIEW_SCREEN_PAGE_ID));
    }

    @NotNull
    public final CancelReviewTracking provideReviewCancelTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new CancelReviewTracking(bexTracking, new UISPrimeData.PageIdentity(40, "F", TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_REVIEW_PAGE_ID));
    }

    @NotNull
    public final SearchScreenTracking provideSearchScreenTracking(@NotNull InterfaceC74590v bexTracking) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        return new SearchScreenTracking(bexTracking, new UISPrimeData.PageIdentity(80, "F", SearchScreenTrackingKt.BOOKING_SERVICING_SEARCH_SCREEN_PAGE_ID));
    }
}
