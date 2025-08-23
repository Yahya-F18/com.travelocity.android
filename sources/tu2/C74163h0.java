package tu2;

import ap0.RefreshSelected;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k50.TripsUIEGClickstreamEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro0.Event;
import ro0.OnekeyEarnMessagePresented;
import to0.PayNowSelected;
import uo0.PricingRewardsFailed;
import vo0.PricingRewardsPresented;
import wp0.ViewDetailsReceiptSelected;

/* compiled from: TripsPricingAndRewardsUtil.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lk50/g;", "Lvo0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk50/g;)Lvo0/b;", "Lro0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk50/g;)Lro0/b;", "Lto0/b;", "b", "(Lk50/g;)Lto0/b;", "Lwp0/b;", PhoneLaunchActivity.TAG, "(Lk50/g;)Lwp0/b;", "Luo0/b;", "d", "(Lk50/g;)Luo0/b;", "Lap0/b;", "e", "(Lk50/g;)Lap0/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tu2.h0 */
/* loaded from: classes2.dex */
public final class C74163h0 {
    @NotNull
    /* renamed from: a */
    public static final OnekeyEarnMessagePresented m233845a(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new OnekeyEarnMessagePresented(new Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: b */
    public static final PayNowSelected m233846b(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        String eventCategory = tripsUIEGClickstreamEvent.getEventCategory();
        String eventVersion = tripsUIEGClickstreamEvent.getEventVersion();
        return new PayNowSelected(new to0.Event(tripsUIEGClickstreamEvent.getEventType(), eventCategory, tripsUIEGClickstreamEvent.getEventName(), eventVersion, tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: c */
    public static final PricingRewardsPresented m233847c(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new PricingRewardsPresented(new vo0.Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: d */
    public static final PricingRewardsFailed m233848d(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        String eventCategory = tripsUIEGClickstreamEvent.getEventCategory();
        String eventVersion = tripsUIEGClickstreamEvent.getEventVersion();
        return new PricingRewardsFailed(new uo0.Event(tripsUIEGClickstreamEvent.getEventType(), eventCategory, tripsUIEGClickstreamEvent.getEventName(), eventVersion, tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: e */
    public static final RefreshSelected m233849e(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        String eventCategory = tripsUIEGClickstreamEvent.getEventCategory();
        String eventVersion = tripsUIEGClickstreamEvent.getEventVersion();
        return new RefreshSelected(new ap0.Event(tripsUIEGClickstreamEvent.getEventType(), eventCategory, tripsUIEGClickstreamEvent.getEventName(), eventVersion, tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }

    @NotNull
    /* renamed from: f */
    public static final ViewDetailsReceiptSelected m233850f(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        String eventCategory = tripsUIEGClickstreamEvent.getEventCategory();
        String eventVersion = tripsUIEGClickstreamEvent.getEventVersion();
        return new ViewDetailsReceiptSelected(new wp0.Event(tripsUIEGClickstreamEvent.getEventType(), eventCategory, tripsUIEGClickstreamEvent.getEventName(), eventVersion, tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null));
    }
}
