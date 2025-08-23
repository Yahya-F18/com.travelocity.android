package hq1;

import android.content.Context;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSRatingView;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qr1.IconRatingVO;

/* compiled from: IconRating.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lqr1/i;", "vo", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lqr1/i;Landroidx/compose/runtime/a;I)V", "", PhoneLaunchActivity.TAG, "(Lqr1/i;)Z", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hq1.d */
/* loaded from: classes18.dex */
public final class C32721d {
    /* renamed from: c */
    public static final void m96934c(final IconRatingVO iconRatingVO, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-914337574);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(iconRatingVO) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-914337574, i15, -1, "com.eg.shareduicomponents.common.composable.egds.IconRating (IconRating.kt:11)");
            }
            IconRatingVO iconRatingVO2 = null;
            if (iconRatingVO != null && m96937f(iconRatingVO)) {
                iconRatingVO2 = iconRatingVO;
            }
            if (iconRatingVO2 != null) {
                interfaceC3048aMo12172C.mo12271u(758079873);
                boolean z14 = (i15 & 14) == 4;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hq1.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32721d.m96935d(iconRatingVO, (Context) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C3593e.m15452a((Function1) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hq1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32721d.m96936e(iconRatingVO, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final EGDSRatingView m96935d(IconRatingVO iconRatingVO, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EGDSRatingView eGDSRatingView = new EGDSRatingView(context, null, 2, null);
        Float ratingValue = iconRatingVO.getRatingValue();
        if (ratingValue != null) {
            eGDSRatingView.setRating(ratingValue.floatValue());
        }
        eGDSRatingView.setUseAlternateIcon(iconRatingVO.getUseAlternateIcon());
        String accessibility = iconRatingVO.getAccessibility();
        if (accessibility != null) {
            eGDSRatingView.setContentDescription(accessibility);
        }
        return eGDSRatingView;
    }

    /* renamed from: e */
    public static final Unit m96936e(IconRatingVO iconRatingVO, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m96934c(iconRatingVO, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final boolean m96937f(IconRatingVO iconRatingVO) {
        return (iconRatingVO == null || iconRatingVO.getRatingValue() == null || iconRatingVO.getRatingValue().floatValue() <= 0.0f) ? false : true;
    }
}
