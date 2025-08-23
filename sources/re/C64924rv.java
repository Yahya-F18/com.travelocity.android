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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.FlightsJourneyCriteriaInputType;

/* compiled from: FlightsJourneyCriteriaInputTypeImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/rv;", "Lma/a;", "Lre/pv$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/pv$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/pv$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.rv */
/* loaded from: classes13.dex */
public final class C64924rv implements InterfaceC46460a<FlightsJourneyCriteriaInputType.DepartureDate> {

    /* renamed from: a */
    @NotNull
    public static final C64924rv f259730a = new C64924rv();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("day", "month", "year");

    /* renamed from: c */
    public static final int f259732c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsJourneyCriteriaInputType.DepartureDate fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        Integer numFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            }
        }
        if (numFromJson == null) {
            C46471f.m146418a(reader, "day");
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (numFromJson2 == null) {
            C46471f.m146418a(reader, "month");
            throw new KotlinNothingValueException();
        }
        int iIntValue2 = numFromJson2.intValue();
        if (numFromJson3 != null) {
            return new FlightsJourneyCriteriaInputType.DepartureDate(iIntValue, iIntValue2, numFromJson3.intValue());
        }
        C46471f.m146418a(reader, "year");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsJourneyCriteriaInputType.DepartureDate value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("day");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getDay()));
        writer.mo193593r0("month");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMonth()));
        writer.mo193593r0("year");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getYear()));
    }
}
