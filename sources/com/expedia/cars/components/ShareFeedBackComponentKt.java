package com.expedia.cars.components;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarShareFeedbackAction;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ShareFeedBackComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lrl/f$x;", "shareFeedbackAction", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "action", "ShareFeedbackComponent", "(Lrl/f$x;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShareFeedBackComponentKt {
    public static final void ShareFeedbackComponent(@NotNull final C65668f.ShareFeedbackAction shareFeedbackAction, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        AbstractC82436f leading;
        Icon icon;
        Intrinsics.checkNotNullParameter(shareFeedbackAction, "shareFeedbackAction");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-124390329);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(shareFeedbackAction) : interfaceC3048aMo12172C.mo12203Q(shareFeedbackAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-124390329, i16, -1, "com.expedia.cars.components.ShareFeedbackComponent (ShareFeedBackComponent.kt:32)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i17));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), CarsTestingTags.component);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(801035713);
            CarShareFeedbackAction carShareFeedbackAction = shareFeedbackAction.getCarShareFeedbackAction();
            C18465v0.m46468a(carShareFeedbackAction.getText(), new AbstractC52073a.b(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null), C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i17), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12271u(801047204);
            final CarActionableItem carActionableItem = carShareFeedbackAction.getButton().getCarActionableItem();
            AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
            String text = carActionableItem.getText();
            interfaceC3048a2.mo12271u(801054502);
            if (carActionableItem.getIcon() == null) {
                leading = AbstractC82436f.d.f340245d;
            } else {
                CarActionableItem.Icon icon2 = carActionableItem.getIcon();
                int localResId = ResourceExtensionsKt.toLocalResId((icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken(), null, C18515R.drawable.icon__image, interfaceC3048a2, 0, 1);
                interfaceC3048a2 = interfaceC3048a2;
                leading = new AbstractC82436f.Leading(localResId, null, 2, null);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, leading, text, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048a2.mo12271u(-352235359);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(carActionableItem);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.ie
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShareFeedBackComponentKt.m42546x273c38a2(carActionableItem, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            interfaceC3048a2.mo12271u(-352229226);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(carActionableItem) | ((i16 & 112) == 32);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.je
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareFeedBackComponentKt.m42547xfcf1ae2(action, carActionableItem);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241498f, null, interfaceC3048a2, 0, 8);
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ke
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShareFeedBackComponentKt.ShareFeedbackComponent$lambda$7(shareFeedbackAction, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ShareFeedbackComponent$lambda$6$lambda$5$lambda$4$lambda$1$lambda$0 */
    public static final Unit m42546x273c38a2(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = carActionableItem.getAction().getCarAction().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ShareFeedbackComponent$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 */
    public static final Unit m42547xfcf1ae2(Function1 function1, CarActionableItem carActionableItem) {
        CarAction carAction = carActionableItem.getAction().getCarAction();
        CarActionableItem.Url url = carActionableItem.getUrl();
        function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareFeedbackComponent$lambda$7(C65668f.ShareFeedbackAction shareFeedbackAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShareFeedbackComponent(shareFeedbackAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
