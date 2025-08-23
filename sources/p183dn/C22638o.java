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
import p183dn.BestTimeToGoMonthForecastTab;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BestTimeToGoMonthForecastTabImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/o;", "Lma/a;", "Ldn/i$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/i$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/i$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.o */
/* loaded from: classes14.dex */
public final class C22638o implements InterfaceC46460a<BestTimeToGoMonthForecastTab.Temperature> {

    /* renamed from: a */
    @NotNull
    public static final C22638o f78263a = new C22638o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "interaction", "min", "minTempText", "max", "maxTempText", "weatherIcon");

    /* renamed from: c */
    public static final int f78265c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BestTimeToGoMonthForecastTab.Temperature fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        BestTimeToGoMonthForecastTab.Interaction interaction = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        BestTimeToGoMonthForecastTab.WeatherIcon weatherIcon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    num = numFromJson2;
                    interaction = (BestTimeToGoMonthForecastTab.Interaction) C46463b.m146339c(C22627n.f78202a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    num = numFromJson2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    num = numFromJson2;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    num = numFromJson2;
                    weatherIcon = (BestTimeToGoMonthForecastTab.WeatherIcon) C46463b.m146339c(C22649p.f78316a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Integer num2 = numFromJson2;
                    if (interaction == null) {
                        C46471f.m146418a(reader, "interaction");
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "min");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "minTempText");
                        throw new KotlinNothingValueException();
                    }
                    if (num2 == null) {
                        C46471f.m146418a(reader, "max");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue2 = num2.intValue();
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "maxTempText");
                        throw new KotlinNothingValueException();
                    }
                    if (weatherIcon != null) {
                        return new BestTimeToGoMonthForecastTab.Temperature(strFromJson, interaction, iIntValue, strFromJson2, iIntValue2, strFromJson3, weatherIcon);
                    }
                    C46471f.m146418a(reader, "weatherIcon");
                    throw new KotlinNothingValueException();
            }
            numFromJson2 = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BestTimeToGoMonthForecastTab.Temperature value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("interaction");
        C46463b.m146339c(C22627n.f78202a, true).toJson(writer, customScalarAdapters, value.getInteraction());
        writer.mo193593r0("min");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMin()));
        writer.mo193593r0("minTempText");
        InterfaceC46460a<String> interfaceC46460a2 = C46463b.f186407a;
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getMinTempText());
        writer.mo193593r0("max");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMax()));
        writer.mo193593r0("maxTempText");
        interfaceC46460a2.toJson(writer, customScalarAdapters, value.getMaxTempText());
        writer.mo193593r0("weatherIcon");
        C46463b.m146339c(C22649p.f78316a, true).toJson(writer, customScalarAdapters, value.getWeatherIcon());
    }
}
