package hn2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import en2.AbstractC25284i;
import f00.SortAndFilterFragment;
import gn2.C30410b;
import io.ably.lib.transport.Defaults;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;
import qr1.C62963h;
import tz2.InterfaceC74590v;

/* compiled from: ProductReviewSearchItem.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "searchTerm", "Lf00/m1$c;", "searchData", "", "isNativePLVC", "Lkotlin/Function1;", "Len2/i;", "", "performSearch", "l", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lf00/m1$c;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "searchCallback", "Ln0/i1;", "input", Defaults.ABLY_VERSION_PARAM, "(Lf00/m1$c;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hn2.p0 */
/* loaded from: classes2.dex */
public final class C32473p0 {
    /* JADX WARN: Removed duplicated region for block: B:141:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0108  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m96082l(androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, final f00.SortAndFilterFragment.SortAndFilter r35, boolean r36, kotlin.jvm.functions.Function1<? super en2.AbstractC25284i, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hn2.C32473p0.m96082l(androidx.compose.ui.Modifier, java.lang.String, f00.m1$c, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m96083m(AbstractC25284i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m96084n(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, SortAndFilterFragment.SortAndFilter sortAndFilter, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.mo12973b()) {
            interfaceC53449i1.setValue(Boolean.FALSE);
        } else if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            C30410b.m90846f(interfaceC74590v, sortAndFilter.getInitiatedAnalytics());
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m96085o(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC2642u KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m96086p(InterfaceC53449i1 interfaceC53449i1, Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        if (it.length() == 0) {
            function1.invoke(interfaceC53449i1.getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m96087q(Modifier modifier, String str, SortAndFilterFragment.SortAndFilter sortAndFilter, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96082l(modifier, str, sortAndFilter, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m96088r(Modifier modifier, String str, SortAndFilterFragment.SortAndFilter sortAndFilter, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96082l(modifier, str, sortAndFilter, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final InterfaceC53449i1 m96089s(String str) {
        return C53513x2.m167685f(str, null, 2, null);
    }

    /* renamed from: t */
    public static final InterfaceC53449i1 m96090t() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: u */
    public static final Unit m96091u(Function1 function1, InterfaceC74590v interfaceC74590v, SortAndFilterFragment.SortAndFilter sortAndFilter, InterfaceC3514p2 interfaceC3514p2, String term) {
        Intrinsics.checkNotNullParameter(term, "term");
        function1.invoke(new AbstractC25284i.SEARCH(term));
        C30410b.m90844d(interfaceC74590v, sortAndFilter.getSubmittedAnalytics());
        if (interfaceC3514p2 != null) {
            interfaceC3514p2.mo14995b();
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m96092v(@NotNull final SortAndFilterFragment.SortAndFilter searchData, @NotNull final Function1<? super String, Unit> searchCallback, @NotNull final InterfaceC53449i1<String> input, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
        Intrinsics.checkNotNullParameter(input, "input");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(434193558);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(searchData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchCallback) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(input) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(434193558, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewSearchItemIcon (ProductReviewSearchItem.kt:98)");
            }
            SortAndFilterFragment.Graphic graphic = searchData.getGraphic();
            Icon icon = graphic != null ? graphic.getIcon() : null;
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(1206140444);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
                RoundedCornerShape roundedCornerShapeM8723g = C2329e.m8723g();
                C18516a c18516a = C18516a.f60310a;
                int i17 = C18516a.f60311b;
                Modifier modifierM6777c = C1882e.m6777c(modifierM7352o, c18516a.m47049M2(interfaceC3048aMo12172C, i17), roundedCornerShapeM8723g);
                interfaceC3048aMo12172C.mo12271u(1206151622);
                boolean z14 = ((i15 & 112) == 32) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hn2.o0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32473p0.m96093w(searchCallback, input);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18470y.m46503d(numM195972m.intValue(), EnumC59867a.f237977h, C3519q2.m15206a(C1998d1.m7348k(C2258n.m8471d(modifierM6777c, false, null, null, (Function0) objMo12199O, 7, null), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), "SearchIcon"), icon.getDescription(), c18516a.m47075N2(interfaceC3048aMo12172C, i17), interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hn2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32473p0.m96094x(searchData, searchCallback, input, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m96093w(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m96094x(SortAndFilterFragment.SortAndFilter sortAndFilter, Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m96092v(sortAndFilter, function1, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
