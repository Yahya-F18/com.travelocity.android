package xa0;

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
import wa0.SharedUIAndroid_TripPlanningQuery;
import ya0.C85152b;
import ya0.C85156f;
import ya0.C85165o;
import ya0.TripsUIPlanningFailureResponse;
import ya0.TripsUIPlanningSuccessResponse;
import ya0.TripsUIPlanningUnauthenticatedResponse;

/* compiled from: SharedUIAndroid_TripPlanningQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxa0/b;", "Lma/a;", "Lwa0/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwa0/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwa0/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xa0.b */
/* loaded from: classes16.dex */
public final class C81902b implements InterfaceC46460a<SharedUIAndroid_TripPlanningQuery.TripPlanning> {

    /* renamed from: a */
    @NotNull
    public static final C81902b f338729a = new C81902b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f338731c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SharedUIAndroid_TripPlanningQuery.TripPlanning fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsUIPlanningFailureResponse tripsUIPlanningFailureResponseFromJson;
        TripsUIPlanningUnauthenticatedResponse tripsUIPlanningUnauthenticatedResponseFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIPlanningSuccessResponse tripsUIPlanningSuccessResponseFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIPlanningFailureResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIPlanningFailureResponseFromJson = C85152b.f350514a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIPlanningFailureResponseFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIPlanningUnauthenticatedResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIPlanningUnauthenticatedResponseFromJson = C85165o.f350567a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIPlanningUnauthenticatedResponseFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIPlanningSuccessResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIPlanningSuccessResponseFromJson = C85156f.f350527a.fromJson(reader, customScalarAdapters);
        }
        return new SharedUIAndroid_TripPlanningQuery.TripPlanning(strFromJson, tripsUIPlanningFailureResponseFromJson, tripsUIPlanningUnauthenticatedResponseFromJson, tripsUIPlanningSuccessResponseFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SharedUIAndroid_TripPlanningQuery.TripPlanning value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUIPlanningFailureResponse() != null) {
            C85152b.f350514a.toJson(writer, customScalarAdapters, value.getTripsUIPlanningFailureResponse());
        }
        if (value.getTripsUIPlanningUnauthenticatedResponse() != null) {
            C85165o.f350567a.toJson(writer, customScalarAdapters, value.getTripsUIPlanningUnauthenticatedResponse());
        }
        if (value.getTripsUIPlanningSuccessResponse() != null) {
            C85156f.f350527a.toJson(writer, customScalarAdapters, value.getTripsUIPlanningSuccessResponse());
        }
    }
}
