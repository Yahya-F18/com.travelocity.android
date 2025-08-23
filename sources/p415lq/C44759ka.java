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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySearchCriteria;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneySearchCriteriaImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/ka;", "Lma/a;", "Llq/aa;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/aa;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/aa;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.ka */
/* loaded from: classes14.dex */
public final class C44759ka implements InterfaceC46460a<FlightsJourneySearchCriteria> {

    /* renamed from: a */
    @NotNull
    public static final C44759ka f179838a = new C44759ka();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("flightsSearchContext", "previousFlightSelections", "journeyCriteria", "searchPreferences", "travelerDetails");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneySearchCriteria fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext = null;
        List list = null;
        List listFromJson = null;
        FlightsJourneySearchCriteria.SearchPreferences searchPreferences = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                flightsSearchContext = (FlightsJourneySearchCriteria.FlightsSearchContext) C46463b.m146340d(C44779la.f179906a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C44819na.f180045a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C44799ma.f179991a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                searchPreferences = (FlightsJourneySearchCriteria.SearchPreferences) C46463b.m146338b(C46463b.m146340d(C44838oa.f180138a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146340d(C44857pa.f180227a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (flightsSearchContext == null) {
            C46471f.m146418a(reader, "flightsSearchContext");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "journeyCriteria");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new FlightsJourneySearchCriteria(flightsSearchContext, list, listFromJson, searchPreferences, listFromJson2);
        }
        C46471f.m146418a(reader, "travelerDetails");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneySearchCriteria value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flightsSearchContext");
        C46463b.m146340d(C44779la.f179906a, false, 1, null).toJson(writer, customScalarAdapters, value.getFlightsSearchContext());
        writer.mo193593r0("previousFlightSelections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C44819na.f180045a, false, 1, null))).toJson(writer, customScalarAdapters, value.m140243c());
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C44799ma.f179991a, false, 1, null)).toJson(writer, customScalarAdapters, value.m140242b());
        writer.mo193593r0("searchPreferences");
        C46463b.m146338b(C46463b.m146340d(C44838oa.f180138a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSearchPreferences());
        writer.mo193593r0("travelerDetails");
        C46463b.m146337a(C46463b.m146340d(C44857pa.f180227a, false, 1, null)).toJson(writer, customScalarAdapters, value.m140245e());
    }
}
