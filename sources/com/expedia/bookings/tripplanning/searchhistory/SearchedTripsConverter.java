package com.expedia.bookings.tripplanning.searchhistory;

import com.expedia.bookings.sdui.SearchedTrip;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rw3.C66213f;
import sw3.AbstractC70099b;

/* compiled from: SearchedTripsConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchhistory/SearchedTripsConverter;", "", "<init>", "()V", "fromJson", "", "Lcom/expedia/bookings/sdui/SearchedTrip;", TypeaheadConstants.RESPONSE_FORMAT, "", "toJson", "trips", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchedTripsConverter {
    public static final int $stable = 0;

    @NotNull
    public static final SearchedTripsConverter INSTANCE = new SearchedTripsConverter();

    private SearchedTripsConverter() {
    }

    @JvmStatic
    @NotNull
    public static final List<SearchedTrip> fromJson(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            return (List) companion.mo175548b(new C66213f(SearchedTrip.INSTANCE.serializer()), json);
        } catch (Exception unused) {
            return C41063f.m123527n();
        }
    }

    @JvmStatic
    @NotNull
    public static final String toJson(@NotNull List<SearchedTrip> trips) {
        Intrinsics.checkNotNullParameter(trips, "trips");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        return companion.mo175549c(new C66213f(SearchedTrip.INSTANCE.serializer()), trips);
    }
}
