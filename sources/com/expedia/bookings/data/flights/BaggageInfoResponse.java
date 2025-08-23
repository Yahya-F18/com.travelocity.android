package com.expedia.bookings.data.flights;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageInfoResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tRb\u0010\r\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u00100\u000ej$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0010`\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/BaggageInfoResponse;", "", "<init>", "()V", "airlineName", "", "getAirlineName", "()Ljava/lang/String;", "setAirlineName", "(Ljava/lang/String;)V", "airlineUrl", "getAirlineUrl", "setAirlineUrl", "charges", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "getCharges", "()Ljava/util/ArrayList;", "setCharges", "(Ljava/util/ArrayList;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BaggageInfoResponse {
    public String airlineName;
    public String airlineUrl;
    public ArrayList<HashMap<String, String>> charges;

    @NotNull
    public final String getAirlineName() {
        String str = this.airlineName;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("airlineName");
        return null;
    }

    @NotNull
    public final String getAirlineUrl() {
        String str = this.airlineUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("airlineUrl");
        return null;
    }

    @NotNull
    public final ArrayList<HashMap<String, String>> getCharges() {
        ArrayList<HashMap<String, String>> arrayList = this.charges;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.m123828w("charges");
        return null;
    }

    public final void setAirlineName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.airlineName = str;
    }

    public final void setAirlineUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.airlineUrl = str;
    }

    public final void setCharges(@NotNull ArrayList<HashMap<String, String>> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.charges = arrayList;
    }
}
