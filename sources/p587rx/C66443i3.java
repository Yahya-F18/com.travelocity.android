package p587rx;

import com.expedia.bookings.utils.Constants;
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
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsGraphBasedContent;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIPriceInsightsGraphBasedContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/i3;", "Lma/a;", "Lrx/h3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/h3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/h3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.i3 */
/* loaded from: classes15.dex */
public final class C66443i3 implements InterfaceC46460a<APIPriceInsightsGraphBasedContent> {

    /* renamed from: a */
    @NotNull
    public static final C66443i3 f266345a = new C66443i3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "totalHorizontalPoints", "minValue", "maxValue", "data", "shading", "legend", "trackingToggleActionData");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIPriceInsightsGraphBasedContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        APIPriceInsightsGraphBasedContent.Accessibility accessibility = null;
        Integer numFromJson3 = null;
        List listFromJson = null;
        List list = null;
        APIPriceInsightsGraphBasedContent.Legend legend = null;
        APIPriceInsightsGraphBasedContent.TrackingToggleActionData trackingToggleActionData = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson2;
                    accessibility = (APIPriceInsightsGraphBasedContent.Accessibility) C46463b.m146338b(C46463b.m146339c(C66459j3.f266419a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 2:
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    num = numFromJson2;
                    numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    num = numFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C66475k3.f266465a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    num = numFromJson2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66507m3.f266534a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    num = numFromJson2;
                    legend = (APIPriceInsightsGraphBasedContent.Legend) C46463b.m146339c(C66491l3.f266499a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    num = numFromJson2;
                    trackingToggleActionData = (APIPriceInsightsGraphBasedContent.TrackingToggleActionData) C46463b.m146338b(C46463b.m146339c(C66523n3.f266586a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Integer num2 = numFromJson2;
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "totalHorizontalPoints");
                        throw new KotlinNothingValueException();
                    }
                    Integer num3 = numFromJson3;
                    int iIntValue = numFromJson.intValue();
                    if (num2 == null) {
                        C46471f.m146418a(reader, "minValue");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue2 = num2.intValue();
                    if (num3 == null) {
                        C46471f.m146418a(reader, "maxValue");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue3 = num3.intValue();
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "data");
                        throw new KotlinNothingValueException();
                    }
                    if (legend != null) {
                        return new APIPriceInsightsGraphBasedContent(accessibility, iIntValue, iIntValue2, iIntValue3, listFromJson, list, legend, trackingToggleActionData);
                    }
                    C46471f.m146418a(reader, "legend");
                    throw new KotlinNothingValueException();
            }
            numFromJson2 = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIPriceInsightsGraphBasedContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146339c(C66459j3.f266419a, true)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("totalHorizontalPoints");
        InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getTotalHorizontalPoints()));
        writer.mo193593r0("minValue");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMinValue()));
        writer.mo193593r0("maxValue");
        interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxValue()));
        writer.mo193593r0("data");
        C46463b.m146337a(C46463b.m146339c(C66475k3.f266465a, true)).toJson(writer, customScalarAdapters, value.m208309b());
        writer.mo193593r0("shading");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C66507m3.f266534a, true))).toJson(writer, customScalarAdapters, value.m208313f());
        writer.mo193593r0("legend");
        C46463b.m146339c(C66491l3.f266499a, true).toJson(writer, customScalarAdapters, value.getLegend());
        writer.mo193593r0("trackingToggleActionData");
        C46463b.m146338b(C46463b.m146339c(C66523n3.f266586a, true)).toJson(writer, customScalarAdapters, value.getTrackingToggleActionData());
    }
}
