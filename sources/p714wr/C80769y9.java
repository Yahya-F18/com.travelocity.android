package p714wr;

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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsJourneySummaryJourneyInformationFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneySummaryJourneyInformationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/y9;", "Lma/a;", "Lwr/t9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/t9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/t9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.y9 */
/* loaded from: classes14.dex */
public final class C80769y9 implements InterfaceC46460a<FlightsJourneySummaryJourneyInformationFragment> {

    /* renamed from: a */
    @NotNull
    public static final C80769y9 f333791a = new C80769y9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayAnalytics", "badges", "details", "flightJourneyDetails", "link");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneySummaryJourneyInformationFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        FlightsJourneySummaryJourneyInformationFragment.Details details = null;
        FlightsJourneySummaryJourneyInformationFragment.FlightJourneyDetails flightJourneyDetails = null;
        FlightsJourneySummaryJourneyInformationFragment.Link link = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80727w9.f333658a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80685u9.f333498a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                details = (FlightsJourneySummaryJourneyInformationFragment.Details) C46463b.m146338b(C46463b.m146339c(C80706v9.f333579a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                flightJourneyDetails = (FlightsJourneySummaryJourneyInformationFragment.FlightJourneyDetails) C46463b.m146339c(C80748x9.f333732a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                link = (FlightsJourneySummaryJourneyInformationFragment.Link) C46463b.m146338b(C46463b.m146339c(C80790z9.f333872a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (flightJourneyDetails != null) {
            return new FlightsJourneySummaryJourneyInformationFragment(list, list2, details, flightJourneyDetails, link);
        }
        C46471f.m146418a(reader, "flightJourneyDetails");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneySummaryJourneyInformationFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80727w9.f333658a, true))).toJson(writer, customScalarAdapters, value.m255162c());
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80685u9.f333498a, true))).toJson(writer, customScalarAdapters, value.m255160a());
        writer.mo193593r0("details");
        C46463b.m146338b(C46463b.m146339c(C80706v9.f333579a, true)).toJson(writer, customScalarAdapters, value.getDetails());
        writer.mo193593r0("flightJourneyDetails");
        C46463b.m146339c(C80748x9.f333732a, true).toJson(writer, customScalarAdapters, value.getFlightJourneyDetails());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146339c(C80790z9.f333872a, true)).toJson(writer, customScalarAdapters, value.getLink());
    }
}
