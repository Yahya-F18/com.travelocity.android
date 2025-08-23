package tm2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lp0;
import org.jetbrains.annotations.NotNull;
import p449nk.ProductLocationQuery;
import p658v0.C76975c;
import p825zx.ShoppingOverlay;
import p825zx.ShoppingOverlayContainer;
import pk.ProductLocation;
import pk.ProductLocationContent;
import pk.ProductLocationImagesSection;
import pk.ProductLocationLandmarksContent;
import pk.ProductLocationMapContent;
import ql2.AbstractC62635p;
import ql2.InterfaceC62620a;
import tz2.InterfaceC74590v;
import vm2.C78061o;

/* compiled from: ProductLocationContentProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Ltm2/r;", "Lql2/p;", "Lpk/a$b;", "Lnk/b$c;", "location", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "mapConfiguration", "", "isTabletMode", "<init>", "(Lnk/b$c;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Z)V", "contentData", "Lzx/d0;", "overlayData", "", "R", "(Lpk/a$b;Lzx/d0;)Ljava/lang/String;", "Q", "contentId", "P", "(Ljava/lang/String;)Lpk/a$b;", "Lql2/a;", "actionPattern", "Ltz2/v;", "tracking", "", "b", "(Lql2/a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lnk/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "d", "Z", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm2.r */
/* loaded from: classes2.dex */
public class C73735r extends AbstractC62635p<ProductLocation.Content> {

    /* renamed from: b, reason: from kotlin metadata */
    public final ProductLocationQuery.Location location;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EGMapConfiguration mapConfiguration;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isTabletMode;

    /* compiled from: ProductLocationContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.r$a */
    public static final class a implements Function4<ProductLocation.Content, lp0, InterfaceC3048a, Integer, Unit> {
        public a() {
        }

        /* renamed from: a */
        public final void m232428a(ProductLocation.Content contentData, lp0 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            ProductLocation productLocation;
            ProductLocation.ImagesSection imagesSection;
            ProductLocation productLocation2;
            Intrinsics.checkNotNullParameter(contentData, "contentData");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1876783636, i14, -1, "com.eg.shareduicomponents.product.location.ProductLocationContentProvider.Content.<anonymous> (ProductLocationContentProvider.kt:51)");
            }
            ProductLocationContent productLocationContent = contentData.getProductLocationContentContainer().getContent().getProductLocationContent();
            ProductLocationContent.OnProductLocationLandmarksContent onProductLocationLandmarksContent = productLocationContent.getOnProductLocationLandmarksContent();
            ProductLocationImagesSection productLocationImagesSection = null;
            ProductLocationLandmarksContent productLocationLandmarksContent = onProductLocationLandmarksContent != null ? onProductLocationLandmarksContent.getProductLocationLandmarksContent() : null;
            ProductLocationContent.OnProductLocationMapContent onProductLocationMapContent = productLocationContent.getOnProductLocationMapContent();
            ProductLocationMapContent productLocationMapContent = onProductLocationMapContent != null ? onProductLocationMapContent.getProductLocationMapContent() : null;
            if (productLocationLandmarksContent != null) {
                interfaceC3048a.mo12271u(-900029124);
                Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
                ProductLocationQuery.Location location = C73735r.this.location;
                List<ProductLocation.Content> listM188603b = (location == null || (productLocation2 = location.getProductLocation()) == null) ? null : productLocation2.m188603b();
                ProductLocationQuery.Location location2 = C73735r.this.location;
                if (location2 != null && (productLocation = location2.getProductLocation()) != null && (imagesSection = productLocation.getImagesSection()) != null) {
                    productLocationImagesSection = imagesSection.getProductLocationImagesSection();
                }
                C73723n.m232399k(modifierM6667f, productLocationLandmarksContent, listM188603b, productLocationImagesSection, C73735r.this.isTabletMode, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (productLocationMapContent != null) {
                interfaceC3048a.mo12271u(-899505689);
                C78061o.m245269v(null, productLocationMapContent, C73735r.this.mapConfiguration, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-899335592);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(ProductLocation.Content content, lp0 lp0Var, InterfaceC3048a interfaceC3048a, Integer num) {
            m232428a(content, lp0Var, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C73735r(ProductLocationQuery.Location location, @NotNull EGMapConfiguration mapConfiguration, boolean z14) {
        Intrinsics.checkNotNullParameter(mapConfiguration, "mapConfiguration");
        this.location = location;
        this.mapConfiguration = mapConfiguration;
        this.isTabletMode = z14;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public ProductLocation.Content mo63541e(String contentId) {
        ProductLocation productLocation;
        List<ProductLocation.Content> listM188603b;
        ProductLocationQuery.Location location = this.location;
        Object obj = null;
        if (location == null || (productLocation = location.getProductLocation()) == null || (listM188603b = productLocation.m188603b()) == null) {
            return null;
        }
        Iterator<T> it = listM188603b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((ProductLocation.Content) next).getProductLocationContentContainer().getContentId(), contentId)) {
                obj = next;
                break;
            }
        }
        return (ProductLocation.Content) obj;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public String mo63540c(@NotNull ProductLocation.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public String mo63542f(@NotNull ProductLocation.Content contentData, @NotNull ShoppingOverlayContainer overlayData) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        ShoppingOverlay.OnEGDSSheet onEGDSSheetMo194929J = mo194929J(overlayData);
        if (onEGDSSheetMo194929J != null) {
            return onEGDSSheetMo194929J.getCloseText();
        }
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: b */
    public void mo63539b(@NotNull InterfaceC62620a actionPattern, InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionPattern, "actionPattern");
        interfaceC3048a.mo12271u(1068775534);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1068775534, i14, -1, "com.eg.shareduicomponents.product.location.ProductLocationContentProvider.Content (ProductLocationContentProvider.kt:49)");
        }
        m194925B(interfaceC74590v, null, null, C76975c.m241308e(1876783636, true, new a(), interfaceC3048a, 54), interfaceC3048a, ((i14 >> 3) & 14) | 3072 | ((i14 << 6) & 57344), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
