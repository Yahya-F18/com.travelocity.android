package hn2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import ju3.C38171b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p658v0.C76975c;
import pq1.C60875j;
import sl2.C69244g;

/* compiled from: ProductReviewsListLoadingUI.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "skeletonCardsToShow", "", "b", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hn2.r0 */
/* loaded from: classes2.dex */
public final class C32479r0 {

    /* compiled from: ProductReviewsListLoadingUI.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hn2.r0$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f122107d;

        public a(Integer num) {
            this.f122107d = num;
        }

        /* renamed from: a */
        public final void m96098a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(74682161, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewsListLoadingUI.<anonymous> (ProductReviewsListLoadingUI.kt:25)");
            }
            Integer num = this.f122107d;
            interfaceC3048a.mo12271u(1740722936);
            int iM114355d = num == null ? C38171b.m114355d((float) Math.floor(BoxWithConstraints.mo7531g() / C18518c.f60317a.m48199L4(interfaceC3048a, C18518c.f60318b))) : num.intValue();
            interfaceC3048a.mo12262r();
            C60875j.m190244t(iM114355d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m96098a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m96096b(final Integer num, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(784677319);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(num) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                num = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(784677319, i16, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewsListLoadingUI (ProductReviewsListLoadingUI.kt:18)");
            }
            C2027m.m7517a(C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7569d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), C69244g.m216361a(interfaceC3048aMo12172C, 0), 0.0f, 2, null), "ReviewListLoading"), null, false, C76975c.m241308e(74682161, true, new a(num), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hn2.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32479r0.m96097c(num, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m96097c(Integer num, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96096b(num, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
