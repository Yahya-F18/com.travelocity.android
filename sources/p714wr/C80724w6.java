package p714wr;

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
import p415lq.C44641eb;
import p415lq.C44648ei;
import p415lq.C44758k9;
import p415lq.FlightsJourneyDetailsInformation;
import p415lq.FlightsMessagingCard;
import p415lq.TextWrapper;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailsAndFaresSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/w6;", "Lma/a;", "Lwr/v6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/v6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/v6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.w6 */
/* loaded from: classes14.dex */
public final class C80724w6 implements InterfaceC46460a<FlightsDetailsAndFaresSection> {

    /* renamed from: a */
    @NotNull
    public static final C80724w6 f333634a = new C80724w6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailsAndFaresSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        FlightsMessagingCard flightsMessagingCardFromJson;
        FlightsJourneyDetailsInformation flightsJourneyDetailsInformationFromJson;
        FlightsJourneyHeaderInformation flightsJourneyHeaderInformationFromJson;
        FlightsJourneyWithDetails flightsJourneyWithDetailsFromJson;
        FlightsFaresInformation flightsFaresInformationFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TextWrapper textWrapperFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsMessagingCardFromJson = C44641eb.f179377a.fromJson(reader, customScalarAdapters);
        } else {
            flightsMessagingCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146444b(C46487n.m146453k("FlightsJourneyDetailsInformation"), C46487n.m146451i(C46487n.m146454l("hideDetailsExpando"))), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsJourneyDetailsInformationFromJson = C44758k9.f179836a.fromJson(reader, customScalarAdapters);
        } else {
            flightsJourneyDetailsInformationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsJourneyHeaderInformation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsJourneyHeaderInformationFromJson = C80434i9.f332606a.fromJson(reader, customScalarAdapters);
        } else {
            flightsJourneyHeaderInformationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsJourneyWithDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsJourneyWithDetailsFromJson = C80351ea.f332272a.fromJson(reader, customScalarAdapters);
        } else {
            flightsJourneyWithDetailsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsFaresInformation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsFaresInformationFromJson = C80265a8.f331861a.fromJson(reader, customScalarAdapters);
        } else {
            flightsFaresInformationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TextWrapper"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            textWrapperFromJson = C44648ei.f179401a.fromJson(reader, customScalarAdapters);
        }
        return new FlightsDetailsAndFaresSection(strFromJson, flightsMessagingCardFromJson, flightsJourneyDetailsInformationFromJson, flightsJourneyHeaderInformationFromJson, flightsJourneyWithDetailsFromJson, flightsFaresInformationFromJson, textWrapperFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailsAndFaresSection value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getFlightsMessagingCard() != null) {
            C44641eb.f179377a.toJson(writer, customScalarAdapters, value.getFlightsMessagingCard());
        }
        if (value.getFlightsJourneyDetailsInformation() != null) {
            C44758k9.f179836a.toJson(writer, customScalarAdapters, value.getFlightsJourneyDetailsInformation());
        }
        if (value.getFlightsJourneyHeaderInformation() != null) {
            C80434i9.f332606a.toJson(writer, customScalarAdapters, value.getFlightsJourneyHeaderInformation());
        }
        if (value.getFlightsJourneyWithDetails() != null) {
            C80351ea.f332272a.toJson(writer, customScalarAdapters, value.getFlightsJourneyWithDetails());
        }
        if (value.getFlightsFaresInformation() != null) {
            C80265a8.f331861a.toJson(writer, customScalarAdapters, value.getFlightsFaresInformation());
        }
        if (value.getTextWrapper() != null) {
            C44648ei.f179401a.toJson(writer, customScalarAdapters, value.getTextWrapper());
        }
    }
}
