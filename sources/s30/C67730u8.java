package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: TripsDialogButtonActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/u8;", "Lma/a;", "Ls30/t8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/t8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/t8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.u8 */
/* loaded from: classes16.dex */
public final class C67730u8 implements InterfaceC46460a<TripsDialogButtonAction> {

    /* renamed from: a */
    @NotNull
    public static final C67730u8 f270823a = new C67730u8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsDialogButtonAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        TripsCancelCarAction tripsCancelCarActionFromJson;
        TripsCancelInsuranceAction tripsCancelInsuranceActionFromJson;
        TripsCancelActivityAction tripsCancelActivityActionFromJson;
        TripsCancelAssuranceAction tripsCancelAssuranceActionFromJson;
        TripsDeleteTripAction tripsDeleteTripActionFromJson;
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerActionFromJson;
        TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripActionFromJson;
        TripsCancellationAction tripsCancellationActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsSaveItemToTripAction tripsSaveItemToTripActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        reader.rewind();
        TripsActionFields tripsActionFieldsFromJson = C67398i2.f269723a.fromJson(reader, customScalarAdapters);
        if (C46487n.m146445c(C46487n.m146453k("TripsCancelCarAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCancelCarActionFromJson = C67671s3.f270645a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCancelCarActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCancelInsuranceAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCancelInsuranceActionFromJson = C67752v3.f270998a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCancelInsuranceActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCancelActivityAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCancelActivityActionFromJson = C67509m3.f270089a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCancelActivityActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCancelAssuranceAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCancelAssuranceActionFromJson = C67590p3.f270316a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCancelAssuranceActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsDeleteTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsDeleteTripActionFromJson = C67649r8.f270572a.fromJson(reader, customScalarAdapters);
        } else {
            tripsDeleteTripActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOpenMoveTripItemDrawerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsOpenMoveTripItemDrawerActionFromJson = C67631qh.f270507a.fromJson(reader, customScalarAdapters);
        } else {
            tripsOpenMoveTripItemDrawerActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUnsaveItemFromTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUnsaveItemFromTripActionFromJson = C67719to.f270792a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUnsaveItemFromTripActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsCancellationAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsCancellationActionFromJson = C67860z3.f271308a.fromJson(reader, customScalarAdapters);
        } else {
            tripsCancellationActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveItemToTripAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSaveItemToTripActionFromJson = C67361gl.f269589a.fromJson(reader, customScalarAdapters);
        }
        return new TripsDialogButtonAction(strFromJson, tripsActionFieldsFromJson, tripsCancelCarActionFromJson, tripsCancelInsuranceActionFromJson, tripsCancelActivityActionFromJson, tripsCancelAssuranceActionFromJson, tripsDeleteTripActionFromJson, tripsOpenMoveTripItemDrawerActionFromJson, tripsUnsaveItemFromTripActionFromJson, tripsCancellationActionFromJson, tripsSaveItemToTripActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsDialogButtonAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        C67398i2.f269723a.toJson(writer, customScalarAdapters, value.getTripsActionFields());
        if (value.getTripsCancelCarAction() != null) {
            C67671s3.f270645a.toJson(writer, customScalarAdapters, value.getTripsCancelCarAction());
        }
        if (value.getTripsCancelInsuranceAction() != null) {
            C67752v3.f270998a.toJson(writer, customScalarAdapters, value.getTripsCancelInsuranceAction());
        }
        if (value.getTripsCancelActivityAction() != null) {
            C67509m3.f270089a.toJson(writer, customScalarAdapters, value.getTripsCancelActivityAction());
        }
        if (value.getTripsCancelAssuranceAction() != null) {
            C67590p3.f270316a.toJson(writer, customScalarAdapters, value.getTripsCancelAssuranceAction());
        }
        if (value.getTripsDeleteTripAction() != null) {
            C67649r8.f270572a.toJson(writer, customScalarAdapters, value.getTripsDeleteTripAction());
        }
        if (value.getTripsOpenMoveTripItemDrawerAction() != null) {
            C67631qh.f270507a.toJson(writer, customScalarAdapters, value.getTripsOpenMoveTripItemDrawerAction());
        }
        if (value.getTripsUnsaveItemFromTripAction() != null) {
            C67719to.f270792a.toJson(writer, customScalarAdapters, value.getTripsUnsaveItemFromTripAction());
        }
        if (value.getTripsCancellationAction() != null) {
            C67860z3.f271308a.toJson(writer, customScalarAdapters, value.getTripsCancellationAction());
        }
        if (value.getTripsSaveItemToTripAction() != null) {
            C67361gl.f269589a.toJson(writer, customScalarAdapters, value.getTripsSaveItemToTripAction());
        }
    }
}
