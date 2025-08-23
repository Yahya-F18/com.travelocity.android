package dm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsOverlayButton;
import ge.EgdsPlainText;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.az2;
import org.jetbrains.annotations.NotNull;
import p214em.ProductVideoAction;
import p214em.ProductVideoInfo;
import p214em.ProductVideoThumbnail;
import p214em.Resolution;
import p453ns.ProductCategorizedContent;
import p453ns.ProductImage;
import p453ns.ProductImageInfo;

/* compiled from: VideosExtensionFunctions.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0006\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0006\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\f\u0010\u0006\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0006\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0006\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0006\u001a\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004*\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0004*\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0004*\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0004*\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lns/i;", "", "p", "(Lns/i;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lns/i;)Ljava/lang/String;", "b", "d", "h", "g", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lns/v0$a;", PhoneLaunchActivity.TAG, "(Lns/i;)Lns/v0$a;", "e", "m", "n", "Lem/s;", "k", "(Lem/s;)Ljava/lang/String;", "j", "i", "l", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dm2.h0 */
/* loaded from: classes2.dex */
public final class C22464h0 {
    /* renamed from: a */
    public static final String m65637a(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductCategorizedContent.OnProductImageInfo onProductImageInfo;
        ProductImageInfo productImageInfo;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        if (m65652p(productCategorizedContent) || (onProductImageInfo = productCategorizedContent.getOnProductImageInfo()) == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null) {
            return null;
        }
        return productImageInfo.getActionAccessibility();
    }

    /* renamed from: b */
    public static final String m65638b(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductImageInfo productImageInfo;
        ProductVideoInfo productVideoInfo;
        ProductVideoInfo.VideoDescription videoDescription;
        EgdsPlainText egdsPlainText;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        if (!m65652p(productCategorizedContent)) {
            ProductCategorizedContent.OnProductImageInfo onProductImageInfo = productCategorizedContent.getOnProductImageInfo();
            if (onProductImageInfo == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null) {
                return null;
            }
            return productImageInfo.getDescription();
        }
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo();
        if (onProductVideoInfo == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null || (videoDescription = productVideoInfo.getVideoDescription()) == null || (egdsPlainText = videoDescription.getEgdsPlainText()) == null) {
            return null;
        }
        return egdsPlainText.getAccessibility();
    }

    /* renamed from: c */
    public static final String m65639c(@NotNull ProductCategorizedContent productCategorizedContent) {
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        return m65652p(productCategorizedContent) ? m65651o(productCategorizedContent) : m65644h(productCategorizedContent);
    }

    /* renamed from: d */
    public static final String m65640d(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductImageInfo productImageInfo;
        ProductImageInfo.Image image;
        ProductImage productImage;
        ProductVideoInfo productVideoInfo;
        ProductVideoInfo.VideoDescription videoDescription;
        EgdsPlainText egdsPlainText;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        if (m65652p(productCategorizedContent)) {
            ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo();
            if (onProductVideoInfo == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null || (videoDescription = productVideoInfo.getVideoDescription()) == null || (egdsPlainText = videoDescription.getEgdsPlainText()) == null) {
                return null;
            }
            return egdsPlainText.getText();
        }
        ProductCategorizedContent.OnProductImageInfo onProductImageInfo = productCategorizedContent.getOnProductImageInfo();
        if (onProductImageInfo == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null || (image = productImageInfo.getImage()) == null || (productImage = image.getProductImage()) == null) {
            return null;
        }
        return productImage.getDescription();
    }

    /* renamed from: e */
    public static final String m65641e(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductImageInfo productImageInfo;
        ProductImageInfo.Image image;
        ProductImage productImage;
        ProductVideoInfo productVideoInfo;
        ProductVideoInfo.Caption caption;
        EgdsPlainText egdsPlainText;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        if (m65652p(productCategorizedContent)) {
            ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo();
            if (onProductVideoInfo == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null || (caption = productVideoInfo.getCaption()) == null || (egdsPlainText = caption.getEgdsPlainText()) == null) {
                return null;
            }
            return egdsPlainText.getText();
        }
        ProductCategorizedContent.OnProductImageInfo onProductImageInfo = productCategorizedContent.getOnProductImageInfo();
        if (onProductImageInfo == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null || (image = productImageInfo.getImage()) == null || (productImage = image.getProductImage()) == null) {
            return null;
        }
        return productImage.getDescription();
    }

    /* renamed from: f */
    public static final ProductImageInfo.Analytics m65642f(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductImageInfo productImageInfo;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        ProductCategorizedContent.OnProductImageInfo onProductImageInfo = productCategorizedContent.getOnProductImageInfo();
        if (onProductImageInfo == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null) {
            return null;
        }
        return productImageInfo.getAnalytics();
    }

    /* renamed from: g */
    public static final String m65643g(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductImageInfo productImageInfo;
        ProductImageInfo.Image image;
        ProductImage productImage;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        ProductCategorizedContent.OnProductImageInfo onProductImageInfo = productCategorizedContent.getOnProductImageInfo();
        if (onProductImageInfo == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null || (image = productImageInfo.getImage()) == null || (productImage = image.getProductImage()) == null) {
            return null;
        }
        return productImage.getDescription();
    }

