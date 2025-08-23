package com.expedia.cars.components;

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
import androidx.compose.foundation.text.selection.C2638y;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.data.details.Location;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.utils.MapsOnPDPTags;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EnumC68178c;

/* compiled from: CarPickUpMapCard.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001aA\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/cars/data/details/Location;", "location", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "handleAction", "CarPickUpMapCard", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/details/Location;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/data/details/CarDetailsMap;", "mapData", "PopulateMapCardImage", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/details/CarDetailsMap;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/layout/l;", "contentScale", "PopulateMapImage", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/details/CarDetailsMap;Landroidx/compose/ui/layout/l;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarPickUpMapCardKt {
    public static final void CarPickUpMapCard(Modifier modifier, @NotNull final Location location, @NotNull final Function1<? super CarDetailEvents, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1977941943);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(location) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            final Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1977941943, i16, -1, "com.expedia.cars.components.CarPickUpMapCard (CarPickUpMapCard.kt:44)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier4, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 5, null), MapsOnPDPTags.MAPS_ON_PDP_CARD_VIEW_TAG);
            interfaceC3048aMo12172C.mo12271u(-823961042);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.i3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarPickUpMapCardKt.CarPickUpMapCard$lambda$1$lambda$0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O), null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(-1290499147, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.CarPickUpMapCardKt.CarPickUpMapCard.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a3, int i19) {
                    int i24;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i19 & 6) == 0) {
                        i24 = i19 | (interfaceC3048a3.mo12268t(it) ? 4 : 2);
                    } else {
                        i24 = i19;
                    }
                    if ((i24 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1290499147, i24, -1, "com.expedia.cars.components.CarPickUpMapCard.<anonymous> (CarPickUpMapCard.kt:54)");
                    }
                    Modifier modifierM7573h2 = C2043r1.m7573h(C1998d1.m7347j(C2042r0.m7555a(modifier4, EnumC2048t0.Min), it), 0.0f, 1, null);
                    InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                    InterfaceC3070c.c cVarM12806i = companion.m12806i();
                    Location location2 = location;
                    Function1<CarDetailEvents, Unit> function1 = handleAction;
                    C2008g c2008g = C2008g.f10113a;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a3, 48);
                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM7573h2);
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
                    CarPickUpMapCardKt.PopulateMapCardImage(null, location2.getMapData(), function1, interfaceC3048a3, 0, 1);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i25 = C18518c.f60318b;
                    C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c2.m48120B5(interfaceC3048a3, i25)), interfaceC3048a3, 0);
                    Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c2.m48163H0(interfaceC3048a3, i25), c18518c2.m48163H0(interfaceC3048a3, i25), c18518c2.m48163H0(interfaceC3048a3, i25), 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a3, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a3, modifierM7352o);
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
                    C2638y.m10363b(null, C76975c.m241308e(1849560088, true, new CarPickUpMapCardKt$CarPickUpMapCard$2$1$1$1(location2, function1), interfaceC3048a3, 54), interfaceC3048a3, 48, 1);
                    LocationInfoComponentKt.MapLink(null, location2, function1, interfaceC3048a3, 0, 1);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.j3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarPickUpMapCardKt.CarPickUpMapCard$lambda$2(modifier3, location, handleAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarPickUpMapCard$lambda$1$lambda$0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarPickUpMapCard$lambda$2(Modifier modifier, Location location, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarPickUpMapCard(modifier, location, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PopulateMapCardImage(Modifier modifier, final CarDetailsMap carDetailsMap, final Function1<? super CarDetailEvents, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-323214363);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(carDetailsMap) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-323214363, i16, -1, "com.expedia.cars.components.PopulateMapCardImage (CarPickUpMapCard.kt:106)");
            }
            PopulateMapImage(C2043r1.m7557A(C2043r1.m7569d(modifier, 0.0f, 1, null), C18518c.f60317a.m48151F4(interfaceC3048aMo12172C, C18518c.f60318b)), carDetailsMap, InterfaceC3323l.INSTANCE.m14103a(), function1, interfaceC3048aMo12172C, (i16 & 112) | 384 | ((i16 << 3) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.e3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarPickUpMapCardKt.PopulateMapCardImage$lambda$3(modifier2, carDetailsMap, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopulateMapCardImage$lambda$3(Modifier modifier, CarDetailsMap carDetailsMap, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PopulateMapCardImage(modifier, carDetailsMap, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PopulateMapImage(androidx.compose.p019ui.Modifier r21, final com.expedia.cars.data.details.CarDetailsMap r22, androidx.compose.p019ui.layout.InterfaceC3323l r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CarPickUpMapCardKt.PopulateMapImage(androidx.compose.ui.Modifier, com.expedia.cars.data.details.CarDetailsMap, androidx.compose.ui.layout.l, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopulateMapImage$lambda$10(Modifier modifier, CarDetailsMap carDetailsMap, InterfaceC3323l interfaceC3323l, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PopulateMapImage(modifier, carDetailsMap, interfaceC3323l, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopulateMapImage$lambda$9$lambda$6$lambda$5(Function1 function1, CarDetailsMap carDetailsMap) {
        function1.invoke(new CarDetailEvents.MapLinkClick(carDetailsMap));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopulateMapImage$lambda$9$lambda$8$lambda$7(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        String string;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        Action action = carActionableItem.getAction();
        if (action == null || (string = action.getAccessibility()) == null) {
            string = carActionableItem.getText().toString();
        }
        C77035t.m241632d0(semantics, string);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }
}
