package com.expedia.hotels.searchresults;

import ae2.C0695f;
import ae2.C0709j1;
import ae2.C0712k1;
import ae2.InterfaceC0701h;
import ae2.PropertyMapConfiguration;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUIMapView$3;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.EgdsMapFeature;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import p396l2.C42759h;
import p497oy.LodgingCard;
import p658v0.C76975c;
import p662v4.C77246a;
import td2.LodgingPropertiesInputState;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SharedUIMapView$3 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ C42759h $bottomPadding;
    final /* synthetic */ Function1<CameraMoveReason, Unit> $cameraMoveEnded;
    final /* synthetic */ InterfaceC53426d3<Boolean> $enableMergeDescendants$delegate;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isMapCardVisible$delegate;
    final /* synthetic */ Function1<Boolean, Unit> $onMapCardToggle;
    final /* synthetic */ boolean $updateCameraOnPaddingUpdate;
    final /* synthetic */ HotelResultsPresenter this$0;

    /* compiled from: HotelResultsPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUIMapView$3$4 */
    public static final class C156124 implements Function3<C0709j1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $onMapCardToggle;
        final /* synthetic */ HotelResultsPresenter this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C156124(HotelResultsPresenter hotelResultsPresenter, Function1<? super Boolean, Unit> function1) {
            this.this$0 = hotelResultsPresenter;
            this.$onMapCardToggle = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(HotelResultsPresenter hotelResultsPresenter, Function1 function1, AbstractC7918j1 it) throws IllegalArgumentException {
            Intrinsics.checkNotNullParameter(it, "it");
            hotelResultsPresenter.handleMapInteraction$hotels_release(new InterfaceC0701h.CardInteraction(it), function1);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(HotelResultsPresenter hotelResultsPresenter, Function1 function1, InterfaceC0701h it) throws IllegalArgumentException {
            Intrinsics.checkNotNullParameter(it, "it");
            hotelResultsPresenter.handleMapInteraction$hotels_release(it, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C0709j1 c0709j1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c0709j1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C0709j1 mapListViewModel, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(mapListViewModel, "mapListViewModel");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(mapListViewModel) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1585651453, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUIMapView.<anonymous>.<anonymous> (HotelResultsPresenter.kt:1726)");
            }
            HotelResultsPresenter hotelResultsPresenter = this.this$0;
            interfaceC3048a.mo12271u(400947878);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$onMapCardToggle);
            final HotelResultsPresenter hotelResultsPresenter2 = this.this$0;
            final Function1<Boolean, Unit> function1 = this.$onMapCardToggle;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.r1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelResultsPresenter$SharedUIMapView$3.C156124.invoke$lambda$1$lambda$0(hotelResultsPresenter2, function1, (AbstractC7918j1) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1<? super AbstractC7918j1, Unit> function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(400953763);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$onMapCardToggle);
            final HotelResultsPresenter hotelResultsPresenter3 = this.this$0;
            final Function1<Boolean, Unit> function13 = this.$onMapCardToggle;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.hotels.searchresults.s1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelResultsPresenter$SharedUIMapView$3.C156124.invoke$lambda$3$lambda$2(hotelResultsPresenter3, function13, (InterfaceC0701h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            hotelResultsPresenter.SharedUIPropertyQuickFilterBar$hotels_release(mapListViewModel, function12, (Function1) objMo12199O2, true, interfaceC3048a, (i14 & 14) | 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotelResultsPresenter$SharedUIMapView$3(HotelResultsPresenter hotelResultsPresenter, Function1<? super CameraMoveReason, Unit> function1, C42759h c42759h, boolean z14, Function1<? super Boolean, Unit> function12, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        this.this$0 = hotelResultsPresenter;
        this.$cameraMoveEnded = function1;
        this.$bottomPadding = c42759h;
        this.$updateCameraOnPaddingUpdate = z14;
        this.$onMapCardToggle = function12;
        this.$enableMergeDescendants$delegate = interfaceC53426d3;
        this.$isMapCardVisible$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10(HotelResultsPresenter hotelResultsPresenter, final Function1 function1, final InterfaceC53449i1 interfaceC53449i1, InterfaceC0701h it) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(it, "it");
        hotelResultsPresenter.handleMapInteraction$hotels_release(it, new Function1() { // from class: com.expedia.hotels.searchresults.m1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelResultsPresenter$SharedUIMapView$3.invoke$lambda$11$lambda$10$lambda$9(function1, interfaceC53449i1, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$9(Function1 function1, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        HotelResultsPresenter.SharedUIMapView_602bfCM$lambda$104(interfaceC53449i1, z14);
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$2$lambda$1(C0709j1 c0709j1, Iterable hotelsId) {
        Intrinsics.checkNotNullParameter(hotelsId, "hotelsId");
        List<LodgingCard> listM2243P3 = c0709j1.m2243P3();
        int i14 = 0;
        if ((listM2243P3 instanceof Collection) && listM2243P3.isEmpty()) {
            return 0;
        }
        Iterator<T> it = listM2243P3.iterator();
        while (it.hasNext()) {
            if (CollectionsKt.m123339k0(hotelsId, ((LodgingCard) it.next()).getId()) && (i14 = i14 + 1) < 0) {
                C41063f.m123536w();
            }
        }
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$lambda$5$lambda$4(C0709j1 c0709j1, MapFeature mapFeature) {
        Object next;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        List<EgdsMapFeature> listM2231J3 = c0709j1.m2231J3();
        if (listM2231J3 != null) {
            Iterator<T> it = listM2231J3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((EgdsMapFeature) next).getId(), mapFeature.getId())) {
                    break;
                }
            }
            EgdsMapFeature egdsMapFeature = (EgdsMapFeature) next;
            if (egdsMapFeature != null) {
                return egdsMapFeature.getOnEnterAccessibilityMessage();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(HotelResultsPresenter hotelResultsPresenter, int i14) {
        hotelResultsPresenter.setLastVisibleMapCardHeight(Integer.valueOf(i14));
        if (!hotelResultsPresenter.getIsDetailToResultTransition() && !hotelResultsPresenter.getFloatingPill().getShowMap()) {
            hotelResultsPresenter.translatePillViewToMapCardTop();
        }
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = hotelResultsPresenter.logger;
        if (firebaseCrashlyticsLogger == null) {
            Intrinsics.m123828w("logger");
            firebaseCrashlyticsLogger = null;
        }
        firebaseCrashlyticsLogger.logMessage("Hotel Result Marker Clicked Callback");
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48380i4;
        float fM48380i42;
        float fM48380i43;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1098558580, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUIMapView.<anonymous> (HotelResultsPresenter.kt:1680)");
        }
        final C0709j1 c0709j1M2290a = C0712k1.m2290a(xx1.f206408l, null, null, null, interfaceC3048a, 6, 14);
        HotelResultsPresenter hotelResultsPresenter = this.this$0;
        Resources resources = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        boolean zIsMapLoadingStateEnabled$hotels_release = this.this$0.getViewModel().isMapLoadingStateEnabled$hotels_release();
        interfaceC3048a.mo12271u(-398263660);
        boolean zMo12268t = interfaceC3048a.mo12268t(c0709j1M2290a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.n1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(HotelResultsPresenter$SharedUIMapView$3.invoke$lambda$2$lambda$1(c0709j1M2290a, (Iterable) obj));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1<? super Iterable<String>, Integer> function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-398258063);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(c0709j1M2290a);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.hotels.searchresults.o1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelResultsPresenter$SharedUIMapView$3.invoke$lambda$5$lambda$4(c0709j1M2290a, (MapFeature) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        EGMapConfiguration eGMapConfigurationCreateEGMapConfiguration$hotels_release = hotelResultsPresenter.createEGMapConfiguration$hotels_release(resources, zIsMapLoadingStateEnabled$hotels_release, function1, (Function1) objMo12199O2, this.$cameraMoveEnded);
        InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(this.this$0.getViewModel().getMapInputState$hotels_release(), new LodgingPropertiesInputState(null, null, null, null, null, null, this.this$0.getSearchBatching(), 63, null), null, null, null, interfaceC3048a, LodgingPropertiesInputState.f289511h << 3, 14);
        HotelResultsPresenter$sortAndFilterFooterProvider$1 hotelResultsPresenter$sortAndFilterFooterProvider$1 = this.this$0.sortAndFilterFooterProvider;
        boolean zSharedUIMapView_602bfCM$lambda$107 = HotelResultsPresenter.SharedUIMapView_602bfCM$lambda$107(this.$enableMergeDescendants$delegate);
        if (this.this$0.isCustomPlaceEnabled()) {
            interfaceC3048a.mo12271u(-398232991);
            fM48380i4 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(-398232129);
            fM48380i4 = C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (this.this$0.isCustomPlaceEnabled()) {
            interfaceC3048a.mo12271u(-398229599);
            fM48380i42 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(-398228737);
            fM48380i42 = C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (this.this$0.isCustomPlaceEnabled()) {
            interfaceC3048a.mo12271u(-398226271);
            fM48380i43 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(-398225409);
            fM48380i43 = C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        C42759h c42759h = this.$bottomPadding;
        interfaceC3048a.mo12271u(-398224004);
        float fM48461s5 = c42759h == null ? C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b) : c42759h.m134769v();
        interfaceC3048a.mo12262r();
        InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(fM48380i42, fM48380i4, fM48380i43, fM48461s5);
        boolean fromPackages = this.this$0.getViewModel().getFromPackages();
        C2749h3 snackBarHostState = this.this$0.getFloatingPill().getSnackBarHostState();
        if (!this.this$0.isCustomPlaceEnabled()) {
            snackBarHostState = null;
        }
        PropertyMapConfiguration propertyMapConfiguration = new PropertyMapConfiguration(false, false, interfaceC2006f1M7341d, this.$updateCameraOnPaddingUpdate, fromPackages, eGMapConfigurationCreateEGMapConfiguration$hotels_release, snackBarHostState, false, 131, null);
        interfaceC3048a.mo12271u(-398208477);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final HotelResultsPresenter hotelResultsPresenter2 = this.this$0;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.hotels.searchresults.p1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelResultsPresenter$SharedUIMapView$3.invoke$lambda$8$lambda$7(hotelResultsPresenter2, ((Integer) obj).intValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function1 function12 = (Function1) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-398196866);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$onMapCardToggle);
        final HotelResultsPresenter hotelResultsPresenter3 = this.this$0;
        final Function1<Boolean, Unit> function13 = this.$onMapCardToggle;
        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isMapCardVisible$delegate;
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function1() { // from class: com.expedia.hotels.searchresults.q1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelResultsPresenter$SharedUIMapView$3.invoke$lambda$11$lambda$10(hotelResultsPresenter3, function13, interfaceC53449i1, (InterfaceC0701h) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C0695f.m2172d(null, interfaceC53426d3M242494b, hotelResultsPresenter$sortAndFilterFooterProvider$1, null, propertyMapConfiguration, c0709j1M2290a, zSharedUIMapView_602bfCM$lambda$107, function12, (Function1) objMo12199O4, C76975c.m241308e(-1585651453, true, new C156124(this.this$0, this.$onMapCardToggle), interfaceC3048a, 54), interfaceC3048a, (PropertyMapConfiguration.f3629i << 12) | 805306368, 9);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
