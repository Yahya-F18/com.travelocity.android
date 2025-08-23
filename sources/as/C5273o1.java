package as;

import as.FlightsJourneySeatContentFragment;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneySeatContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/o1;", "Lma/a;", "Las/j1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/j1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/j1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.o1 */
/* loaded from: classes14.dex */
public final class C5273o1 implements InterfaceC46460a<FlightsJourneySeatContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C5273o1 f28646a = new C5273o1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("seatMapGridDetails", "cabinToastMessages", "seatSelectionMessages", "displayAnalytics", "seatsConfirmedDetails", "__typename", "egcsDisplayAnalytics");

    /* renamed from: c */
    public static final int f28648c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneySeatContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsJourneySeatContentFragment.SeatMapGridDetails seatMapGridDetails = null;
        FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages = null;
        FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages = null;
        List listFromJson = null;
        List list = null;
        String strFromJson = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    seatMapGridDetails = (FlightsJourneySeatContentFragment.SeatMapGridDetails) C46463b.m146339c(C5280p1.f28677a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    cabinToastMessages = (FlightsJourneySeatContentFragment.CabinToastMessages) C46463b.m146338b(C46463b.m146340d(C5243k1.f28523a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    seatSelectionMessages = (FlightsJourneySeatContentFragment.SeatSelectionMessages) C46463b.m146340d(C5294r1.f28722a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C5259m1.f28593a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C5308t1.f28810a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C5266n1.f28614a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (seatMapGridDetails == null) {
                        C46471f.m146418a(reader, "seatMapGridDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (seatSelectionMessages == null) {
                        C46471f.m146418a(reader, "seatSelectionMessages");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "displayAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new FlightsJourneySeatContentFragment(seatMapGridDetails, cabinToastMessages, seatSelectionMessages, listFromJson, list, strFromJson, listFromJson2);
                    }
                    C46471f.m146418a(reader, "egcsDisplayAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneySeatContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("seatMapGridDetails");
        C46463b.m146339c(C5280p1.f28677a, true).toJson(writer, customScalarAdapters, value.getSeatMapGridDetails());
        writer.mo193593r0("cabinToastMessages");
        C46463b.m146338b(C46463b.m146340d(C5243k1.f28523a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCabinToastMessages());
        writer.mo193593r0("seatSelectionMessages");
        C46463b.m146340d(C5294r1.f28722a, false, 1, null).toJson(writer, customScalarAdapters, value.getSeatSelectionMessages());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C5259m1.f28593a, true)).toJson(writer, customScalarAdapters, value.m24539b());
        writer.mo193593r0("seatsConfirmedDetails");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C5308t1.f28810a, true))).toJson(writer, customScalarAdapters, value.m24543f());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C5266n1.f28614a, true)).toJson(writer, customScalarAdapters, value.m24540c());
    }
}
