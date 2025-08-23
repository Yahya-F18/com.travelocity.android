package re;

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
import md0.EnumC48645jk;
import nd0.C54459n1;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.FlightsJourneyCriteriaInputType;

/* compiled from: FlightsJourneyCriteriaInputTypeImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/sv;", "Lma/a;", "Lre/pv;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/pv;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/pv;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.sv */
/* loaded from: classes13.dex */
public final class C64969sv implements InterfaceC46460a<FlightsJourneyCriteriaInputType> {

    /* renamed from: a */
    @NotNull
    public static final C64969sv f259931a = new C64969sv();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("arrivalDate", "departureDate", "destination", "destinationAirportLocationType", "origin", "originAirportLocationType");

    /* renamed from: c */
    public static final int f259933c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneyCriteriaInputType fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsJourneyCriteriaInputType.ArrivalDate arrivalDate = null;
        FlightsJourneyCriteriaInputType.DepartureDate departureDate = null;
        String strFromJson = null;
        EnumC48645jk enumC48645jk = null;
        String strFromJson2 = null;
        EnumC48645jk enumC48645jk2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                arrivalDate = (FlightsJourneyCriteriaInputType.ArrivalDate) C46463b.m146338b(C46463b.m146340d(C64880qv.f259517a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                departureDate = (FlightsJourneyCriteriaInputType.DepartureDate) C46463b.m146340d(C64924rv.f259730a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                enumC48645jk = (EnumC48645jk) C46463b.m146338b(C54459n1.f216859a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                enumC48645jk2 = (EnumC48645jk) C46463b.m146338b(C54459n1.f216859a).fromJson(reader, customScalarAdapters);
            }
        }
        if (departureDate == null) {
            C46471f.m146418a(reader, "departureDate");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "destination");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new FlightsJourneyCriteriaInputType(arrivalDate, departureDate, strFromJson, enumC48645jk, strFromJson2, enumC48645jk2);
        }
        C46471f.m146418a(reader, "origin");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneyCriteriaInputType value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("arrivalDate");
        C46463b.m146338b(C46463b.m146340d(C64880qv.f259517a, false, 1, null)).toJson(writer, customScalarAdapters, value.getArrivalDate());
        writer.mo193593r0("departureDate");
        C46463b.m146340d(C64924rv.f259730a, false, 1, null).toJson(writer, customScalarAdapters, value.getDepartureDate());
        writer.mo193593r0("destination");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDestination());
        writer.mo193593r0("destinationAirportLocationType");
        C54459n1 c54459n1 = C54459n1.f216859a;
        C46463b.m146338b(c54459n1).toJson(writer, customScalarAdapters, value.getDestinationAirportLocationType());
        writer.mo193593r0("origin");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOrigin());
        writer.mo193593r0("originAirportLocationType");
        C46463b.m146338b(c54459n1).toJson(writer, customScalarAdapters, value.getOriginAirportLocationType());
    }
}
