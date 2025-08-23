package p745xm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationTripCostEstimatorQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationTripCostEstimatorQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/f2;", "Lma/a;", "Lwm/j$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/j$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/j$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.f2 */
/* loaded from: classes14.dex */
public final class C83262f2 implements InterfaceC46460a<DestinationTripCostEstimatorQuery.TripCostEstimator> {

    /* renamed from: a */
    @NotNull
    public static final C83262f2 f343542a = new C83262f2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analyticsPayload", "heading", "subHeading", "costEstimates", "estimateDisplaySection", "sourceTypeahead", "destinationTypeahead", "durationTextInput", "numDaysStepInput", "numRoomsStepInput", "numTravelersStepInput", "estimatorCTASection", "estimatorSheet", "serverSideErrorDialog");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0025. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationTripCostEstimatorQuery.TripCostEstimator fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        DestinationTripCostEstimatorQuery.ServerSideErrorDialog serverSideErrorDialog;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String str3 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        DestinationTripCostEstimatorQuery.CostEstimates costEstimates = null;
        DestinationTripCostEstimatorQuery.EstimateDisplaySection estimateDisplaySection = null;
        DestinationTripCostEstimatorQuery.SourceTypeahead sourceTypeahead = null;
        DestinationTripCostEstimatorQuery.DestinationTypeahead destinationTypeahead = null;
        DestinationTripCostEstimatorQuery.DurationTextInput durationTextInput = null;
        DestinationTripCostEstimatorQuery.NumDaysStepInput numDaysStepInput = null;
        DestinationTripCostEstimatorQuery.NumRoomsStepInput numRoomsStepInput = null;
        DestinationTripCostEstimatorQuery.NumTravelersStepInput numTravelersStepInput = null;
        DestinationTripCostEstimatorQuery.EstimatorCTASection estimatorCTASection = null;
        DestinationTripCostEstimatorQuery.EstimatorSheet estimatorSheet = null;
        DestinationTripCostEstimatorQuery.ServerSideErrorDialog serverSideErrorDialog2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str3 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    strFromJson = strFromJson;
                case 1:
                    serverSideErrorDialog = serverSideErrorDialog2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 2:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 3:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    costEstimates = (DestinationTripCostEstimatorQuery.CostEstimates) C46463b.m146338b(C46463b.m146339c(C83351t1.f343771a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 4:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    estimateDisplaySection = (DestinationTripCostEstimatorQuery.EstimateDisplaySection) C46463b.m146338b(C46463b.m146339c(C83375x1.f343833a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 5:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    sourceTypeahead = (DestinationTripCostEstimatorQuery.SourceTypeahead) C46463b.m146338b(C46463b.m146339c(C83255e2.f343525a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 6:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    destinationTypeahead = (DestinationTripCostEstimatorQuery.DestinationTypeahead) C46463b.m146338b(C46463b.m146339c(C83363v1.f343803a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 7:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    durationTextInput = (DestinationTripCostEstimatorQuery.DurationTextInput) C46463b.m146338b(C46463b.m146339c(C83369w1.f343819a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 8:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    numDaysStepInput = (DestinationTripCostEstimatorQuery.NumDaysStepInput) C46463b.m146338b(C46463b.m146339c(C83227a2.f343457a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 9:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    numRoomsStepInput = (DestinationTripCostEstimatorQuery.NumRoomsStepInput) C46463b.m146338b(C46463b.m146339c(C83234b2.f343474a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 10:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    numTravelersStepInput = (DestinationTripCostEstimatorQuery.NumTravelersStepInput) C46463b.m146338b(C46463b.m146339c(C83241c2.f343492a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 11:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    estimatorCTASection = (DestinationTripCostEstimatorQuery.EstimatorCTASection) C46463b.m146338b(C46463b.m146339c(C83381y1.f343846a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 12:
                    str = strFromJson;
                    serverSideErrorDialog = serverSideErrorDialog2;
                    str2 = str3;
                    estimatorSheet = (DestinationTripCostEstimatorQuery.EstimatorSheet) C46463b.m146338b(C46463b.m146339c(C83387z1.f343863a, true)).fromJson(reader, customScalarAdapters);
                    str3 = str2;
                    strFromJson = str;
                    serverSideErrorDialog2 = serverSideErrorDialog;
                case 13:
                    str3 = str3;
                    strFromJson = strFromJson;
                    serverSideErrorDialog2 = (DestinationTripCostEstimatorQuery.ServerSideErrorDialog) C46463b.m146338b(C46463b.m146340d(C83248d2.f343508a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            return new DestinationTripCostEstimatorQuery.TripCostEstimator(str3, strFromJson, strFromJson2, costEstimates, estimateDisplaySection, sourceTypeahead, destinationTypeahead, durationTextInput, numDaysStepInput, numRoomsStepInput, numTravelersStepInput, estimatorCTASection, estimatorSheet, serverSideErrorDialog2);
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationTripCostEstimatorQuery.TripCostEstimator value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analyticsPayload");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getAnalyticsPayload());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subHeading");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubHeading());
        writer.mo193593r0("costEstimates");
        C46463b.m146338b(C46463b.m146339c(C83351t1.f343771a, true)).toJson(writer, customScalarAdapters, value.getCostEstimates());
        writer.mo193593r0("estimateDisplaySection");
        C46463b.m146338b(C46463b.m146339c(C83375x1.f343833a, true)).toJson(writer, customScalarAdapters, value.getEstimateDisplaySection());
        writer.mo193593r0("sourceTypeahead");
        C46463b.m146338b(C46463b.m146339c(C83255e2.f343525a, true)).toJson(writer, customScalarAdapters, value.getSourceTypeahead());
        writer.mo193593r0("destinationTypeahead");
        C46463b.m146338b(C46463b.m146339c(C83363v1.f343803a, true)).toJson(writer, customScalarAdapters, value.getDestinationTypeahead());
        writer.mo193593r0("durationTextInput");
        C46463b.m146338b(C46463b.m146339c(C83369w1.f343819a, true)).toJson(writer, customScalarAdapters, value.getDurationTextInput());
        writer.mo193593r0("numDaysStepInput");
        C46463b.m146338b(C46463b.m146339c(C83227a2.f343457a, true)).toJson(writer, customScalarAdapters, value.getNumDaysStepInput());
        writer.mo193593r0("numRoomsStepInput");
        C46463b.m146338b(C46463b.m146339c(C83234b2.f343474a, true)).toJson(writer, customScalarAdapters, value.getNumRoomsStepInput());
        writer.mo193593r0("numTravelersStepInput");
        C46463b.m146338b(C46463b.m146339c(C83241c2.f343492a, true)).toJson(writer, customScalarAdapters, value.getNumTravelersStepInput());
        writer.mo193593r0("estimatorCTASection");
        C46463b.m146338b(C46463b.m146339c(C83381y1.f343846a, true)).toJson(writer, customScalarAdapters, value.getEstimatorCTASection());
        writer.mo193593r0("estimatorSheet");
        C46463b.m146338b(C46463b.m146339c(C83387z1.f343863a, true)).toJson(writer, customScalarAdapters, value.getEstimatorSheet());
        writer.mo193593r0("serverSideErrorDialog");
        C46463b.m146338b(C46463b.m146340d(C83248d2.f343508a, false, 1, null)).toJson(writer, customScalarAdapters, value.getServerSideErrorDialog());
    }
}
