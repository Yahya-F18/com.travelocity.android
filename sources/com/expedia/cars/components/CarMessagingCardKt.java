package com.expedia.cars.components;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarMessagingCardTestingTags;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarMessagingCard;
import tl.CarPhrase;
import tl.CarsDialog;
import tl.CarsRichText;

/* compiled from: CarMessagingCard.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ltl/m2;", "data", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "onClick", CarMessagingCardTestingTags.CAR_MESSAGING_CARD, "(Landroidx/compose/ui/Modifier;Ltl/m2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "PopulateMessagingCardImage", "(Landroidx/compose/ui/Modifier;Ltl/m2;Landroidx/compose/runtime/a;II)V", "populateActions", "(Ltl/m2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lqc3/h;", "imageType", "imgModifier", "MessagingCardImage", "(Lqc3/h;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "", "mark", "", "getMarkId", "(Landroid/content/Context;Ljava/lang/String;)I", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarMessagingCardKt {
    public static final void CarMessagingCard(Modifier modifier, @NotNull final CarMessagingCard data, @NotNull final Function1<? super CarSearchResultsEvent, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(960888642);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            final Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(960888642, i16, -1, "com.expedia.cars.components.CarMessagingCard (CarMessagingCard.kt:59)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier4, 0.0f, 1, null), CarsTestingTags.MESSAGING_CARD_COMPONENT);
            interfaceC3048aMo12172C.mo12271u(1703857074);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarMessagingCardKt.CarMessagingCard$lambda$1$lambda$0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O), null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(463514944, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.CarMessagingCardKt.CarMessagingCard.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a3, int i18) {
                    int i19;
                    Function1<CarSearchResultsEvent, Unit> function1;
                    CarMessagingCard carMessagingCard;
                    CarPhrase carPhrase;
                    CarPhrase.OnCarPhraseText onCarPhraseText;
                    CarsRichText carsRichText;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i18 & 6) == 0) {
                        i19 = i18 | (interfaceC3048a3.mo12268t(it) ? 4 : 2);
                    } else {
                        i19 = i18;
                    }
                    if ((i19 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(463514944, i19, -1, "com.expedia.cars.components.CarMessagingCard.<anonymous> (CarMessagingCard.kt:68)");
                    }
                    String text = null;
                    Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7347j(C2042r0.m7555a(modifier4, EnumC2048t0.Min), it), 0.0f, 1, null);
                    InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                    InterfaceC3070c.c cVarM12806i = companion.m12806i();
                    Modifier modifier6 = modifier4;
                    CarMessagingCard carMessagingCard2 = data;
                    Function1<CarSearchResultsEvent, Unit> function12 = onClick;
                    C2008g c2008g = C2008g.f10113a;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a3, 48);
                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM7573h);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a3.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a3.mo12250n();
                    if (interfaceC3048a3.getInserting()) {
                        interfaceC3048a3.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a3.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    C18518c c18518c = C18518c.f60317a;
                    int i24 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(modifier6, c18518c.m48163H0(interfaceC3048a3, i24), c18518c.m48163H0(interfaceC3048a3, i24), 0.0f, c18518c.m48163H0(interfaceC3048a3, i24), 4, null);
                    int i25 = CarMessagingCard.f294852o;
                    CarMessagingCardKt.PopulateMessagingCardImage(modifierM7352o, carMessagingCard2, interfaceC3048a3, i25 << 3, 0);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48120B5(interfaceC3048a3, i24)), interfaceC3048a3, 0);
                    Modifier modifierM7352o2 = C1998d1.m7352o(companion3, 0.0f, c18518c.m48163H0(interfaceC3048a3, i24), c18518c.m48163H0(interfaceC3048a3, i24), c18518c.m48163H0(interfaceC3048a3, i24), 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a3, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a3, modifierM7352o2);
                    Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                    if (interfaceC3048a3.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a3.mo12250n();
                    if (interfaceC3048a3.getInserting()) {
                        interfaceC3048a3.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048a3.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a3);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    CarMessagingCard.CardTitle cardTitle = carMessagingCard2.getCardTitle();
                    String value = (cardTitle == null || (carsRichText = cardTitle.getCarsRichText()) == null) ? null : carsRichText.getValue();
                    interfaceC3048a3.mo12271u(-2118235778);
                    if (value == null) {
                        function1 = function12;
                        carMessagingCard = carMessagingCard2;
                    } else {
                        interfaceC3048a3.mo12271u(-2118234712);
                        if (value.length() > 0) {
                            carMessagingCard = carMessagingCard2;
                            function1 = function12;
                            C18465v0.m46468a(value, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C1998d1.m7352o(companion3, 0.0f, 0.0f, 0.0f, c18518c.m48469t5(interfaceC3048a3, i24), 7, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                        } else {
                            function1 = function12;
                            carMessagingCard = carMessagingCard2;
                        }
                        interfaceC3048a3.mo12262r();
                    }
                    interfaceC3048a3.mo12262r();
                    CarMessagingCard.CardDescription cardDescription = (CarMessagingCard.CardDescription) CollectionsKt.firstOrNull(carMessagingCard.m230048c());
                    if (cardDescription != null && (carPhrase = cardDescription.getCarPhrase()) != null && (onCarPhraseText = carPhrase.getOnCarPhraseText()) != null) {
                        text = onCarPhraseText.getText();
                    }
                    String str = text;
                    interfaceC3048a3.mo12271u(-2118217134);
                    if (str != null) {
                        interfaceC3048a3.mo12271u(-2118215881);
                        if (str.length() > 0) {
                            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 60);
                        }
                        interfaceC3048a3.mo12262r();
                    }
                    interfaceC3048a3.mo12262r();
                    interfaceC3048a3.mo12271u(-2118203460);
                    if (!carMessagingCard.m230054i().isEmpty()) {
                        CarMessagingCardKt.populateActions(carMessagingCard, function1, interfaceC3048a3, i25);
                    }
                    interfaceC3048a3.mo12262r();
                    interfaceC3048a3.mo12244l();
                    interfaceC3048a3.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarMessagingCardKt.CarMessagingCard$lambda$2(modifier3, data, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarMessagingCard$lambda$1$lambda$0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarMessagingCard$lambda$2(Modifier modifier, CarMessagingCard carMessagingCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarMessagingCard(modifier, carMessagingCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final void MessagingCardImage(final AbstractC62206h abstractC62206h, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-99926740);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(abstractC62206h) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-99926740, i15, -1, "com.expedia.cars.components.MessagingCardImage (CarMessagingCard.kt:191)");
            }
            int i16 = i15;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18399a0.m45666b(abstractC62206h, modifier, null, new AbstractC62205g.SizeValue(c18518c.m48239Q4(interfaceC3048aMo12172C, i17), c18518c.m48239Q4(interfaceC3048aMo12172C, i17), null), EnumC62199a.f247572i, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, (i16 & 14) | 1794048 | (i16 & 112), 0, 8068);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarMessagingCardKt.MessagingCardImage$lambda$12(abstractC62206h, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessagingCardImage$lambda$12(AbstractC62206h abstractC62206h, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MessagingCardImage(abstractC62206h, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0171  */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PopulateMessagingCardImage(androidx.compose.p019ui.Modifier r21, final tl.CarMessagingCard r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CarMessagingCardKt.PopulateMessagingCardImage(androidx.compose.ui.Modifier, tl.m2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopulateMessagingCardImage$lambda$3(Modifier modifier, CarMessagingCard carMessagingCard, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PopulateMessagingCardImage(modifier, carMessagingCard, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final int getMarkId(Context context, String str) {
        if (str == null) {
            return C18515R.drawable.icon__info;
        }
        Resources resources = context.getResources();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int identifier = resources.getIdentifier(CarConstants.KEY_MARK + lowerCase, CarConstants.KEY_DRAWABLE, context.getPackageName());
        return identifier != 0 ? identifier : C18515R.drawable.mark__mod_exp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateActions(final CarMessagingCard carMessagingCard, final Function1<? super CarSearchResultsEvent, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-404865846);
        int i15 = (i14 & 6) == 0 ? ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(carMessagingCard) : interfaceC3048aMo12172C.mo12203Q(carMessagingCard) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-404865846, i16, -1, "com.expedia.cars.components.populateActions (CarMessagingCard.kt:160)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(-1500134012);
            List<CarMessagingCard.Link> listM230054i = carMessagingCard.m230054i();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM230054i, 10));
            Iterator<T> it = listM230054i.iterator();
            while (it.hasNext()) {
                arrayList.add(((CarMessagingCard.Link) it.next()).getCarActionableItem());
            }
            for (final CarActionableItem carActionableItem : CollectionsKt.m123336i1(arrayList, 2)) {
                final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                AbstractC72106j.c cVar = new AbstractC72106j.c(carActionableItem.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(226933160);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carActionableItem);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.s1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarMessagingCardKt.populateActions$lambda$10$lambda$9$lambda$6$lambda$5(carActionableItem, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
                interfaceC3048aMo12172C.mo12271u(226939688);
                boolean zMo12203Q2 = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(carActionableItem) | ((i16 & 14) == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(carMessagingCard))) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.t1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarMessagingCardKt.populateActions$lambda$10$lambda$9$lambda$8$lambda$7(function1, carActionableItem, carMessagingCard, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
                C2049t1.m7612a(C1998d1.m7352o(companion3, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarMessagingCardKt.populateActions$lambda$11(carMessagingCard, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateActions$lambda$10$lambda$9$lambda$6$lambda$5(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = carActionableItem.getAction().getCarAction().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit populateActions$lambda$10$lambda$9$lambda$8$lambda$7(Function1 function1, CarActionableItem carActionableItem, CarMessagingCard carMessagingCard, Context context) {
        CarAction carAction = carActionableItem.getAction().getCarAction();
        CarMessagingCard.Dialog dialog = carMessagingCard.getDialog();
        CarsDialog carsDialog = context;
        if (dialog != null) {
            CarsDialog carsDialog2 = dialog.getCarsDialog();
            carsDialog = context;
            if (carsDialog2 != null) {
                carsDialog = carsDialog2;
            }
        }
        function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, carsDialog));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateActions$lambda$11(CarMessagingCard carMessagingCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        populateActions(carMessagingCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
