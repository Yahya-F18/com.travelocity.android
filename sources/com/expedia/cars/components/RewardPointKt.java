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
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarPhrase;
import com.expedia.cars.data.details.CarPhraseText;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.LoyaltyInfoTestingTags;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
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
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tl.CarAction;

/* compiled from: RewardPoint.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aJ\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0001¢\u0006\u0004\b\f\u0010\r\u001a@\u0010\u000e\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lcom/expedia/cars/data/details/CarPhrase;", "loyaltyInfo", "Lkotlin/Function1;", "Ltl/a;", "Lkotlin/ParameterName;", "name", "action", "", "onClick", LoyaltyInfoTestingTags.LOYALTY_INFO_CARD, "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "RewardPoint", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RewardPointKt {
    public static final void LoyaltyInfoCard(Modifier modifier, @NotNull final List<CarPhrase> loyaltyInfo, @NotNull final Function1<? super CarAction, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(loyaltyInfo, "loyaltyInfo");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-936902011);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(loyaltyInfo) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-936902011, i16, -1, "com.expedia.cars.components.LoyaltyInfoCard (RewardPoint.kt:30)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(2050740865, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.RewardPointKt.LoyaltyInfoCard.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(2050740865, i18, -1, "com.expedia.cars.components.LoyaltyInfoCard.<anonymous> (RewardPoint.kt:35)");
                    }
                    RewardPointKt.RewardPoint(loyaltyInfo, onClick, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(C2043r1.m7573h(modifier3, 0.0f, 1, null), LoyaltyInfoTestingTags.LOYALTY_INFO_CARD), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.de
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardPointKt.LoyaltyInfoCard$lambda$0(modifier3, loyaltyInfo, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoyaltyInfoCard$lambda$0(Modifier modifier, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        LoyaltyInfoCard(modifier, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void RewardPoint(@NotNull final List<CarPhrase> loyaltyInfo, @NotNull final Function1<? super CarAction, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        CarPhraseText carPhraseText;
        CarActionableItem carActionableItem;
        CarActionableItem carActionableItem2;
        Intrinsics.checkNotNullParameter(loyaltyInfo, "loyaltyInfo");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-650020813);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-650020813, i16, -1, "com.expedia.cars.components.RewardPoint (RewardPoint.kt:53)");
            }
            if (!loyaltyInfo.isEmpty()) {
                List<CarPhrase> list = loyaltyInfo;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        carPhraseText = null;
                        break;
                    } else {
                        carPhraseText = ((CarPhrase) it.next()).getCarPhraseText();
                        if (carPhraseText != null) {
                            break;
                        }
                    }
                }
                if (carPhraseText == null) {
                    throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
                }
                String text = carPhraseText.getText();
                Iterator<T> it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        carActionableItem = null;
                        break;
                    } else {
                        carActionableItem = ((CarPhrase) it4.next()).getCarActionableItem();
                        if (carActionableItem != null) {
                            break;
                        }
                    }
                }
                if (carActionableItem == null) {
                    throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
                }
                String text2 = carActionableItem.getText();
                Iterator<T> it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        carActionableItem2 = null;
                        break;
                    } else {
                        carActionableItem2 = ((CarPhrase) it5.next()).getCarActionableItem();
                        if (carActionableItem2 != null) {
                            break;
                        }
                    }
                }
                if (carActionableItem2 == null) {
                    throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
                }
                final Action action = carActionableItem2.getAction();
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, CarsTestingTags.REWARD_POINTS), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                EnumC52075c enumC52075c = EnumC52075c.f208134e;
                EnumC52076d enumC52076d = EnumC52076d.f208150g;
                AbstractC52073a.b bVar = new AbstractC52073a.b(enumC52076d, enumC52075c, 0, null, 12, null);
                int i17 = AbstractC52073a.b.f208126f;
                C18465v0.m46468a(text, bVar, null, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 60);
                AbstractC52073a.b bVar2 = new AbstractC52073a.b(enumC52076d, EnumC52075c.f208138i, 0, null, 12, null);
                interfaceC3048aMo12172C.mo12271u(-1389400584);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(action);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.ee
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RewardPointKt.RewardPoint$lambda$9$lambda$5$lambda$4(action, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), LoyaltyInfoTestingTags.LOYALTY_ACTION);
                interfaceC3048aMo12172C.mo12271u(-1389393569);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(action) | ((i16 & 112) == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.fe
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RewardPointKt.RewardPoint$lambda$9$lambda$8$lambda$7(onClick, action);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(text2, bVar2, C1998d1.m7352o(C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O2, 7, null), C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ge
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardPointKt.RewardPoint$lambda$10(loyaltyInfo, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RewardPoint$lambda$10(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RewardPoint(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RewardPoint$lambda$9$lambda$5$lambda$4(Action action, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = action.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RewardPoint$lambda$9$lambda$8$lambda$7(Function1 function1, Action action) {
        function1.invoke(new CarAction(action.getActionType(), action.getAccessibility(), action.getAnalytics() != null ? new CarAction.Analytics("", action.getAnalytics()) : null));
        return Unit.f159932a;
    }
}
