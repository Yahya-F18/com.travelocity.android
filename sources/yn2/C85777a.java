package yn2;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import em2.C25173a;
import fm2.AbstractC27554c;
import fm2.ProductCarouselConfigState;
import gm2.EnumC30365s;
import gm2.ProductFullGalleryData;
import gm2.ProductGalleryAnalyticsData;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductCategorizedImages;
import p453ns.ProductImageGallery;
import p453ns.ProductImageInfo;
import sl2.C69233d;
import tz2.InterfaceC74590v;
import ul2.InterfaceC75958b;
import vj0.InterfaceC77835d;

/* compiled from: ProductCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJE\u0010'\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010%H\u0001¢\u0006\u0004\b'\u0010(J!\u0010,\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u001f2\b\u0010+\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\f2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001fH\u0001¢\u0006\u0004\b6\u00107JO\u0010<\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\n2\b\u0010$\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u00108\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010\n2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020H0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010FR\u001c\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010FR&\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001f0M8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bN\u0010O\u0012\u0004\bR\u0010S\u001a\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001f0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010FR\u001c\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010FR\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010FR\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001f0[8F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020H0[8F¢\u0006\u0006\u001a\u0004\b_\u0010]R\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001f0[8F¢\u0006\u0006\u001a\u0004\ba\u0010]R\u0019\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0[8F¢\u0006\u0006\u001a\u0004\bc\u0010]R\u0019\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020[8F¢\u0006\u0006\u001a\u0004\be\u0010]¨\u0006f"}, m122960d2 = {"Lyn2/a;", "Landroidx/lifecycle/d1;", "Lul2/b;", "productCarouselAnalytics", "Ltz2/v;", "tracking", "Lvj0/d;", "signalProvider", "<init>", "(Lul2/b;Ltz2/v;Lvj0/d;)V", "", "imageUrl", "", "A3", "(Ljava/lang/String;)V", "Lfm2/c;", "action", "u3", "(Lfm2/c;)V", "componentName", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "errorName", "errorDescription", "Lgm2/s;", "event", "v3", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgm2/s;)V", "Lgm2/l;", "productGalleryAnalyticsData", "w3", "(Ltz2/v;Lgm2/l;)V", "", "isSwipeRight", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "productId", "imageListSize", "Lns/v0$a;", "imageAnalytics", "y3", "(ZILtz2/v;Ljava/lang/String;Ljava/lang/Integer;Lns/v0$a;)V", "shouldShow", "Lfm2/c$a;", "galleryDialogData", "z3", "(ZLfm2/c$a;)V", "Lns/m0;", "data", "C3", "(Lns/m0;)V", "Lgm2/k;", "fullGalleryData", "B3", "(Lgm2/k;)V", "x3", "(Z)Z", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Lgm2/l$a;", "interactionType", "r3", "(ILjava/lang/String;Ljava/lang/Integer;Lns/v0$a;Ljava/lang/String;Ljava/lang/String;Lgm2/l$a;)Lgm2/l;", "d", "Lul2/b;", "e", "Ltz2/v;", PhoneLaunchActivity.TAG, "Lvj0/d;", "Law3/e0;", "g", "Law3/e0;", "_shouldScrollToRooms", "Lfm2/d;", "h", "_carouselUiConfigState", "i", "galleryState", "Ln0/i1;", "j", "Ln0/i1;", "getCategorisedAllImagesPresent$product_productionRelease", "()Ln0/i1;", "getCategorisedAllImagesPresent$product_productionRelease$annotations", "()V", "categorisedAllImagesPresent", "k", "_shouldShowFullScreenDialog", "l", "_dialogData", "m", "_fullGalleryData", "Law3/s0;", "s3", "()Law3/s0;", "shouldScrollToRooms", "o3", "carouselUiConfigState", "t3", "shouldShowFullScreenDialog", "p3", "dialogData", "q3", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yn2.a */
/* loaded from: classes2.dex */
public final class C85777a extends AbstractC4086d1 {

    /* renamed from: n */
    public static final int f353784n = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75958b productCarouselAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _shouldScrollToRooms;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ProductCarouselConfigState> _carouselUiConfigState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ProductImageGallery> galleryState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> categorisedAllImagesPresent;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _shouldShowFullScreenDialog;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC27554c.GalleryDialog> _dialogData;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ProductFullGalleryData> _fullGalleryData;

