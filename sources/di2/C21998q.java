package di2;

import af2.PropertyLink;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.LodgingCardData;
import cd2.ShoppingJoinListActionsData;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ei2.C24846n;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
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
import p497oy.LodgingCard;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import zh2.AbstractC87370i;

/* compiled from: LodgingProductSummaryDetailsLinkSection.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aL\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcd2/k;", "lodgingProductCard", "Laf2/a0;", "detailsActionSection", "Loy/c1$u0;", "shoppingJoinListContainer", "Lkotlin/Function1;", "Lzh2/i;", "Lkotlin/ParameterName;", "name", "interaction", "", "lodgingProductCardInteractions", "e", "(Lcd2/k;Laf2/a0;Loy/c1$u0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcd2/r1;", "shoppingJoinListActionsData", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di2.q */
/* loaded from: classes19.dex */
public final class C21998q {
    /* renamed from: e */
    public static final void m64526e(@NotNull final LodgingCardData lodgingProductCard, @NotNull final PropertyLink detailsActionSection, final LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, @NotNull final Function1<? super AbstractC87370i, Unit> lodgingProductCardInteractions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1 interfaceC53449i1;
        Intrinsics.checkNotNullParameter(lodgingProductCard, "lodgingProductCard");
        Intrinsics.checkNotNullParameter(detailsActionSection, "detailsActionSection");
        Intrinsics.checkNotNullParameter(lodgingProductCardInteractions, "lodgingProductCardInteractions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(977072195);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lodgingProductCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(detailsActionSection) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingJoinListContainer) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingProductCardInteractions) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(977072195, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.DetailsLinkSection (LodgingProductSummaryDetailsLinkSection.kt:36)");
            }
            interfaceC3048aMo12172C.mo12271u(2123108923);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-590727235);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(detailsActionSection);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: di2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21998q.m64530i(detailsActionSection, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion2, (Function1) objMo12199O2);
            String text = detailsActionSection.getText();
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            Icon trailingIcon = detailsActionSection.getTrailingIcon();
            String token = trailingIcon != null ? trailingIcon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-590712311);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.d dVar = new AbstractC72106j.d(text, enumC72105i, false, false, numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__chevron_right, null, 44, null);
            interfaceC3048aMo12172C.mo12271u(-590707614);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(detailsActionSection) | interfaceC3048aMo12172C.mo12203Q(shoppingJoinListContainer) | ((i15 & 7168) == 2048) | ((i15 & 14) == 4);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                interfaceC53449i1 = interfaceC53449i12;
                Function0 function0 = new Function0() { // from class: di2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21998q.m64528g(detailsActionSection, shoppingJoinListContainer, lodgingProductCardInteractions, lodgingProductCard, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O3 = function0;
            } else {
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, modifierM241495c, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
            ShoppingJoinListActionsData shoppingJoinListActionsDataM64527f = m64527f(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-590664954);
            if (shoppingJoinListActionsDataM64527f != null) {
                String actionId = shoppingJoinListActionsDataM64527f.getActionId();
                LodgingCardData card = shoppingJoinListActionsDataM64527f.getCard();
                boolean showDisclaimer = shoppingJoinListActionsDataM64527f.getShowDisclaimer();
                interfaceC3048aMo12172C.mo12271u(-138789056);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: di2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21998q.m64529h(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C24846n.m73709q(actionId, card, showDisclaimer, (Function0) objMo12199O4, interfaceC3048aMo12172C, 3072, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21998q.m64531j(lodgingProductCard, detailsActionSection, shoppingJoinListContainer, lodgingProductCardInteractions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final ShoppingJoinListActionsData m64527f(InterfaceC53449i1<ShoppingJoinListActionsData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final Unit m64528g(PropertyLink propertyLink, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1 function1, LodgingCardData lodgingCardData, InterfaceC53449i1 interfaceC53449i1) {
        List<LodgingCard.Action> listM183125a;
        List<LodgingCard.Action> listM183125a2;
        LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI;
        Object obj = null;
        if (!Intrinsics.m123810e(propertyLink.getActionId(), "propertyDetailsId")) {
            if (shoppingJoinListContainer != null && (listM183125a = shoppingJoinListContainer.m183125a()) != null) {
                Iterator<T> it = listM183125a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    LodgingCard.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = ((LodgingCard.Action) next).getOnShoppingNavigateToOverlay();
                    if (Intrinsics.m123810e(onShoppingNavigateToOverlay != null ? onShoppingNavigateToOverlay.getActionId() : null, propertyLink.getActionId())) {
                        obj = next;
                        break;
                    }
                }
                obj = (LodgingCard.Action) obj;
            }
            if (obj != null) {
                m64532k(interfaceC53449i1, new ShoppingJoinListActionsData(propertyLink.getActionId(), lodgingCardData, true, false, 8, null));
            }
        } else if (shoppingJoinListContainer != null && (listM183125a2 = shoppingJoinListContainer.m183125a()) != null) {
            Iterator<T> it4 = listM183125a2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next2 = it4.next();
                LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI2 = ((LodgingCard.Action) next2).getOnShoppingNavigateToURI();
                if (Intrinsics.m123810e(onShoppingNavigateToURI2 != null ? onShoppingNavigateToURI2.getActionId() : null, propertyLink.getActionId())) {
                    obj = next2;
                    break;
                }
            }
            LodgingCard.Action action = (LodgingCard.Action) obj;
            if (action != null && (onShoppingNavigateToURI = action.getOnShoppingNavigateToURI()) != null) {
                function1.invoke(new AbstractC87370i.f(onShoppingNavigateToURI));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m64529h(InterfaceC53449i1 interfaceC53449i1) {
        m64532k(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m64530i(PropertyLink propertyLink, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = propertyLink.getAccessibility();
        if (accessibility == null) {
            accessibility = propertyLink.getText();
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241640h0(clearAndSetSemantics, true);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        C77035t.m241666u0(clearAndSetSemantics, "LodgingProductCardSummaryDetailsLinkAction");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m64531j(LodgingCardData lodgingCardData, PropertyLink propertyLink, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64526e(lodgingCardData, propertyLink, shoppingJoinListContainer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m64532k(InterfaceC53449i1<ShoppingJoinListActionsData> interfaceC53449i1, ShoppingJoinListActionsData shoppingJoinListActionsData) {
        interfaceC53449i1.setValue(shoppingJoinListActionsData);
    }
}
