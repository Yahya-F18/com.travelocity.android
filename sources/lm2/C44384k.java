package lm2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import gm2.GallerySeeAllReviewsButtonCLickData;
import gm2.GallerySeeAllReviewsButtonCLickSignal;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductCategorizedImages;
import p453ns.ProductDialogTriggerButton;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ProductCategorizedImagesGalleryButton.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lns/m$c;", "button", "", "productId", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lns/m$c;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "signalProvider", PhoneLaunchActivity.TAG, "(Lvj0/d;Ljava/lang/String;)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lm2.k */
/* loaded from: classes2.dex */
public final class C44384k {
    /* renamed from: c */
    public static final void m139743c(@NotNull final Modifier modifier, @NotNull final ProductCategorizedImages.GalleryButton button, @NotNull final String productId, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(productId, "productId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-802072951);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(button) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(productId) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-802072951, i15, -1, "com.eg.shareduicomponents.product.gallery.photoGalleryList.components.ProductCategorizedImagesGalleryButton (ProductCategorizedImagesGalleryButton.kt:23)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ProductDialogTriggerButton.Button button2 = button.getProductDialogTriggerButton().getButton();
            final ProductDialogTriggerButton.OnUISecondaryButton onUISecondaryButton = button2 != null ? button2.getOnUISecondaryButton() : null;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340253g), null, onUISecondaryButton != null ? onUISecondaryButton.getPrimary() : null, false, true, false, null, 106, null);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "productGallerySeeAllReviewsButton");
            interfaceC3048aMo12172C.mo12271u(-294549670);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(onUISecondaryButton) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lm2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44384k.m139744d(onUISecondaryButton, interfaceC77835d, productId, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lm2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44384k.m139745e(modifier, button, productId, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m139744d(ProductDialogTriggerButton.OnUISecondaryButton onUISecondaryButton, InterfaceC77835d interfaceC77835d, String str, InterfaceC74590v interfaceC74590v) {
        ProductDialogTriggerButton.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics = (onUISecondaryButton == null || (analytics = onUISecondaryButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        m139746f(interfaceC77835d, str);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m139745e(Modifier modifier, ProductCategorizedImages.GalleryButton galleryButton, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139743c(modifier, galleryButton, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m139746f(InterfaceC77835d interfaceC77835d, String str) {
        interfaceC77835d.publish(new GallerySeeAllReviewsButtonCLickSignal(null, new GallerySeeAllReviewsButtonCLickData(str), 1, null));
    }
}
