package com.expedia.cars.components;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.CarMapView;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.CarsTestingTags;
import gb3.C29275d;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import tl.CarAction;
import tl.CarMap;

/* compiled from: CarMapAppBar.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/cars/map/CarMapSharedViewModel;", "carsMapSharedViewModel", "Ln0/i1;", "Lcom/expedia/cars/navigation/ViewType;", "screenState", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "action", "CarMapAppBar", "(Lcom/expedia/cars/map/CarMapSharedViewModel;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarMapAppBarKt {
    public static final void CarMapAppBar(@NotNull final CarMapSharedViewModel carsMapSharedViewModel, @NotNull final InterfaceC53449i1<ViewType> screenState, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(carsMapSharedViewModel, "carsMapSharedViewModel");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-385563059);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(carsMapSharedViewModel) : interfaceC3048aMo12172C.mo12203Q(carsMapSharedViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(screenState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-385563059, i15, -1, "com.expedia.cars.components.CarMapAppBar (CarMapAppBar.kt:19)");
            }
            C65668f.Map mapData = carsMapSharedViewModel.getMapData().getValue().getMapData();
            final CarMap carMap = mapData != null ? mapData.getCarMap() : null;
            if (carMap == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                EnumC54975x enumC54975x = EnumC54975x.f217496e;
                EnumC54971t enumC54971t = EnumC54971t.f217476f;
                String title = carMap.getTitle();
                String text = carMap.getText();
                String accessibility = carMap.getCloseAction().getCarAction().getAccessibility();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, CarsTestingTags.TOOLBAR_COMPONENT);
                interfaceC3048aMo12172C.mo12271u(-822250830);
                boolean zMo12203Q = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(carsMapSharedViewModel))) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(carMap) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.cars.components.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarMapAppBarKt.CarMapAppBar$lambda$3$lambda$2$lambda$1(screenState, carsMapSharedViewModel, carMap, action);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C29275d.m87114e(enumC54975x, enumC54971t, modifierM15206a, (Function0) objMo12199O, title, text, null, null, false, accessibility, null, null, null, interfaceC3048a2, 438, 0, 7616);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarMapAppBarKt.CarMapAppBar$lambda$4(carsMapSharedViewModel, screenState, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarMapAppBar$lambda$3$lambda$2$lambda$1(InterfaceC53449i1 interfaceC53449i1, CarMapSharedViewModel carMapSharedViewModel, CarMap carMap, Function1 function1) {
        interfaceC53449i1.setValue(ViewType.SRP);
        carMapSharedViewModel.updateFloatingButtonPositionState(CarMapView.CardState.CLOSED);
        carMapSharedViewModel.updateProgressBarState(false);
        CarAction.Analytics analytics = carMap.getCloseAction().getCarAction().getAnalytics();
        if (analytics != null) {
            function1.invoke(new CarSearchResultsEvent.SendAnalytics(analytics.getCarAnalytics()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarMapAppBar$lambda$4(CarMapSharedViewModel carMapSharedViewModel, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarMapAppBar(carMapSharedViewModel, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
