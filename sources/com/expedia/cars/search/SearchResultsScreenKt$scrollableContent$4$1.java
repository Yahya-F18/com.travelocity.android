package com.expedia.cars.search;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.cars.components.CarMapView;
import com.expedia.cars.components.SortAndFilterLegacyPillKt;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.map.SingleTonMapView;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p579rl.C65668f;
import p813zj.UiFloatingActionButton;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarMap;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$scrollableContent$4$1 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
    final /* synthetic */ UiFloatingActionButton $button;
    final /* synthetic */ CarMapSharedViewModel $carsMapSharedViewModel;
    final /* synthetic */ Function1<String, Unit> $onNavigate;
    final /* synthetic */ InterfaceC53449i1<ViewType> $screenState;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsScreenKt$scrollableContent$4$1(CarMapSharedViewModel carMapSharedViewModel, InterfaceC53449i1<ViewType> interfaceC53449i1, UiFloatingActionButton uiFloatingActionButton, Function1<? super String, Unit> function1, Function1<? super CarSearchResultsEvent, Unit> function12) {
        this.$carsMapSharedViewModel = carMapSharedViewModel;
        this.$screenState = interfaceC53449i1;
        this.$button = uiFloatingActionButton;
        this.$onNavigate = function1;
        this.$action = function12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
        function1.invoke(Screen.SortAndFilter.createRoute$default(Screen.SortAndFilter.INSTANCE, false, 1, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(CarMapSharedViewModel carMapSharedViewModel, InterfaceC53449i1 interfaceC53449i1, Function1 function1) {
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
        if (carMapSharedViewModel != null) {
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
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC2082c, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1270895570, i14, -1, "com.expedia.cars.search.scrollableContent.<anonymous>.<anonymous> (SearchResultsScreen.kt:410)");
        }
        CarMapSharedViewModel carMapSharedViewModel = this.$carsMapSharedViewModel;
        boolean zOrFalse = BoolExtensionsKt.orFalse(carMapSharedViewModel != null ? Boolean.valueOf(carMapSharedViewModel.isMapEnabled()) : null);
        boolean z14 = this.$screenState.getValue() == ViewType.MAP;
        UiFloatingActionButton uiFloatingActionButton = this.$button;
        interfaceC3048a.mo12271u(1889354916);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$onNavigate);
        final Function1<String, Unit> function1 = this.$onNavigate;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.cars.search.u0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchResultsScreenKt$scrollableContent$4$1.invoke$lambda$1$lambda$0(function1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function0 function0 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1889358998);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$carsMapSharedViewModel) | interfaceC3048a.mo12268t(this.$screenState) | interfaceC3048a.mo12268t(this.$action);
        final CarMapSharedViewModel carMapSharedViewModel2 = this.$carsMapSharedViewModel;
        final InterfaceC53449i1<ViewType> interfaceC53449i1 = this.$screenState;
        final Function1<CarSearchResultsEvent, Unit> function12 = this.$action;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.cars.search.v0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchResultsScreenKt$scrollableContent$4$1.invoke$lambda$6$lambda$5(carMapSharedViewModel2, interfaceC53449i1, function12);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        SortAndFilterLegacyPillKt.SortAndFilterLegacyPill(zOrFalse, uiFloatingActionButton, z14, function0, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
        C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
