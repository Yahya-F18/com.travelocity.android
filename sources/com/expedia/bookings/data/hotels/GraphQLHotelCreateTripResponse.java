package com.expedia.bookings.data.hotels;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;

/* compiled from: GraphQLHotelCreateTripResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/GraphQLHotelCreateTripResponse;", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripResponse;", "Lma/e;", "Ljg/a$b;", ReqResponseLog.KEY_RESPONSE, "", Constants.HOTEL_FILTER_HOTEL_NAME, "<init>", "(Lma/e;Ljava/lang/String;)V", "getHotelName", "()Ljava/lang/String;", "e3EndpointUrl", "getBookingUrl", "(Ljava/lang/String;)Ljava/lang/String;", "", "hasError", "()Z", "hasApolloException", "getCheckoutSessionId", "getCheckoutToken", "getCheckoutTripId", "getCheckoutUrl", "getCheckoutErrorToken", "Lma/e;", "Ljava/lang/String;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GraphQLHotelCreateTripResponse implements IHotelCreateTripResponse {

    @NotNull
    private final String hotelName;

    @NotNull
    private final C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> response;

    public GraphQLHotelCreateTripResponse(@NotNull C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> response, @NotNull String hotelName) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        this.response = response;
        this.hotelName = hotelName;
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    @NotNull
    public String getBookingUrl(@NotNull String e3EndpointUrl) {
        AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout prepareCheckout;
        String checkoutUrl;
        Intrinsics.checkNotNullParameter(e3EndpointUrl, "e3EndpointUrl");
        AndroidPropertyCheckoutPrepareCheckoutMutation.Data data = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) this.response.data;
        return (data == null || (prepareCheckout = data.getPrepareCheckout()) == null || (checkoutUrl = prepareCheckout.getCheckoutUrl()) == null) ? "" : checkoutUrl;
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    public String getCheckoutErrorToken() {
        AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout prepareCheckout;
        AndroidPropertyCheckoutPrepareCheckoutMutation.Data data = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) this.response.data;
        if (data == null || (prepareCheckout = data.getPrepareCheckout()) == null) {
            return null;
        }
        return prepareCheckout.getCheckoutErrorToken();
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    public String getCheckoutSessionId() {
        AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout prepareCheckout;
        AndroidPropertyCheckoutPrepareCheckoutMutation.Data data = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) this.response.data;
        if (data == null || (prepareCheckout = data.getPrepareCheckout()) == null) {
            return null;
        }
        return prepareCheckout.getCheckoutSessionId();
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    public String getCheckoutToken() {
        AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout prepareCheckout;
        AndroidPropertyCheckoutPrepareCheckoutMutation.Data data = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) this.response.data;
        if (data == null || (prepareCheckout = data.getPrepareCheckout()) == null) {
            return null;
        }
        return prepareCheckout.getCheckoutSessionToken();
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    public String getCheckoutTripId() {
        AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout prepareCheckout;
        AndroidPropertyCheckoutPrepareCheckoutMutation.Data data = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) this.response.data;
        if (data == null || (prepareCheckout = data.getPrepareCheckout()) == null) {
            return null;
        }
        return prepareCheckout.getTripId();
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    public String getCheckoutUrl() {
        AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout prepareCheckout;
        AndroidPropertyCheckoutPrepareCheckoutMutation.Data data = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) this.response.data;
        if (data == null || (prepareCheckout = data.getPrepareCheckout()) == null) {
            return null;
        }
        return prepareCheckout.getCheckoutUrl();
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    @NotNull
    public String getHotelName() {
        return this.hotelName;
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    public boolean hasApolloException() {
        C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> c46469e = this.response;
        return c46469e.data == 0 && c46469e.exception != null;
    }

    @Override // com.expedia.bookings.data.hotels.IHotelCreateTripResponse
    public boolean hasError() {
        return this.response.m146408a();
    }
}
