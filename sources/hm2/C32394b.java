package hm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gm2.ProductFullGalleryConfig;
import gm2.ProductFullGalleryData;
import gm2.ProductGroupImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductCategorizedContent;
import p453ns.ProductCategorizedImages;
import p453ns.ProductDialogToolbar;
import p453ns.ProductGalleryDialog;
import p453ns.ProductImageGallery;
import p453ns.ProductScrollToButton;

/* compiled from: ProductPhotoGalleryImageExtensions.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lns/m0;", "", "productId", "Lgm2/k;", "d", "(Lns/m0;Ljava/lang/String;)Lgm2/k;", "selection", "Lgm2/j;", "config", "Lgm2/t;", "e", "(Lgm2/k;Ljava/lang/String;Lgm2/j;Ljava/lang/String;)Lgm2/t;", "Lns/a1;", "", "isFullScreenGallery", "Lke/l;", "b", "(Lns/a1;Z)Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lns/m0;)Lns/m0;", "Lns/m;", "", "Lns/m$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lns/m;)Ljava/util/List;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hm2.b */
/* loaded from: classes2.dex */
public final class C32394b {
    /* renamed from: a */
    public static final List<ProductCategorizedImages.CategoryContent> m95941a(@NotNull ProductCategorizedImages productCategorizedImages) {
        Intrinsics.checkNotNullParameter(productCategorizedImages, "<this>");
        if (productCategorizedImages.m174580d() != null) {
            return productCategorizedImages.m174580d();
        }
        List<ProductCategorizedImages.Image> listM174585i = productCategorizedImages.m174585i();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM174585i, 10));
        Iterator<T> it = listM174585i.iterator();
        while (it.hasNext()) {
            arrayList.add(new ProductCategorizedImages.CategoryContent("CategoryContent", new ProductCategorizedContent("ProductCategorizedContent", new ProductCategorizedContent.OnProductImageInfo("ProductImageInfo", ((ProductCategorizedImages.Image) it.next()).getProductImageInfo()), null)));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m95942b(ProductScrollToButton productScrollToButton, boolean z14) {
        ProductScrollToButton.Button button;
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Analytics1 analytics;
        ClientSideAnalytics clientSideAnalytics;
        String str = z14 ? ".Single_Image_Gallery" : ".Thumbnail_Gallery";
        if (productScrollToButton == null || (button = productScrollToButton.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null || (analytics = uiPrimaryButton.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return ClientSideAnalytics.m120728b(clientSideAnalytics, null, clientSideAnalytics.getReferrerId() + str, null, 5, null);
    }

    @NotNull
    /* renamed from: c */
    public static final ProductImageGallery m95943c(@NotNull ProductImageGallery productImageGallery) {
        Intrinsics.checkNotNullParameter(productImageGallery, "<this>");
        List<ProductImageGallery.CategorizedImage> listM174598d = productImageGallery.m174598d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM174598d, 10));
        for (ProductImageGallery.CategorizedImage categorizedImage : listM174598d) {
            arrayList.add(ProductImageGallery.CategorizedImage.m174606b(categorizedImage, null, ProductCategorizedImages.m174577b(categorizedImage.getProductCategorizedImages(), null, m95941a(categorizedImage.getProductCategorizedImages()), null, null, null, null, null, null, 253, null), 1, null));
        }
        return ProductImageGallery.m174595b(productImageGallery, null, null, null, null, arrayList, null, null, null, null, 495, null);
    }

    @NotNull
    /* renamed from: d */
    public static final ProductFullGalleryData m95944d(@NotNull ProductImageGallery productImageGallery, String str) {
        ProductGalleryDialog productGalleryDialog;
        ProductGalleryDialog.PrimaryButton primaryButton;
        ProductGalleryDialog productGalleryDialog2;
        ProductGalleryDialog.Toolbar toolbar;
        ProductDialogToolbar productDialogToolbar;
        Intrinsics.checkNotNullParameter(productImageGallery, "<this>");
        ProductImageGallery.ThumbnailGalleryDialog thumbnailGalleryDialog = productImageGallery.getThumbnailGalleryDialog();
        ProductScrollToButton productScrollToButton = null;
        String title = (thumbnailGalleryDialog == null || (productGalleryDialog2 = thumbnailGalleryDialog.getProductGalleryDialog()) == null || (toolbar = productGalleryDialog2.getToolbar()) == null || (productDialogToolbar = toolbar.getProductDialogToolbar()) == null) ? null : productDialogToolbar.getTitle();
        List<ProductImageGallery.CategorizedImage> listM174598d = productImageGallery.m174598d();
        ProductImageGallery.ThumbnailGalleryDialog thumbnailGalleryDialog2 = productImageGallery.getThumbnailGalleryDialog();
        if (thumbnailGalleryDialog2 != null && (productGalleryDialog = thumbnailGalleryDialog2.getProductGalleryDialog()) != null && (primaryButton = productGalleryDialog.getPrimaryButton()) != null) {
            productScrollToButton = primaryButton.getProductScrollToButton();
        }
        return new ProductFullGalleryData(str, title, listM174598d, productScrollToButton);
    }

    @NotNull
    /* renamed from: e */
    public static final ProductGroupImage m95945e(@NotNull ProductFullGalleryData productFullGalleryData, @NotNull String selection, @NotNull ProductFullGalleryConfig config, @NotNull String productId) {
        Object next;
        Intrinsics.checkNotNullParameter(productFullGalleryData, "<this>");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(productId, "productId");
        List<ProductImageGallery.CategorizedImage> listM90698a = productFullGalleryData.m90698a();
        ProductCategorizedImages productCategorizedImages = null;
        if (listM90698a != null) {
            Iterator<T> it = listM90698a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((ProductImageGallery.CategorizedImage) next).getProductCategorizedImages().getCategoryId(), selection)) {
                    break;
                }
            }
            ProductImageGallery.CategorizedImage categorizedImage = (ProductImageGallery.CategorizedImage) next;
            if (categorizedImage != null) {
                productCategorizedImages = categorizedImage.getProductCategorizedImages();
            }
        }
        return new ProductGroupImage(productCategorizedImages, Integer.valueOf(config.getCurrentIndex()), productId);
    }
}
