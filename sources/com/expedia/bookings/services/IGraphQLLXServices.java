package com.expedia.bookings.services;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.data.p075lx.LazyOffersState;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import ma.C46469e;
import md0.ActivityOfferFilterInput;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityReviewsSummaryQuery;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import sk.AndroidActivityDetailsActivityInfoQuery;
import sk.AndroidActivityDetailsActivityOffersComponentQuery;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: IGraphQLLXServices.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H&¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H&¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00050\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00050\u0004H&¢\u0006\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/services/IGraphQLLXServices;", "", "Lcom/expedia/bookings/data/lx/LxSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lws3/x;", "Lma/e;", "Lmf/d$h;", "observer", "Lxs3/c;", ClickstreamConstants.SEARCH_CATEGORY, "(Lcom/expedia/bookings/data/lx/LxSearchParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "Lsk/i$i;", "", "shouldShowDateRange", "activityInfo", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;Z)Lxs3/c;", "", "offerId", "Lmd0/z2;", "offerFilterInput", "Lcom/expedia/bookings/data/lx/LazyOffersState;", "activityOfferDetail", "(Ljava/lang/String;Lmd0/z2;Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;)Lxs3/c;", "Lsk/j$c;", "activityOffersComponent", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;Lws3/x;)Lxs3/c;", "Lmf/c$d;", "activityReviewsSummary", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IGraphQLLXServices {
    @NotNull
    InterfaceC83962c activityInfo(@NotNull LXInfositeParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityDetailsActivityInfoQuery.Data>> observer, boolean shouldShowDateRange);

    @NotNull
    InterfaceC83962c activityOfferDetail(@NotNull String offerId, @NotNull ActivityOfferFilterInput offerFilterInput, @NotNull LXInfositeParams params, @NotNull InterfaceC80856x<LazyOffersState> observer);

    @NotNull
    InterfaceC83962c activityOffersComponent(@NotNull LXInfositeParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityDetailsActivityOffersComponentQuery.Data>> observer);

    @NotNull
    InterfaceC83962c activityReviewsSummary(@NotNull LXInfositeParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityDetailsActivityReviewsSummaryQuery.Data>> observer);

    @NotNull
    InterfaceC83962c search(@NotNull LxSearchParams params, @NotNull InterfaceC80856x<C46469e<AndroidActivityResultsActivitySearchQuery.Data>> observer);
}
