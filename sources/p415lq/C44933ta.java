package p415lq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySummary;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneySummaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/ta;", "Lma/a;", "Llq/qa;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/qa;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/qa;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.ta */
/* loaded from: classes14.dex */
public final class C44933ta implements InterfaceC46460a<FlightsJourneySummary> {

    /* renamed from: a */
    @NotNull
    public static final C44933ta f180571a = new C44933ta();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "heading", "basicFlightDetails", "differentDayArrival");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneySummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsJourneySummary.OnFlightsBargainJourneySummary onFlightsBargainJourneySummaryFromJson = null;
        String strFromJson = null;
        FlightsJourneySummary.Heading heading = null;
        List listFromJson = null;
        FlightsJourneySummary.DifferentDayArrival differentDayArrival = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                heading = (FlightsJourneySummary.Heading) C46463b.m146339c(C44971va.f180722a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C44895ra.f180406a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                differentDayArrival = (FlightsJourneySummary.DifferentDayArrival) C46463b.m146338b(C46463b.m146339c(C44914sa.f180479a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsBargainJourneySummary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightsBargainJourneySummaryFromJson = C45009xa.f180832a.fromJson(reader, customScalarAdapters);
        }
        FlightsJourneySummary.OnFlightsBargainJourneySummary onFlightsBargainJourneySummary = onFlightsBargainJourneySummaryFromJson;
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new FlightsJourneySummary(strFromJson, heading, listFromJson, differentDayArrival, onFlightsBargainJourneySummary);
        }
        C46471f.m146418a(reader, "basicFlightDetails");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneySummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("heading");
        C46463b.m146339c(C44971va.f180722a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("basicFlightDetails");
        C46463b.m146337a(C46463b.m146339c(C44895ra.f180406a, true)).toJson(writer, customScalarAdapters, value.m141516a());
        writer.mo193593r0("differentDayArrival");
        C46463b.m146338b(C46463b.m146339c(C44914sa.f180479a, true)).toJson(writer, customScalarAdapters, value.getDifferentDayArrival());
        if (value.getOnFlightsBargainJourneySummary() != null) {
            C45009xa.f180832a.toJson(writer, customScalarAdapters, value.getOnFlightsBargainJourneySummary());
        }
    }
}
