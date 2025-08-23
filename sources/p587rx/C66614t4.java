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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsSubscriptionDetail;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIPriceInsightsSubscriptionDetailImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/t4;", "Lma/a;", "Lrx/s4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/s4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/s4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.t4 */
/* loaded from: classes15.dex */
public final class C66614t4 implements InterfaceC46460a<APIPriceInsightsSubscriptionDetail> {

    /* renamed from: a */
    @NotNull
    public static final C66614t4 f266978a = new C66614t4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayAnalyticsList", "onClickAnalyticsList", "primary", "secondaries", "subscriptionId", "displayIndex", "action", "livePriceUnavailableLabel", Constants.HOTEL_FILTER_ACCESSIBILITY, "loadingLivePriceAccessibility", "livePriceUnavailableAccessibility");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIPriceInsightsSubscriptionDetail fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        String strFromJson = null;
        List listFromJson = null;
        String strFromJson2 = null;
        Integer numFromJson = null;
        APIPriceInsightsSubscriptionDetail.Action action = null;
        APIPriceInsightsSubscriptionDetail.LivePriceUnavailableLabel livePriceUnavailableLabel = null;
        APIPriceInsightsSubscriptionDetail.Accessibility accessibility = null;
        APIPriceInsightsSubscriptionDetail.LoadingLivePriceAccessibility loadingLivePriceAccessibility = null;
        APIPriceInsightsSubscriptionDetail.LivePriceUnavailableAccessibility livePriceUnavailableAccessibility = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66674x4.f267195a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66349c5.f266001a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    action = (APIPriceInsightsSubscriptionDetail.Action) C46463b.m146338b(C46463b.m146340d(C66644v4.f267060a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    livePriceUnavailableLabel = (APIPriceInsightsSubscriptionDetail.LivePriceUnavailableLabel) C46463b.m146340d(C66317a5.f265885a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    accessibility = (APIPriceInsightsSubscriptionDetail.Accessibility) C46463b.m146339c(C66629u4.f267012a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    loadingLivePriceAccessibility = (APIPriceInsightsSubscriptionDetail.LoadingLivePriceAccessibility) C46463b.m146339c(C66333b5.f265948a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    livePriceUnavailableAccessibility = (APIPriceInsightsSubscriptionDetail.LivePriceUnavailableAccessibility) C46463b.m146339c(C66704z4.f267289a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "subscriptionId");
                        throw new KotlinNothingValueException();
                    }
                    if (livePriceUnavailableLabel == null) {
                        C46471f.m146418a(reader, "livePriceUnavailableLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (accessibility == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (loadingLivePriceAccessibility == null) {
                        C46471f.m146418a(reader, "loadingLivePriceAccessibility");
                        throw new KotlinNothingValueException();
                    }
                    if (livePriceUnavailableAccessibility != null) {
                        return new APIPriceInsightsSubscriptionDetail(list, list2, strFromJson, listFromJson, strFromJson2, numFromJson, action, livePriceUnavailableLabel, accessibility, loadingLivePriceAccessibility, livePriceUnavailableAccessibility);
                    }
                    C46471f.m146418a(reader, "livePriceUnavailableAccessibility");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIPriceInsightsSubscriptionDetail value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66674x4.f267195a, false, 1, null))).toJson(writer, customScalarAdapters, value.m208909c());
        writer.mo193593r0("onClickAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C66349c5.f266001a, false, 1, null))).toJson(writer, customScalarAdapters, value.m208914h());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m208916j());
        writer.mo193593r0("subscriptionId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubscriptionId());
        writer.mo193593r0("displayIndex");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getDisplayIndex());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146340d(C66644v4.f267060a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("livePriceUnavailableLabel");
        C46463b.m146340d(C66317a5.f265885a, false, 1, null).toJson(writer, customScalarAdapters, value.getLivePriceUnavailableLabel());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146339c(C66629u4.f267012a, true).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("loadingLivePriceAccessibility");
        C46463b.m146339c(C66333b5.f265948a, true).toJson(writer, customScalarAdapters, value.getLoadingLivePriceAccessibility());
        writer.mo193593r0("livePriceUnavailableAccessibility");
        C46463b.m146339c(C66704z4.f267289a, true).toJson(writer, customScalarAdapters, value.getLivePriceUnavailableAccessibility());
    }
}
