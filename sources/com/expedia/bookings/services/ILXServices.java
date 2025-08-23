package com.expedia.bookings.services;

import com.expedia.bookings.data.p075lx.LXCreateTripRequestParams;
import com.expedia.bookings.data.p075lx.LXCreateTripResponse;
import com.expedia.bookings.data.p075lx.LXReviewsParams;
import com.expedia.bookings.data.p075lx.LXReviewsResponse;
import com.google.gson.C19435m;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ILXServices.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H&¢\u0006\u0004\b\r\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/ILXServices;", "", "Lcom/expedia/bookings/data/lx/LXReviewsParams;", "lxReviewsParams", "Lws3/x;", "Lcom/expedia/bookings/data/lx/LXReviewsResponse;", "observer", "Lxs3/c;", "lxActivityReviews", "(Lcom/expedia/bookings/data/lx/LXReviewsParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;", "createTripRequest", "Lcom/expedia/bookings/data/lx/LXCreateTripResponse;", "createTrip", "(Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;Lws3/x;)Lxs3/c;", "Lcom/google/gson/m;", "(Lcom/google/gson/m;Lws3/x;)Lxs3/c;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ILXServices {
    @NotNull
    InterfaceC83962c createTrip(@NotNull LXCreateTripRequestParams createTripRequest, @NotNull InterfaceC80856x<LXCreateTripResponse> observer);

    @NotNull
    InterfaceC83962c createTrip(@NotNull C19435m createTripRequest, @NotNull InterfaceC80856x<LXCreateTripResponse> observer);

    @NotNull
    InterfaceC83962c lxActivityReviews(@NotNull LXReviewsParams lxReviewsParams, @NotNull InterfaceC80856x<LXReviewsResponse> observer);
}
