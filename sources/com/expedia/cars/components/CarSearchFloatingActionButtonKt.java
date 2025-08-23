package com.expedia.cars.components;

import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.C13193R;
import com.expedia.cars.components.CarMapView;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.map.SingleTonMapView;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.AnalyticsExtensionsKt;
import com.expedia.cars.utils.MapFilterPill;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import p607t1.C71327f;
import p658v0.C76975c;
import p813zj.UiFloatingActionButton;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarMap;

/* compiled from: CarSearchFloatingActionButton.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aU\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lzj/ad;", "uiFloatingActionButton", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "carsMapSharedViewModel", "Ln0/i1;", "Lcom/expedia/cars/navigation/ViewType;", "screenState", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "action", "", "onNavigate", "CarSearchFloatingActionButton", "(Lzj/ad;Lcom/expedia/cars/map/CarMapSharedViewModel;Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSearchFloatingActionButtonKt {
    public static final void CarSearchFloatingActionButton(@NotNull final UiFloatingActionButton uiFloatingActionButton, @NotNull final CarMapSharedViewModel carsMapSharedViewModel, @NotNull final InterfaceC53449i1<ViewType> screenState, @NotNull final Function1<? super CarSearchResultsEvent, Unit> action, @NotNull final Function1<? super String, Unit> onNavigate, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2044s c2044s;
        boolean z14;
        CarMap carMap;
        Intrinsics.checkNotNullParameter(uiFloatingActionButton, "uiFloatingActionButton");
        Intrinsics.checkNotNullParameter(carsMapSharedViewModel, "carsMapSharedViewModel");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(962159506);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiFloatingActionButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(carsMapSharedViewModel) : interfaceC3048aMo12172C.mo12203Q(carsMapSharedViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(screenState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavigate) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(962159506, i15, -1, "com.expedia.cars.components.CarSearchFloatingActionButton (CarSearchFloatingActionButton.kt:28)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            if (carsMapSharedViewModel.isMapEnabled()) {
                interfaceC3048aMo12172C.mo12271u(1827480445);
                boolean z15 = screenState.getValue() == ViewType.SRP;
                C65668f.Map mapData = carsMapSharedViewModel.getMapData().getValue().getMapData();
                CarMap.MapButton mapButton = (mapData == null || (carMap = mapData.getCarMap()) == null) ? null : carMap.getMapButton();
                interfaceC3048aMo12172C.mo12271u(-1049424134);
                int i16 = i15 & 7168;
                boolean z16 = ((57344 & i15) == 16384) | (i16 == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.cars.components.l3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarSearchFloatingActionButtonKt.CarSearchFloatingActionButton$lambda$8$lambda$1$lambda$0(onNavigate, action);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1049409167);
                boolean z17 = ((i15 & 896) == 256) | ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(carsMapSharedViewModel))) | (i16 == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.m3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarSearchFloatingActionButtonKt.CarSearchFloatingActionButton$lambda$8$lambda$5$lambda$4(screenState, carsMapSharedViewModel, action);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                UiFloatingActionButtonKt.MapsAndFiltersPill(uiFloatingActionButton, z15, function0, (Function0) objMo12199O2, mapButton, interfaceC3048aMo12172C, (CarMap.MapButton.f294944c << 12) | (i15 & 14), 0);
                if (screenState.getValue() != ViewType.MAP || carsMapSharedViewModel.getFilterButtonPaddingState().getValue() == CarMapView.CardState.CLOSED) {
                    c2044s = c2044s2;
                    z14 = false;
                } else {
                    c2044s = c2044s2;
                    z14 = true;
                }
                C1811f.m6364d(c2044s, z14, null, null, null, null, C76975c.m241308e(316475657, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.CarSearchFloatingActionButtonKt$CarSearchFloatingActionButton$1$3

                    /* compiled from: CarSearchFloatingActionButton.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    /* renamed from: com.expedia.cars.components.CarSearchFloatingActionButtonKt$CarSearchFloatingActionButton$1$3$WhenMappings */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[CarMapView.CardState.values().length];
                            try {
                                iArr[CarMapView.CardState.ITEM_CARD.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[CarMapView.CardState.SEARCH_CARD.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i17) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(316475657, i17, -1, "com.expedia.cars.components.CarSearchFloatingActionButton.<anonymous>.<anonymous> (CarSearchFloatingActionButton.kt:65)");
                        }
                        int i18 = WhenMappings.$EnumSwitchMapping$0[carsMapSharedViewModel.getFilterButtonPaddingState().getValue().ordinal()];
                        if (i18 == 1) {
                            interfaceC3048a2.mo12271u(-1113803947);
                            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C71327f.m223050a(C13193R.dimen.sizing_car_map_search_button_padding, interfaceC3048a2, 0), 7, null), interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                        } else if (i18 != 2) {
                            interfaceC3048a2.mo12271u(-167734456);
                            interfaceC3048a2.mo12262r();
                        } else {
                            interfaceC3048a2.mo12271u(-1113796050);
                            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C71327f.m223050a(C13193R.dimen.sizing_car_map_button_padding, interfaceC3048a2, 0), 7, null), interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 30);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1829869956);
                interfaceC3048aMo12172C.mo12271u(-1049348341);
                boolean z18 = (i15 & 57344) == 16384;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z18 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.cars.components.n3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarSearchFloatingActionButtonKt.CarSearchFloatingActionButton$lambda$8$lambda$7$lambda$6(onNavigate);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                SortAndFilterRevealButtonKt.SortAndFilterRevealButton(uiFloatingActionButton, (Function0) objMo12199O3, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.o3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarSearchFloatingActionButtonKt.CarSearchFloatingActionButton$lambda$9(uiFloatingActionButton, carsMapSharedViewModel, screenState, action, onNavigate, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSearchFloatingActionButton$lambda$8$lambda$1$lambda$0(Function1 function1, Function1 function12) {
        function1.invoke(Screen.SortAndFilter.INSTANCE.createRoute(true));
        function12.invoke(new CarSearchResultsEvent.SendAnalytics(AnalyticsExtensionsKt.toCarAnalytics(MapFilterPill.INSTANCE.getFILTER_ANALYTICS())));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSearchFloatingActionButton$lambda$8$lambda$5$lambda$4(InterfaceC53449i1 interfaceC53449i1, CarMapSharedViewModel carMapSharedViewModel, Function1 function1) {
        CarMap carMap;
        CarMap.CloseAction closeAction;
        CarAction carAction;
        CarAction.Analytics analytics;
        CarMap carMap2;
        CarMap.MapButton mapButton;
        CarActionableItem carActionableItem;
        CarActionableItem.Action action;
        CarAction carAction2;
        CarAction.Analytics analytics2;
        Object value = interfaceC53449i1.getValue();
        ViewType viewType = ViewType.SRP;
        if (value == viewType) {
            interfaceC53449i1.setValue(ViewType.MAP);
            carMapSharedViewModel.updateFloatingButtonPositionState(SingleTonMapView.INSTANCE.getCardState());
            C65668f.Map mapData = carMapSharedViewModel.getMapData().getValue().getMapData();
            if (mapData != null && (carMap2 = mapData.getCarMap()) != null && (mapButton = carMap2.getMapButton()) != null && (carActionableItem = mapButton.getCarActionableItem()) != null && (action = carActionableItem.getAction()) != null && (carAction2 = action.getCarAction()) != null && (analytics2 = carAction2.getAnalytics()) != null) {
                function1.invoke(new CarSearchResultsEvent.SendAnalytics(analytics2.getCarAnalytics()));
            }
        } else {
            interfaceC53449i1.setValue(viewType);
            carMapSharedViewModel.updateFloatingButtonPositionState(CarMapView.CardState.CLOSED);
            C65668f.Map mapData2 = carMapSharedViewModel.getMapData().getValue().getMapData();
            if (mapData2 != null && (carMap = mapData2.getCarMap()) != null && (closeAction = carMap.getCloseAction()) != null && (carAction = closeAction.getCarAction()) != null && (analytics = carAction.getAnalytics()) != null) {
                function1.invoke(new CarSearchResultsEvent.SendAnalytics(analytics.getCarAnalytics()));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSearchFloatingActionButton$lambda$8$lambda$7$lambda$6(Function1 function1) {
        function1.invoke(Screen.SortAndFilter.createRoute$default(Screen.SortAndFilter.INSTANCE, false, 1, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarSearchFloatingActionButton$lambda$9(UiFloatingActionButton uiFloatingActionButton, CarMapSharedViewModel carMapSharedViewModel, InterfaceC53449i1 interfaceC53449i1, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarSearchFloatingActionButton(uiFloatingActionButton, carMapSharedViewModel, interfaceC53449i1, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
