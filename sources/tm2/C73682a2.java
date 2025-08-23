package tm2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContentSheetTabsContent;
import p449nk.ProductLocationQuery;
import p497oy.ShoppingLink;
import p658v0.C76975c;
import pc3.EnumC59867a;
import pk.ProductLocationPlacesSection;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sl2.C69287u0;
import sl2.C69295x;
import vj0.InterfaceC77835d;
import zl2.C87986d;

/* compiled from: ProductLocationPlacesSection.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0016\u0010\u0015\u001a+\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017*\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnk/b$c;", "data", "", "isTabletMode", "isRedesignEnabled", "", "l", "(Landroidx/compose/ui/Modifier;Lnk/b$c;ZZLandroidx/compose/runtime/a;II)V", "productLocation", "Lem/r2;", "shoppingProductContentSheetTabsContent", "Lpk/t0;", "placesSection", "w", "(Landroidx/compose/ui/Modifier;Lnk/b$c;Lem/r2;Lpk/t0;Landroidx/compose/runtime/a;II)V", "r", "(Landroidx/compose/ui/Modifier;Lpk/t0;Landroidx/compose/runtime/a;II)V", "u", "o", "(Lpk/t0;Landroidx/compose/runtime/a;I)V", "z", "Lkotlin/Triple;", "", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "D", "(Lpk/t0;)Lkotlin/Triple;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm2.a2 */
/* loaded from: classes2.dex */
public final class C73682a2 {