    public C85777a(@NotNull InterfaceC75958b productCarouselAnalytics, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(productCarouselAnalytics, "productCarouselAnalytics");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.productCarouselAnalytics = productCarouselAnalytics;
        this.tracking = tracking;
        this.signalProvider = signalProvider;
        Boolean bool = Boolean.FALSE;
        this._shouldScrollToRooms = C5629u0.m25784a(bool);
        this._carouselUiConfigState = C5629u0.m25784a(new ProductCarouselConfigState(null, 0, false, null, false, true, 31, null));
        this.galleryState = C5629u0.m25784a(null);
        this.categorisedAllImagesPresent = C53513x2.m167685f(bool, null, 2, null);
        this._shouldShowFullScreenDialog = C5629u0.m25784a(bool);
        this._dialogData = C5629u0.m25784a(null);
        this._fullGalleryData = C5629u0.m25784a(null);
    }

    /* renamed from: A3 */
    public final void m269329A3(String imageUrl) {
        if (Intrinsics.m123810e(this._carouselUiConfigState.getValue().getFirstProductImage(), imageUrl)) {
            return;
        }
        InterfaceC5597e0<ProductCarouselConfigState> interfaceC5597e0 = this._carouselUiConfigState;
        while (true) {
            ProductCarouselConfigState value = interfaceC5597e0.getValue();
            String str = imageUrl;
            if (interfaceC5597e0.compareAndSet(value, ProductCarouselConfigState.m81931b(value, null, 0, false, str, false, false, 55, null))) {
                return;
            } else {
                imageUrl = str;
            }
        }
    }

    /* renamed from: B3 */
    public final void m269330B3(@NotNull ProductFullGalleryData fullGalleryData) {
        Intrinsics.checkNotNullParameter(fullGalleryData, "fullGalleryData");
        this._fullGalleryData.setValue(fullGalleryData);
    }

