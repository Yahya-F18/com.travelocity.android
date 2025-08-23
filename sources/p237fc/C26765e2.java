package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelerCollectionDetailsSuccessResponseFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/e2;", "Lma/a;", "Lfc/d2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/d2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/d2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.e2 */
/* loaded from: classes12.dex */
public final class C26765e2 implements InterfaceC46460a<AffiliatesTravelerCollectionDetailsSuccessResponseFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26765e2 f97981a = new C26765e2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("shopDetails", "collectionDetails", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "impressionAnalytics", "collectionHeader", "travelShopRecommendation");

    /* renamed from: c */
    public static final int f97983c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelerCollectionDetailsSuccessResponseFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails = null;
        AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails = null;
        AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CloseAction closeAction = null;
        List listFromJson = null;
        AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader collectionHeader = null;
        AffiliatesTravelerCollectionDetailsSuccessResponseFragment.TravelShopRecommendation travelShopRecommendation = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                shopDetails = (AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails) C46463b.m146339c(C26810j2.f98123a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                collectionDetails = (AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails) C46463b.m146339c(C26783g2.f98043a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                closeAction = (AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CloseAction) C46463b.m146339c(C26774f2.f98008a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C26801i2.f98096a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                collectionHeader = (AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader) C46463b.m146339c(C26792h2.f98069a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                travelShopRecommendation = (AffiliatesTravelerCollectionDetailsSuccessResponseFragment.TravelShopRecommendation) C46463b.m146338b(C46463b.m146339c(C26819k2.f98157a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (shopDetails == null) {
            C46471f.m146418a(reader, "shopDetails");
            throw new KotlinNothingValueException();
        }
        if (collectionDetails == null) {
            C46471f.m146418a(reader, "collectionDetails");
            throw new KotlinNothingValueException();
        }
        if (closeAction == null) {
            C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (collectionHeader != null) {
            return new AffiliatesTravelerCollectionDetailsSuccessResponseFragment(shopDetails, collectionDetails, closeAction, listFromJson, collectionHeader, travelShopRecommendation);
        }
        C46471f.m146418a(reader, "collectionHeader");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelerCollectionDetailsSuccessResponseFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("shopDetails");
        C46463b.m146339c(C26810j2.f98123a, true).toJson(writer, customScalarAdapters, value.getShopDetails());
        writer.mo193593r0("collectionDetails");
        C46463b.m146339c(C26783g2.f98043a, true).toJson(writer, customScalarAdapters, value.getCollectionDetails());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C26774f2.f98008a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C26801i2.f98096a, true)).toJson(writer, customScalarAdapters, value.m79421d());
        writer.mo193593r0("collectionHeader");
        C46463b.m146339c(C26792h2.f98069a, true).toJson(writer, customScalarAdapters, value.getCollectionHeader());
        writer.mo193593r0("travelShopRecommendation");
        C46463b.m146338b(C46463b.m146339c(C26819k2.f98157a, true)).toJson(writer, customScalarAdapters, value.getTravelShopRecommendation());
    }
}
