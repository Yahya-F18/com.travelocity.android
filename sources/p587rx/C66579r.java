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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p587rx.APICreatePriceInsightsTrackingAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APICreatePriceInsightsTrackingActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/r;", "Lma/a;", "Lrx/q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.r */
/* loaded from: classes15.dex */
public final class C66579r implements InterfaceC46460a<APICreatePriceInsightsTrackingAction> {

    /* renamed from: a */
    @NotNull
    public static final C66579r f266777a = new C66579r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("priceShown", Constants.HOTEL_FILTER_ACCESSIBILITY, "existingTrackingDialog", "systemNotificationPermissionsDisabledAction", "analytics", "clientSideErrorRepresentationDialog", "timeSeriesTierShown", "priceTrend", "lowestPredictedPrice", "lowestPredictedPriceDate");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APICreatePriceInsightsTrackingAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        APICreatePriceInsightsTrackingAction.ExistingTrackingDialog existingTrackingDialog = null;
        APICreatePriceInsightsTrackingAction.SystemNotificationPermissionsDisabledAction systemNotificationPermissionsDisabledAction = null;
        APICreatePriceInsightsTrackingAction.Analytics analytics = null;
        APICreatePriceInsightsTrackingAction.ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = null;
        String strFromJson3 = null;
        Double dFromJson = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    existingTrackingDialog = (APICreatePriceInsightsTrackingAction.ExistingTrackingDialog) C46463b.m146338b(C46463b.m146339c(C66624u.f267002a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    systemNotificationPermissionsDisabledAction = (APICreatePriceInsightsTrackingAction.SystemNotificationPermissionsDisabledAction) C46463b.m146339c(C66639v.f267050a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    analytics = (APICreatePriceInsightsTrackingAction.Analytics) C46463b.m146339c(C66594s.f266873a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    clientSideErrorRepresentationDialog = (APICreatePriceInsightsTrackingAction.ClientSideErrorRepresentationDialog) C46463b.m146338b(C46463b.m146339c(C66609t.f266960a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "priceShown");
                        throw new KotlinNothingValueException();
                    }
                    if (systemNotificationPermissionsDisabledAction == null) {
                        C46471f.m146418a(reader, "systemNotificationPermissionsDisabledAction");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson != null) {
                        return new APICreatePriceInsightsTrackingAction(strFromJson, strFromJson2, existingTrackingDialog, systemNotificationPermissionsDisabledAction, analytics, clientSideErrorRepresentationDialog, numFromJson.intValue(), strFromJson3, dFromJson, strFromJson4);
                    }
                    C46471f.m146418a(reader, "timeSeriesTierShown");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APICreatePriceInsightsTrackingAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("priceShown");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPriceShown());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("existingTrackingDialog");
        C46463b.m146338b(C46463b.m146339c(C66624u.f267002a, true)).toJson(writer, customScalarAdapters, value.getExistingTrackingDialog());
        writer.mo193593r0("systemNotificationPermissionsDisabledAction");
        C46463b.m146339c(C66639v.f267050a, true).toJson(writer, customScalarAdapters, value.getSystemNotificationPermissionsDisabledAction());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C66594s.f266873a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clientSideErrorRepresentationDialog");
        C46463b.m146338b(C46463b.m146339c(C66609t.f266960a, true)).toJson(writer, customScalarAdapters, value.getClientSideErrorRepresentationDialog());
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
