package com.expedia.cars.components;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import tl.CarAction;
import tl.CarPhrase;
import tl.CarRecommendation;
import tl.CarRecommendationCard;
import tl.CarSearchLocation;
import tl.CarsRichText;

/* compiled from: ZeroOrRecommendedListComponent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aI\u0010\t\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000f\u001a\u00020\u00022\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "action", "", "Lrl/f$f;", "searchErrorRecommendations", "Ltl/m2$b;", "messagingCardRecommendation", "ZeroOrLimitedRecommendedListComponent", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Ltl/v4$b;", "carRecommendationsCards", "", "heading", "CarRecommendationCardsList", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ZeroOrRecommendedListComponentKt {
    public static final void CarRecommendationCardsList(final List<CarRecommendation.CarRecommendationsCard> list, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z14;
        int i15;
        int i16;
        String str2;
        InterfaceC3048a interfaceC3048a2;
        CarPhrase carPhrase;
        CarPhrase.OnCarPhraseText onCarPhraseText;
        CarPhrase carPhrase2;
        CarPhrase.OnCarPhraseText onCarPhraseText2;
        CarsRichText carsRichText;
        Icon icon;
        InterfaceC3048a interfaceC3048a3;
        Object obj;
        CarPhrase carPhrase3;
        CarPhrase.OnCarPhraseText onCarPhraseText3;
        CarsRichText carsRichText2;
        Icon icon2;
        InterfaceC3048a interfaceC3048a4;
        CarRecommendation.CarRecommendationsCard carRecommendationsCard;
        CarRecommendationCard carRecommendationCard;
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1115498281);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        int i18 = 32;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        int i19 = i17;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a4 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1115498281, i19, -1, "com.expedia.cars.components.CarRecommendationCardsList (ZeroOrRecommendedListComponent.kt:61)");
            }
            interfaceC3048aMo12172C.mo12271u(755354222);
            boolean z15 = false;
            String str3 = null;
            if (((list == null || (carRecommendationsCard = (CarRecommendation.CarRecommendationsCard) CollectionsKt.m123365x0(list, 0)) == null || (carRecommendationCard = carRecommendationsCard.getCarRecommendationCard()) == null) ? null : carRecommendationCard.getOnPartnerRecommendationCard()) != null || str == null) {
                z14 = true;
            } else {
                z14 = true;
                C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (list != null) {
                List<CarRecommendation.CarRecommendationsCard> list2 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                for (final CarRecommendation.CarRecommendationsCard carRecommendationsCard2 : list2) {
                    final CarRecommendationCard.OnLocationRecommendationCard onLocationRecommendationCard = carRecommendationsCard2.getCarRecommendationCard().getOnLocationRecommendationCard();
                    interfaceC3048aMo12172C.mo12271u(755371059);
                    if (onLocationRecommendationCard == null) {
                        i16 = i18;
                        i15 = i19;
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        str2 = str3;
                    } else {
                        Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                        CarRecommendationCard.Icon2 icon3 = onLocationRecommendationCard.getIcon();
                        String token = (icon3 == null || (icon = icon3.getIcon()) == null) ? str3 : icon.getToken();
                        if (token == null) {
                            token = "";
                        }
                        CarRecommendationCard.Location location = onLocationRecommendationCard.getLocation();
                        String value = (location == null || (carsRichText = location.getCarsRichText()) == null) ? str3 : carsRichText.getValue();
                        if (value == null) {
                            value = "";
                        }
                        CarRecommendationCard.City city = onLocationRecommendationCard.getCity();
                        String text = (city == null || (carPhrase2 = city.getCarPhrase()) == null || (onCarPhraseText2 = carPhrase2.getOnCarPhraseText()) == null) ? str3 : onCarPhraseText2.getText();
                        if (text == null) {
                            text = "";
                        }
                        CarRecommendationCard.DistanceText distanceText = onLocationRecommendationCard.getDistanceText();
                        String text2 = (distanceText == null || (carPhrase = distanceText.getCarPhrase()) == null || (onCarPhraseText = carPhrase.getOnCarPhraseText()) == null) ? str3 : onCarPhraseText.getText();
                        if (text2 == null) {
                            text2 = "";
                        }
                        interfaceC3048aMo12172C.mo12271u(-426770071);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(onLocationRecommendationCard) | interfaceC3048aMo12172C.mo12203Q(carRecommendationsCard2) | ((i19 & 112) == i18 ? z14 : false);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.cars.components.wf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZeroOrRecommendedListComponentKt.m42589x2ca8d8df(onLocationRecommendationCard, carRecommendationsCard2, action);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        Function0 function0 = (Function0) objMo12199O;
                        interfaceC3048aMo12172C.mo12262r();
                        int i24 = i18;
                        String str4 = token;
                        i15 = i19;
                        String str5 = value;
                        i16 = i24;
                        String str6 = text2;
                        InterfaceC3048a interfaceC3048a5 = interfaceC3048aMo12172C;
                        str2 = null;
                        LocationRecommendationCardKt.RecommendationCard(str4, str5, text, str6, modifierM7352o, function0, interfaceC3048a5, 0, 0);
                        interfaceC3048a2 = interfaceC3048a5;
                    }
                    interfaceC3048a2.mo12262r();
                    CarRecommendationCard.OnDateTimeRecommendationCard onDateTimeRecommendationCard = carRecommendationsCard2.getCarRecommendationCard().getOnDateTimeRecommendationCard();
                    interfaceC3048a2.mo12271u(755406672);
                    if (onDateTimeRecommendationCard == null) {
                        obj = str2;
                        interfaceC3048a3 = interfaceC3048a2;
                    } else {
                        Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 7, null);
                        CarRecommendationCard.Icon1 icon4 = onDateTimeRecommendationCard.getIcon();
                        String token2 = (icon4 == null || (icon2 = icon4.getIcon()) == null) ? str2 : icon2.getToken();
                        if (token2 == null) {
                            token2 = "";
                        }
                        CarRecommendationCard.Text text3 = onDateTimeRecommendationCard.getText();
                        String value2 = (text3 == null || (carsRichText2 = text3.getCarsRichText()) == null) ? str2 : carsRichText2.getValue();
                        if (value2 == null) {
                            value2 = "";
                        }
                        CarRecommendationCard.SubText subText = onDateTimeRecommendationCard.getSubText();
                        String text4 = (subText == null || (carPhrase3 = subText.getCarPhrase()) == null || (onCarPhraseText3 = carPhrase3.getOnCarPhraseText()) == null) ? str2 : onCarPhraseText3.getText();
                        String str7 = text4 != null ? text4 : "";
                        interfaceC3048a2.mo12271u(-426736814);
                        boolean zMo12203Q2 = ((i15 & 112) == i16 ? z14 : false) | interfaceC3048a2.mo12203Q(carRecommendationsCard2);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.xf
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZeroOrRecommendedListComponentKt.m42590xb29f79eb(carRecommendationsCard2, action);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a2.mo12262r();
                        interfaceC3048a3 = interfaceC3048a2;
                        LocationRecommendationCardKt.RecommendationCard(token2, value2, null, str7, modifierM7352o2, (Function0) objMo12199O2, interfaceC3048a3, 384, 0);
                        obj = Unit.f159932a;
                    }
                    interfaceC3048a3.mo12262r();
                    arrayList.add(obj);
                    str3 = str2;
                    i19 = i15;
                    i18 = i16;
                    interfaceC3048aMo12172C = interfaceC3048a3;
                    z15 = false;
                }
            }
            interfaceC3048a4 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a4.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.yf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ZeroOrRecommendedListComponentKt.CarRecommendationCardsList$lambda$21(list, action, str, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CarRecommendationCardsList$lambda$20$lambda$15$lambda$14$lambda$13 */
    public static final Unit m42589x2ca8d8df(CarRecommendationCard.OnLocationRecommendationCard onLocationRecommendationCard, CarRecommendation.CarRecommendationsCard carRecommendationsCard, Function1 function1) {
        CarSearchLocation carSearchLocation;
        CarRecommendationCard.OnLocationRecommendationCard onLocationRecommendationCard2;
        CarRecommendationCard.Action2 action;
        CarAction carAction;
        CarRecommendationCard.PickUpLocation pickUpLocation = onLocationRecommendationCard.getPickUpLocation();
        if (pickUpLocation != null && (carSearchLocation = pickUpLocation.getCarSearchLocation()) != null && carSearchLocation.getRegionId() != null && (onLocationRecommendationCard2 = carRecommendationsCard.getCarRecommendationCard().getOnLocationRecommendationCard()) != null && (action = onLocationRecommendationCard2.getAction()) != null && (carAction = action.getCarAction()) != null) {
            function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, carSearchLocation));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CarRecommendationCardsList$lambda$20$lambda$19$lambda$18$lambda$17 */
    public static final Unit m42590xb29f79eb(CarRecommendation.CarRecommendationsCard carRecommendationsCard, Function1 function1) {
        CarRecommendationCard.Action1 action;
        CarAction carAction;
        CarRecommendationCard.OnDateTimeRecommendationCard onDateTimeRecommendationCard = carRecommendationsCard.getCarRecommendationCard().getOnDateTimeRecommendationCard();
        if (onDateTimeRecommendationCard != null && (action = onDateTimeRecommendationCard.getAction()) != null && (carAction = action.getCarAction()) != null) {
            function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, null, 2, null));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarRecommendationCardsList$lambda$21(List list, Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarRecommendationCardsList(list, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ZeroOrLimitedRecommendedListComponent(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.search.CarSearchResultsEvent, kotlin.Unit> r18, java.util.List<p579rl.C65668f.CarRecommendationContent> r19, java.util.List<tl.CarMessagingCard.CarRecommendation> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.ZeroOrRecommendedListComponentKt.ZeroOrLimitedRecommendedListComponent(kotlin.jvm.functions.Function1, java.util.List, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZeroOrLimitedRecommendedListComponent$lambda$8(Function1 function1, List list, List list2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ZeroOrLimitedRecommendedListComponent(function1, list, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