    /* renamed from: h */
    public static final String m65644h(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductImageInfo productImageInfo;
        ProductImageInfo.Image image;
        ProductImage productImage;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        ProductCategorizedContent.OnProductImageInfo onProductImageInfo = productCategorizedContent.getOnProductImageInfo();
        if (onProductImageInfo == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null || (image = productImageInfo.getImage()) == null || (productImage = image.getProductImage()) == null) {
            return null;
        }
        return productImage.getUrl();
    }

    /* renamed from: i */
    public static final String m65645i(@NotNull ProductVideoInfo productVideoInfo) {
        Intrinsics.checkNotNullParameter(productVideoInfo, "<this>");
        return productVideoInfo.getErrorAnalytics();
    }

    /* renamed from: j */
    public static final String m65646j(@NotNull ProductVideoInfo productVideoInfo) {
        Object next;
        ProductVideoAction productVideoAction;
        Intrinsics.checkNotNullParameter(productVideoInfo, "<this>");
        List<ProductVideoInfo.Action> listM74687a = productVideoInfo.m74687a();
        if (listM74687a != null) {
            Iterator<T> it = listM74687a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ProductVideoInfo.Action) next).getProductVideoAction().getActionType() == az2.f188203j) {
                    break;
                }
            }
            ProductVideoInfo.Action action = (ProductVideoInfo.Action) next;
            if (action != null && (productVideoAction = action.getProductVideoAction()) != null) {
                return productVideoAction.getClickAnalytics();
            }
        }
        return null;
    }

    /* renamed from: k */
    public static final String m65647k(@NotNull ProductVideoInfo productVideoInfo) {
        Object next;
        ProductVideoAction productVideoAction;
        Intrinsics.checkNotNullParameter(productVideoInfo, "<this>");
        List<ProductVideoInfo.Action> listM74687a = productVideoInfo.m74687a();
        if (listM74687a != null) {
            Iterator<T> it = listM74687a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ProductVideoInfo.Action) next).getProductVideoAction().getActionType() == az2.f188204k) {
                    break;
                }
            }
            ProductVideoInfo.Action action = (ProductVideoInfo.Action) next;
            if (action != null && (productVideoAction = action.getProductVideoAction()) != null) {
                return productVideoAction.getClickAnalytics();
            }
        }
        return null;
    }

    /* renamed from: l */
    public static final String m65648l(@NotNull ProductVideoInfo productVideoInfo) {
        Object next;
        ProductVideoAction productVideoAction;
        ProductVideoAction.Button button;
        EgdsOverlayButton egdsOverlayButton;
        Intrinsics.checkNotNullParameter(productVideoInfo, "<this>");
        List<ProductVideoInfo.Action> listM74687a = productVideoInfo.m74687a();
        if (listM74687a != null) {
            Iterator<T> it = listM74687a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ProductVideoInfo.Action) next).getProductVideoAction().getActionType() == az2.f188204k) {
                    break;
                }
            }
            ProductVideoInfo.Action action = (ProductVideoInfo.Action) next;
            if (action != null && (productVideoAction = action.getProductVideoAction()) != null && (button = productVideoAction.getButton()) != null && (egdsOverlayButton = button.getEgdsOverlayButton()) != null) {
                return egdsOverlayButton.getAccessibility();
            }
        }
        return null;
    }

    /* renamed from: m */
    public static final String m65649m(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductVideoInfo productVideoInfo;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo();
        if (onProductVideoInfo == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null) {
            return null;
        }
        return productVideoInfo.getVideoAnalytics();
    }

    /* renamed from: n */
    public static final String m65650n(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductVideoInfo productVideoInfo;
        ProductVideoInfo.Thumbnail thumbnail;
        ProductVideoThumbnail productVideoThumbnail;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo();
        if (onProductVideoInfo == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null || (thumbnail = productVideoInfo.getThumbnail()) == null || (productVideoThumbnail = thumbnail.getProductVideoThumbnail()) == null) {
            return null;
        }
        return productVideoThumbnail.getThumbnailClickAnalytics();
    }

    /* renamed from: o */
    public static final String m65651o(@NotNull ProductCategorizedContent productCategorizedContent) {
        ProductVideoInfo productVideoInfo;
        ProductVideoInfo.Thumbnail thumbnail;
        ProductVideoThumbnail productVideoThumbnail;
        List<ProductVideoThumbnail.ImageResolution> listM74424a;
        ProductVideoThumbnail.ImageResolution imageResolution;
        Resolution resolution;
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo();
        if (onProductVideoInfo == null || (productVideoInfo = onProductVideoInfo.getProductVideoInfo()) == null || (thumbnail = productVideoInfo.getThumbnail()) == null || (productVideoThumbnail = thumbnail.getProductVideoThumbnail()) == null || (listM74424a = productVideoThumbnail.m74424a()) == null || (imageResolution = (ProductVideoThumbnail.ImageResolution) CollectionsKt.m123365x0(listM74424a, 0)) == null || (resolution = imageResolution.getResolution()) == null) {
            return null;
        }
        return resolution.getUrl();
    }

    /* renamed from: p */
    public static final boolean m65652p(@NotNull ProductCategorizedContent productCategorizedContent) {
        Intrinsics.checkNotNullParameter(productCategorizedContent, "<this>");
        ProductCategorizedContent.OnProductVideoInfo onProductVideoInfo = productCategorizedContent.getOnProductVideoInfo();
        return (onProductVideoInfo != null ? onProductVideoInfo.getProductVideoInfo() : null) != null;
    }
}
