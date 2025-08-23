package um2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContentSection;
import p449nk.ProductDestinationQuery;
import p449nk.ProductLocationQuery;
import pk.ProductLocation;
import pk.ProductLocationContent;
import pk.ProductLocationContentContainer;
import pk.ProductLocationPlacesSection;

/* compiled from: ProductLocationContentContainer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0005*\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\u0004*\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lpk/f;", "Lem/t1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpk/f;)Lem/t1;", "Lnk/b$b;", "", "isRedesignEnabled", "b", "(Lnk/b$b;Z)Z", "Lnk/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnk/a$b;)Lnk/b$b;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: um2.a */
/* loaded from: classes2.dex */
public final class C76078a {
    /* renamed from: a */
    public static final ShoppingProductContentSection m238187a(@NotNull ProductLocationContentContainer productLocationContentContainer) {
        Intrinsics.checkNotNullParameter(productLocationContentContainer, "<this>");
        ProductLocationContent.OnShoppingProductContentSection onShoppingProductContentSection = productLocationContentContainer.getContent().getProductLocationContent().getOnShoppingProductContentSection();
        if (onShoppingProductContentSection != null) {
            return onShoppingProductContentSection.getShoppingProductContentSection();
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m238188b(ProductLocationQuery.Data data, boolean z14) {
        ProductLocationQuery.Location location;
        ProductLocation productLocation;
        ProductLocation.PlacesSection placesSection;
        ProductLocationPlacesSection productLocationPlacesSection;
        ProductLocationPlacesSection.Content content = (data == null || (location = data.getLocation()) == null || (productLocation = location.getProductLocation()) == null || (placesSection = productLocation.getPlacesSection()) == null || (productLocationPlacesSection = placesSection.getProductLocationPlacesSection()) == null) ? null : productLocationPlacesSection.getContent();
        if (z14) {
            return (content != null ? content.getShoppingProductContentSheetTabsContent() : null) == null;
        }
        return false;
    }

    @NotNull
    /* renamed from: c */
    public static final ProductLocationQuery.Data m238189c(@NotNull ProductDestinationQuery.Data data) {
        ArrayList arrayList;
        ProductLocation productLocation;
        ProductLocation.ImagesSection imagesSection;
        ProductLocation productLocation2;
        ProductLocation.ShoppingJoinListContainer shoppingJoinListContainer;
        ProductLocation productLocation3;
        ProductLocation.MapSection mapSection;
        ProductLocation productLocation4;
        ProductLocation.PlacesSection placesSection;
        ProductLocation productLocation5;
        List<ProductLocation.Content> listM188603b;
        ProductLocation productLocation6;
        ProductLocation.Address address;
        ProductLocation productLocation7;
        ProductLocation.Header header;
        Intrinsics.checkNotNullParameter(data, "<this>");
        ProductDestinationQuery.ProductDestinationDetails productDestinationDetails = data.getProductDestinationDetails();
        ProductLocation.ImagesSection imagesSection2 = null;
        String str = productDestinationDetails != null ? productDestinationDetails.get__typename() : null;
        if (str == null) {
            str = "";
        }
        ProductLocation.Header header2 = (productDestinationDetails == null || (productLocation7 = productDestinationDetails.getProductLocation()) == null || (header = productLocation7.getHeader()) == null) ? null : new ProductLocation.Header(header.get__typename(), header.getShoppingProductHeader());
        ProductLocation.Address address2 = (productDestinationDetails == null || (productLocation6 = productDestinationDetails.getProductLocation()) == null || (address = productLocation6.getAddress()) == null) ? null : new ProductLocation.Address(address.get__typename(), address.getProductLocationAddress());
        if (productDestinationDetails == null || (productLocation5 = productDestinationDetails.getProductLocation()) == null || (listM188603b = productLocation5.m188603b()) == null) {
            arrayList = null;
        } else {
            List<ProductLocation.Content> list = listM188603b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (ProductLocation.Content content : list) {
                arrayList2.add(new ProductLocation.Content(content.get__typename(), content.getProductLocationContentContainer()));
            }
            arrayList = arrayList2;
        }
        ProductLocation.PlacesSection placesSection2 = (productDestinationDetails == null || (productLocation4 = productDestinationDetails.getProductLocation()) == null || (placesSection = productLocation4.getPlacesSection()) == null) ? null : new ProductLocation.PlacesSection(placesSection.get__typename(), placesSection.getProductLocationPlacesSection());
        ProductLocation.MapSection mapSection2 = (productDestinationDetails == null || (productLocation3 = productDestinationDetails.getProductLocation()) == null || (mapSection = productLocation3.getMapSection()) == null) ? null : new ProductLocation.MapSection(mapSection.get__typename(), mapSection.getProductLocationStaticMap());
        ProductLocation.ShoppingJoinListContainer shoppingJoinListContainer2 = (productDestinationDetails == null || (productLocation2 = productDestinationDetails.getProductLocation()) == null || (shoppingJoinListContainer = productLocation2.getShoppingJoinListContainer()) == null) ? null : new ProductLocation.ShoppingJoinListContainer(shoppingJoinListContainer.get__typename(), shoppingJoinListContainer.getShoppingProductJoinListContainer());
        if (productDestinationDetails != null && (productLocation = productDestinationDetails.getProductLocation()) != null && (imagesSection = productLocation.getImagesSection()) != null) {
            imagesSection2 = new ProductLocation.ImagesSection(imagesSection.get__typename(), imagesSection.getProductLocationImagesSection());
        }
        return new ProductLocationQuery.Data(new ProductLocationQuery.Location(str, new ProductLocation("ProductDestination", header2, address2, arrayList, placesSection2, mapSection2, shoppingJoinListContainer2, imagesSection2)));
    }
}
