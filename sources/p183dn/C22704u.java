package p183dn;

import com.expedia.bookings.utils.Constants;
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
import p183dn.BestTimeToGoMonthlyHistoricalForecast;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BestTimeToGoMonthlyHistoricalForecastImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/u;", "Lma/a;", "Ldn/q$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/q$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/q$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.u */
/* loaded from: classes14.dex */
public final class C22704u implements InterfaceC46460a<BestTimeToGoMonthlyHistoricalForecast.MonthsForecast> {

    /* renamed from: a */
    @NotNull
    public static final C22704u f78563a = new C22704u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "overallMaxTemperature", "overallMinTemperature", "monthsTabs", "monthlyHotelCards");

    /* renamed from: c */
    public static final int f78565c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BestTimeToGoMonthlyHistoricalForecast.MonthsForecast fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        List listFromJson = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                num = numFromJson2;
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                num = numFromJson2;
                listFromJson = C46463b.m146337a(C46463b.m146339c(C22715v.f78595a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                num = numFromJson2;
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C22693t.f78489a, true))).fromJson(reader, customScalarAdapters);
            }
            numFromJson2 = num;
        }
        Integer num2 = numFromJson2;
        if (numFromJson == null) {
            C46471f.m146418a(reader, "overallMaxTemperature");
            throw new KotlinNothingValueException();
        }
        int iIntValue = numFromJson.intValue();
        if (num2 == null) {
            C46471f.m146418a(reader, "overallMinTemperature");
            throw new KotlinNothingValueException();
        }
        int iIntValue2 = num2.intValue();
        if (listFromJson != null) {
            return new BestTimeToGoMonthlyHistoricalForecast.MonthsForecast(strFromJson, iIntValue, iIntValue2, listFromJson, list);
        }
        C46471f.m146418a(reader, "monthsTabs");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BestTimeToGoMonthlyHistoricalForecast.MonthsForecast value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("overallMaxTemperature");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getOverallMaxTemperature()));
        writer.mo193593r0("overallMinTemperature");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getOverallMinTemperature()));
        writer.mo193593r0("monthsTabs");
        C46463b.m146337a(C46463b.m146339c(C22715v.f78595a, true)).toJson(writer, customScalarAdapters, value.m66359c());
        writer.mo193593r0("monthlyHotelCards");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C22693t.f78489a, true))).toJson(writer, customScalarAdapters, value.m66358b());
    }
}
