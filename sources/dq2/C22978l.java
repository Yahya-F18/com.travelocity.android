package dq2;

import android.content.Context;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.grid.InterfaceC2097b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.globalnav.C9253R;
import dq2.C22978l;
import java.util.ArrayList;
import java.util.List;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.EGDSGridColumn;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59868b;
import sb3.EnumC68178c;
import ta3.C72050a;

/* compiled from: ProductSelector.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldq2/f;", "productList", "Lkotlin/Function1;", "Lmd0/s73;", "", "onProductSelected", "e", "(Landroidx/compose/ui/Modifier;Ldq2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "i", "(Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dq2.l */
/* loaded from: classes2.dex */
public final class C22978l {

    /* compiled from: ProductSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dq2.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductSelectorGridItem f79581d;

        /* renamed from: e */
        public final /* synthetic */ Function1<s73, Unit> f79582e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f79583f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC42755d f79584g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ProductSelectorGridItem productSelectorGridItem, Function1<? super s73, Unit> function1, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC42755d interfaceC42755d) {
            this.f79581d = productSelectorGridItem;
            this.f79582e = function1;
            this.f79583f = interfaceC53449i1;
            this.f79584g = interfaceC42755d;
        }

        /* renamed from: h */
        public static final Unit m67323h(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C42769r c42769r) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            if (C42769r.m134845f(c42769r.getPackedValue()) > ((Number) interfaceC53449i12.getValue()).intValue()) {
                interfaceC53449i12.setValue(Integer.valueOf(C42769r.m134845f(c42769r.getPackedValue())));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m67324g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1290245556, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.productselector.ProductSelector.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductSelector.kt:81)");
            }
            interfaceC3048a.mo12271u(1477906851);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            EnumC68178c border = this.f79581d.getBorder();
            String iconToken = this.f79581d.getIconToken();
            String label = this.f79581d.getLabel();
            EnumC59868b theme = this.f79581d.getTheme();
            s73 type = this.f79581d.getType();
            boolean useImageInsteadOfIcon = this.f79581d.getUseImageInsteadOfIcon();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, this.f79581d.getLabel());
            interfaceC3048a.mo12271u(1477930575);
            final InterfaceC53449i1<Integer> interfaceC53449i12 = this.f79583f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dq2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22978l.a.m67323h(interfaceC53449i1, interfaceC53449i12, (C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM15206a, (Function1) objMo12199O2);
            InterfaceC53449i1<Integer> interfaceC53449i13 = this.f79583f;
            InterfaceC42755d interfaceC42755d = this.f79584g;
            if (interfaceC53449i13.getValue().intValue() != 0 && ((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                modifierM14163a = C2043r1.m7574i(modifierM14163a, C42759h.m134760k(interfaceC42755d.mo6764w(interfaceC53449i13.getValue().intValue())).m134769v());
            }
            C22970d.m67299c(border, iconToken, label, type, modifierM14163a, theme, useImageInsteadOfIcon, this.f79582e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m67324g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m67316e(@NotNull final Modifier modifier, @NotNull final ProductSelectorGridList productList, @NotNull final Function1<? super s73, Unit> onProductSelected, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(onProductSelected, "onProductSelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-114817445);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(productList) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onProductSelected) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-114817445, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lob.productselector.ProductSelector (ProductSelector.kt:41)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            if (productList.m67311a() == null) {
                interfaceC3048aMo12172C.mo12271u(-300410291);
                m67320i(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-300257461);
                interfaceC3048aMo12172C.mo12271u(-425329505);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion3.m12453a()) {
                    objMo12199O = C53493s2.m167617d(new Function0() { // from class: dq2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(C22978l.m67317f(productList));
                        }
                    });
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                final String string = C37921a.m113653e(((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getQuantityString(C9253R.plurals.product_selector_grid_content_desc_TEMPLATE, productList.m67311a().size())).m113661k("number", productList.m67311a().size()).m113657b().toString();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                Modifier modifierM6657c = FocusableKt.m6657c(companion4, true, null, 2, null);
                interfaceC3048aMo12172C.mo12271u(-425304840);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dq2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22978l.m67318g(string, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
                interfaceC3048aMo12172C.mo12271u(1979822209);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = C53513x2.m167685f(0, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(companion4, "ProductSelector");
                InterfaceC2097b.b bVar = new InterfaceC2097b.b(((Number) interfaceC53426d3.getValue()).intValue());
                interfaceC3048aMo12172C.mo12271u(1979831828);
                List<ProductSelectorGridItem> listM67311a = productList.m67311a();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM67311a, 10));
                for (ProductSelectorGridItem productSelectorGridItem : listM67311a) {
                    arrayList.add(new EGDSGridColumn(1, productSelectorGridItem.getLabel(), C76975c.m241308e(-1290245556, true, new a(productSelectorGridItem, onProductSelected, interfaceC53449i1, interfaceC42755d), interfaceC3048aMo12172C, 54)));
                    interfaceC42755d = interfaceC42755d;
                }
                interfaceC3048aMo12172C.mo12262r();
                C72050a.m224847b(bVar, arrayList, modifierM15206a, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), null, false, false, null, null, interfaceC3048aMo12172C, 384, 496);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dq2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22978l.m67319h(modifier, productList, onProductSelected, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final int m67317f(ProductSelectorGridList productSelectorGridList) {
        int size = productSelectorGridList.m67311a().size();
        int i14 = 1;
        if (size != 1) {
            i14 = 2;
            if (size != 2 && size != 4) {
                return 3;
            }
        }
        return i14;
    }

    /* renamed from: g */
    public static final Unit m67318g(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m67319h(Modifier modifier, ProductSelectorGridList productSelectorGridList, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67316e(modifier, productSelectorGridList, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m67320i(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1259346478);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1259346478, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.productselector.ProductSelectorSkeleton (ProductSelector.kt:118)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LOBS_LOADING");
            InterfaceC2097b.b bVar = new InterfaceC2097b.b(3);
            ArrayList arrayList = new ArrayList(6);
            for (int i15 = 0; i15 < 6; i15++) {
                arrayList.add(new EGDSGridColumn(1, String.valueOf(i15), C22967a.f79545a.m67295a()));
            }
            C72050a.m224847b(bVar, arrayList, modifierM15206a, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), null, false, false, null, null, interfaceC3048aMo12172C, 384, 496);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dq2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22978l.m67321j(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m67321j(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67320i(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
