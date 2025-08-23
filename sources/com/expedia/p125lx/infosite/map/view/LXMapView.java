package com.expedia.p125lx.infosite.map.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.view.ComponentActivity;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMap;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.PushDataAction;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.view.EGMapView;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.utils.CollectionUtils;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.Constants;
import com.expedia.p125lx.infosite.map.egmaps.LXMarkerFactory;
import com.expedia.p125lx.infosite.map.egmaps.LXPopupFactory;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapViewModelSource;
import com.expedia.p125lx.infosite.price.view.LXPriceBar;
import com.expedia.packages.psr.common.MapConstants;
import com.expedia.util.NotNullObservableProperty;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;

/* compiled from: LXMapView.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010%\u001a\u00020&H\u0002J\u0018\u00100\u001a\u00020&2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0002J\u0006\u00105\u001a\u00020&J\u0018\u00106\u001a\u00020&2\u000e\u00107\u001a\n\u0012\u0004\u0012\u000202\u0018\u000108H\u0002R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00069"}, m122960d2 = {"Lcom/expedia/lx/infosite/map/view/LXMapView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolBar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolBar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolBar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "selectTicketsBar", "Lcom/expedia/lx/infosite/price/view/LXPriceBar;", "getSelectTicketsBar", "()Lcom/expedia/lx/infosite/price/view/LXPriceBar;", "selectTicketsBar$delegate", "egMapView", "Lcom/expedia/android/maps/view/EGMapView;", "getEgMapView", "()Lcom/expedia/android/maps/view/EGMapView;", "egMapView$delegate", "egMap", "Lcom/expedia/android/maps/api/EGMap;", "getEgMap", "()Lcom/expedia/android/maps/api/EGMap;", "setEgMap", "(Lcom/expedia/android/maps/api/EGMap;)V", "popupFactory", "Lcom/expedia/lx/infosite/map/egmaps/LXPopupFactory;", "mapZoomLevel", "", "mapBottomPadding", "", "mapPadding", "setupToolbar", "", "<set-?>", "Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelSource;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelSource;", "setViewModel", "(Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelSource;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "setMarkerAndInfoWindow", "latLng", "Lcom/google/android/gms/maps/model/LatLng;", "activityLocation", "", "setupEGMap", "updateCameraPosition", "listOfPositions", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXMapView extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXMapView.class, "toolBar", "getToolBar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXMapView.class, "selectTicketsBar", "getSelectTicketsBar()Lcom/expedia/lx/infosite/price/view/LXPriceBar;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXMapView.class, "egMapView", "getEgMapView()Lcom/expedia/android/maps/view/EGMapView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXMapView.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelSource;", 0))};
    public static final int $stable = 8;
    private EGMap egMap;

    /* renamed from: egMapView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty egMapView;
    private final int mapBottomPadding;
    private final int mapPadding;
    private final float mapZoomLevel;
    private LXPopupFactory popupFactory;

    /* renamed from: selectTicketsBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty selectTicketsBar;

    /* renamed from: toolBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolBar;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXMapView(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolBar = KotterKnifeKt.bindView(this, C16007R.id.lx_toolbar);
        this.selectTicketsBar = KotterKnifeKt.bindView(this, C16007R.id.lx_map_select_tickets_bar);
        this.egMapView = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_eg_map_view);
        this.mapZoomLevel = 15.0f;
        this.mapBottomPadding = MapConstants.MAP_PADDING;
        this.mapPadding = DeviceUtils.dpToPx(context, 150);
        View.inflate(context, C16007R.layout.activity_infosite_map, this);
        setupToolbar();
        this.viewModel = new NotNullObservableProperty<LXMapViewModelSource>() { // from class: com.expedia.lx.infosite.map.view.LXMapView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXMapViewModelSource newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXMapViewModelSource lXMapViewModelSource = newValue;
                this.this$0.getSelectTicketsBar().setViewModel(lXMapViewModelSource.getPriceBarViewModel());
                C78332b<String> toolbarTitleStream = lXMapViewModelSource.getToolbarTitleStream();
                final LXMapView lXMapView = this.this$0;
                toolbarTitleStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        lXMapView.getToolBar().setToolbarTitle(str);
                    }
                });
                C78332b<List<Pair<LatLng, String>>> eventLatLngAddressStream = lXMapViewModelSource.getEventLatLngAddressStream();
                final LXMapView lXMapView2 = this.this$0;
                eventLatLngAddressStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<Pair<LatLng, String>> list) {
                        Intrinsics.m123812g(list);
                        LXMapView lXMapView3 = lXMapView2;
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            LXPopupFactory lXPopupFactory = lXMapView3.popupFactory;
                            if (lXPopupFactory != null) {
                                lXPopupFactory.setActivityLocationAddress((String) pair.m122971f());
                            }
                            lXMapView3.setMarkerAndInfoWindow((LatLng) pair.m122970e(), true);
                            EGMap egMap = lXMapView3.getEgMap();
                            if (egMap != null) {
                                EGMap.DefaultImpls.centerAndZoomMap$default(egMap, new EGLatLng(((LatLng) pair.m122970e()).latitude, ((LatLng) pair.m122970e()).longitude), Float.valueOf(lXMapView3.mapZoomLevel), (Float) null, (Float) null, Boolean.FALSE, (Integer) null, 44, (Object) null);
                            }
                        }
                    }
                });
                C78332b<List<Pair<LatLng, String>>> redemptionLatLngAddressStream = lXMapViewModelSource.getRedemptionLatLngAddressStream();
                final LXMapView lXMapView3 = this.this$0;
                redemptionLatLngAddressStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapView$viewModel$2$3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<Pair<LatLng, String>> list) {
                        Map<EGLatLng, String> meetingLocationAddress;
                        Map<EGLatLng, String> meetingLocationAddress2;
                        LXPopupFactory lXPopupFactory = lXMapView3.popupFactory;
                        if (lXPopupFactory != null && (meetingLocationAddress2 = lXPopupFactory.getMeetingLocationAddress()) != null) {
                            meetingLocationAddress2.clear();
                        }
                        Intrinsics.m123812g(list);
                        LXMapView lXMapView4 = lXMapView3;
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            LXPopupFactory lXPopupFactory2 = lXMapView4.popupFactory;
                            if (lXPopupFactory2 != null && (meetingLocationAddress = lXPopupFactory2.getMeetingLocationAddress()) != 0) {
                                meetingLocationAddress.put(new EGLatLng(((LatLng) pair.m122970e()).latitude, ((LatLng) pair.m122970e()).longitude), pair.m122971f());
                            }
                            lXMapView4.setMarkerAndInfoWindow((LatLng) pair.m122970e(), false);
                        }
                    }
                });
                C78332b<List<LatLng>> latLngBoundsStream = lXMapViewModelSource.getLatLngBoundsStream();
                final LXMapView lXMapView4 = this.this$0;
                latLngBoundsStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.map.view.LXMapView$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<LatLng> list) {
                        lXMapView4.updateCameraPosition(list);
                    }
                });
                LXPriceBar selectTicketsBar = this.this$0.getSelectTicketsBar();
                final Context context2 = context;
                final LXMapView lXMapView5 = this.this$0;
                ViewOnClickExtensionsKt.subscribeOnClick(selectTicketsBar, (InterfaceC80856x<Unit>) RxKt.endlessObserver(new Function1<Unit, Unit>() { // from class: com.expedia.lx.infosite.map.view.LXMapView$viewModel$2$5
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                        invoke2(unit);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Unit it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        lXMapViewModelSource.trackLinkLXMapSelectTicket();
                        Context context3 = context2;
                        ComponentActivity componentActivity = context3 instanceof ComponentActivity ? (ComponentActivity) context3 : null;
                        if (componentActivity != null) {
                            componentActivity.onBackPressed();
                        }
                        lXMapViewModelSource.getSelectTicketClickStream().onNext(Unit.f159932a);
                        EGMap egMap = lXMapView5.getEgMap();
                        if (egMap != null) {
                            egMap.sendEventToView(EGMapEvent.ClearFeatureData.INSTANCE);
                        }
                    }
                }));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMarkerAndInfoWindow(LatLng latLng, final boolean activityLocation) {
        EGMap eGMap;
        Pair pair = activityLocation ? new Pair(new MapFeature(null, new EGLatLng(latLng.latitude, latLng.longitude), null, MapIdentifiable.Status.Unknown.INSTANCE, C41080w.m123628d(Constants.ACTIVITY_LOCATION), MapFeature.Type.PLACE, null, null, null, false, 965, null), PushDataAction.REPLACE) : new Pair(new MapFeature(null, new EGLatLng(latLng.latitude, latLng.longitude), null, MapIdentifiable.Status.Unknown.INSTANCE, C41080w.m123628d(Constants.MEETING_LOCATION), MapFeature.Type.PLACE, null, null, null, false, 965, null), PushDataAction.MERGE);
        final MapFeature mapFeature = (MapFeature) pair.m122967a();
        final PushDataAction pushDataAction = (PushDataAction) pair.m122968b();
        if (!getEgMapView().isLaidOut()) {
            getEgMapView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.lx.infosite.map.view.LXMapView.setMarkerAndInfoWindow.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    EGMap egMap;
                    LXMapView.this.getEgMapView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    EGMap egMap2 = LXMapView.this.getEgMap();
                    if (egMap2 != null) {
                        EGMap.DefaultImpls.pushFeatureData$default(egMap2, C41062e.m123518e(mapFeature), pushDataAction, false, false, 8, null);
                    }
                    if (!activityLocation || (egMap = LXMapView.this.getEgMap()) == null) {
                        return;
                    }
                    egMap.setSelectedMapFeature(mapFeature, false, Boolean.FALSE);
                }
            });
            return;
        }
        EGMap eGMap2 = this.egMap;
        if (eGMap2 != null) {
            EGMap.DefaultImpls.pushFeatureData$default(eGMap2, C41062e.m123518e(mapFeature), pushDataAction, false, false, 8, null);
        }
        if (!activityLocation || (eGMap = this.egMap) == null) {
            return;
        }
        eGMap.setSelectedMapFeature(mapFeature, false, Boolean.FALSE);
    }

    private final void setupToolbar() {
        getToolBar().setNavIcon(ArrowXDrawableUtil.getNavigationIconDrawable(getContext(), ArrowXDrawableUtil.ArrowDrawableType.BACK));
        getToolBar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.lx.infosite.map.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LXMapView.setupToolbar$lambda$0(this.f53204d, view);
            }
        });
        getToolBar().setNavIconContentDescription(getContext().getString(C9671R.string.toolbar_nav_icon_cont_desc));
        getToolBar().updateElevationOnScroll(true);
        addView(C10637Ui.setUpStatusBar(getContext(), getToolBar(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$0(LXMapView lXMapView, View view) {
        EGMap eGMap = lXMapView.egMap;
        if (eGMap != null) {
            eGMap.sendEventToView(EGMapEvent.ClearFeatureData.INSTANCE);
        }
        Context context = lXMapView.getContext();
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null) {
            componentActivity.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCameraPosition(final List<LatLng> listOfPositions) {
        if (CollectionUtils.isNotEmpty(listOfPositions)) {
            getEgMapView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.lx.infosite.map.view.LXMapView.updateCameraPosition.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    EGMap egMap;
                    LXMapView.this.getEgMapView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    LXMapView lXMapView = LXMapView.this;
                    lXMapView.setEgMap(lXMapView.getEgMapView().getEGMap());
                    EGMap egMap2 = LXMapView.this.getEgMap();
                    if (egMap2 != null) {
                        egMap2.setMapPadding(0, LXMapView.this.getToolBar().getHeight(), 0, LXMapView.this.mapBottomPadding);
                    }
                    List<LatLng> list = listOfPositions;
                    if (list != null) {
                        LXMapView lXMapView2 = LXMapView.this;
                        Bounds.Companion companion = Bounds.INSTANCE;
                        List<LatLng> list2 = list;
                        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                        for (LatLng latLng : list2) {
                            arrayList.add(new EGLatLng(latLng.latitude, latLng.longitude));
                        }
                        Bounds boundsFromLatLngList = companion.fromLatLngList(arrayList);
                        if (boundsFromLatLngList == null || (egMap = lXMapView2.getEgMap()) == null) {
                            return;
                        }
                        EGMap.DefaultImpls.moveCamera$default(egMap, boundsFromLatLngList, Boolean.TRUE, null, Integer.valueOf(lXMapView2.mapPadding), 4, null);
                    }
                }
            });
        }
    }

    public final EGMap getEgMap() {
        return this.egMap;
    }

    @NotNull
    public final EGMapView getEgMapView() {
        return (EGMapView) this.egMapView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LXPriceBar getSelectTicketsBar() {
        return (LXPriceBar) this.selectTicketsBar.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final UDSToolbar getToolBar() {
        return (UDSToolbar) this.toolBar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LXMapViewModelSource getViewModel() {
        return (LXMapViewModelSource) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setEgMap(EGMap eGMap) {
        this.egMap = eGMap;
    }

    public final void setViewModel(@NotNull LXMapViewModelSource lXMapViewModelSource) {
        Intrinsics.checkNotNullParameter(lXMapViewModelSource, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], lXMapViewModelSource);
    }

    public final void setupEGMap() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LXMarkerFactory lXMarkerFactory = new LXMarkerFactory(context);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.popupFactory = new LXPopupFactory(context2);
        EGMap eGMap = this.egMap;
        if (eGMap != null) {
            EGMapConfiguration configuration = eGMap.getConfiguration();
            Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLOSE_POPUP);
            EGMapStyleConfiguration styleConfiguration = configuration.getStyleConfiguration();
            PermissionsUtils permissionsUtils = PermissionsUtils.INSTANCE;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            EGMapStyleConfiguration eGMapStyleConfigurationCopy$default = EGMapStyleConfiguration.copy$default(styleConfiguration, false, false, permissionsUtils.havePermissionToAccessLocation(context3), false, false, null, null, null, null, null, 1018, null);
            EGMapGesturesConfiguration eGMapGesturesConfigurationCopy$default = EGMapGesturesConfiguration.copy$default(configuration.getGesturesConfiguration(), false, false, false, false, 11, null);
            EGMap.DefaultImpls.setConfiguration$default(eGMap, configuration.copy(((-269189137) & 1) != 0 ? configuration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? configuration._mapProvider : null, ((-269189137) & 4) != 0 ? configuration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? configuration.centerCamera : false, ((-269189137) & 16) != 0 ? configuration.animateCameraMoves : true, ((-269189137) & 32) != 0 ? configuration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? configuration.cameraPadding : 0, ((-269189137) & 128) != 0 ? configuration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? configuration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? configuration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? configuration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? configuration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? configuration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? configuration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? configuration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? configuration.markerFactory : lXMarkerFactory, ((-269189137) & 65536) != 0 ? configuration.actionOnMapClick : setM123628d, ((-269189137) & 131072) != 0 ? configuration.popupFactory : this.popupFactory, ((-269189137) & 262144) != 0 ? configuration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? configuration.mapFeatureClickedListener : null, ((-269189137) & com.expedia.bookings.utils.Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? configuration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? configuration.mapClickListener : null, ((-269189137) & 4194304) != 0 ? configuration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? configuration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? configuration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? configuration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? configuration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? configuration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? configuration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? configuration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? configuration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? configuration.centerChangeListener : null, (407 & 1) != 0 ? configuration.mapLifecycleEventListener : null, (407 & 2) != 0 ? configuration.externalActionProvider : null, (407 & 4) != 0 ? configuration.mapLogger : null, (407 & 8) != 0 ? configuration._placeFeatureConfiguration : EGMapFeatureConfiguration.copy$default(configuration.getPlaceFeatureConfiguration(), null, C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), C41063f.m123530q(MapIdentifiable.ActionOnClick.SELECT, MapIdentifiable.ActionOnClick.CENTER_CAMERA))), C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), C41062e.m123518e(MapIdentifiable.ActionOnSelect.OPEN_POPUP))), C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), C41062e.m123518e(MapIdentifiable.ActionOnDeselect.CLOSE_POPUP))), null, null, C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new Pair(Float.valueOf(0.5f), Float.valueOf(1.0f)))), null, null, null, null, null, null, null, null, null, null, 130993, null), (407 & 16) != 0 ? configuration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? configuration._gesturesConfiguration : eGMapGesturesConfigurationCopy$default, (407 & 64) != 0 ? configuration._styleConfiguration : eGMapStyleConfigurationCopy$default, (407 & 128) != 0 ? configuration._routesConfiguration : null, (407 & 256) != 0 ? configuration._tileServerConfiguration : null), null, 2, null);
        }
    }
}
