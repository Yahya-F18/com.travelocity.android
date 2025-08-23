package com.expedia.cars.components;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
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
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import pc3.EnumC59867a;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarPhrase;

/* compiled from: RecommendedSortDisclaimerComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lrl/f$t;", "recommendedSortDisclaimer", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "onClick", "RecommendedSortDisclaimerComponent", "(Lrl/f$t;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RecommendedSortDisclaimerComponentKt {
    public static final void RecommendedSortDisclaimerComponent(@NotNull final C65668f.RecommendedSortDisclaimer recommendedSortDisclaimer, @NotNull final Function1<? super CarSearchResultsEvent, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(recommendedSortDisclaimer, "recommendedSortDisclaimer");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(309373217);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(recommendedSortDisclaimer) : interfaceC3048aMo12172C.mo12203Q(recommendedSortDisclaimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(309373217, i15, -1, "com.expedia.cars.components.RecommendedSortDisclaimerComponent (RecommendedSortDisclaimerComponent.kt:26)");
            }
            CarPhrase.OnCarActionableItem onCarActionableItem = recommendedSortDisclaimer.getCarPhrase().getOnCarActionableItem();
            final CarActionableItem carActionableItem = onCarActionableItem != null ? onCarActionableItem.getCarActionableItem() : null;
            if (carActionableItem == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, CarsTestingTags.component), 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(-1690721599);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(carActionableItem);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.cars.components.ld
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedSortDisclaimerComponentKt.RecommendedSortDisclaimerComponent$lambda$4$lambda$1$lambda$0(onClick, carActionableItem);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM7573h, false, null, null, (Function0) objMo12199O, 7, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7350m = C1998d1.m7350m(modifierM8471d, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
                C18465v0.m46468a(carActionableItem.getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                CarActionableItem.Icon icon = carActionableItem.getIcon();
                Icon icon2 = icon != null ? icon.getIcon() : null;
                interfaceC3048a2.mo12271u(-1771022916);
                if (icon2 != null) {
                    int localResId = ResourceExtensionsKt.toLocalResId(icon2.getToken(), null, C18515R.drawable.icon__info_outline, interfaceC3048a2, 0, 1);
                    interfaceC3048a2 = interfaceC3048a2;
                    C18470y.m46500a(localResId, EnumC59867a.f237976g, C1998d1.m7352o(C3519q2.m15206a(companion, CarsTestingTags.icon), c18518c.m48517z5(interfaceC3048a2, i16), 0.0f, 0.0f, 0.0f, 14, null), icon2.getDescription(), Integer.valueOf(C18515R.color.fill_default), interfaceC3048a2, 48, 0);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.md
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendedSortDisclaimerComponentKt.RecommendedSortDisclaimerComponent$lambda$5(recommendedSortDisclaimer, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedSortDisclaimerComponent$lambda$4$lambda$1$lambda$0(Function1 function1, CarActionableItem carActionableItem) {
        CarAction carAction = carActionableItem.getAction().getCarAction();
        CarActionableItem.Url url = carActionableItem.getUrl();
        function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendedSortDisclaimerComponent$lambda$5(C65668f.RecommendedSortDisclaimer recommendedSortDisclaimer, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RecommendedSortDisclaimerComponent(recommendedSortDisclaimer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
