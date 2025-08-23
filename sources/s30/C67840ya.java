package s30;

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
import s30.TripsFormAction;

/* compiled from: TripsFormActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/ya;", "Lma/a;", "Ls30/va$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/va$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/va$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ya */
/* loaded from: classes16.dex */
public final class C67840ya implements InterfaceC46460a<TripsFormAction.FormData> {

    /* renamed from: a */
    @NotNull
    public static final C67840ya f271256a = new C67840ya();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsFormAction.FormData fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsSendItineraryEmail tripsSendItineraryEmailFromJson;
        TripsUpdateTrip tripsUpdateTripFromJson;
        TripsCreateEmptyTrip tripsCreateEmptyTripFromJson;
        TripsInvite tripsInviteFromJson;
        TripsCreateTripFromItem tripsCreateTripFromItemFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsCreateTripFromMovedItem tripsCreateTripFromMovedItemFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSendItineraryEmail"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSendItineraryEmailFromJson = C67878zl.f271396a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSendItineraryEmailFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUpdateTrip"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUpdateTripFromJson = C67226bp.f269028a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUpdateTripFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCreateEmptyTrip"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCreateEmptyTripFromJson = C67179a6.f268873a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCreateEmptyTripFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsInvite"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsInviteFromJson = C67681sd.f270673a.fromJson(reader, customScalarAdapters);
        } else {
            tripsInviteFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCreateTripFromItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCreateTripFromItemFromJson = C67675s7.f270658a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCreateTripFromItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCreateTripFromMovedItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCreateTripFromMovedItemFromJson = C67756v7.f271010a.fromJson(reader, customScalarAdapters);
        }
        return new TripsFormAction.FormData(strFromJson, tripsSendItineraryEmailFromJson, tripsUpdateTripFromJson, tripsCreateEmptyTripFromJson, tripsInviteFromJson, tripsCreateTripFromItemFromJson, tripsCreateTripFromMovedItemFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsFormAction.FormData value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsSendItineraryEmail() != null) {
            C67878zl.f271396a.toJson(writer, customScalarAdapters, value.getTripsSendItineraryEmail());
        }
        if (value.getTripsUpdateTrip() != null) {
            C67226bp.f269028a.toJson(writer, customScalarAdapters, value.getTripsUpdateTrip());
        }
        if (value.getTripsCreateEmptyTrip() != null) {
            C67179a6.f268873a.toJson(writer, customScalarAdapters, value.getTripsCreateEmptyTrip());
        }
        if (value.getTripsInvite() != null) {
            C67681sd.f270673a.toJson(writer, customScalarAdapters, value.getTripsInvite());
        }
        if (value.getTripsCreateTripFromItem() != null) {
            C67675s7.f270658a.toJson(writer, customScalarAdapters, value.getTripsCreateTripFromItem());
        }
        if (value.getTripsCreateTripFromMovedItem() != null) {
            C67756v7.f271010a.toJson(writer, customScalarAdapters, value.getTripsCreateTripFromMovedItem());
        }
    }
}
