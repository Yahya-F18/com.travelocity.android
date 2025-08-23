package com.expedia.hotels.infosite.details.map;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.ComponentActivity;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapExternalActionProvider;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.api.delegate.EGMapExternalActionsDelegate;
import com.expedia.android.maps.presenter.EGMapExternalAction;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.bookings.utils.ViewInflaterProvider;
import com.expedia.bookings.widget.StarRatingBar;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.map.factory.SharedUILodgingMapPinFactory;
import com.expedia.hotels.infosite.details.toolbar.HotelDetailsToolbar;
import com.expedia.hotels.tracking.HotelTracking;
import com.expedia.util.NotNullObservableProperty;
import ir1.EnumC35430a;
import java.util.Map;
import java.util.Set;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p302hy.PropertyMapQuery;
import uz2.AbstractC76863d;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelDetailSharedUIMapView.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\nJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\bH\u0001¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010'\u001a\u00020$H\u0001¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\nJ\u000f\u0010)\u001a\u00020\bH\u0014¢\u0006\u0004\b)\u0010\nR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R!\u00105\u001a\u00020/8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010\n\u001a\u0004\b2\u00103R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u00106R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u00107R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u00108R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u00109R1\u0010B\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00138F@FX\u0087\u008e\u0002¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u0010\n\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020M0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u001e\u0010P\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030O0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010L¨\u0006Q"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/map/HotelDetailSharedUIMapView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "navigateBack", "()V", "resetPropertyMap", "Lhy/a$e;", "map", "Luz2/d$c;", "getPropertySummaryMapConfig", "(Lhy/a$e;)Luz2/d$c;", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "hotelMapViewModel", "Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "hotelDetailViewModel", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "setUp", "(Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "setUpHotelMapObservers", "showPropertyMap", "(Lhy/a$e;)V", "chooseARoomButtonClicked$hotels_release", "chooseARoomButtonClicked", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "getEgMapConfiguration$hotels_release", "()Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "getEgMapConfiguration", "onDestroy", "onDetachedFromWindow", "Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "getHotelMapViewModel", "()Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;", "setHotelMapViewModel", "(Lcom/expedia/hotels/infosite/details/map/BaseHotelMapViewModel;)V", "Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsToolbar;", "toolBar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolBar", "()Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsToolbar;", "getToolBar$annotations", "toolBar", "Lcom/expedia/hotels/tracking/HotelTracking;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", "setViewModel", "(Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;)V", "getViewModel$annotations", "viewModel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "actionDelegate", "Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "Ln0/i1;", "Lcom/expedia/android/maps/api/MapFeature;", "poiCardData", "Ln0/i1;", "", "shouldShowRoomCTA", "Luz2/d;", "propertyDetailMapData", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailSharedUIMapView extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelDetailSharedUIMapView.class, "toolBar", "getToolBar()Lcom/expedia/hotels/infosite/details/toolbar/HotelDetailsToolbar;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HotelDetailSharedUIMapView.class, "viewModel", "getViewModel()Lcom/expedia/hotels/infosite/details/BaseHotelDetailViewModel;", 0))};
    public static final int $stable = 8;
    private EGMapExternalActionsDelegate actionDelegate;
    private BuildConfigProvider buildConfigProvider;

    @NotNull
    private final C83961b compositeDisposable;
    private EGMapMemoryLogger egMapMemoryLogger;
    public BaseHotelMapViewModel hotelMapViewModel;
    private HotelTracking hotelTracking;
    private FirebaseCrashlyticsLogger logger;

    @NotNull
    private final InterfaceC53449i1<MapFeature> poiCardData;

    @NotNull
    private final InterfaceC53449i1<AbstractC76863d<?>> propertyDetailMapData;

    @NotNull
    private final InterfaceC53449i1<Boolean> shouldShowRoomCTA;

    /* renamed from: toolBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolBar;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailSharedUIMapView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.toolBar = KotterKnifeKt.bindView(this, C15181R.id.infosite_map_toolbar);
        this.viewModel = new NotNullObservableProperty<BaseHotelDetailViewModel>() { // from class: com.expedia.hotels.infosite.details.map.HotelDetailSharedUIMapView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseHotelDetailViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                BaseHotelDetailViewModel baseHotelDetailViewModel = newValue;
                this.this$0.getToolBar().getMenu().clear();
                this.this$0.getToolBar().setViewmodel(baseHotelDetailViewModel.getHotelInfoToolbarViewModel());
                if (baseHotelDetailViewModel.getShouldShowShareIcon() && this.this$0.getViewModel().isVrBrand()) {
                    this.this$0.getToolBar().addShareButtonToToolbar(false);
                }
            }
        };
        this.compositeDisposable = new C83961b();
        this.poiCardData = C53513x2.m167685f(null, null, 2, null);
        this.shouldShowRoomCTA = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this.propertyDetailMapData = C53513x2.m167685f(new AbstractC76863d.Error(null, new Throwable(), null, null, C41077t.m123590j(), 12, null), null, 2, null);
        new ViewInflaterProvider(context).inflate(C15181R.layout.hotel_detail_map_view, this);
        getToolBar().getStarRatingBar().setVisibility(0);
        addView(C10637Ui.setUpStatusBar(context, getToolBar(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEgMapConfiguration$lambda$4(HotelDetailSharedUIMapView hotelDetailSharedUIMapView, EGMapExternalActionsDelegate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        hotelDetailSharedUIMapView.actionDelegate = it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEgMapConfiguration$lambda$5(HotelDetailSharedUIMapView hotelDetailSharedUIMapView, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = hotelDetailSharedUIMapView.logger;
        if (firebaseCrashlyticsLogger == null) {
            Intrinsics.m123828w("logger");
            firebaseCrashlyticsLogger = null;
        }
        firebaseCrashlyticsLogger.logMessage("Property Map clicked ");
        hotelDetailSharedUIMapView.poiCardData.setValue(null);
        hotelDetailSharedUIMapView.shouldShowRoomCTA.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEgMapConfiguration$lambda$6(HotelDetailSharedUIMapView hotelDetailSharedUIMapView, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HotelTracking hotelTracking = null;
        if (it.get_qualifiers().contains(EnumC35430a.f135354o.getValue()) || it.get_qualifiers().contains(EnumC35430a.f135337D.getValue()) || it.get_qualifiers().contains(EnumC35430a.f135336C.getValue())) {
            hotelDetailSharedUIMapView.poiCardData.setValue(null);
            hotelDetailSharedUIMapView.shouldShowRoomCTA.setValue(Boolean.TRUE);
            return;
        }
        hotelDetailSharedUIMapView.poiCardData.setValue(it);
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = hotelDetailSharedUIMapView.logger;
        if (firebaseCrashlyticsLogger == null) {
            Intrinsics.m123828w("logger");
            firebaseCrashlyticsLogger = null;
        }
        firebaseCrashlyticsLogger.logMessage("Property Marker Clicked and card Shown");
        hotelDetailSharedUIMapView.shouldShowRoomCTA.setValue(Boolean.FALSE);
        HotelTracking hotelTracking2 = hotelDetailSharedUIMapView.hotelTracking;
        if (hotelTracking2 == null) {
            Intrinsics.m123828w("hotelTracking");
        } else {
            hotelTracking = hotelTracking2;
        }
        hotelTracking.trackInfositeSharedUIMapPinClick();
    }

    private final AbstractC76863d.Success<PropertyMapQuery.Map> getPropertySummaryMapConfig(PropertyMapQuery.Map map) {
        return new AbstractC76863d.Success<>(map, false, null, null, C41077t.m123590j(), 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        Context context = getContext();
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null) {
            componentActivity.onBackPressed();
        }
    }

    private final void resetPropertyMap() {
        if (this.poiCardData.getValue() != null) {
            FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = null;
            this.poiCardData.setValue(null);
            FirebaseCrashlyticsLogger firebaseCrashlyticsLogger2 = this.logger;
            if (firebaseCrashlyticsLogger2 == null) {
                Intrinsics.m123828w("logger");
            } else {
                firebaseCrashlyticsLogger = firebaseCrashlyticsLogger2;
            }
            firebaseCrashlyticsLogger.logMessage("Reset Poi card and deselect marker");
            EGMapExternalActionsDelegate eGMapExternalActionsDelegate = this.actionDelegate;
            if (eGMapExternalActionsDelegate != null) {
                eGMapExternalActionsDelegate.sendAction(EGMapExternalAction.ClearSelectedMapFeature.INSTANCE);
            }
            this.shouldShowRoomCTA.setValue(Boolean.TRUE);
        }
    }

    public final void chooseARoomButtonClicked$hotels_release() {
        navigateBack();
    }

    @NotNull
    public final EGMapConfiguration getEgMapConfiguration$hotels_release() {
        Float fValueOf = Float.valueOf(0.75f);
        Float fValueOf2 = Float.valueOf(20.0f);
        Float fValueOf3 = Float.valueOf(0.5f);
        Float fValueOf4 = Float.valueOf(0.0f);
        SharedUILodgingMapPinFactory sharedUILodgingMapPinFactory = new SharedUILodgingMapPinFactory();
        boolean zIsCameraMovesAnimated = getHotelMapViewModel().mapSettings().isCameraMovesAnimated();
        EGMapMemoryLogger eGMapMemoryLogger = this.egMapMemoryLogger;
        if (eGMapMemoryLogger == null) {
            Intrinsics.m123828w("egMapMemoryLogger");
            eGMapMemoryLogger = null;
        }
        EGMapMemoryLogger eGMapMemoryLogger2 = eGMapMemoryLogger;
        EGMapExternalActionProvider eGMapExternalActionProvider = new EGMapExternalActionProvider() { // from class: com.expedia.hotels.infosite.details.map.g
            @Override // com.expedia.android.maps.api.EGMapExternalActionProvider
            public final void provideActionDelegate(EGMapExternalActionsDelegate eGMapExternalActionsDelegate) {
                HotelDetailSharedUIMapView.getEgMapConfiguration$lambda$4(this.f52621d, eGMapExternalActionsDelegate);
            }
        };
        EGMapClickedListener eGMapClickedListener = new EGMapClickedListener() { // from class: com.expedia.hotels.infosite.details.map.h
            @Override // com.expedia.android.maps.api.EGMapClickedListener
            public final void onMapClick(EGLatLng eGLatLng) {
                HotelDetailSharedUIMapView.getEgMapConfiguration$lambda$5(this.f52622a, eGLatLng);
            }
        };
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EGMapFeatureClickedListener eGMapFeatureClickedListener = new EGMapFeatureClickedListener() { // from class: com.expedia.hotels.infosite.details.map.i
            @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
            public final void onMapFeatureClick(MapFeature mapFeature) {
                HotelDetailSharedUIMapView.getEgMapConfiguration$lambda$6(this.f52623d, mapFeature);
            }
        };
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        Set setM123628d2 = C41080w.m123628d(enumC35430a.getValue());
        MapIdentifiable.ActionOnSelect actionOnSelect = MapIdentifiable.ActionOnSelect.UNKNOWN;
        Pair pairM122991a = TuplesKt.m122991a(setM123628d2, C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a2 = EnumC35430a.f135337D;
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a3 = EnumC35430a.f135336C;
        Pair pairM122991a3 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a4 = EnumC35430a.f135363x;
        Set setM123628d3 = C41080w.m123628d(enumC35430a4.getValue());
        MapIdentifiable.ActionOnSelect actionOnSelect2 = MapIdentifiable.ActionOnSelect.HIGHLIGHT;
        Pair pairM122991a4 = TuplesKt.m122991a(setM123628d3, C41062e.m123518e(actionOnSelect2));
        EnumC35430a enumC35430a5 = EnumC35430a.f135347h;
        Pair pairM122991a5 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnSelect2));
        EnumC35430a enumC35430a6 = EnumC35430a.f135353n;
        Pair pairM122991a6 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnSelect2));
        EnumC35430a enumC35430a7 = EnumC35430a.f135355p;
        Map mapM123594n = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), C41062e.m123518e(actionOnSelect)));
        Set setM123628d4 = C41080w.m123628d(enumC35430a.getValue());
        MapIdentifiable.ActionOnDeselect actionOnDeselect = MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT;
        Map mapM123594n2 = C41077t.m123594n(TuplesKt.m122991a(setM123628d4, C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnDeselect)));
        Pair pairM122991a7 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), 3);
        Pair pairM122991a8 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), 3);
        Pair pairM122991a9 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3);
        Pair pairM122991a10 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3);
        Pair pairM122991a11 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), 3);
        String value = enumC35430a.getValue();
        EnumC35430a enumC35430a8 = EnumC35430a.f135352m;
        Pair pairM122991a12 = TuplesKt.m122991a(C41081x.m123634j(value, enumC35430a8.getValue()), 3);
        Pair pairM122991a13 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a2.getValue(), enumC35430a8.getValue()), 3);
        Pair pairM122991a14 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a3.getValue(), enumC35430a8.getValue()), 3);
        Pair pairM122991a15 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a.getValue()), 3);
        Pair pairM122991a16 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a2.getValue()), 3);
        Pair pairM122991a17 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a3.getValue()), 3);
        Pair pairM122991a18 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), 3);
        Pair pairM122991a19 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), 3);
        EnumC35430a enumC35430a9 = EnumC35430a.f135359t;
        EGMapFeatureConfiguration eGMapFeatureConfiguration = new EGMapFeatureConfiguration(null, null, mapM123594n, mapM123594n2, null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), fValueOf2), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), fValueOf2), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), fValueOf2)), C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), new Pair(fValueOf4, fValueOf)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), new Pair(fValueOf4, fValueOf)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), new Pair(fValueOf4, fValueOf))), null, null, null, null, null, null, C41077t.m123594n(pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, pairM122991a11, pairM122991a12, pairM122991a13, pairM122991a14, pairM122991a15, pairM122991a16, pairM122991a17, pairM122991a18, pairM122991a19, TuplesKt.m122991a(C41080w.m123628d(enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a2.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a3.getValue(), enumC35430a9.getValue()), 3)), null, null, null, 122771, null);
        PermissionsUtils permissionsUtils = PermissionsUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EGMapStyleConfiguration eGMapStyleConfiguration = new EGMapStyleConfiguration(false, false, false, permissionsUtils.havePermissionToAccessLocation(context), false, null, null, null, null, null, 1014, null);
        EGMapGesturesConfiguration eGMapGesturesConfiguration = new EGMapGesturesConfiguration(false, false, false, false, 11, null);
        EGMapFeatureConfiguration eGMapFeatureConfiguration2 = new EGMapFeatureConfiguration(null, null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), C41062e.m123518e(actionOnSelect2)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnSelect2)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnSelect2))), C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnDeselect))), null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), fValueOf2), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), fValueOf2), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), fValueOf2)), C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a2.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a3.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), new Pair(fValueOf4, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), new Pair(fValueOf4, fValueOf)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), new Pair(fValueOf4, fValueOf)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), new Pair(fValueOf4, fValueOf)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a.getValue(), enumC35430a9.getValue()), new Pair(fValueOf3, fValueOf3)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a2.getValue(), enumC35430a9.getValue()), new Pair(fValueOf3, fValueOf3)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a3.getValue(), enumC35430a9.getValue()), new Pair(fValueOf3, fValueOf3))), null, null, null, null, null, null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a2.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a3.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a2.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a8.getValue(), enumC35430a3.getValue(), enumC35430a9.getValue()), 3)), null, null, null, 122771, null);
        return new EGMapConfiguration(15.0f, null, null, false, zIsCameraMovesAnimated, 0, 0, 0, 0, 0, 0, 10.0f, 0.0f, 0, null, sharedUILodgingMapPinFactory, setM123628d, null, null, eGMapFeatureClickedListener, null, eGMapClickedListener, null, null, null, null, null, null, null, null, null, null, null, eGMapExternalActionProvider, eGMapMemoryLogger2, eGMapFeatureConfiguration, eGMapFeatureConfiguration2, eGMapGesturesConfiguration, eGMapStyleConfiguration, null, null, -2721818, 385, null);
    }

    @NotNull
    public final BaseHotelMapViewModel getHotelMapViewModel() {
        BaseHotelMapViewModel baseHotelMapViewModel = this.hotelMapViewModel;
        if (baseHotelMapViewModel != null) {
            return baseHotelMapViewModel;
        }
        Intrinsics.m123828w("hotelMapViewModel");
        return null;
    }

    @NotNull
    public final HotelDetailsToolbar getToolBar() {
        return (HotelDetailsToolbar) this.toolBar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final BaseHotelDetailViewModel getViewModel() {
        return (BaseHotelDetailViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void onDestroy() {
        getToolBar().setNavigationOnClickListener(null);
        if (this.compositeDisposable.isDisposed()) {
            return;
        }
        this.compositeDisposable.dispose();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        onDestroy();
        super.onDetachedFromWindow();
    }

    public final void setHotelMapViewModel(@NotNull BaseHotelMapViewModel baseHotelMapViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelMapViewModel, "<set-?>");
        this.hotelMapViewModel = baseHotelMapViewModel;
    }

    public final void setUp(@NotNull BaseHotelMapViewModel hotelMapViewModel, @NotNull BaseHotelDetailViewModel hotelDetailViewModel, @NotNull HotelTracking hotelTracking, @NotNull EGMapMemoryLogger egMapMemoryLogger, @NotNull FirebaseCrashlyticsLogger logger, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(hotelMapViewModel, "hotelMapViewModel");
        Intrinsics.checkNotNullParameter(hotelDetailViewModel, "hotelDetailViewModel");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        setHotelMapViewModel(hotelMapViewModel);
        setViewModel(hotelDetailViewModel);
        this.hotelTracking = hotelTracking;
        this.egMapMemoryLogger = egMapMemoryLogger;
        this.logger = logger;
        this.buildConfigProvider = buildConfigProvider;
    }

    public final void setUpHotelMapObservers() throws Resources.NotFoundException {
        getToolBar().setNavIconContentDescription(getHotelMapViewModel().getNavIconContentDescription());
        getToolBar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.details.map.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52624d.navigateBack();
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = getHotelMapViewModel().getHotelNameSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.map.HotelDetailSharedUIMapView.setUpHotelMapObservers.2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                HotelDetailSharedUIMapView.this.getToolBar().setToolbarTitle(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        final StarRatingBar starRatingBar = getToolBar().getStarRatingBar();
        starRatingBar.convertStarToCircleIfApplicable(getHotelMapViewModel().shouldShowCircleForRatings());
        InterfaceC83962c interfaceC83962cSubscribe2 = getHotelMapViewModel().getHotelStarRatingSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.map.HotelDetailSharedUIMapView$setUpHotelMapObservers$3$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Float f14) {
                if (f14 != null) {
                    starRatingBar.setRating(f14.floatValue());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = getHotelMapViewModel().getHotelStarRatingContDescSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.map.HotelDetailSharedUIMapView$setUpHotelMapObservers$3$2
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (str != null) {
                    starRatingBar.setContentDescription(str);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe4 = getHotelMapViewModel().getHotelStarRatingVisibilitySubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.details.map.HotelDetailSharedUIMapView$setUpHotelMapObservers$3$3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool != null) {
                    ViewExtensionsKt.setVisibility(starRatingBar, bool.booleanValue());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
    }

    public final void setViewModel(@NotNull BaseHotelDetailViewModel baseHotelDetailViewModel) {
        Intrinsics.checkNotNullParameter(baseHotelDetailViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], baseHotelDetailViewModel);
    }

    @SuppressLint({"UnrememberedMutableState"})
    public final void showPropertyMap(@NotNull PropertyMapQuery.Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        getHotelMapViewModel().logPoiTestExposure();
        FirebaseCrashlyticsLogger firebaseCrashlyticsLogger = null;
        try {
            ComposeView composeView = (ComposeView) findViewById(C15181R.id.property_detail_map_view);
            FirebaseCrashlyticsLogger firebaseCrashlyticsLogger2 = this.logger;
            if (firebaseCrashlyticsLogger2 == null) {
                Intrinsics.m123828w("logger");
                firebaseCrashlyticsLogger2 = null;
            }
            firebaseCrashlyticsLogger2.logMessage("SetUpObserver");
            setUpHotelMapObservers();
            Intrinsics.m123812g(composeView);
            ViewExtensionsKt.setVisibility(composeView, true);
            this.propertyDetailMapData.setValue(getPropertySummaryMapConfig(map));
            resetPropertyMap();
        } catch (Exception e14) {
            FirebaseCrashlyticsLogger firebaseCrashlyticsLogger3 = this.logger;
            if (firebaseCrashlyticsLogger3 == null) {
                Intrinsics.m123828w("logger");
            } else {
                firebaseCrashlyticsLogger = firebaseCrashlyticsLogger3;
            }
            firebaseCrashlyticsLogger.logMessage("Exception at Hotel Property Map " + e14.getMessage());
        }
    }

    public static /* synthetic */ void getToolBar$annotations() {
    }

    public static /* synthetic */ void getViewModel$annotations() {
    }
}
