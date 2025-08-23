package com.expedia.cars.components;

import android.content.Context;
import androidx.compose.animation.C1817i;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.cars.components.CarMapView;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.map.CarMapData;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.map.SingleTonMapView;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.AnalyticsExtensionsKt;
import com.expedia.cars.utils.CarMapTestTags;
import com.expedia.cars.utils.MapFilterPill;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import tl.CarAction;
import tl.CarAnalytics;

/* compiled from: CarSrpMapView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aK\u0010\r\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aC\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln0/i1;", "Lcom/expedia/cars/navigation/ViewType;", "screenState", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "carsMapSharedViewModel", "Lcom/expedia/cars/map/CarMapData;", "mapData", "", "isCaliforniaPriceEnabled", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "action", "CarSrpMapView", "(Ln0/i1;Lcom/expedia/cars/map/CarMapSharedViewModel;Lcom/expedia/cars/map/CarMapData;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/data/details/CarDetailsMap;", "Ltl/j;", "analyticsAction", "", "getDirectionAction", "CarDetailsMapView", "(Lcom/expedia/cars/data/details/CarDetailsMap;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSrpMapViewKt {
    public static final void CarDetailsMapView(final CarDetailsMap carDetailsMap, @NotNull final Function1<? super CarAnalytics, Unit> analyticsAction, @NotNull final Function1<? super String, Unit> getDirectionAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(analyticsAction, "analyticsAction");
        Intrinsics.checkNotNullParameter(getDirectionAction, "getDirectionAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-995767157);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carDetailsMap) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(analyticsAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getDirectionAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-995767157, i15, -1, "com.expedia.cars.components.CarDetailsMapView (CarSrpMapView.kt:78)");
            }
            final Function1 function1 = (Function1) interfaceC3048aMo12172C.mo12231e(CarMapViewProviderKt.getLocalCarMapViewFactory());
            interfaceC3048aMo12172C.mo12271u(-660553679);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            CarMapView carMapView = (CarMapView) interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(-660550326);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carMapView);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new CarSrpMapViewKt$CarDetailsMapView$1$1(carMapView, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(carMapView, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C1817i.m6414b(C2043r1.m7573h(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), null, null, 3, null), CarMapTestTags.CAR_MAP_VIEW);
            interfaceC3048aMo12172C.mo12271u(-660542411);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.u3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarSrpMapViewKt.CarDetailsMapView$lambda$15$lambda$14(function1, interfaceC53449i1, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function12 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-660537381);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(carDetailsMap) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.cars.components.v3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarSrpMapViewKt.CarDetailsMapView$lambda$21$lambda$20(carDetailsMap, analyticsAction, getDirectionAction, (CarMapView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function12, modifierM15206a, (Function1) objMo12199O4, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.w3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarSrpMapViewKt.CarDetailsMapView$lambda$22(carDetailsMap, analyticsAction, getDirectionAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarMapView CarDetailsMapView$lambda$15$lambda$14(Function1 function1, InterfaceC53449i1 interfaceC53449i1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CarMapView carMapView = (CarMapView) function1.invoke(it);
        interfaceC53449i1.setValue(carMapView);
        return carMapView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDetailsMapView$lambda$21$lambda$20(final CarDetailsMap carDetailsMap, final Function1 function1, Function1 function12, CarMapView mapView) {
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        mapView.setupEGMapForDetailsPage();
        mapView.initializeDetailsMapData(carDetailsMap, function1, function12, new Function1() { // from class: com.expedia.cars.components.q3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSrpMapViewKt.CarDetailsMapView$lambda$21$lambda$20$lambda$17(carDetailsMap, function1, ((Boolean) obj).booleanValue());
            }
        }, new Function1() { // from class: com.expedia.cars.components.t3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSrpMapViewKt.CarDetailsMapView$lambda$21$lambda$20$lambda$19(carDetailsMap, function1, (CameraMoveReason) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDetailsMapView$lambda$21$lambda$20$lambda$17(CarDetailsMap carDetailsMap, Function1 function1, boolean z14) {
        if (carDetailsMap != null) {
            function1.invoke(z14 ? carDetailsMap.getZoomInAnalytics() : carDetailsMap.getZoomOutAnalytics());
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDetailsMapView$lambda$21$lambda$20$lambda$19(CarDetailsMap carDetailsMap, Function1 function1, CameraMoveReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == CameraMoveReason.USER && carDetailsMap != null) {
            function1.invoke(carDetailsMap.getMapDragAnalytics());
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDetailsMapView$lambda$22(CarDetailsMap carDetailsMap, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarDetailsMapView(carDetailsMap, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CarSrpMapView(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<com.expedia.cars.navigation.ViewType> r16, @org.jetbrains.annotations.NotNull final com.expedia.cars.map.CarMapSharedViewModel r17, @org.jetbrains.annotations.NotNull final com.expedia.cars.map.CarMapData r18, boolean r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.search.CarSearchResultsEvent, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CarSrpMapViewKt.CarSrpMapView(n0.i1, com.expedia.cars.map.CarMapSharedViewModel, com.expedia.cars.map.CarMapData, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarMapView CarSrpMapView$lambda$1$lambda$0(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new CarMapView(it, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSrpMapView$lambda$10(InterfaceC53449i1 interfaceC53449i1, CarMapSharedViewModel carMapSharedViewModel, CarMapData carMapData, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarSrpMapView(interfaceC53449i1, carMapSharedViewModel, carMapData, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSrpMapView$lambda$9$lambda$8(CarMapData carMapData, boolean z14, final CarMapSharedViewModel carMapSharedViewModel, final InterfaceC53449i1 interfaceC53449i1, final Function1 function1, CarMapView mapView) {
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        C65668f.Map mapData = carMapData.getMapData();
        mapView.initializeMapData(mapData != null ? mapData.getCarMap() : null, new Function1() { // from class: com.expedia.cars.components.a4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSrpMapViewKt.CarSrpMapView$lambda$9$lambda$8$lambda$2(carMapSharedViewModel, interfaceC53449i1, function1, (CarSearchResultsEvent) obj);
            }
        }, new Function2() { // from class: com.expedia.cars.components.b4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CarSrpMapViewKt.CarSrpMapView$lambda$9$lambda$8$lambda$4(carMapSharedViewModel, function1, (CarAction) obj, (CarMapView.CardState) obj2);
            }
        }, new Function1() { // from class: com.expedia.cars.components.r3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSrpMapViewKt.CarSrpMapView$lambda$9$lambda$8$lambda$5(function1, ((Boolean) obj).booleanValue());
            }
        }, z14, new Function0() { // from class: com.expedia.cars.components.s3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarSrpMapViewKt.CarSrpMapView$lambda$9$lambda$8$lambda$6(carMapSharedViewModel);
            }
        });
        mapView.updateProgress(carMapSharedViewModel.getProgressBarState().getValue().booleanValue());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSrpMapView$lambda$9$lambda$8$lambda$2(CarMapSharedViewModel carMapSharedViewModel, InterfaceC53449i1 interfaceC53449i1, Function1 function1, CarSearchResultsEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        carMapSharedViewModel.updateFloatingButtonPositionState(CarMapView.CardState.CLOSED);
        interfaceC53449i1.setValue(ViewType.SRP);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSrpMapView$lambda$9$lambda$8$lambda$4(CarMapSharedViewModel carMapSharedViewModel, Function1 function1, CarAction carAction, CarMapView.CardState type) {
        Intrinsics.checkNotNullParameter(type, "type");
        carMapSharedViewModel.updateFloatingButtonPositionState(type);
        if (carAction != null) {
            function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, null, 2, null));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSrpMapView$lambda$9$lambda$8$lambda$5(Function1 function1, boolean z14) {
        function1.invoke(new CarSearchResultsEvent.SendAnalytics(AnalyticsExtensionsKt.toCarAnalytics(z14 ? MapFilterPill.INSTANCE.getZOOM_IN_ANALYTICS() : MapFilterPill.INSTANCE.getZOOM_OUT_ANALYTICS())));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSrpMapView$lambda$9$lambda$8$lambda$6(CarMapSharedViewModel carMapSharedViewModel) {
        carMapSharedViewModel.updateFloatingButtonPositionState(SingleTonMapView.INSTANCE.getCardState());
        return Unit.f159932a;
    }
}
