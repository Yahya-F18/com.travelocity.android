package com.expedia.bookingservicing.ntti;

import com.expedia.bookingservicing.cancelBooking.flight.screens.review.tracking.CancelReviewComponentId;
import com.expedia.bookingservicing.changeBooking.flight.tracking.ntti.CYFComponentId;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.ntti.HUDComponentId;
import com.expedia.bookingservicing.genericBooking.review.tracking.ReshopReviewComponentId;
import com.expedia.bookingservicing.search.reshop.tracking.ReshopSearchComponentId;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u000f\u001a\u00020\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\bJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\bJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\bJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "", "<init>", "()V", "getCYFComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "getHUDComponents", "", "getSearchComponents", "getReviewComponents", "getCancelReviewComponents", "getCYFComponentIds", "", "getHUDComponentIds", "screenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "getSearchComponentIds", "getReviewComponentIds", "getCancelReviewComponentIds", "getComponents", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BookingServicingKeyComponents {
    public static final int $stable = 0;

    private final Set<KeyComponent> getCYFComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.BOOKING_SERVICING_CYF, CYFComponentId.BOOKING_CHANGE, C41062e.m123518e("BookingServicingChangePresentationQuery"), null, 8, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Set<KeyComponent> getCancelReviewComponents() {
        ScreenId screenId = ScreenId.BOOKING_SERVICING_VOL_CANCEL_REVIEW;
        CancelReviewComponentId cancelReviewComponentId = CancelReviewComponentId.BOOKING_REVIEW_CANCEL;
        return C41081x.m123634j(new KeyComponent(screenId, cancelReviewComponentId, C41062e.m123518e("bookingServicingCancelReviewQuery"), null, 8, null), new KeyComponent(ScreenId.BOOKING_SERVICING_ASC_CANCEL_REVIEW, cancelReviewComponentId, C41062e.m123518e("bookingServicingCancelReviewQuery"), 0 == true ? 1 : 0, 8, null));
    }

    private final List<KeyComponent> getHUDComponents() {
        Set setM123634j = C41081x.m123634j(ScreenId.BOOKING_SERVICING_VOL_CHANGE_HUD, ScreenId.BOOKING_SERVICING_VOL_CANCEL_HUD, ScreenId.BOOKING_SERVICING_ASC_CANCEL_HUD, ScreenId.BOOKING_SERVICING_ASC_ACCEPT_HUD);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setM123634j, 10));
        Iterator it = setM123634j.iterator();
        while (it.hasNext()) {
            arrayList.add(new KeyComponent((ScreenId) it.next(), HUDComponentId.GENERIC_HEADSUP, C41062e.m123518e("bookingServicingHeadsUpQuery"), null, 8, null));
        }
        return arrayList;
    }

    private final Set<KeyComponent> getReviewComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.BOOKING_SERVICING_REVIEW, ReshopReviewComponentId.RESHOP_REVIEW, C41063f.m123530q("BookingServicingReviewQuery", "BookingServicingPriceSummaryQuery"), null, 8, null));
    }

    private final Set<KeyComponent> getSearchComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.BOOKING_SERVICING_SEARCH, ReshopSearchComponentId.RESHOP_SEARCH, C41063f.m123530q("BookingServicingSearchAndroidQuery", "FlightListingsLoaded"), null, 8, null));
    }

    @NotNull
    public final List<String> getCYFComponentIds() {
        Set<KeyComponent> cYFComponents = getCYFComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(cYFComponents, 10));
        Iterator<T> it = cYFComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public final List<String> getCancelReviewComponentIds() {
        Set<KeyComponent> cancelReviewComponents = getCancelReviewComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(cancelReviewComponents, 10));
        Iterator<T> it = cancelReviewComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public final Set<KeyComponent> getComponents() {
        return C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(C41082y.m123637m(getCYFComponents(), getHUDComponents()), getSearchComponents()), getReviewComponents()), getCancelReviewComponents());
    }

    @NotNull
    public final List<String> getHUDComponentIds(@NotNull ScreenId screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        List<KeyComponent> hUDComponents = getHUDComponents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : hUDComponents) {
            if (((KeyComponent) obj).getScreenId() == screenId) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList2;
    }

    @NotNull
    public final List<String> getReviewComponentIds() {
        Set<KeyComponent> reviewComponents = getReviewComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(reviewComponents, 10));
        Iterator<T> it = reviewComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public final List<String> getSearchComponentIds() {
        Set<KeyComponent> searchComponents = getSearchComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(searchComponents, 10));
        Iterator<T> it = searchComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
