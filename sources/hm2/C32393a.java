package hm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fm2.C27606t0;
import fm2.ProductCarouselConfigState;
import gm2.EnumC30350d;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductCategorizedImages;
import p453ns.ProductImageGallery;

/* compiled from: ProductGalleryExtensions.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lns/m0;", "Lns/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lns/m0;)Lns/m;", "Lfm2/d;", "configState", "", "Lns/m$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lns/m0;Lfm2/d;)Ljava/util/List;", "", "d", "(Lns/m0;Lfm2/d;)Z", "b", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hm2.a */
/* loaded from: classes2.dex */
public final class C32393a {
    @NotNull
    /* renamed from: a */
    public static final List<ProductCategorizedImages.CategoryContent> m95937a(ProductImageGallery productImageGallery, @NotNull ProductCarouselConfigState configState) {
        Intrinsics.checkNotNullParameter(configState, "configState");
        List<ProductCategorizedImages.CategoryContent> listM95938b = m95938b(productImageGallery, configState);
        return listM95938b == null ? C27606t0.m81999Y0() : listM95938b;
    }

    /* renamed from: b */
    public static final List<ProductCategorizedImages.CategoryContent> m95938b(ProductImageGallery productImageGallery, ProductCarouselConfigState productCarouselConfigState) {
        ProductCategorizedImages.CategoryContent categoryContentM82016e1;
        List<ProductImageGallery.CategorizedImage> listM174598d;
        Object next;
        ProductCategorizedImages productCategorizedImages;
        List<ProductCategorizedImages.CategoryContent> listM174580d;
        if (productImageGallery != null && (listM174598d = productImageGallery.m174598d()) != null) {
            Iterator<T> it = listM174598d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((ProductImageGallery.CategorizedImage) next).getProductCategorizedImages().getCategoryId(), productImageGallery.getCategoryIdAll())) {
                    break;
                }
            }
            ProductImageGallery.CategorizedImage categorizedImage = (ProductImageGallery.CategorizedImage) next;
            if (categorizedImage != null && (productCategorizedImages = categorizedImage.getProductCategorizedImages()) != null && (listM174580d = productCategorizedImages.m174580d()) != null) {
                if (listM174580d.isEmpty()) {
                    listM174580d = null;
                }
                if (listM174580d != null) {
                    return listM174580d;
                }
            }
        }
        String firstProductImage = productCarouselConfigState.getFirstProductImage();
        if (firstProductImage == null || (categoryContentM82016e1 = C27606t0.m82016e1(firstProductImage)) == null) {
            return null;
        }
        return C41062e.m123518e(categoryContentM82016e1);
    }

    /* renamed from: c */
    public static final ProductCategorizedImages m95939c(@NotNull ProductImageGallery productImageGallery) {
        Object next;
        Intrinsics.checkNotNullParameter(productImageGallery, "<this>");
        Iterator<T> it = productImageGallery.m174598d().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ProductImageGallery.CategorizedImage) next).getProductCategorizedImages().getCategoryId(), EnumC30350d.f113549e.getValue())) {
                break;
            }
        }
        ProductImageGallery.CategorizedImage categorizedImage = (ProductImageGallery.CategorizedImage) next;
        if (categorizedImage != null) {
            return categorizedImage.getProductCategorizedImages();
        }
        return null;
    }

    /* renamed from: d */
    public static final boolean m95940d(@NotNull ProductImageGallery productImageGallery, @NotNull ProductCarouselConfigState configState) {
        Intrinsics.checkNotNullParameter(productImageGallery, "<this>");
        Intrinsics.checkNotNullParameter(configState, "configState");
        if (m95938b(productImageGallery, configState) != null) {
            return !r1.isEmpty();
        }
        return false;
    }
}
