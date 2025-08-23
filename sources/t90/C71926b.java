package t90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s90.SharedUIAndroid_TripItineraryQuery;
import t50.C71683e3;
import t50.TripsUIItemsEmptyState;
import u90.C75136f6;
import u90.C75175k5;
import u90.C75270w4;
import u90.TripsUIItineraryFailureResponse;
import u90.TripsUIItineraryLoadingResponse;
import u90.TripsUIItinerarySuccessResponse;

/* compiled from: SharedUIAndroid_TripItineraryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt90/b;", "Lma/a;", "Ls90/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls90/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls90/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t90.b */
/* loaded from: classes16.dex */
public final class C71926b implements InterfaceC46460a<SharedUIAndroid_TripItineraryQuery.TripItinerary> {

    /* renamed from: a */
    @NotNull
    public static final C71926b f288348a = new C71926b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f288350c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SharedUIAndroid_TripItineraryQuery.TripItinerary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsUIItemsEmptyState tripsUIItemsEmptyStateFromJson;
        TripsUIItinerarySuccessResponse tripsUIItinerarySuccessResponseFromJson;
        TripsUIItineraryFailureResponse tripsUIItineraryFailureResponseFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItineraryLoadingResponse tripsUIItineraryLoadingResponseFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemsEmptyState"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemsEmptyStateFromJson = C71683e3.f287334a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemsEmptyStateFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItinerarySuccessResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItinerarySuccessResponseFromJson = C75136f6.f303387a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItinerarySuccessResponseFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItineraryFailureResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItineraryFailureResponseFromJson = C75270w4.f303923a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItineraryFailureResponseFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItineraryLoadingResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItineraryLoadingResponseFromJson = C75175k5.f303536a.fromJson(reader, customScalarAdapters);
        }
        return new SharedUIAndroid_TripItineraryQuery.TripItinerary(strFromJson, tripsUIItemsEmptyStateFromJson, tripsUIItinerarySuccessResponseFromJson, tripsUIItineraryFailureResponseFromJson, tripsUIItineraryLoadingResponseFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SharedUIAndroid_TripItineraryQuery.TripItinerary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUIItemsEmptyState() != null) {
            C71683e3.f287334a.toJson(writer, customScalarAdapters, value.getTripsUIItemsEmptyState());
        }
        if (value.getTripsUIItinerarySuccessResponse() != null) {
            C75136f6.f303387a.toJson(writer, customScalarAdapters, value.getTripsUIItinerarySuccessResponse());
        }
        if (value.getTripsUIItineraryFailureResponse() != null) {
            C75270w4.f303923a.toJson(writer, customScalarAdapters, value.getTripsUIItineraryFailureResponse());
        }
        if (value.getTripsUIItineraryLoadingResponse() != null) {
            C75175k5.f303536a.toJson(writer, customScalarAdapters, value.getTripsUIItineraryLoadingResponse());
        }
    }
}
