package p820zr;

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
import md0.gb1;
import nd0.C54768ve;
import org.jetbrains.annotations.NotNull;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidSeatMapDetailsLoadedQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzr/q;", "Lma/a;", "Lyr/b$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lyr/b$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lyr/b$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zr.q */
/* loaded from: classes14.dex */
public final class C88441q implements InterfaceC46460a<AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded> {

    /* renamed from: a */
    @NotNull
    public static final C88441q f366086a = new C88441q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("offerIdentifier", "flightsExperience", "content", "flightsAncillaryDialog", "seatSelectionToastMessages", "footer", "__typename");

    /* renamed from: c */
    public static final int f366088c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        gb1 gb1VarFromJson = null;
        AndroidSeatMapDetailsLoadedQuery.Content content = null;
        AndroidSeatMapDetailsLoadedQuery.FlightsAncillaryDialog flightsAncillaryDialog = null;
        AndroidSeatMapDetailsLoadedQuery.SeatSelectionToastMessages seatSelectionToastMessages = null;
        AndroidSeatMapDetailsLoadedQuery.Footer footer = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    gb1VarFromJson = C54768ve.f217168a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    content = (AndroidSeatMapDetailsLoadedQuery.Content) C46463b.m146340d(C88422e.f366031a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    flightsAncillaryDialog = (AndroidSeatMapDetailsLoadedQuery.FlightsAncillaryDialog) C46463b.m146339c(C88430i.f366055a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    seatSelectionToastMessages = (AndroidSeatMapDetailsLoadedQuery.SeatSelectionToastMessages) C46463b.m146338b(C46463b.m146339c(C88446v.f366101a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    footer = (AndroidSeatMapDetailsLoadedQuery.Footer) C46463b.m146339c(C88432j.f366061a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (gb1VarFromJson == null) {
                        C46471f.m146418a(reader, "flightsExperience");
                        throw new KotlinNothingValueException();
                    }
                    if (content == null) {
                        C46471f.m146418a(reader, "content");
                        throw new KotlinNothingValueException();
                    }
                    if (flightsAncillaryDialog == null) {
                        C46471f.m146418a(reader, "flightsAncillaryDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (footer == null) {
                        C46471f.m146418a(reader, "footer");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded(strFromJson, gb1VarFromJson, content, flightsAncillaryDialog, seatSelectionToastMessages, footer, strFromJson2);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("offerIdentifier");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getOfferIdentifier());
        writer.mo193593r0("flightsExperience");
        C54768ve.f217168a.toJson(writer, customScalarAdapters, value.getFlightsExperience());
        writer.mo193593r0("content");
        C46463b.m146340d(C88422e.f366031a, false, 1, null).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("flightsAncillaryDialog");
        C46463b.m146339c(C88430i.f366055a, true).toJson(writer, customScalarAdapters, value.getFlightsAncillaryDialog());
        writer.mo193593r0("seatSelectionToastMessages");
        C46463b.m146338b(C46463b.m146339c(C88446v.f366101a, true)).toJson(writer, customScalarAdapters, value.getSeatSelectionToastMessages());
        writer.mo193593r0("footer");
        C46463b.m146339c(C88432j.f366061a, true).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
