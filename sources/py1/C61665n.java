package py1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ly1.InterfaceC45644m0;
import org.jetbrains.annotations.NotNull;
import p709wm.DestinationRecommendationGuidanceQuery;
import uz2.AbstractC76863d;

/* compiled from: DestinationGuidanceCarousel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aA\u0010\u000b\u001a\u00020\t2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwm/e$c;", "state", "Lly1/m0;", "linkClickListener", "", "accessibilityButton", "Lkotlin/Function0;", "", "onClickBannerAction", "b", "(Ln0/d3;Lly1/m0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py1.n */
/* loaded from: classes18.dex */
public final class C61665n {
    /* renamed from: b */
    public static final void m192392b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DestinationRecommendationGuidanceQuery.Data>> state, @NotNull InterfaceC45644m0 linkClickListener, @NotNull String accessibilityButton, @NotNull Function0<Unit> onClickBannerAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        final String str;
        final InterfaceC45644m0 interfaceC45644m0;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        Intrinsics.checkNotNullParameter(accessibilityButton, "accessibilityButton");
        Intrinsics.checkNotNullParameter(onClickBannerAction, "onClickBannerAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1215633529);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(accessibilityButton) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickBannerAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onClickBannerAction;
            str = accessibilityButton;
            interfaceC45644m0 = linkClickListener;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1215633529, i15, -1, "com.eg.shareduicomponents.destination.guidance.DestinationGuidanceCarousel (DestinationGuidanceCarousel.kt:19)");
            }
            AbstractC76863d<DestinationRecommendationGuidanceQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1389113965);
                DestinationRecommendationGuidanceQuery.Data dataMo240752a = state.getValue().mo240752a();
                DestinationRecommendationGuidanceQuery.RecommendationCarousel recommendationCarousel = dataMo240752a != null ? dataMo240752a.getRecommendationCarousel() : null;
                if (recommendationCarousel == null) {
                    function0 = onClickBannerAction;
                    str = accessibilityButton;
                    interfaceC45644m0 = linkClickListener;
                } else {
                    C61663l.m192380p(recommendationCarousel, linkClickListener, accessibilityButton, onClickBannerAction, interfaceC3048aMo12172C, i15 & 8176);
                    interfaceC45644m0 = linkClickListener;
                    str = accessibilityButton;
                    function0 = onClickBannerAction;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function0 = onClickBannerAction;
                str = accessibilityButton;
                interfaceC45644m0 = linkClickListener;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(-1153176812);
                    C61670s.m192400g(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(-1153190290);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-1388678384);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: py1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61665n.m192393c(state, interfaceC45644m0, str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m192393c(InterfaceC53426d3 interfaceC53426d3, InterfaceC45644m0 interfaceC45644m0, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192392b(interfaceC53426d3, interfaceC45644m0, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
