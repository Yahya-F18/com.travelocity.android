package so;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: AndroidFlightsAncillarySummaryLoadingQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lso/m;", "Lma/a;", "Lro/b$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lro/b$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lro/b$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: so.m */
/* loaded from: classes14.dex */
public final class C69459m implements InterfaceC46460a<AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary> {

    /* renamed from: a */
    @NotNull
    public static final C69459m f278358a = new C69459m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("ancillarySummaryCard", "baggageDetails", "seatAncillaryDetails", "seatCellDetails");

    /* renamed from: c */
    public static final int f278360c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidFlightsAncillarySummaryLoadingQuery.AncillarySummaryCard ancillarySummaryCard = null;
        AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails baggageDetails = null;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails seatAncillaryDetails = null;
        AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails seatCellDetails = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                ancillarySummaryCard = (AndroidFlightsAncillarySummaryLoadingQuery.AncillarySummaryCard) C46463b.m146338b(C46463b.m146339c(C69435e.f278303a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                baggageDetails = (AndroidFlightsAncillarySummaryLoadingQuery.BaggageDetails) C46463b.m146338b(C46463b.m146339c(C69438f.f278309a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                seatAncillaryDetails = (AndroidFlightsAncillarySummaryLoadingQuery.SeatAncillaryDetails) C46463b.m146338b(C46463b.m146339c(C69477u.f278401a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary(ancillarySummaryCard, baggageDetails, seatAncillaryDetails, seatCellDetails);
                }
                seatCellDetails = (AndroidFlightsAncillarySummaryLoadingQuery.SeatCellDetails) C46463b.m146338b(C46463b.m146339c(C69479v.f278406a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidFlightsAncillarySummaryLoadingQuery.FlightsAncillary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("ancillarySummaryCard");
        C46463b.m146338b(C46463b.m146339c(C69435e.f278303a, true)).toJson(writer, customScalarAdapters, value.getAncillarySummaryCard());
        writer.mo193593r0("baggageDetails");
        C46463b.m146338b(C46463b.m146339c(C69438f.f278309a, true)).toJson(writer, customScalarAdapters, value.getBaggageDetails());
        writer.mo193593r0("seatAncillaryDetails");
        C46463b.m146338b(C46463b.m146339c(C69477u.f278401a, true)).toJson(writer, customScalarAdapters, value.getSeatAncillaryDetails());
        writer.mo193593r0("seatCellDetails");
        C46463b.m146338b(C46463b.m146339c(C69479v.f278406a, true)).toJson(writer, customScalarAdapters, value.getSeatCellDetails());
    }
}
