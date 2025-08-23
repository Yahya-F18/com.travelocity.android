package p237fc;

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
import p237fc.SuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/i7;", "Lma/a;", "Lfc/b6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/b6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/b6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.i7 */
/* loaded from: classes12.dex */
public final class C26806i7 implements InterfaceC46460a<SuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C26806i7 f98111a = new C26806i7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collectionsSection", "seeMoreTravelShopsCard", "currentPicks", "destinationFilter", "dismissButton", "impressionAnalytics", "shareButton", "shopDetails", "visuallyHiddenSummaryHeadingAccessibilityLabel", "shopHeader", "curatedTrips");

    /* renamed from: c */
    public static final int f98113c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SuccessResponse.CollectionsSection collectionsSection = null;
        SuccessResponse.SeeMoreTravelShopsCard seeMoreTravelShopsCard = null;
        SuccessResponse.CurrentPicks currentPicks = null;
        SuccessResponse.DestinationFilter destinationFilter = null;
        SuccessResponse.DismissButton dismissButton = null;
        List listFromJson = null;
        SuccessResponse.ShareButton shareButton = null;
        SuccessResponse.ShopDetails shopDetails = null;
        String strFromJson = null;
        SuccessResponse.ShopHeader shopHeader = null;
        SuccessResponse.CuratedTrips curatedTrips = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    collectionsSection = (SuccessResponse.CollectionsSection) C46463b.m146340d(C26805i6.f98108a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    seeMoreTravelShopsCard = (SuccessResponse.SeeMoreTravelShopsCard) C46463b.m146338b(C46463b.m146340d(C26752c7.f97923a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    currentPicks = (SuccessResponse.CurrentPicks) C46463b.m146338b(C46463b.m146340d(C26859o6.f98332a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    destinationFilter = (SuccessResponse.DestinationFilter) C46463b.m146338b(C46463b.m146339c(C26868p6.f98369a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    dismissButton = (SuccessResponse.DismissButton) C46463b.m146339c(C26876q6.f98411a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C26900t6.f98560a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shareButton = (SuccessResponse.ShareButton) C46463b.m146339c(C26761d7.f97969a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    shopDetails = (SuccessResponse.ShopDetails) C46463b.m146340d(C26770e7.f97996a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    shopHeader = (SuccessResponse.ShopHeader) C46463b.m146339c(C26779f7.f98022a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    curatedTrips = (SuccessResponse.CuratedTrips) C46463b.m146338b(C46463b.m146339c(C26850n6.f98305a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (collectionsSection == null) {
                        C46471f.m146418a(reader, "collectionsSection");
                        throw new KotlinNothingValueException();
                    }
                    if (dismissButton == null) {
                        C46471f.m146418a(reader, "dismissButton");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (shareButton == null) {
                        C46471f.m146418a(reader, "shareButton");
                        throw new KotlinNothingValueException();
                    }
                    if (shopDetails == null) {
                        C46471f.m146418a(reader, "shopDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (shopHeader != null) {
                        return new SuccessResponse(collectionsSection, seeMoreTravelShopsCard, currentPicks, destinationFilter, dismissButton, listFromJson, shareButton, shopDetails, strFromJson, shopHeader, curatedTrips);
                    }
                    C46471f.m146418a(reader, "shopHeader");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collectionsSection");
        C46463b.m146340d(C26805i6.f98108a, false, 1, null).toJson(writer, customScalarAdapters, value.getCollectionsSection());
        writer.mo193593r0("seeMoreTravelShopsCard");
        C46463b.m146338b(C46463b.m146340d(C26752c7.f97923a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSeeMoreTravelShopsCard());
        writer.mo193593r0("currentPicks");
        C46463b.m146338b(C46463b.m146340d(C26859o6.f98332a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCurrentPicks());
        writer.mo193593r0("destinationFilter");
        C46463b.m146338b(C46463b.m146339c(C26868p6.f98369a, true)).toJson(writer, customScalarAdapters, value.getDestinationFilter());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C26876q6.f98411a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C26900t6.f98560a, true)).toJson(writer, customScalarAdapters, value.m79297f());
        writer.mo193593r0("shareButton");
        C46463b.m146339c(C26761d7.f97969a, true).toJson(writer, customScalarAdapters, value.getShareButton());
        writer.mo193593r0("shopDetails");
        C46463b.m146340d(C26770e7.f97996a, false, 1, null).toJson(writer, customScalarAdapters, value.getShopDetails());
        writer.mo193593r0("visuallyHiddenSummaryHeadingAccessibilityLabel");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getVisuallyHiddenSummaryHeadingAccessibilityLabel());
        writer.mo193593r0("shopHeader");
        C46463b.m146339c(C26779f7.f98022a, true).toJson(writer, customScalarAdapters, value.getShopHeader());
        writer.mo193593r0("curatedTrips");
        C46463b.m146338b(C46463b.m146339c(C26850n6.f98305a, true)).toJson(writer, customScalarAdapters, value.getCuratedTrips());
    }
}
