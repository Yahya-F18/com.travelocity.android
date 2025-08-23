package p587rx;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIPriceInsightsCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/t1;", "Lma/a;", "Lrx/x0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/x0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/x0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.t1 */
/* loaded from: classes15.dex */
public final class C66611t1 implements InterfaceC46460a<APIPriceInsightsCard> {

    /* renamed from: a */
    @NotNull
    public static final C66611t1 f266964a = new C66611t1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "header", "forecast", "content", "displayAnalyticsList", "onClickAnalyticsList", "errorMessaging", "priceInsightsTrackingToast");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIPriceInsightsCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        APIPriceInsightsCard.Accessibility accessibility = null;
        APIPriceInsightsCard.Header header = null;
        APIPriceInsightsCard.Forecast forecast = null;
        APIPriceInsightsCard.Content content = null;
        List list = null;
        List list2 = null;
        APIPriceInsightsCard.ErrorMessaging errorMessaging = null;
        APIPriceInsightsCard.PriceInsightsTrackingToast priceInsightsTrackingToast = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    accessibility = (APIPriceInsightsCard.Accessibility) C46463b.m146338b(C46463b.m146339c(C66641v1.f267054a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    header = (APIPriceInsightsCard.Header) C46463b.m146338b(C46463b.m146340d(C66458j2.f266417a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    forecast = (APIPriceInsightsCard.Forecast) C46463b.m146338b(C46463b.m146339c(C66442i2.f266343a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    content = (APIPriceInsightsCard.Content) C46463b.m146338b(C46463b.m146339c(C66362d2.f266042a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66394f2.f266185a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66474k2.f266463a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    errorMessaging = (APIPriceInsightsCard.ErrorMessaging) C46463b.m146338b(C46463b.m146340d(C66426h2.f266283a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    priceInsightsTrackingToast = (APIPriceInsightsCard.PriceInsightsTrackingToast) C46463b.m146338b(C46463b.m146339c(C66490l2.f266497a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new APIPriceInsightsCard(accessibility, header, forecast, content, list, list2, errorMessaging, priceInsightsTrackingToast);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIPriceInsightsCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146339c(C66641v1.f267054a, true)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146340d(C66458j2.f266417a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("forecast");
        C46463b.m146338b(C46463b.m146339c(C66442i2.f266343a, true)).toJson(writer, customScalarAdapters, value.getForecast());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C66362d2.f266042a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("displayAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66394f2.f266185a, false, 1, null))).toJson(writer, customScalarAdapters, value.m209150c());
        writer.mo193593r0("onClickAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66474k2.f266463a, false, 1, null))).toJson(writer, customScalarAdapters, value.m209154g());
        writer.mo193593r0("errorMessaging");
        C46463b.m146338b(C46463b.m146340d(C66426h2.f266283a, false, 1, null)).toJson(writer, customScalarAdapters, value.getErrorMessaging());
        writer.mo193593r0("priceInsightsTrackingToast");
        C46463b.m146338b(C46463b.m146339c(C66490l2.f266497a, true)).toJson(writer, customScalarAdapters, value.getPriceInsightsTrackingToast());
    }
}
