package p547qp;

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
import md0.oc1;
import nd0.C54033bf;
import org.jetbrains.annotations.NotNull;
import p516pp.FlightsSeatAncillaryDetailsLoadedQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatAncillaryDetailsLoadedQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqp/j;", "Lma/a;", "Lpp/a$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpp/a$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpp/a$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qp.j */
/* loaded from: classes14.dex */
public final class C62856j implements InterfaceC46460a<FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded> {

    /* renamed from: a */
    @NotNull
    public static final C62856j f250732a = new C62856j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("content", "egcsDisplayAnalytics", "errorIdentifier", "errorMessage", "footer", "seatAccessibilityMessages", "seatSelectionToastMessages", "offerIdentifier");

    /* renamed from: c */
    public static final int f250734c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsSeatAncillaryDetailsLoadedQuery.Content content = null;
        List listFromJson = null;
        oc1 oc1Var = null;
        FlightsSeatAncillaryDetailsLoadedQuery.ErrorMessage errorMessage = null;
        FlightsSeatAncillaryDetailsLoadedQuery.Footer footer = null;
        FlightsSeatAncillaryDetailsLoadedQuery.SeatAccessibilityMessages seatAccessibilityMessages = null;
        FlightsSeatAncillaryDetailsLoadedQuery.SeatSelectionToastMessages seatSelectionToastMessages = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    content = (FlightsSeatAncillaryDetailsLoadedQuery.Content) C46463b.m146340d(C62839a.f250685a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C62843c.f250695a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    oc1Var = (oc1) C46463b.m146338b(C54033bf.f216421a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    errorMessage = (FlightsSeatAncillaryDetailsLoadedQuery.ErrorMessage) C46463b.m146338b(C46463b.m146339c(C62845d.f250701a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    footer = (FlightsSeatAncillaryDetailsLoadedQuery.Footer) C46463b.m146339c(C62851g.f250719a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    seatAccessibilityMessages = (FlightsSeatAncillaryDetailsLoadedQuery.SeatAccessibilityMessages) C46463b.m146339c(C62857k.f250735a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    seatSelectionToastMessages = (FlightsSeatAncillaryDetailsLoadedQuery.SeatSelectionToastMessages) C46463b.m146338b(C46463b.m146340d(C62860n.f250744a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (content == null) {
                        C46471f.m146418a(reader, "content");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "egcsDisplayAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (footer == null) {
                        C46471f.m146418a(reader, "footer");
                        throw new KotlinNothingValueException();
                    }
                    if (seatAccessibilityMessages != null) {
                        return new FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded(content, listFromJson, oc1Var, errorMessage, footer, seatAccessibilityMessages, seatSelectionToastMessages, strFromJson);
                    }
                    C46471f.m146418a(reader, "seatAccessibilityMessages");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatAncillaryDetailsLoadedQuery.OnFlightsSeatDetailsLoaded value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("content");
        C46463b.m146340d(C62839a.f250685a, false, 1, null).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C62843c.f250695a, true)).toJson(writer, customScalarAdapters, value.m189749b());
        writer.mo193593r0("errorIdentifier");
        C46463b.m146338b(C54033bf.f216421a).toJson(writer, customScalarAdapters, value.getErrorIdentifier());
        writer.mo193593r0("errorMessage");
        C46463b.m146338b(C46463b.m146339c(C62845d.f250701a, true)).toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("footer");
        C46463b.m146339c(C62851g.f250719a, true).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("seatAccessibilityMessages");
        C46463b.m146339c(C62857k.f250735a, true).toJson(writer, customScalarAdapters, value.getSeatAccessibilityMessages());
        writer.mo193593r0("seatSelectionToastMessages");
        C46463b.m146338b(C46463b.m146340d(C62860n.f250744a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSeatSelectionToastMessages());
        writer.mo193593r0("offerIdentifier");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getOfferIdentifier());
    }
}