    /* compiled from: ProductLocationPlacesSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.a2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductLocationPlacesSection f297685d;

        public a(ProductLocationPlacesSection productLocationPlacesSection) {
            this.f297685d = productLocationPlacesSection;
        }

        /* renamed from: a */
        public final void m232320a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-933580285, i14, -1, "com.eg.shareduicomponents.product.location.ProductPlacesSectionContentRedesign.<anonymous> (ProductLocationPlacesSection.kt:146)");
            }
            C73682a2.m232308o(this.f297685d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232320a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m232290A(String str, InterfaceC77835d interfaceC77835d) {
        if (str != null) {
            interfaceC77835d.publish(new C87986d(str));
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m232291B(ProductLocationPlacesSection productLocationPlacesSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232319z(productLocationPlacesSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: D */
    public static final Triple<String, Icon, String> m232293D(ProductLocationPlacesSection productLocationPlacesSection) {
        ProductLocationPlacesSection.Action action;
        ShoppingLink shoppingLink;
        ProductLocationPlacesSection.Action action2;
        ShoppingLink shoppingLink2;
        ShoppingLink.TrailingIcon trailingIcon;
        ProductLocationPlacesSection.Action action3;
        ShoppingLink shoppingLink3;
        String actionId = null;
        String text = (productLocationPlacesSection == null || (action3 = productLocationPlacesSection.getAction()) == null || (shoppingLink3 = action3.getShoppingLink()) == null) ? null : shoppingLink3.getText();
        if (text == null) {
            text = "";
        }
        Icon icon = (productLocationPlacesSection == null || (action2 = productLocationPlacesSection.getAction()) == null || (shoppingLink2 = action2.getShoppingLink()) == null || (trailingIcon = shoppingLink2.getTrailingIcon()) == null) ? null : trailingIcon.getIcon();
        if (productLocationPlacesSection != null && (action = productLocationPlacesSection.getAction()) != null && (shoppingLink = action.getShoppingLink()) != null) {
            actionId = shoppingLink.getActionId();
        }
        return new Triple<>(text, icon, actionId);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232305l(androidx.compose.p019ui.Modifier r13, final p449nk.ProductLocationQuery.Location r14, boolean r15, boolean r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73682a2.m232305l(androidx.compose.ui.Modifier, nk.b$c, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m232306m(Modifier modifier, ProductLocationQuery.Location location, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232305l(modifier, location, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m232307n(Modifier modifier, ProductLocationQuery.Location location, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232305l(modifier, location, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m232308o(final ProductLocationPlacesSection productLocationPlacesSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        ShoppingLink shoppingLink;
        ShoppingLink shoppingLink2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(446693601);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productLocationPlacesSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(446693601, i15, -1, "com.eg.shareduicomponents.product.location.ProductLocationPlacesSectionRedesignCardContent (ProductLocationPlacesSection.kt:156)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7538e, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16));
            ProductLocationPlacesSection.Items items = productLocationPlacesSection.getItems();
            String accessibility = null;
            C69287u0.m216420u(modifierM7349l, items != null ? items.getShoppingProductContent() : null, false, false, false, companion2.m12809l(), interfaceC3048aMo12172C, 196608, 28);
            ProductLocationPlacesSection.Action action = productLocationPlacesSection.getAction();
            final String actionId = (action == null || (shoppingLink2 = action.getShoppingLink()) == null) ? null : shoppingLink2.getActionId();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Modifier modifierM7352o = C1998d1.m7352o(c2038p1.mo7513c(C3519q2.m15206a(companion, "PlacesSectionSeeAllIcon"), companion2.m12806i()), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
            interfaceC3048aMo12172C.mo12271u(-1515619481);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(actionId) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tm2.z1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73682a2.m232309p(actionId, interfaceC77835d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O, 7, null);
            int i17 = C18515R.drawable.icon__chevron_right;
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            ProductLocationPlacesSection.Action action2 = productLocationPlacesSection.getAction();
            if (action2 != null && (shoppingLink = action2.getShoppingLink()) != null) {
                accessibility = shoppingLink.getAccessibility();
            }
            if (accessibility == null) {
                accessibility = "";
            }
            C18470y.m46500a(i17, enumC59867a, modifierM8471d, accessibility, null, interfaceC3048aMo12172C, 48, 16);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73682a2.m232310q(productLocationPlacesSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m232309p(String str, InterfaceC77835d interfaceC77835d) {
        if (str != null) {
            interfaceC77835d.publish(new C87986d(str));
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m232310q(ProductLocationPlacesSection productLocationPlacesSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232308o(productLocationPlacesSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m232311r(final Modifier modifier, final ProductLocationPlacesSection productLocationPlacesSection, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-14742298);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(productLocationPlacesSection) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-14742298, i18, -1, "com.eg.shareduicomponents.product.location.ProductPlacesSectionContent (ProductLocationPlacesSection.kt:122)");
            }
            if (productLocationPlacesSection == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.t1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C73682a2.m232312s(modifier, productLocationPlacesSection, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "ProductLocationPlacesSection");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ProductLocationPlacesSection.Items items = productLocationPlacesSection.getItems();
            C69287u0.m216420u(null, items != null ? items.getShoppingProductContent() : null, false, false, false, null, interfaceC3048aMo12172C, 0, 61);
            m232319z(productLocationPlacesSection, interfaceC3048aMo12172C, (i18 >> 3) & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: tm2.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73682a2.m232313t(modifier, productLocationPlacesSection, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m232312s(Modifier modifier, ProductLocationPlacesSection productLocationPlacesSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232311r(modifier, productLocationPlacesSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m232313t(Modifier modifier, ProductLocationPlacesSection productLocationPlacesSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232311r(modifier, productLocationPlacesSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m232314u(Modifier modifier, final ProductLocationPlacesSection productLocationPlacesSection, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1789612555);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(productLocationPlacesSection) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1789612555, i16, -1, "com.eg.shareduicomponents.product.location.ProductPlacesSectionContentRedesign (ProductLocationPlacesSection.kt:138)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-933580285, true, new a(productLocationPlacesSection), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), modifier2, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | ((i16 << 3) & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73682a2.m232315v(modifier2, productLocationPlacesSection, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m232315v(Modifier modifier, ProductLocationPlacesSection productLocationPlacesSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232314u(modifier, productLocationPlacesSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232316w(androidx.compose.p019ui.Modifier r19, final p449nk.ProductLocationQuery.Location r20, final p214em.ShoppingProductContentSheetTabsContent r21, final pk.ProductLocationPlacesSection r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73682a2.m232316w(androidx.compose.ui.Modifier, nk.b$c, em.r2, pk.t0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m232317x(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m232318y(Modifier modifier, ProductLocationQuery.Location location, ShoppingProductContentSheetTabsContent shoppingProductContentSheetTabsContent, ProductLocationPlacesSection productLocationPlacesSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232316w(modifier, location, shoppingProductContentSheetTabsContent, productLocationPlacesSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m232319z(final ProductLocationPlacesSection productLocationPlacesSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-230758705);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productLocationPlacesSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-230758705, i15, -1, "com.eg.shareduicomponents.product.location.SeeAllLinkContent (ProductLocationPlacesSection.kt:188)");
            }
            Triple<String, Icon, String> tripleM232293D = m232293D(productLocationPlacesSection);
            String strM122985a = tripleM232293D.m122985a();
            Icon iconM122986b = tripleM232293D.m122986b();
            final String strM122987c = tripleM232293D.m122987c();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            C62959d c62959dM195969j = iconM122986b != null ? C62963h.m195969j(iconM122986b, null, null, 3, null) : null;
            interfaceC3048aMo12172C.mo12271u(-1458203658);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM122987c) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tm2.x1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73682a2.m232290A(strM122987c, interfaceC77835d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C69295x.m216505h(modifierM7352o, strM122985a, c62959dM195969j, false, (Function0) objMo12199O, interfaceC3048aMo12172C, C62959d.f251130g << 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73682a2.m232291B(productLocationPlacesSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
