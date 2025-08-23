package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import p237fc.AffiliatesTravelerCollectionItemFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelerCollectionItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/v2;", "Lma/a;", "Lfc/r2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/r2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/r2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.v2 */
/* loaded from: classes12.dex */
public final class C26912v2 implements InterfaceC46460a<AffiliatesTravelerCollectionItemFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26912v2 f98602a = new C26912v2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("itemId", "collectionItemBadges", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "dismissButton", "bookNowButtonV2", "bookNowButton", "shareButton", "name", "descriptionContent", "positionLabel", "productInfo", "tripsSaveItem", "visuallyHiddenSummaryHeadingAccessibilityLabel", "visuallyHiddenSummaryHeadingAccessibilityLabelV2", "visuallyHiddenCollectionControlHeadingAccessibilityLabel", "visuallyHiddenPropertyControlsHeadingAccessibilityLabel", "visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel");

    /* renamed from: c */
    public static final int f98604c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelerCollectionItemFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        AffiliatesTravelerCollectionItemFragment.Image image = null;
        AffiliatesTravelerCollectionItemFragment.DismissButton dismissButton = null;
        AffiliatesTravelerCollectionItemFragment.BookNowButtonV2 bookNowButtonV2 = null;
        AffiliatesTravelerCollectionItemFragment.BookNowButton bookNowButton = null;
        AffiliatesTravelerCollectionItemFragment.ShareButton shareButton = null;
        String strFromJson2 = null;
        AffiliatesTravelerCollectionItemFragment.DescriptionContent descriptionContent = null;
        String strFromJson3 = null;
        AffiliatesTravelerCollectionItemFragment.ProductInfo productInfo = null;
        AffiliatesTravelerCollectionItemFragment.TripsSaveItem tripsSaveItem = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26748c3.f97911a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    image = (AffiliatesTravelerCollectionItemFragment.Image) C46463b.m146338b(C46463b.m146339c(C26784g3.f98046a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    dismissButton = (AffiliatesTravelerCollectionItemFragment.DismissButton) C46463b.m146340d(C26766e3.f97984a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    bookNowButtonV2 = (AffiliatesTravelerCollectionItemFragment.BookNowButtonV2) C46463b.m146340d(C26928x2.f98661a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = strFromJson;
                    bookNowButton = (AffiliatesTravelerCollectionItemFragment.BookNowButton) C46463b.m146340d(C26920w2.f98631a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shareButton = (AffiliatesTravelerCollectionItemFragment.ShareButton) C46463b.m146339c(C26802i3.f98099a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    str = strFromJson;
                    descriptionContent = (AffiliatesTravelerCollectionItemFragment.DescriptionContent) C46463b.m146338b(C46463b.m146340d(C26757d3.f97957a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    productInfo = (AffiliatesTravelerCollectionItemFragment.ProductInfo) C46463b.m146338b(C46463b.m146339c(C26793h3.f98072a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    tripsSaveItem = (AffiliatesTravelerCollectionItemFragment.TripsSaveItem) C46463b.m146338b(C46463b.m146339c(C26820k3.f98160a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 14:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 15:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 16:
                    strFromJson8 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "itemId");
                        throw new KotlinNothingValueException();
                    }
                    if (dismissButton == null) {
                        C46471f.m146418a(reader, "dismissButton");
                        throw new KotlinNothingValueException();
                    }
                    if (bookNowButtonV2 == null) {
                        C46471f.m146418a(reader, "bookNowButtonV2");
                        throw new KotlinNothingValueException();
                    }
                    if (bookNowButton == null) {
                        C46471f.m146418a(reader, "bookNowButton");
                        throw new KotlinNothingValueException();
                    }
                    if (shareButton == null) {
                        C46471f.m146418a(reader, "shareButton");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new AffiliatesTravelerCollectionItemFragment(strFromJson, list, image, dismissButton, bookNowButtonV2, bookNowButton, shareButton, strFromJson2, descriptionContent, strFromJson3, productInfo, tripsSaveItem, strFromJson4, strFromJson5, strFromJson6, strFromJson7, strFromJson8);
                    }
                    C46471f.m146418a(reader, "name");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelerCollectionItemFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("itemId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getItemId());
        writer.mo193593r0("collectionItemBadges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C26748c3.f97911a, true))).toJson(writer, customScalarAdapters, value.m79817c());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C26784g3.f98046a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("dismissButton");
        C46463b.m146340d(C26766e3.f97984a, false, 1, null).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("bookNowButtonV2");
        C46463b.m146340d(C26928x2.f98661a, false, 1, null).toJson(writer, customScalarAdapters, value.getBookNowButtonV2());
        writer.mo193593r0("bookNowButton");
        C46463b.m146340d(C26920w2.f98631a, false, 1, null).toJson(writer, customScalarAdapters, value.getBookNowButton());
        writer.mo193593r0("shareButton");
        C46463b.m146339c(C26802i3.f98099a, true).toJson(writer, customScalarAdapters, value.getShareButton());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("descriptionContent");
        C46463b.m146338b(C46463b.m146340d(C26757d3.f97957a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDescriptionContent());
        writer.mo193593r0("positionLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPositionLabel());
        writer.mo193593r0("productInfo");
        C46463b.m146338b(C46463b.m146339c(C26793h3.f98072a, true)).toJson(writer, customScalarAdapters, value.getProductInfo());
        writer.mo193593r0("tripsSaveItem");
        C46463b.m146338b(C46463b.m146339c(C26820k3.f98160a, true)).toJson(writer, customScalarAdapters, value.getTripsSaveItem());
        writer.mo193593r0("visuallyHiddenSummaryHeadingAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getVisuallyHiddenSummaryHeadingAccessibilityLabel());
        writer.mo193593r0("visuallyHiddenSummaryHeadingAccessibilityLabelV2");
        c46496r0.toJson(writer, customScalarAdapters, value.getVisuallyHiddenSummaryHeadingAccessibilityLabelV2());
        writer.mo193593r0("visuallyHiddenCollectionControlHeadingAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getVisuallyHiddenCollectionControlHeadingAccessibilityLabel());
        writer.mo193593r0("visuallyHiddenPropertyControlsHeadingAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getVisuallyHiddenPropertyControlsHeadingAccessibilityLabel());
        writer.mo193593r0("visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getVisuallyHiddenPropertyDescriptionHeadingAccessibilityLabel());
    }
}
