package gu2;

import bo0.ExploreRestaurantsPresented;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dp0.RestaurantSelected;
import en0.AddToItinerarySelected;
import en0.Event;
import ep0.ReviewSelected;
import fn0.AiSummaryInfoSelected;
import ip0.SearchRestaurantsSelected;
import jp0.SearchSuggestionSelected;
import k50.TripsUIEGClickstreamEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp0.SubmitSearchSelected;
import mp0.TimePickerSelected;
import on0.CancelSelected;
import oo0.NoResultsPresented;
import org.jetbrains.annotations.NotNull;
import so0.OpenCalendarSelected;
import tn0.ClearSearchInputSelected;
import vn0.CollapseExploreRestaurantsSelected;
import xn0.ErrorMessagePresented;
import yn0.ExpandExploreRestaurantsSelected;
import zo0.RefreshSearchSelected;

/* compiled from: ExternalRecommendationUtils.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001a\u001a\u00020\u0019*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001d\u001a\u00020\u001c*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u0000¢\u0006\u0004\b \u0010!\u001a\u0011\u0010#\u001a\u00020\"*\u00020\u0000¢\u0006\u0004\b#\u0010$\u001a\u0011\u0010&\u001a\u00020%*\u00020\u0000¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010)\u001a\u00020(*\u00020\u0000¢\u0006\u0004\b)\u0010*\u001a\u0011\u0010,\u001a\u00020+*\u00020\u0000¢\u0006\u0004\b,\u0010-\u001a\u0011\u0010/\u001a\u00020.*\u00020\u0000¢\u0006\u0004\b/\u00100\u001a\u0011\u00102\u001a\u000201*\u00020\u0000¢\u0006\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lk50/g;", "Lip0/b;", "n", "(Lk50/g;)Lip0/b;", "Ljp0/b;", "o", "(Lk50/g;)Ljp0/b;", "Ldp0/b;", "l", "(Lk50/g;)Ldp0/b;", "Lkp0/b;", "p", "(Lk50/g;)Lkp0/b;", "Lvn0/a;", "e", "(Lk50/g;)Lvn0/a;", "Lyn0/b;", "g", "(Lk50/g;)Lyn0/b;", "Lep0/b;", "m", "(Lk50/g;)Lep0/b;", "Lso0/b;", "j", "(Lk50/g;)Lso0/b;", "Lmp0/b;", "q", "(Lk50/g;)Lmp0/b;", "Lon0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk50/g;)Lon0/a;", "Len0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk50/g;)Len0/a;", "Ltn0/a;", "d", "(Lk50/g;)Ltn0/a;", "Lzo0/b;", "k", "(Lk50/g;)Lzo0/b;", "Lfn0/a;", "b", "(Lk50/g;)Lfn0/a;", "Lxn0/a;", PhoneLaunchActivity.TAG, "(Lk50/g;)Lxn0/a;", "Lbo0/b;", "h", "(Lk50/g;)Lbo0/b;", "Loo0/b;", "i", "(Lk50/g;)Loo0/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gu2.f */
/* loaded from: classes2.dex */
public final class C30706f {
    @NotNull
    /* renamed from: a */
    public static final AddToItinerarySelected m91648a(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new AddToItinerarySelected(new Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: b */
    public static final AiSummaryInfoSelected m91649b(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new AiSummaryInfoSelected(new fn0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: c */
    public static final CancelSelected m91650c(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new CancelSelected(new on0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), 1, null));
    }

    @NotNull
    /* renamed from: d */
    public static final ClearSearchInputSelected m91651d(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ClearSearchInputSelected(new tn0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), 1, null));
    }

    @NotNull
    /* renamed from: e */
    public static final CollapseExploreRestaurantsSelected m91652e(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new CollapseExploreRestaurantsSelected(new vn0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: f */
    public static final ErrorMessagePresented m91653f(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ErrorMessagePresented(new xn0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: g */
    public static final ExpandExploreRestaurantsSelected m91654g(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ExpandExploreRestaurantsSelected(new yn0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: h */
    public static final ExploreRestaurantsPresented m91655h(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ExploreRestaurantsPresented(new bo0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: i */
    public static final NoResultsPresented m91656i(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new NoResultsPresented(new oo0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: j */
    public static final OpenCalendarSelected m91657j(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new OpenCalendarSelected(new so0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), 1, null));
    }

    @NotNull
    /* renamed from: k */
    public static final RefreshSearchSelected m91658k(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new RefreshSearchSelected(new zo0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: l */
    public static final RestaurantSelected m91659l(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new RestaurantSelected(new dp0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: m */
    public static final ReviewSelected m91660m(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new ReviewSelected(new ep0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: n */
    public static final SearchRestaurantsSelected m91661n(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new SearchRestaurantsSelected(new ip0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: o */
    public static final SearchSuggestionSelected m91662o(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new SearchSuggestionSelected(new jp0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: p */
    public static final SubmitSearchSelected m91663p(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new SubmitSearchSelected(new kp0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }

    @NotNull
    /* renamed from: q */
    public static final TimePickerSelected m91664q(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new TimePickerSelected(new mp0.Event(null, tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 193, null));
    }
}
