package com.expedia.bookings.storefront.mojo.adapterpreviews;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.carousel.MJCarouselViewKt;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MJCarouselElementPreview.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "MJCarouselElementPreview", "(Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MJCarouselElementPreviewKt {
    @NoTestCoverageGenerated
    public static final void MJCarouselElementPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1461994572);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1461994572, i14, -1, "com.expedia.bookings.storefront.mojo.adapterpreviews.MJCarouselElementPreview (MJCarouselElementPreview.kt:13)");
            }
            ImageElement imageElement = new ImageElement();
            imageElement.setSrc("https://a.travel-assets.com/findyours-php/viewfinder/images/res70/84000/84621-Paris.jpg");
            imageElement.setAccessibilityLabel("Paris");
            imageElement.setAspectRatio("ratio3x4");
            imageElement.setFit("contain");
            ImageElement imageElement2 = new ImageElement();
            imageElement2.setSrc("https://a.travel-assets.com/findyours-php/viewfinder/images/res70/84000/84621-Paris.jpg");
            imageElement2.setAccessibilityLabel("Paris");
            imageElement2.setAspectRatio("ratio3x4");
            imageElement2.setFit("contain");
            ImageElement imageElement3 = new ImageElement();
            imageElement3.setSrc("https://a.travel-assets.com/findyours-php/viewfinder/images/res70/84000/84621-Paris.jpg");
            imageElement3.setAccessibilityLabel("Paris");
            imageElement3.setAspectRatio("ratio3x4");
            imageElement3.setFit("contain");
            ImageElement imageElement4 = new ImageElement();
            imageElement4.setSrc("https://a.travel-assets.com/findyours-php/viewfinder/images/res70/84000/84621-Paris.jpg");
            imageElement4.setAccessibilityLabel("Paris");
            imageElement4.setAspectRatio("ratio3x4");
            imageElement4.setFit("contain");
            CarouselElement carouselElement = new CarouselElement();
            carouselElement.setChildren(C41063f.m123530q(imageElement, imageElement2, imageElement3, imageElement4));
            carouselElement.setPeek(Boolean.TRUE);
            carouselElement.setVisibleItemCount(C41077t.m123592l(TuplesKt.m122991a("small", 1), TuplesKt.m122991a("medium", 2), TuplesKt.m122991a("large", 3), TuplesKt.m122991a("extraLarge", 4)));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            MJCarouselViewKt.MJCarouselView(carouselElement, null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.storefront.mojo.adapterpreviews.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJCarouselElementPreviewKt.MJCarouselElementPreview$lambda$6(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJCarouselElementPreview$lambda$6(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJCarouselElementPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
