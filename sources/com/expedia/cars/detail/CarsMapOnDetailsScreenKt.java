package com.expedia.cars.detail;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.CarSrpMapViewKt;
import com.expedia.cars.components.ToolBarKt;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.detail.CarsMapOnDetailsScreenKt;
import com.expedia.cars.utils.Color50ChangeCSRCIS;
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
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tl.CarAnalytics;

/* compiled from: CarsMapOnDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aS\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aS\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarDetailsMap;", "locationDetails", "Lkotlin/Function0;", "", "onBackPressed", "Lkotlin/Function1;", "Ltl/j;", "analyticsAction", "", "getDirectionAction", "CarsMapOnDetailsScreen", "(Lcom/expedia/cars/data/details/CarDetailsMap;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "DetailsMapScreen", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsMapOnDetailsScreenKt {

    /* compiled from: CarsMapOnDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.detail.CarsMapOnDetailsScreenKt$DetailsMapScreen$1 */
    public static final class C137331 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<CarAnalytics, Unit> $analyticsAction;
        final /* synthetic */ CarDetailsMap $locationDetails;
        final /* synthetic */ Function0<Unit> $onBackPressed;

        /* JADX WARN: Multi-variable type inference failed */
        public C137331(CarDetailsMap carDetailsMap, Function1<? super CarAnalytics, Unit> function1, Function0<Unit> function0) {
            this.$locationDetails = carDetailsMap;
            this.$analyticsAction = function1;
            this.$onBackPressed = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, CarDetailsMap carDetailsMap, Function0 function0) {
            CarActionableItem closeButton;
            Action action;
            function1.invoke((carDetailsMap == null || (closeButton = carDetailsMap.getCloseButton()) == null || (action = closeButton.getAction()) == null) ? null : action.getAnalytics());
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(736015112, i14, -1, "com.expedia.cars.detail.DetailsMapScreen.<anonymous> (CarsMapOnDetailsScreen.kt:56)");
            }
            CarDetailsMap carDetailsMap = this.$locationDetails;
            String strValueOf = String.valueOf(carDetailsMap != null ? carDetailsMap.getTitle() : null);
            CarDetailsMap carDetailsMap2 = this.$locationDetails;
            String strValueOf2 = String.valueOf(carDetailsMap2 != null ? carDetailsMap2.getDialogAccessibility() : null);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048a.mo12271u(1560906618);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$analyticsAction) | interfaceC3048a.mo12203Q(this.$locationDetails) | interfaceC3048a.mo12268t(this.$onBackPressed);
            final Function1<CarAnalytics, Unit> function1 = this.$analyticsAction;
            final CarDetailsMap carDetailsMap3 = this.$locationDetails;
            final Function0<Unit> function0 = this.$onBackPressed;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.detail.j1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarsMapOnDetailsScreenKt.C137331.invoke$lambda$1$lambda$0(function1, carDetailsMap3, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            ToolBarKt.ToolbarComponent(null, strValueOf, enumC54971t, strValueOf2, (Function0) objMo12199O, interfaceC3048a, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void CarsMapOnDetailsScreen(CarDetailsMap carDetailsMap, @NotNull final Function0<Unit> onBackPressed, @NotNull final Function1<? super CarAnalytics, Unit> analyticsAction, @NotNull final Function1<? super String, Unit> getDirectionAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final CarDetailsMap carDetailsMap2;
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        Intrinsics.checkNotNullParameter(getDirectionAction, "getDirectionAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1179334823);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(carDetailsMap) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(analyticsAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(getDirectionAction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            carDetailsMap2 = carDetailsMap;
        } else {
            CarDetailsMap carDetailsMap3 = i17 != 0 ? null : carDetailsMap;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1179334823, i16, -1, "com.expedia.cars.detail.CarsMapOnDetailsScreen (CarsMapOnDetailsScreen.kt:26)");
            }
            CarDetailsMap carDetailsMap4 = carDetailsMap3;
            DetailsMapScreen(carDetailsMap4, onBackPressed, analyticsAction, getDirectionAction, interfaceC3048aMo12172C, i16 & 8190, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            carDetailsMap2 = carDetailsMap4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.detail.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsMapOnDetailsScreenKt.CarsMapOnDetailsScreen$lambda$0(carDetailsMap2, onBackPressed, analyticsAction, getDirectionAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsMapOnDetailsScreen$lambda$0(CarDetailsMap carDetailsMap, Function0 function0, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarsMapOnDetailsScreen(carDetailsMap, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @SuppressLint({"UnrememberedMutableState"})
    public static final void DetailsMapScreen(CarDetailsMap carDetailsMap, @NotNull final Function0<Unit> onBackPressed, @NotNull final Function1<? super CarAnalytics, Unit> analyticsAction, @NotNull final Function1<? super String, Unit> getDirectionAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        CarDetailsMap carDetailsMap2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final CarDetailsMap carDetailsMap3;
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        Intrinsics.checkNotNullParameter(getDirectionAction, "getDirectionAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1372339603);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            carDetailsMap2 = carDetailsMap;
        } else if ((i14 & 6) == 0) {
            carDetailsMap2 = carDetailsMap;
            i16 = (interfaceC3048aMo12172C.mo12203Q(carDetailsMap2) ? 4 : 2) | i14;
        } else {
            carDetailsMap2 = carDetailsMap;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(analyticsAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(getDirectionAction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            carDetailsMap3 = carDetailsMap2;
        } else {
            final CarDetailsMap carDetailsMap4 = i17 != 0 ? null : carDetailsMap2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1372339603, i16, -1, "com.expedia.cars.detail.DetailsMapScreen (CarsMapOnDetailsScreen.kt:43)");
            }
            CarDetailsMap carDetailsMap5 = carDetailsMap4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C3519q2.m15206a(Modifier.INSTANCE, Color50ChangeCSRCIS.BACKGROUND_COLOR_CHANGE_GREY_TO_WHITE), C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3), C76975c.m241308e(736015112, true, new C137331(carDetailsMap4, analyticsAction, onBackPressed), interfaceC3048aMo12172C, 54), null, ComposableSingletons$CarsMapOnDetailsScreenKt.INSTANCE.m279961getLambda1$cars_release(), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(1784651247, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.detail.CarsMapOnDetailsScreenKt.DetailsMapScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a3, int i18) {
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i18 & 6) == 0) {
                        i18 |= interfaceC3048a3.mo12268t(padding) ? 4 : 2;
                    }
                    if ((i18 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1784651247, i18, -1, "com.expedia.cars.detail.DetailsMapScreen.<anonymous> (CarsMapOnDetailsScreen.kt:66)");
                    }
                    Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, padding);
                    CarDetailsMap carDetailsMap6 = carDetailsMap4;
                    Function1<CarAnalytics, Unit> function1 = analyticsAction;
                    Function1<String, Unit> function12 = getDirectionAction;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM7347j);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    CarSrpMapViewKt.CarDetailsMapView(carDetailsMap6, function1, function12, interfaceC3048a3, 0);
                    interfaceC3048a3.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 24966, 12582912, 131048);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            carDetailsMap3 = carDetailsMap5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.detail.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsMapOnDetailsScreenKt.DetailsMapScreen$lambda$1(carDetailsMap3, onBackPressed, analyticsAction, getDirectionAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsMapScreen$lambda$1(CarDetailsMap carDetailsMap, Function0 function0, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DetailsMapScreen(carDetailsMap, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
