package p587rx;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsToggleOffAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIPriceInsightsToggleOffActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/o5;", "Lma/a;", "Lrx/n5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/n5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/n5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.o5 */
/* loaded from: classes15.dex */
public final class C66540o5 implements InterfaceC46460a<APIPriceInsightsToggleOffAction> {

    /* renamed from: a */
    @NotNull
    public static final C66540o5 f266645a = new C66540o5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "subscriptionId", "priceShown", "analytics", "clientSideErrorRepresentationDialog", "timeSeriesTierShown", "priceTrend", "lowestPredictedPrice", "lowestPredictedPriceDate");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIPriceInsightsToggleOffAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        APIPriceInsightsToggleOffAction.Analytics analytics = null;
        APIPriceInsightsToggleOffAction.ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = null;
        String strFromJson4 = null;
        Double dFromJson = null;
        String strFromJson5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    analytics = (APIPriceInsightsToggleOffAction.Analytics) C46463b.m146339c(C66555p5.f266684a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    clientSideErrorRepresentationDialog = (APIPriceInsightsToggleOffAction.ClientSideErrorRepresentationDialog) C46463b.m146338b(C46463b.m146339c(C66570q5.f266745a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "subscriptionId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "priceShown");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson != null) {
                        return new APIPriceInsightsToggleOffAction(strFromJson, strFromJson2, strFromJson3, analytics, clientSideErrorRepresentationDialog, numFromJson.intValue(), strFromJson4, dFromJson, strFromJson5);
                    }
                    C46471f.m146418a(reader, "timeSeriesTierShown");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIPriceInsightsToggleOffAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("subscriptionId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubscriptionId());
        writer.mo193593r0("priceShown");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPriceShown());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C66555p5.f266684a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clientSideErrorRepresentationDialog");
        C46463b.m146338b(C46463b.m146339c(C66570q5.f266745a, true)).toJson(writer, customScalarAdapters, value.getClientSideErrorRepresentationDialog());
        writer.mo193593r0("timeSeriesTierShown");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getTimeSeriesTierShown()));
        writer.mo193593r0("priceTrend");
        c46496r0.toJson(writer, customScalarAdapters, value.getPriceTrend());
        writer.mo193593r0("lowestPredictedPrice");
        C46463b.f186416j.toJson(writer, customScalarAdapters, value.getLowestPredictedPrice());
        writer.mo193593r0("lowestPredictedPriceDate");
        c46496r0.toJson(writer, customScalarAdapters, value.getLowestPredictedPriceDate());
    }
}
