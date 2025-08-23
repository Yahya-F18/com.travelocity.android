package com.expedia.cars.map;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.C1817i;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.EGMap;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.cars.components.CarDropMapView;
import com.expedia.cars.components.CarMapView;
import com.expedia.cars.data.DataMapperUtilityKt;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.dropoff.DropOffSelectionViewEvents;
import com.expedia.cars.map.DropOffPageMapSheetKt;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.utils.CarMapTestTags;
import com.expedia.cars.utils.DropOffMapViewTestingTags;
import com.expedia.cars.utils.StringExtensionsKt;
import gb3.C29275d;
import java.util.Iterator;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarMap;

/* compiled from: DropOffPageMapSheet.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aA\u0010\n\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltl/n1;", "carMap", "", "vendorLocationId", "", "minZoomLevel", "Lkotlin/Function1;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents;", "", "action", "DropOffPageMapSheet", "(Ltl/n1;Ljava/lang/String;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "CarDropOffMapView", "(Ltl/n1;Ljava/lang/String;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DropOffPageMapSheetKt {

    /* compiled from: DropOffPageMapSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.map.DropOffPageMapSheetKt$DropOffPageMapSheet$1 */
    public static final class C138281 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<DropOffSelectionViewEvents, Unit> $action;
        final /* synthetic */ CarMap $carMap;
        final /* synthetic */ float $minZoomLevel;
        final /* synthetic */ String $vendorLocationId;

        /* JADX WARN: Multi-variable type inference failed */
        public C138281(CarMap carMap, Function1<? super DropOffSelectionViewEvents, Unit> function1, String str, float f14) {
            this.$carMap = carMap;
            this.$action = function1;
            this.$vendorLocationId = str;
            this.$minZoomLevel = f14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(CarMap carMap, Function1 function1) {
            CarMap.CloseAction closeAction;
            CarAction carAction;
            if (carMap != null && (closeAction = carMap.getCloseAction()) != null && (carAction = closeAction.getCarAction()) != null) {
                function1.invoke(new DropOffSelectionViewEvents.HandleAction(DataMapperUtilityKt.toAction(carAction), null, 2, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            CarMap.CloseAction closeAction;
            CarAction carAction;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(532928630, i14, -1, "com.expedia.cars.map.DropOffPageMapSheet.<anonymous> (DropOffPageMapSheet.kt:40)");
            }
            final CarMap carMap = this.$carMap;
            final Function1<DropOffSelectionViewEvents, Unit> function1 = this.$action;
            String str = this.$vendorLocationId;
            float f14 = this.$minZoomLevel;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            String string = null;
            String title = carMap != null ? carMap.getTitle() : null;
            if (title == null) {
                title = "";
            }
            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(title, carMap != null ? carMap.getText() : null, null, 4, null);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            if (carMap != null && (closeAction = carMap.getCloseAction()) != null && (carAction = closeAction.getCarAction()) != null) {
                string = carAction.getAccessibility();
            }
            interfaceC3048a.mo12271u(-62385873);
            if (string == null) {
                string = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(C10001R.string.close_dialog);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            String str2 = string;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-62395008);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(carMap) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.map.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropOffPageMapSheetKt.C138281.invoke$lambda$3$lambda$2$lambda$1(carMap, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, str2, (Function0) objMo12199O, 6, null), eGDSToolBarTitleItem, null, 8, null), C3519q2.m15206a(companion, DropOffMapViewTestingTags.DROP_OFF_MAP_VIEW_TOOLBAR), null, interfaceC3048a, 48, 4);
            DropOffPageMapSheetKt.CarDropOffMapView(carMap, str, f14, function1, interfaceC3048a, CarMap.f294928m);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void CarDropOffMapView(final CarMap carMap, final String str, final float f14, @NotNull final Function1<? super DropOffSelectionViewEvents, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-22867505);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(carMap) : interfaceC3048aMo12172C.mo12203Q(carMap) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-22867505, i15, -1, "com.expedia.cars.map.CarDropOffMapView (DropOffPageMapSheet.kt:80)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1817i.m6414b(C2043r1.m7573h(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), null, null, 3, null), CarMapTestTags.CAR_MAP_VIEW);
            interfaceC3048aMo12172C.mo12271u(-300291963);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.map.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffPageMapSheetKt.CarDropOffMapView$lambda$5$lambda$4((Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-300288346);
            boolean z14 = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(carMap))) | ((i15 & 7168) == 2048) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.map.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffPageMapSheetKt.CarDropOffMapView$lambda$15$lambda$14(carMap, action, f14, str, (CarDropMapView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifierM15206a, (Function1) objMo12199O2, interfaceC3048aMo12172C, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.map.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DropOffPageMapSheetKt.CarDropOffMapView$lambda$16(carMap, str, f14, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffMapView$lambda$15$lambda$14(CarMap carMap, final Function1 function1, final float f14, final String str, final CarDropMapView mapView) {
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        CarMapView.initializeMapData$default(mapView, carMap, new Function1() { // from class: com.expedia.cars.map.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DropOffPageMapSheetKt.CarDropOffMapView$lambda$15$lambda$14$lambda$7(function1, (CarSearchResultsEvent) obj);
            }
        }, new Function2() { // from class: com.expedia.cars.map.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DropOffPageMapSheetKt.CarDropOffMapView$lambda$15$lambda$14$lambda$9(function1, (CarAction) obj, (CarMapView.CardState) obj2);
            }
        }, new Function1() { // from class: com.expedia.cars.map.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DropOffPageMapSheetKt.CarDropOffMapView$lambda$15$lambda$14$lambda$10(((Boolean) obj).booleanValue());
            }
        }, false, new Function0() { // from class: com.expedia.cars.map.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DropOffPageMapSheetKt.CarDropOffMapView$lambda$15$lambda$14$lambda$13(mapView, f14, str);
            }
        }, 16, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffMapView$lambda$15$lambda$14$lambda$10(boolean z14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffMapView$lambda$15$lambda$14$lambda$13(final CarDropMapView carDropMapView, float f14, String str) {
        final Ref.IntRef intRef = new Ref.IntRef();
        Iterator<MapFeature> it = carDropMapView.getMapFeatures().iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            }
            if (Intrinsics.m123810e(it.next().getId(), str)) {
                break;
            }
            i14++;
        }
        intRef.f160326d = i14;
        if (i14 < 0) {
            intRef.f160326d = 0;
        }
        try {
            carDropMapView.postDelayed(new Runnable() { // from class: com.expedia.cars.map.g
                @Override // java.lang.Runnable
                public final void run() {
                    DropOffPageMapSheetKt.CarDropOffMapView$lambda$15$lambda$14$lambda$13$lambda$12(carDropMapView, intRef);
                }
            }, 1000L);
        } catch (Exception unused) {
        }
        carDropMapView.onMapFeatureClick(carDropMapView.getMapFeatures().get(intRef.f160326d));
        carDropMapView.setMinZoomLevel(f14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CarDropOffMapView$lambda$15$lambda$14$lambda$13$lambda$12(CarDropMapView carDropMapView, Ref.IntRef intRef) {
        EGMap egMap = carDropMapView.getEgMap();
        if (egMap != null) {
            egMap.setSelectedMapFeature(carDropMapView.getMapFeatures().get(intRef.f160326d), true, Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffMapView$lambda$15$lambda$14$lambda$7(Function1 function1, CarSearchResultsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CarSearchResultsEvent.HandleAction handleAction = (CarSearchResultsEvent.HandleAction) event;
        Action action = DataMapperUtilityKt.toAction(handleAction.getAction());
        Object args = handleAction.getArgs();
        CarActionableItem.Url url = args instanceof CarActionableItem.Url ? (CarActionableItem.Url) args : null;
        function1.invoke(new DropOffSelectionViewEvents.HandleAction(action, url != null ? StringExtensionsKt.encode(url.getRelativePath()) : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffMapView$lambda$15$lambda$14$lambda$9(Function1 function1, CarAction carAction, CarMapView.CardState cardState) {
        Intrinsics.checkNotNullParameter(cardState, "<unused var>");
        if (carAction != null) {
            function1.invoke(new DropOffSelectionViewEvents.HandleAction(DataMapperUtilityKt.toAction(carAction), null));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarDropOffMapView$lambda$16(CarMap carMap, String str, float f14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarDropOffMapView(carMap, str, f14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarDropMapView CarDropOffMapView$lambda$5$lambda$4(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new CarDropMapView(it, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DropOffPageMapSheet(final tl.CarMap r16, final java.lang.String r17, float r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.dropoff.DropOffSelectionViewEvents, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.map.DropOffPageMapSheetKt.DropOffPageMapSheet(tl.n1, java.lang.String, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropOffPageMapSheet$lambda$2$lambda$1(CarMap carMap, Function1 function1) {
        CarMap.CloseAction closeAction;
        CarAction carAction;
        if (carMap != null && (closeAction = carMap.getCloseAction()) != null && (carAction = closeAction.getCarAction()) != null) {
            function1.invoke(new DropOffSelectionViewEvents.HandleAction(DataMapperUtilityKt.toAction(carAction), null, 2, null));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropOffPageMapSheet$lambda$3(CarMap carMap, String str, float f14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DropOffPageMapSheet(carMap, str, f14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
