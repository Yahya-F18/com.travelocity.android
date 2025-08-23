package p517pq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p517pq.FlightsStandardFareFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsStandardFareFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpq/l0;", "Lma/a;", "Lpq/e0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpq/e0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpq/e0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq.l0 */
/* loaded from: classes14.dex */
public final class C60834l0 implements InterfaceC46460a<FlightsStandardFareFragment> {

    /* renamed from: a */
    @NotNull
    public static final C60834l0 f242175a = new C60834l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badges", "changeFlight", "changeFlightDialog", "flightsDetailsAndFaresError", "flightsJourneyInformation", "flightsJourneyPolicies", "journeyHighlights", "onViewedAnalyticsList");

    /* renamed from: c */
    public static final int f242177c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardFareFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        FlightsStandardFareFragment.ChangeFlight changeFlight = null;
        FlightsStandardFareFragment.ChangeFlightDialog changeFlightDialog = null;
        FlightsStandardFareFragment.FlightsDetailsAndFaresError flightsDetailsAndFaresError = null;
        FlightsStandardFareFragment.FlightsJourneyInformation flightsJourneyInformation = null;
        FlightsStandardFareFragment.FlightsJourneyPolicies flightsJourneyPolicies = null;
        List listFromJson = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60816f0.f242118a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    changeFlight = (FlightsStandardFareFragment.ChangeFlight) C46463b.m146339c(C60819g0.f242127a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    changeFlightDialog = (FlightsStandardFareFragment.ChangeFlightDialog) C46463b.m146338b(C46463b.m146339c(C60822h0.f242136a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    flightsDetailsAndFaresError = (FlightsStandardFareFragment.FlightsDetailsAndFaresError) C46463b.m146338b(C46463b.m146339c(C60825i0.f242148a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    flightsJourneyInformation = (FlightsStandardFareFragment.FlightsJourneyInformation) C46463b.m146338b(C46463b.m146339c(C60828j0.f242157a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    flightsJourneyPolicies = (FlightsStandardFareFragment.FlightsJourneyPolicies) C46463b.m146338b(C46463b.m146339c(C60831k0.f242166a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C60836m0.f242181a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60838n0.f242187a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (changeFlight == null) {
                        C46471f.m146418a(reader, "changeFlight");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new FlightsStandardFareFragment(list, changeFlight, changeFlightDialog, flightsDetailsAndFaresError, flightsJourneyInformation, flightsJourneyPolicies, listFromJson, list2);
                    }
                    C46471f.m146418a(reader, "journeyHighlights");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardFareFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60816f0.f242118a, true))).toJson(writer, customScalarAdapters, value.m190029a());
        writer.mo193593r0("changeFlight");
        C46463b.m146339c(C60819g0.f242127a, true).toJson(writer, customScalarAdapters, value.getChangeFlight());
        writer.mo193593r0("changeFlightDialog");
        C46463b.m146338b(C46463b.m146339c(C60822h0.f242136a, true)).toJson(writer, customScalarAdapters, value.getChangeFlightDialog());
        writer.mo193593r0("flightsDetailsAndFaresError");
        C46463b.m146338b(C46463b.m146339c(C60825i0.f242148a, true)).toJson(writer, customScalarAdapters, value.getFlightsDetailsAndFaresError());
        writer.mo193593r0("flightsJourneyInformation");
        C46463b.m146338b(C46463b.m146339c(C60828j0.f242157a, true)).toJson(writer, customScalarAdapters, value.getFlightsJourneyInformation());
        writer.mo193593r0("flightsJourneyPolicies");
        C46463b.m146338b(C46463b.m146339c(C60831k0.f242166a, true)).toJson(writer, customScalarAdapters, value.getFlightsJourneyPolicies());
        writer.mo193593r0("journeyHighlights");
        C46463b.m146337a(C46463b.m146339c(C60836m0.f242181a, true)).toJson(writer, customScalarAdapters, value.m190035g());
        writer.mo193593r0("onViewedAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C60838n0.f242187a, true))).toJson(writer, customScalarAdapters, value.m190036h());
    }
}
