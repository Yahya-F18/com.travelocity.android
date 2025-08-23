package p582rp;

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
import p582rp.FlightsJourneySeatMapCabinSectionsSuccessFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsJourneySeatMapCabinSectionsSuccessFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrp/m;", "Lma/a;", "Lrp/g$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrp/g$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrp/g$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rp.m */
/* loaded from: classes14.dex */
public final class C65832m implements InterfaceC46460a<FlightsJourneySeatMapCabinSectionsSuccessFragment.JourneySeatContent> {

    /* renamed from: a */
    @NotNull
    public static final C65832m f264389a = new C65832m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cabinClass", "cabinToastMessages", "displayAnalytics", "seatMapGridDetails", "seatsConfirmedDetails", "egcsDisplayAnalytics");

    /* renamed from: c */
    public static final int f264391c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneySeatMapCabinSectionsSuccessFragment.JourneySeatContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsJourneySeatMapCabinSectionsSuccessFragment.CabinClass cabinClass = null;
        FlightsJourneySeatMapCabinSectionsSuccessFragment.CabinToastMessages cabinToastMessages = null;
        List listFromJson = null;
        FlightsJourneySeatMapCabinSectionsSuccessFragment.SeatMapGridDetails seatMapGridDetails = null;
        List list = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                cabinClass = (FlightsJourneySeatMapCabinSectionsSuccessFragment.CabinClass) C46463b.m146338b(C46463b.m146339c(C65822h.f264345a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                cabinToastMessages = (FlightsJourneySeatMapCabinSectionsSuccessFragment.CabinToastMessages) C46463b.m146338b(C46463b.m146339c(C65824i.f264351a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C65826j.f264357a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                seatMapGridDetails = (FlightsJourneySeatMapCabinSectionsSuccessFragment.SeatMapGridDetails) C46463b.m146339c(C65834n.f264395a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65836o.f264401a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C65828k.f264377a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "displayAnalytics");
            throw new KotlinNothingValueException();
        }
        if (seatMapGridDetails == null) {
            C46471f.m146418a(reader, "seatMapGridDetails");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new FlightsJourneySeatMapCabinSectionsSuccessFragment.JourneySeatContent(cabinClass, cabinToastMessages, listFromJson, seatMapGridDetails, list, listFromJson2);
        }
        C46471f.m146418a(reader, "egcsDisplayAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneySeatMapCabinSectionsSuccessFragment.JourneySeatContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cabinClass");
        C46463b.m146338b(C46463b.m146339c(C65822h.f264345a, true)).toJson(writer, customScalarAdapters, value.getCabinClass());
        writer.mo193593r0("cabinToastMessages");
        C46463b.m146338b(C46463b.m146339c(C65824i.f264351a, true)).toJson(writer, customScalarAdapters, value.getCabinToastMessages());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C65826j.f264357a, true)).toJson(writer, customScalarAdapters, value.m206618c());
        writer.mo193593r0("seatMapGridDetails");
        C46463b.m146339c(C65834n.f264395a, true).toJson(writer, customScalarAdapters, value.getSeatMapGridDetails());
        writer.mo193593r0("seatsConfirmedDetails");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C65836o.f264401a, true))).toJson(writer, customScalarAdapters, value.m206621f());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C65828k.f264377a, true)).toJson(writer, customScalarAdapters, value.m206619d());
    }
}
