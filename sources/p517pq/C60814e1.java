package p517pq;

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
import p517pq.JourneySummaryLoadedFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: JourneySummaryLoadedFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpq/e1;", "Lma/a;", "Lpq/c1$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpq/c1$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpq/c1$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq.e1 */
/* loaded from: classes14.dex */
public final class C60814e1 implements InterfaceC46460a<JourneySummaryLoadedFragment.FlightsSelectedJourneyDetail> {

    /* renamed from: a */
    @NotNull
    public static final C60814e1 f242112a = new C60814e1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "egcsDisplayAnalytics", "onViewedAnalyticsList");

    /* renamed from: c */
    public static final int f242114c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JourneySummaryLoadedFragment.FlightsSelectedJourneyDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        FlightsStandardFareFragment flightsStandardFareFragmentM190098a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsBargainFareFragment flightsBargainFareFragmentM190090a = null;
        String strFromJson = null;
        List listFromJson = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C60811d1.f242076a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60823h1.f242139a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsStandardFareSelectedJourneyDetailsWithoutFareInformation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsStandardFareFragmentM190098a = C60834l0.f242175a.fromJson(reader, customScalarAdapters);
        } else {
            flightsStandardFareFragmentM190098a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsBargainFareSelectedJourneyDetails"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsBargainFareFragmentM190090a = C60830k.f242163a.fromJson(reader, customScalarAdapters);
        }
        FlightsBargainFareFragment flightsBargainFareFragment = flightsBargainFareFragmentM190090a;
        if (listFromJson != null) {
            return new JourneySummaryLoadedFragment.FlightsSelectedJourneyDetail(strFromJson, listFromJson, list, flightsStandardFareFragmentM190098a, flightsBargainFareFragment);
        }
        C46471f.m146418a(reader, "egcsDisplayAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull JourneySummaryLoadedFragment.FlightsSelectedJourneyDetail value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C60811d1.f242076a, true)).toJson(writer, customScalarAdapters, value.m190006a());
        writer.mo193593r0("onViewedAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60823h1.f242139a, true))).toJson(writer, customScalarAdapters, value.m190009d());
        if (value.getFlightsStandardFareFragment() != null) {
            C60834l0.f242175a.toJson(writer, customScalarAdapters, value.getFlightsStandardFareFragment());
        }
        if (value.getFlightsBargainFareFragment() != null) {
            C60830k.f242163a.toJson(writer, customScalarAdapters, value.getFlightsBargainFareFragment());
        }
    }
}