    /* renamed from: C3 */
    public final void m269331C3(@NotNull ProductImageGallery data) {
        List<ProductCategorizedImages.CategoryContent> listM174580d;
        Object next;
        Object next2;
        ProductCategorizedImages productCategorizedImages;
        ProductCategorizedImages productCategorizedImages2;
        Intrinsics.checkNotNullParameter(data, "data");
        this.galleryState.setValue(data);
        String categoryIdAll = data.getCategoryIdAll();
        Iterator<T> it = data.m174598d().iterator();
        while (true) {
            listM174580d = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((ProductImageGallery.CategorizedImage) next).getProductCategorizedImages().getCategoryId(), categoryIdAll)) {
                    break;
                }
            }
        }
        ProductImageGallery.CategorizedImage categorizedImage = (ProductImageGallery.CategorizedImage) next;
        List<ProductCategorizedImages.Image> listM174585i = (categorizedImage == null || (productCategorizedImages2 = categorizedImage.getProductCategorizedImages()) == null) ? null : productCategorizedImages2.m174585i();
        Iterator<T> it4 = data.m174598d().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it4.next();
                if (Intrinsics.m123810e(((ProductImageGallery.CategorizedImage) next2).getProductCategorizedImages().getCategoryId(), categoryIdAll)) {
                    break;
                }
            }
        }
        ProductImageGallery.CategorizedImage categorizedImage2 = (ProductImageGallery.CategorizedImage) next2;
        if (categorizedImage2 != null && (productCategorizedImages = categorizedImage2.getProductCategorizedImages()) != null) {
            listM174580d = productCategorizedImages.m174580d();
        }
        InterfaceC53449i1<Boolean> interfaceC53449i1 = this.categorisedAllImagesPresent;
        boolean zIsEmpty = true;
        if (listM174580d != null) {
            zIsEmpty = true ^ listM174580d.isEmpty();
        } else if (listM174585i == null || listM174585i.isEmpty()) {
            zIsEmpty = false;
        }
        interfaceC53449i1.setValue(Boolean.valueOf(zIsEmpty));
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<ProductCarouselConfigState> m269332o3() {
        return this._carouselUiConfigState;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<AbstractC27554c.GalleryDialog> m269333p3() {
        return this._dialogData;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<ProductFullGalleryData> m269334q3() {
        return this._fullGalleryData;
    }

    /* renamed from: r3 */
    public final ProductGalleryAnalyticsData m269335r3(int index, String productId, Integer imageListSize, ProductImageInfo.Analytics imageAnalytics, String referrerId, String linkName, ProductGalleryAnalyticsData.a interactionType) {
        return new ProductGalleryAnalyticsData(referrerId, productId, linkName, Integer.valueOf(index), imageListSize, null, imageAnalytics, interactionType, 32, null);
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5625s0<Boolean> m269336s3() {
        return this._shouldScrollToRooms;
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<Boolean> m269337t3() {
        return this._shouldShowFullScreenDialog;
    }

    /* renamed from: u3 */
    public final void m269338u3(@NotNull AbstractC27554c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC27554c.b) {
            m269340w3(this.tracking, ((AbstractC27554c.b) action).getProductGalleryAnalyticsData());
            return;
        }
        if (action instanceof AbstractC27554c.c) {
            AbstractC27554c.c cVar = (AbstractC27554c.c) action;
            m269342y3(cVar.getIsSwipeRight(), cVar.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String(), this.tracking, cVar.getProductId(), cVar.getImageListSize(), cVar.getImageAnalytics());
            return;
        }
        if (action instanceof AbstractC27554c.GalleryDialog) {
            m269343z3(true, (AbstractC27554c.GalleryDialog) action);
            return;
        }
        if (action instanceof AbstractC27554c.e) {
            m269343z3(false, null);
            return;
        }
        if (!(action instanceof AbstractC27554c.f)) {
            if (!(action instanceof AbstractC27554c.ProductGalleryVideoTracking)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC27554c.ProductGalleryVideoTracking productGalleryVideoTracking = (AbstractC27554c.ProductGalleryVideoTracking) action;
            m269339v3(this.tracking, productGalleryVideoTracking.getComponentName(), productGalleryVideoTracking.getServerPayload(), productGalleryVideoTracking.getErrorName(), productGalleryVideoTracking.getErrorDescription(), productGalleryVideoTracking.getEvent());
            return;
        }
        AbstractC27554c.f fVar = (AbstractC27554c.f) action;
        this._shouldScrollToRooms.setValue(Boolean.valueOf(fVar.getShouldScroll()));
        if (fVar.getShouldScroll()) {
            this.signalProvider.publish(new C69233d(null, null, 3, null));
        }
    }

    /* renamed from: v3 */
    public final void m269339v3(@NotNull InterfaceC74590v tracking, @NotNull String componentName, String serverPayload, String errorName, String errorDescription, @NotNull EnumC30365s event) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(event, "event");
        this.productCarouselAnalytics.mo237979b(tracking, serverPayload, componentName, errorName, errorDescription, event);
    }

    /* renamed from: w3 */
    public final void m269340w3(@NotNull InterfaceC74590v tracking, @NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(productGalleryAnalyticsData, "productGalleryAnalyticsData");
        this.productCarouselAnalytics.mo237978a(tracking, productGalleryAnalyticsData);
    }

    /* renamed from: x3 */
    public final boolean m269341x3(boolean shouldShow) {
        return shouldShow && this._fullGalleryData.getValue() != null && this.categorisedAllImagesPresent.getValue().booleanValue();
    }

    /* renamed from: y3 */
    public final void m269342y3(boolean isSwipeRight, int index, @NotNull InterfaceC74590v tracking, String productId, Integer imageListSize, ProductImageInfo.Analytics imageAnalytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        ClientSideAnalytics clientSideAnalyticsM74838j = isSwipeRight ? C25173a.f90559a.m74838j(index) : C25173a.f90559a.m74837i(index);
        this.productCarouselAnalytics.mo237978a(tracking, m269335r3(index, productId, imageListSize, imageAnalytics, clientSideAnalyticsM74838j.getReferrerId(), clientSideAnalyticsM74838j.getLinkName(), ProductGalleryAnalyticsData.a.f113598g));
    }

    /* renamed from: z3 */
    public final void m269343z3(boolean shouldShow, AbstractC27554c.GalleryDialog galleryDialogData) {
        this._dialogData.setValue(galleryDialogData);
        this._shouldShowFullScreenDialog.setValue(Boolean.valueOf(m269341x3(shouldShow)));
    }
}
