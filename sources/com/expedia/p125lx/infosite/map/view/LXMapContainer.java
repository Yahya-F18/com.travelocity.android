package com.expedia.p125lx.infosite.map.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMap;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.PushDataAction;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.view.EGMapView;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.Constants;
import com.expedia.p125lx.infosite.map.egmaps.LXMarkerFactory;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel;
import com.expedia.p125lx.infosite.redemption.view.LXRedemptionWidget;
import com.expedia.p125lx.infosite.view.LXDetailSectionDataWidget;
import com.expedia.util.NotNullObservableProperty;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXMapContainer.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nR\u001b\u0010\u0016\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020$8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010&R+\u0010+\u001a\u00020'2\u0006\u0010(\u001a\u00020'8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R%\u00101\u001a\u0010\u0012\f\u0012\n 0*\u0004\u0018\u00010\b0\b0/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R+\u0010;\u001a\u0002052\u0006\u0010(\u001a\u0002058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010*\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, m122960d2 = {"Lcom/expedia/lx/infosite/map/view/LXMapContainer;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "resetViews", "()V", "updateEGMapConfig", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "addMarker", "(Lcom/google/android/gms/maps/model/LatLng;)V", "setupMap", "Lcom/expedia/android/maps/view/EGMapView;", "miniEGMapview$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getMiniEGMapview", "()Lcom/expedia/android/maps/view/EGMapView;", "miniEGMapview", "Lcom/expedia/android/maps/api/EGMap;", "egMap", "Lcom/expedia/android/maps/api/EGMap;", "Lcom/expedia/lx/infosite/view/LXDetailSectionDataWidget;", "eventLocation$delegate", "getEventLocation", "()Lcom/expedia/lx/infosite/view/LXDetailSectionDataWidget;", "eventLocation", "Lcom/expedia/lx/infosite/redemption/view/LXRedemptionWidget;", "redemptionLocationContainer$delegate", "getRedemptionLocationContainer", "()Lcom/expedia/lx/infosite/redemption/view/LXRedemptionWidget;", "redemptionLocationContainer", "", "miniEGMapViewZoomLevel", "F", "", "<set-?>", "isEGMapEnabled$delegate", "Lkotlin/properties/ReadWriteProperty;", "isEGMapEnabled", "()Z", "setEGMapEnabled", "(Z)V", "Lvt3/b;", "kotlin.jvm.PlatformType", "miniMapClickedStream", "Lvt3/b;", "getMiniMapClickedStream", "()Lvt3/b;", "Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXMapContainer extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXMapContainer.class, "miniEGMapview", "getMiniEGMapview()Lcom/expedia/android/maps/view/EGMapView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXMapContainer.class, "eventLocation", "getEventLocation()Lcom/expedia/lx/infosite/view/LXDetailSectionDataWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXMapContainer.class, "redemptionLocationContainer", "getRedemptionLocationContainer()Lcom/expedia/lx/infosite/redemption/view/LXRedemptionWidget;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXMapContainer.class, "isEGMapEnabled", "isEGMapEnabled()Z", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXMapContainer.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;", 0))};
    public static final int $stable = 8;
    private EGMap egMap;

    /* renamed from: eventLocation$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty eventLocation;

    /* renamed from: isEGMapEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty isEGMapEnabled;
    private final float miniEGMapViewZoomLevel;

    /* renamed from: miniEGMapview$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty miniEGMapview;

    @NotNull
    private final C78332b<Unit> miniMapClickedStream;

    /* renamed from: redemptionLocationContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty redemptionLocationContainer;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXMapContainer(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.miniEGMapview = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_mini_eg_map_view);
        this.eventLocation = KotterKnifeKt.bindView(this, C16007R.id.event_location);
        this.redemptionLocationContainer = KotterKnifeKt.bindView(this, C16007R.id.redemption_container);
        this.miniEGMapViewZoomLevel = 15.0f;
        this.isEGMapEnabled = Delegates.f160366a.m123904a();
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.miniMapClickedStream = c78332bM246056c;
        View.inflate(context, C16007R.layout.lx_map_container_widget, this);
        this.viewModel = new NotNullObservableProperty<LXMapContainerViewModel>() { // from class: com.expedia.lx.infosite.map.view.LXMapContainer$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXMapContainerViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXMapContainerViewModel lXMapContainerViewModel = newValue;
                C78332b<Unit> refreshViewStream = lXMapContainerViewModel.getRefreshViewStream();
                final LXMapContainer lXMapContainer = this.this$0;
                refreshViewStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapContainer$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXMapContainer.resetViews();
                    }
                });
                this.this$0.getRedemptionLocationContainer().setViewModel(lXMapContainerViewModel.getRedemptionViewModel());
                C78332b<LatLng> latLngStream = lXMapContainerViewModel.getLatLngStream();
                final LXMapContainer lXMapContainer2 = this.this$0;
                latLngStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapContainer$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(final LatLng latLng) {
                        if (lXMapContainer2.getMiniEGMapview().isLaidOut()) {
                            LXMapContainer lXMapContainer3 = lXMapContainer2;
                            lXMapContainer3.egMap = lXMapContainer3.getMiniEGMapview().getEGMap();
                            LXMapContainer lXMapContainer4 = lXMapContainer2;
                            Intrinsics.m123812g(latLng);
                            lXMapContainer4.addMarker(latLng);
                        } else {
                            ViewTreeObserver viewTreeObserver = lXMapContainer2.getMiniEGMapview().getViewTreeObserver();
                            final LXMapContainer lXMapContainer5 = lXMapContainer2;
                            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.lx.infosite.map.view.LXMapContainer$viewModel$2$2.1
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public void onGlobalLayout() {
                                    lXMapContainer5.getMiniEGMapview().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                    LXMapContainer lXMapContainer6 = lXMapContainer5;
                                    lXMapContainer6.egMap = lXMapContainer6.getMiniEGMapview().getEGMap();
                                    LXMapContainer lXMapContainer7 = lXMapContainer5;
                                    LatLng latLng2 = latLng;
                                    Intrinsics.m123812g(latLng2);
                                    lXMapContainer7.addMarker(latLng2);
                                }
                            });
                        }
                        lXMapContainer2.getMiniEGMapview().setVisibility(0);
                    }
                });
                C78332b<String> displayEventLocationStream = lXMapContainerViewModel.getDisplayEventLocationStream();
                final LXMapContainer lXMapContainer3 = this.this$0;
                displayEventLocationStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapContainer$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        lXMapContainer3.getEventLocation().bindData(lXMapContainerViewModel.getEventLocationTitle(), str, 0);
                        lXMapContainer3.getEventLocation().setVisibility(0);
                    }
                });
                C78332b<Unit> showRedemptionLocationLabelStream = lXMapContainerViewModel.getShowRedemptionLocationLabelStream();
                final LXMapContainer lXMapContainer4 = this.this$0;
                showRedemptionLocationLabelStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapContainer$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXMapContainer4.getRedemptionLocationContainer().setVisibility(0);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addMarker(LatLng latLng) {
        EGMap eGMap = this.egMap;
        if (eGMap != null) {
            MapFeature mapFeature = new MapFeature(null, new EGLatLng(latLng.latitude, latLng.longitude), null, MapIdentifiable.Status.Unknown.INSTANCE, C41080w.m123628d(Constants.ACTIVITY_LOCATION), MapFeature.Type.PLACE, null, null, null, false, 965, null);
            EGMap.DefaultImpls.pushFeatureData$default(eGMap, C41062e.m123518e(mapFeature), PushDataAction.REPLACE, false, false, 12, null);
            EGLatLng latLng2 = mapFeature.getLatLng();
            if (latLng2 != null) {
                EGMap.DefaultImpls.centerAndZoomMap$default(eGMap, latLng2, Float.valueOf(this.miniEGMapViewZoomLevel), (Float) null, (Float) null, (Boolean) null, (Integer) null, 60, (Object) null);
            }
            eGMap.setEGMapClickedListener(new EGMapClickedListener() { // from class: com.expedia.lx.infosite.map.view.a
                @Override // com.expedia.android.maps.api.EGMapClickedListener
                public final void onMapClick(EGLatLng eGLatLng) {
                    LXMapContainer.addMarker$lambda$4$lambda$3(this.f53203a, eGLatLng);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addMarker$lambda$4$lambda$3(LXMapContainer lXMapContainer, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lXMapContainer.miniMapClickedStream.onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXDetailSectionDataWidget getEventLocation() {
        return (LXDetailSectionDataWidget) this.eventLocation.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXRedemptionWidget getRedemptionLocationContainer() {
        return (LXRedemptionWidget) this.redemptionLocationContainer.getValue(this, $$delegatedProperties[2]);
    }

    private final boolean isEGMapEnabled() {
        return ((Boolean) this.isEGMapEnabled.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetViews() {
        getEventLocation().setVisibility(8);
        getRedemptionLocationContainer().setVisibility(8);
        getMiniEGMapview().setVisibility(8);
    }

    private final void setEGMapEnabled(boolean z14) {
        this.isEGMapEnabled.setValue(this, $$delegatedProperties[3], Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateEGMapConfig() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LXMarkerFactory lXMarkerFactory = new LXMarkerFactory(context);
        EGMap eGMap = this.egMap;
        if (eGMap != null) {
            EGMapConfiguration configuration = eGMap.getConfiguration();
            EGMapStyleConfiguration eGMapStyleConfigurationCopy$default = EGMapStyleConfiguration.copy$default(configuration.getStyleConfiguration(), false, false, false, false, false, null, null, null, null, null, 1022, null);
            EGMap.DefaultImpls.setConfiguration$default(eGMap, configuration.copy(((-269189137) & 1) != 0 ? configuration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? configuration._mapProvider : null, ((-269189137) & 4) != 0 ? configuration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? configuration.centerCamera : false, ((-269189137) & 16) != 0 ? configuration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? configuration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? configuration.cameraPadding : 0, ((-269189137) & 128) != 0 ? configuration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? configuration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? configuration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? configuration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? configuration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? configuration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? configuration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? configuration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? configuration.markerFactory : lXMarkerFactory, ((-269189137) & 65536) != 0 ? configuration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? configuration.popupFactory : null, ((-269189137) & 262144) != 0 ? configuration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? configuration.mapFeatureClickedListener : null, ((-269189137) & com.expedia.bookings.utils.Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? configuration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? configuration.mapClickListener : null, ((-269189137) & 4194304) != 0 ? configuration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? configuration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? configuration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? configuration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? configuration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? configuration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? configuration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? configuration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? configuration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? configuration.centerChangeListener : null, (407 & 1) != 0 ? configuration.mapLifecycleEventListener : null, (407 & 2) != 0 ? configuration.externalActionProvider : null, (407 & 4) != 0 ? configuration.mapLogger : null, (407 & 8) != 0 ? configuration._placeFeatureConfiguration : EGMapFeatureConfiguration.copy$default(configuration.getPlaceFeatureConfiguration(), null, null, null, null, null, null, C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new Pair(Float.valueOf(0.5f), Float.valueOf(1.0f)))), null, null, null, null, null, null, null, null, null, null, 131007, null), (407 & 16) != 0 ? configuration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? configuration._gesturesConfiguration : configuration.getGesturesConfiguration().copy(false, false, false, false), (407 & 64) != 0 ? configuration._styleConfiguration : eGMapStyleConfigurationCopy$default, (407 & 128) != 0 ? configuration._routesConfiguration : null, (407 & 256) != 0 ? configuration._tileServerConfiguration : null), null, 2, null);
        }
    }

    @NotNull
    public final EGMapView getMiniEGMapview() {
        return (EGMapView) this.miniEGMapview.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C78332b<Unit> getMiniMapClickedStream() {
        return this.miniMapClickedStream;
    }

    @NotNull
    public final LXMapContainerViewModel getViewModel() {
        return (LXMapContainerViewModel) this.viewModel.getValue(this, $$delegatedProperties[4]);
    }

    public final void setViewModel(@NotNull LXMapContainerViewModel lXMapContainerViewModel) {
        Intrinsics.checkNotNullParameter(lXMapContainerViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[4], lXMapContainerViewModel);
    }

    public final void setupMap() {
        if (!getMiniEGMapview().isLaidOut()) {
            getMiniEGMapview().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.lx.infosite.map.view.LXMapContainer.setupMap.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    LXMapContainer.this.getMiniEGMapview().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    LXMapContainer lXMapContainer = LXMapContainer.this;
                    lXMapContainer.egMap = lXMapContainer.getMiniEGMapview().getEGMap();
                    LXMapContainer.this.updateEGMapConfig();
                }
            });
        } else {
            this.egMap = getMiniEGMapview().getEGMap();
            updateEGMapConfig();
        }
    }
}
