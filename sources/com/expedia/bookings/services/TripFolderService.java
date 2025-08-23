package com.expedia.bookings.services;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: TripFolderService.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/TripFolderService;", "", "", "tripId", "pageId", "", "useCache", "Lws3/q;", "Lorg/json/JSONObject;", "getTripFolderDetailsWithTripId", "(Ljava/lang/String;Ljava/lang/String;Z)Lws3/q;", "email", "itineraryNumber", "Lws3/y;", "scheduler", "addGuestBookedItinerary", "(Ljava/lang/String;Ljava/lang/String;Lws3/y;)Lws3/q;", "shareUrl", "addSharedItineraryProducts", "(Ljava/lang/String;Lws3/y;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripFolderService {
    @NotNull
    AbstractC80849q<JSONObject> addGuestBookedItinerary(@NotNull String email, @NotNull String itineraryNumber, @NotNull AbstractC80857y scheduler);

    @NotNull
    AbstractC80849q<JSONObject> addSharedItineraryProducts(@NotNull String shareUrl, @NotNull AbstractC80857y scheduler);

    @NotNull
    AbstractC80849q<JSONObject> getTripFolderDetailsWithTripId(@NotNull String tripId, @NotNull String pageId, boolean useCache);
}
