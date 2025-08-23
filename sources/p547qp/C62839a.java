package p547qp;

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
import p516pp.FlightsSeatAncillaryDetailsLoadedQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatAncillaryDetailsLoadedQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqp/a;", "Lma/a;", "Lpp/a$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpp/a$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpp/a$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qp.a */
/* loaded from: classes14.dex */
public final class C62839a implements InterfaceC46460a<FlightsSeatAncillaryDetailsLoadedQuery.Content> {

    /* renamed from: a */
    @NotNull
    public static final C62839a f250685a = new C62839a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("flightsJourneyPills", "journeySeatMapCabinSections", "legendButton", "onLoadAccessibilityMessage", "seatCellTravelerLabel", "travelerTabs");

    /* renamed from: c */
    public static final int f250687c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatAncillaryDetailsLoadedQuery.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        List listFromJson2 = null;
        FlightsSeatAncillaryDetailsLoadedQuery.LegendButton legendButton = null;
        String strFromJson = null;
        List list = null;
        FlightsSeatAncillaryDetailsLoadedQuery.TravelerTabs travelerTabs = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C62849f.f250713a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C62853h.f250725a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                legendButton = (FlightsSeatAncillaryDetailsLoadedQuery.LegendButton) C46463b.m146339c(C62855i.f250729a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                travelerTabs = (FlightsSeatAncillaryDetailsLoadedQuery.TravelerTabs) C46463b.m146338b(C46463b.m146339c(C62862p.f250750a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "flightsJourneyPills");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "journeySeatMapCabinSections");
            throw new KotlinNothingValueException();
        }
        if (legendButton == null) {
            C46471f.m146418a(reader, "legendButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new FlightsSeatAncillaryDetailsLoadedQuery.Content(listFromJson, listFromJson2, legendButton, strFromJson, list, travelerTabs);
        }
        C46471f.m146418a(reader, "onLoadAccessibilityMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatAncillaryDetailsLoadedQuery.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flightsJourneyPills");
        C46463b.m146337a(C46463b.m146339c(C62849f.f250713a, true)).toJson(writer, customScalarAdapters, value.m189727a());
        writer.mo193593r0("journeySeatMapCabinSections");
        C46463b.m146337a(C46463b.m146339c(C62853h.f250725a, true)).toJson(writer, customScalarAdapters, value.m189728b());
        writer.mo193593r0("legendButton");
        C46463b.m146339c(C62855i.f250729a, true).toJson(writer, customScalarAdapters, value.getLegendButton());
        writer.mo193593r0("onLoadAccessibilityMessage");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOnLoadAccessibilityMessage());
        writer.mo193593r0("seatCellTravelerLabel");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m189731e());
        writer.mo193593r0("travelerTabs");
        C46463b.m146338b(C46463b.m146339c(C62862p.f250750a, true)).toJson(writer, customScalarAdapters, value.getTravelerTabs());
    }
}
