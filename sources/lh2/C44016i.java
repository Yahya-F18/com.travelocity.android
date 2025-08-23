package lh2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.C2646w;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3113f;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import jc2.C36490a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EnumC68191p;
import sy.TravelerSortAndFilter;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: ReviewSearchItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aN\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\t0\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "searchTerm", "Lsy/jz$g;", "searchData", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "performSearch", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lsy/jz$g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "searchCallback", "Ln0/i1;", "input", "p", "(Lsy/jz$g;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lh2.i */
/* loaded from: classes19.dex */
public final class C44016i {
    /* renamed from: i */
    public static final void m138402i(Modifier modifier, @NotNull final String searchTerm, final TravelerSortAndFilter.SortAndFilter sortAndFilter, @NotNull final Function1<? super String, Unit> performSearch, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        float fM48112A5;
        float fM48112A52;
        float fM48461s5;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(performSearch, "performSearch");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(174559616);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(searchTerm) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(sortAndFilter) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(performSearch) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(174559616, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.search.ReviewSearchItem (ReviewSearchItem.kt:48)");
            }
            if (sortAndFilter == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier5 = modifier4;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh2.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C44016i.m138403j(modifier5, searchTerm, sortAndFilter, performSearch, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier6 = modifier4;
            interfaceC3048aMo12172C.mo12271u(-2027501434);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(searchTerm, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-2027496811);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            interfaceC3048aMo12172C.mo12271u(-2027491967);
            boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(sortAndFilter) | interfaceC3048aMo12172C.mo12268t(interfaceC3514p2);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: lh2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44016i.m138408o(performSearch, tracking, sortAndFilter, interfaceC3514p2, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM109008e = C36490a.m109008e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            boolean zM29135e = C6738a.m29135e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            if (zM109008e) {
                interfaceC3048aMo12172C.mo12271u(-2027477572);
                fM48112A5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-2027476740);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48112A5;
            if (zM109008e) {
                interfaceC3048aMo12172C.mo12271u(-2027473988);
                fM48112A52 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else if (zM29135e) {
                interfaceC3048aMo12172C.mo12271u(-2027472324);
                fM48112A52 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2027471140);
                fM48112A52 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            float f15 = fM48112A52;
            if (zM109008e) {
                interfaceC3048aMo12172C.mo12271u(-2027468292);
                fM48461s5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-2027467460);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f16 = fM48461s5;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C1998d1.m7352o(C2043r1.m7573h(modifier6, 0.0f, 1, null), 0.0f, f14, 0.0f, f15, 5, null), null, false, 3, null), "SearchItem");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String label = sortAndFilter.getLabel();
            if (label == null) {
                label = "";
            }
            String str = (String) interfaceC53449i1.getValue();
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(c2038p1.mo7511a(Modifier.INSTANCE, 1.0f, true), 0.0f, f16, 0.0f, 0.0f, 13, null), "SearchTextInput");
            interfaceC3048aMo12172C.mo12271u(-597849206);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(sortAndFilter);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: lh2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44016i.m138405l(interfaceC53449i12, tracking, sortAndFilter, (InterfaceC3114f0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12971a = C3113f.m12971a(modifierM15206a2, (Function1) objMo12199O4);
            int iM62158g = C21173r.INSTANCE.m62158g();
            interfaceC3048aMo12172C.mo12271u(-597825875);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function1) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: lh2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44016i.m138406m(function1, interfaceC53449i1, (InterfaceC2642u) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2644v c2644vM10433a = C2646w.m10433a((Function1) objMo12199O5);
            String str2 = label;
            EnumC68191p enumC68191p = EnumC68191p.f272819g;
            interfaceC3048aMo12172C.mo12271u(-597832120);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: lh2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C44016i.m138404k(interfaceC53449i1, function1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            modifier3 = modifier6;
            C75356c.m236281d(str2, modifierM12971a, enumC68191p, str, null, null, null, null, null, false, false, false, iM62158g, c2644vM10433a, null, null, null, (Function1) objMo12199O6, interfaceC3048aMo12172C, 384, 384, 118768);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            m138409p(sortAndFilter, function1, interfaceC53449i1, interfaceC3048aMo12172C, (i16 >> 6) & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final Modifier modifier7 = modifier3;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: lh2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44016i.m138407n(modifier7, searchTerm, sortAndFilter, performSearch, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m138403j(Modifier modifier, String str, TravelerSortAndFilter.SortAndFilter sortAndFilter, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138402i(modifier, str, sortAndFilter, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m138404k(InterfaceC53449i1 interfaceC53449i1, Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        if (it.length() == 0) {
            function1.invoke(interfaceC53449i1.getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m138405l(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, TravelerSortAndFilter.SortAndFilter sortAndFilter, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.mo12973b()) {
            interfaceC53449i1.setValue(Boolean.FALSE);
        } else if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            C44017j.m138414c(interfaceC74590v, sortAndFilter.getInitiatedAnalytics());
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m138406m(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC2642u KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m138407n(Modifier modifier, String str, TravelerSortAndFilter.SortAndFilter sortAndFilter, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138402i(modifier, str, sortAndFilter, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m138408o(Function1 function1, InterfaceC74590v interfaceC74590v, TravelerSortAndFilter.SortAndFilter sortAndFilter, InterfaceC3514p2 interfaceC3514p2, String term) {
        Intrinsics.checkNotNullParameter(term, "term");
        function1.invoke(term);
        C44017j.m138412a(interfaceC74590v, sortAndFilter.getSubmittedAnalytics());
        if (interfaceC3514p2 != null) {
            interfaceC3514p2.mo14995b();
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m138409p(@NotNull final TravelerSortAndFilter.SortAndFilter searchData, @NotNull final Function1<? super String, Unit> searchCallback, @NotNull final InterfaceC53449i1<String> input, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
        Intrinsics.checkNotNullParameter(input, "input");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-128893750);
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
                C3049b.m12472S(-128893750, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.search.ReviewSearchItemIcon (ReviewSearchItem.kt:123)");
            }
            TravelerSortAndFilter.Graphic graphic = searchData.getGraphic();
            TravelerSortAndFilter.OnIcon onIcon = graphic != null ? graphic.getOnIcon() : null;
            String token = onIcon != null ? onIcon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(1789260549);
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
                interfaceC3048aMo12172C.mo12271u(1789271727);
                boolean z14 = ((i15 & 112) == 32) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: lh2.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C44016i.m138410q(searchCallback, input);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(C2258n.m8471d(modifierM6777c, false, null, null, (Function0) objMo12199O, 7, null), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), "SearchIcon");
                String title = onIcon.getTitle();
                if (title == null) {
                    title = "";
                }
                C18470y.m46503d(numM195972m.intValue(), EnumC59867a.f237977h, modifierM15206a, title, c18516a.m47075N2(interfaceC3048aMo12172C, i17), interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lh2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44016i.m138411r(searchData, searchCallback, input, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m138410q(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m138411r(TravelerSortAndFilter.SortAndFilter sortAndFilter, Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m138409p(sortAndFilter, function1, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
