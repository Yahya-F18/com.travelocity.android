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
import s30.TripsOpenSaveToTripDrawerAction;

/* compiled from: TripsOpenSaveToTripDrawerActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/vh;", "Lma/a;", "Ls30/uh$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/uh$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/uh$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.vh */
/* loaded from: classes16.dex */
public final class C67766vh implements InterfaceC46460a<TripsOpenSaveToTripDrawerAction.Attributes> {

    /* renamed from: a */
    @NotNull
    public static final C67766vh f271049a = new C67766vh();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsOpenSaveToTripDrawerAction.Attributes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsOpenSaveToTripDrawerAction.OnTripsSaveActivityAttributes onTripsSaveActivityAttributesFromJson;
        TripsOpenSaveToTripDrawerAction.OnTripsSaveStayAttributes onTripsSaveStayAttributesM210910a;
        TripsOpenSaveToTripDrawerAction.OnTripsSaveFlightSearchAttributes onTripsSaveFlightSearchAttributesFromJson;
        TripsSaveCarOfferAttributes tripsSaveCarOfferAttributesM212763a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsSavePackageAttributes tripsSavePackageAttributesFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveActivityAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onTripsSaveActivityAttributesFromJson = C67219bi.f269014a.fromJson(reader, customScalarAdapters);
        } else {
            onTripsSaveActivityAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveStayAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onTripsSaveStayAttributesM210910a = C67275di.f269200a.fromJson(reader, customScalarAdapters);
        } else {
            onTripsSaveStayAttributesM210910a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveFlightSearchAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onTripsSaveFlightSearchAttributesFromJson = C67247ci.f269072a.fromJson(reader, customScalarAdapters);
        } else {
            onTripsSaveFlightSearchAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveCarOfferAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSaveCarOfferAttributesM212763a = C67768vj.f271053a.fromJson(reader, customScalarAdapters);
        } else {
            tripsSaveCarOfferAttributesM212763a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSavePackageAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsSavePackageAttributesFromJson = C67500ll.f270065a.fromJson(reader, customScalarAdapters);
        }
        return new TripsOpenSaveToTripDrawerAction.Attributes(strFromJson, onTripsSaveActivityAttributesFromJson, onTripsSaveStayAttributesM210910a, onTripsSaveFlightSearchAttributesFromJson, tripsSaveCarOfferAttributesM212763a, tripsSavePackageAttributesFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsOpenSaveToTripDrawerAction.Attributes value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnTripsSaveActivityAttributes() != null) {
            C67219bi.f269014a.toJson(writer, customScalarAdapters, value.getOnTripsSaveActivityAttributes());
        }
        if (value.getOnTripsSaveStayAttributes() != null) {
            C67275di.f269200a.toJson(writer, customScalarAdapters, value.getOnTripsSaveStayAttributes());
        }
        if (value.getOnTripsSaveFlightSearchAttributes() != null) {
            C67247ci.f269072a.toJson(writer, customScalarAdapters, value.getOnTripsSaveFlightSearchAttributes());
        }
        if (value.getTripsSaveCarOfferAttributes() != null) {
            C67768vj.f271053a.toJson(writer, customScalarAdapters, value.getTripsSaveCarOfferAttributes());
        }
        if (value.getTripsSavePackageAttributes() != null) {
            C67500ll.f270065a.toJson(writer, customScalarAdapters, value.getTripsSavePackageAttributes());
        }
    }
}
