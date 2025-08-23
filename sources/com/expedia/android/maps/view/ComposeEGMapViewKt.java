package com.expedia.android.maps.view;

import android.content.Context;
import android.view.ViewTreeObserver;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.BoundsKt;
import com.expedia.android.maps.api.BoundsWithCenter;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMap;
import com.expedia.android.maps.api.EGMapLoadedCallback;
import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.PushDataAction;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.android.maps.logger.LogEventsKt;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.presenter.EGMapPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;

/* compiled from: ComposeEGMapView.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0089\u0001\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a9\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b \u0010!\u001a)\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b&\u0010'\u001aS\u0010/\u001a\u0004\u0018\u00010%2\b\u0010)\u001a\u0004\u0018\u00010(2\u0010\b\u0002\u0010,\u001a\n\u0018\u00010*j\u0004\u0018\u0001`+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010*2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b/\u00100\u001a\u001f\u00102\u001a\u0004\u0018\u00010(2\f\u00101\u001a\b\u0012\u0004\u0012\u00020(0\u0002H\u0002¢\u0006\u0004\b2\u00103¨\u00064²\u0006\u000e\u0010\u0019\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "config", "", "Lcom/expedia/android/maps/api/MapFeature;", "markers", "Lcom/expedia/android/maps/api/Route;", "routes", "Lcom/expedia/android/maps/compose/MapStates$SelectedMapFeature;", "selectedMapFeature", "Lcom/expedia/android/maps/compose/MapStates$SelectedRoute;", "selectedRoute", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "cameraState", "Lcom/expedia/android/maps/compose/MapStates$NavigationState;", "navigationState", "configServiceMapFeatures", "", "isStaticMap", "", "ComposeEGMapView", "(Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Ljava/util/List;Ljava/util/List;Lcom/expedia/android/maps/compose/MapStates$SelectedMapFeature;Lcom/expedia/android/maps/compose/MapStates$SelectedRoute;Lcom/expedia/android/maps/compose/MapStates$CameraState;Lcom/expedia/android/maps/compose/MapStates$NavigationState;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "Lcom/expedia/android/maps/view/EGMapView;", "mapView", "isMapLoaded", "Lcom/expedia/android/maps/api/EGMapLogger;", "logger", "MapLifecycle", "(Landroid/content/Context;Lcom/expedia/android/maps/view/EGMapView;ZZLcom/expedia/android/maps/api/EGMapLogger;Landroidx/compose/runtime/a;I)V", "egMapLogger", "Landroidx/lifecycle/u;", "lifecycleObserver", "(Lcom/expedia/android/maps/view/EGMapView;ZZLcom/expedia/android/maps/api/EGMapLogger;)Landroidx/lifecycle/u;", "Lcom/expedia/android/maps/presenter/EGMapPresenter;", "Lcom/expedia/android/maps/presenter/EGMapEvent;", "presenter", "Lcom/expedia/android/maps/api/EGCameraState;", "getEGCameraStateFromCameraState", "(Lcom/expedia/android/maps/compose/MapStates$CameraState;Lcom/expedia/android/maps/presenter/EGMapPresenter;)Lcom/expedia/android/maps/api/EGCameraState;", "Lcom/expedia/android/maps/api/EGLatLng;", "center", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "zoomLevel", "bearing", "tilt", "getEGCameraState", "(Lcom/expedia/android/maps/api/EGLatLng;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lcom/expedia/android/maps/presenter/EGMapPresenter;)Lcom/expedia/android/maps/api/EGCameraState;", "latLngList", "getCenterFromLatLngList", "(Ljava/util/List;)Lcom/expedia/android/maps/api/EGLatLng;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ComposeEGMapViewKt {

    /* compiled from: ComposeEGMapView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC4126q.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ComposeEGMapView(com.expedia.android.maps.api.configuration.EGMapConfiguration r35, java.util.List<com.expedia.android.maps.api.MapFeature> r36, java.util.List<com.expedia.android.maps.api.Route> r37, com.expedia.android.maps.compose.MapStates.SelectedMapFeature r38, com.expedia.android.maps.compose.MapStates.SelectedRoute r39, com.expedia.android.maps.compose.MapStates.CameraState r40, com.expedia.android.maps.compose.MapStates.NavigationState r41, java.util.List<com.expedia.android.maps.api.MapFeature> r42, boolean r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.maps.view.ComposeEGMapViewKt.ComposeEGMapView(com.expedia.android.maps.api.configuration.EGMapConfiguration, java.util.List, java.util.List, com.expedia.android.maps.compose.MapStates$SelectedMapFeature, com.expedia.android.maps.compose.MapStates$SelectedRoute, com.expedia.android.maps.compose.MapStates$CameraState, com.expedia.android.maps.compose.MapStates$NavigationState, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeEGMapView$lambda$16$lambda$15(EGMapConfiguration eGMapConfiguration, List list, List list2, MapStates.SelectedMapFeature selectedMapFeature, MapStates.SelectedRoute selectedRoute, MapStates.NavigationState navigationState, MapStates.CameraState cameraState, InterfaceC53449i1 interfaceC53449i1, List list3, EGMapView egMapView) {
        EGMapLogger mapLogger;
        EGMapLogger mapLogger2;
        Intrinsics.checkNotNullParameter(egMapView, "egMapView");
        if (ComposeEGMapView$lambda$2(interfaceC53449i1)) {
            if (eGMapConfiguration != null && (mapLogger2 = eGMapConfiguration.getMapLogger()) != null) {
                LogEventsKt.composeMapViewLoaded(mapLogger2, list != null ? list.size() : 0);
            }
            EGMap eGMap = egMapView.getEGMap();
            if (eGMapConfiguration != null) {
                eGMap.setConfiguration(eGMapConfiguration, list3);
            }
            if (list != null) {
                EGMap.DefaultImpls.pushFeatureData$default(eGMap, list, PushDataAction.REPLACE, false, false, 12, null);
            }
            if (list2 != null) {
                EGMap.DefaultImpls.pushRouteData$default(eGMap, list2, PushDataAction.REPLACE, false, false, 12, null);
            }
            if (selectedMapFeature != null) {
                eGMap.setSelectedMapFeature(selectedMapFeature.getMapFeature(), selectedMapFeature.getCenterCamera(), selectedMapFeature.getAnimateCamera());
            }
            if (selectedRoute != null) {
                eGMap.setSelectedRoute(selectedRoute.getRoute(), selectedRoute.getCenterCamera(), selectedRoute.getAnimateCamera());
            }
            if (navigationState != null) {
                EGMap.DefaultImpls.pushNavigation$default(eGMap, navigationState.getOrigin(), navigationState.getDestination(), navigationState.getPushDataAction(), navigationState.getCenterCamera(), navigationState.getAnimateCamera(), navigationState.getNavigationWalkingLimit(), null, null, 192, null);
            }
            if (cameraState != null) {
                if (cameraState instanceof MapStates.CameraState.CenterAndZoomMapFeature) {
                    MapStates.CameraState.CenterAndZoomMapFeature centerAndZoomMapFeature = (MapStates.CameraState.CenterAndZoomMapFeature) cameraState;
                    eGMap.centerAndZoomMap(centerAndZoomMapFeature.getMapFeature(), centerAndZoomMapFeature.getZoom(), centerAndZoomMapFeature.getBearing(), centerAndZoomMapFeature.getTilt(), centerAndZoomMapFeature.getAnimateCamera(), centerAndZoomMapFeature.getAnimationDuration());
                } else if (cameraState instanceof MapStates.CameraState.CenterAndZoomLatLng) {
                    MapStates.CameraState.CenterAndZoomLatLng centerAndZoomLatLng = (MapStates.CameraState.CenterAndZoomLatLng) cameraState;
                    eGMap.centerAndZoomMap(centerAndZoomLatLng.getLatLng(), centerAndZoomLatLng.getZoom(), centerAndZoomLatLng.getBearing(), centerAndZoomLatLng.getTilt(), centerAndZoomLatLng.getAnimateCamera(), centerAndZoomLatLng.getAnimationDuration());
                } else if (cameraState instanceof MapStates.CameraState.CenterAndZoomMapFeatures) {
                    MapStates.CameraState.CenterAndZoomMapFeatures centerAndZoomMapFeatures = (MapStates.CameraState.CenterAndZoomMapFeatures) cameraState;
                    eGMap.centerAndZoomMap(centerAndZoomMapFeatures.getMapFeatures(), centerAndZoomMapFeatures.getAnimateCamera(), centerAndZoomMapFeatures.getAnimationDuration(), centerAndZoomMapFeatures.getPadding());
                } else if (cameraState instanceof MapStates.CameraState.CenterAndZoomLatLngList) {
                    MapStates.CameraState.CenterAndZoomLatLngList centerAndZoomLatLngList = (MapStates.CameraState.CenterAndZoomLatLngList) cameraState;
                    eGMap.centerAndZoomMapEGLatLng(centerAndZoomLatLngList.getLatLngList(), centerAndZoomLatLngList.getAnimateCamera(), centerAndZoomLatLngList.getAnimationDuration(), centerAndZoomLatLngList.getPadding());
                } else if (cameraState instanceof MapStates.CameraState.CameraBounds) {
                    MapStates.CameraState.CameraBounds cameraBounds = (MapStates.CameraState.CameraBounds) cameraState;
                    eGMap.moveCamera(cameraBounds.getBounds(), cameraBounds.getAnimateCamera(), cameraBounds.getAnimationDuration(), cameraBounds.getPadding());
                } else {
                    if (!(cameraState instanceof MapStates.CameraState.VisibleMapIdentifiables)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MapStates.CameraState.VisibleMapIdentifiables visibleMapIdentifiables = (MapStates.CameraState.VisibleMapIdentifiables) cameraState;
                    eGMap.fitAllMapIdentifiables(visibleMapIdentifiables.getIncludeMapFeatures(), visibleMapIdentifiables.getIncludeRoutes(), visibleMapIdentifiables.getVisibleMapFeaturesOnly(), visibleMapIdentifiables.getVisibleRoutesOnly(), visibleMapIdentifiables.getAnimateCamera(), visibleMapIdentifiables.getAnimationDuration(), visibleMapIdentifiables.getPadding());
                }
            }
        } else if (eGMapConfiguration != null && (mapLogger = eGMapConfiguration.getMapLogger()) != null) {
            LogEventsKt.composeMapViewFail(mapLogger, list != null ? list.size() : 0);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeEGMapView$lambda$17(EGMapConfiguration eGMapConfiguration, List list, List list2, MapStates.SelectedMapFeature selectedMapFeature, MapStates.SelectedRoute selectedRoute, MapStates.CameraState cameraState, MapStates.NavigationState navigationState, List list3, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ComposeEGMapView(eGMapConfiguration, list, list2, selectedMapFeature, selectedRoute, cameraState, navigationState, list3, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final boolean ComposeEGMapView$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComposeEGMapView$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGMapView ComposeEGMapView$lambda$7$lambda$6(EGMapView eGMapView, MapStates.CameraState cameraState, final InterfaceC53449i1 interfaceC53449i1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        eGMapView.setInitialCameraState(getEGCameraStateFromCameraState(cameraState, eGMapView.getPresenter$com_expedia_android_maps()));
        eGMapView.getEGMap().setEGMapLoadedCallback(new EGMapLoadedCallback() { // from class: com.expedia.android.maps.view.d
            @Override // com.expedia.android.maps.api.EGMapLoadedCallback
            public final void onMapLoaded() {
                ComposeEGMapViewKt.ComposeEGMapView$lambda$3(interfaceC53449i1, true);
            }
        });
        return eGMapView;
    }

    private static final void MapLifecycle(final Context context, final EGMapView eGMapView, final boolean z14, final boolean z15, final EGMapLogger eGMapLogger, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z16;
        boolean z17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(520768321);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(eGMapView) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            z16 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 256 : 128;
        } else {
            z16 = z14;
        }
        if ((i14 & 3072) == 0) {
            z17 = z15;
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? 2048 : 1024;
        } else {
            z17 = z15;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(eGMapLogger) : interfaceC3048aMo12172C.mo12203Q(eGMapLogger) ? 16384 : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(520768321, i16, -1, "com.expedia.android.maps.view.MapLifecycle (ComposeEGMapView.kt:197)");
            }
            final AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            interfaceC3048aMo12172C.mo12197N(1513703041);
            boolean z18 = false;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(eGMapView) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048);
            if ((57344 & i16) == 16384 || ((i16 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(eGMapLogger))) {
                z18 = true;
            }
            boolean zMo12203Q2 = zMo12203Q | z18 | interfaceC3048aMo12172C.mo12203Q(lifecycle);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final boolean z19 = z16;
                final boolean z24 = z17;
                Function1 function1 = new Function1() { // from class: com.expedia.android.maps.view.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ComposeEGMapViewKt.MapLifecycle$lambda$20$lambda$19(eGMapView, z19, z24, eGMapLogger, lifecycle, (C53423d0) obj);
                    }
                };
                lifecycle = lifecycle;
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C90423g0.m167421a(context, lifecycle, eGMapView, (Function1) objMo12199O, interfaceC3048a2, (i16 & 14) | ((i16 << 3) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.android.maps.view.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeEGMapViewKt.MapLifecycle$lambda$21(context, eGMapView, z14, z15, eGMapLogger, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 MapLifecycle$lambda$20$lambda$19(final EGMapView eGMapView, boolean z14, boolean z15, EGMapLogger eGMapLogger, final AbstractC4126q abstractC4126q, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final InterfaceC4139u interfaceC4139uLifecycleObserver = lifecycleObserver(eGMapView, z14, z15, eGMapLogger);
        abstractC4126q.mo18743a(interfaceC4139uLifecycleObserver);
        return new InterfaceC53418c0() { // from class: com.expedia.android.maps.view.ComposeEGMapViewKt$MapLifecycle$lambda$20$lambda$19$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                abstractC4126q.mo18746d(interfaceC4139uLifecycleObserver);
                eGMapView.removeAllViews();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapLifecycle$lambda$21(Context context, EGMapView eGMapView, boolean z14, boolean z15, EGMapLogger eGMapLogger, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MapLifecycle(context, eGMapView, z14, z15, eGMapLogger, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final EGLatLng getCenterFromLatLngList(List<EGLatLng> list) {
        BoundsWithCenter boundsWithCenter;
        Bounds boundsFromLatLngList = Bounds.INSTANCE.fromLatLngList(list);
        if (boundsFromLatLngList == null || (boundsWithCenter = BoundsKt.toBoundsWithCenter(boundsFromLatLngList)) == null) {
            return null;
        }
        return boundsWithCenter.getCenter();
    }

    private static final EGCameraState getEGCameraState(EGLatLng eGLatLng, Float f14, Float f15, Float f16, EGMapPresenter<EGMapEvent> eGMapPresenter) {
        if (eGLatLng != null) {
            return new EGCameraState(eGLatLng, f14 != null ? f14.floatValue() : eGMapPresenter.getZoom(), f15 != null ? f15.floatValue() : eGMapPresenter.getBearing(), f16 != null ? f16.floatValue() : eGMapPresenter.getTilt(), eGMapPresenter.getCurrentViewPort());
        }
        return null;
    }

    public static /* synthetic */ EGCameraState getEGCameraState$default(EGLatLng eGLatLng, Float f14, Float f15, Float f16, EGMapPresenter eGMapPresenter, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = null;
        }
        if ((i14 & 4) != 0) {
            f15 = null;
        }
        if ((i14 & 8) != 0) {
            f16 = null;
        }
        return getEGCameraState(eGLatLng, f14, f15, f16, eGMapPresenter);
    }

    private static final EGCameraState getEGCameraStateFromCameraState(MapStates.CameraState cameraState, EGMapPresenter<EGMapEvent> eGMapPresenter) {
        if (cameraState instanceof MapStates.CameraState.CameraBounds) {
            return getEGCameraState$default(BoundsKt.toBoundsWithCenter(((MapStates.CameraState.CameraBounds) cameraState).getBounds()).getCenter(), null, null, null, eGMapPresenter, 14, null);
        }
        if (cameraState instanceof MapStates.CameraState.CenterAndZoomLatLng) {
            MapStates.CameraState.CenterAndZoomLatLng centerAndZoomLatLng = (MapStates.CameraState.CenterAndZoomLatLng) cameraState;
            return getEGCameraState(centerAndZoomLatLng.getLatLng(), centerAndZoomLatLng.getZoom(), centerAndZoomLatLng.getBearing(), centerAndZoomLatLng.getTilt(), eGMapPresenter);
        }
        if (cameraState instanceof MapStates.CameraState.CenterAndZoomMapFeature) {
            MapStates.CameraState.CenterAndZoomMapFeature centerAndZoomMapFeature = (MapStates.CameraState.CenterAndZoomMapFeature) cameraState;
            return getEGCameraState(centerAndZoomMapFeature.getMapFeature().getLatLng(), centerAndZoomMapFeature.getZoom(), centerAndZoomMapFeature.getBearing(), centerAndZoomMapFeature.getTilt(), eGMapPresenter);
        }
        if (cameraState instanceof MapStates.CameraState.CenterAndZoomLatLngList) {
            return getEGCameraState$default(getCenterFromLatLngList(((MapStates.CameraState.CenterAndZoomLatLngList) cameraState).getLatLngList()), null, null, null, eGMapPresenter, 14, null);
        }
        if (!(cameraState instanceof MapStates.CameraState.CenterAndZoomMapFeatures)) {
            return null;
        }
        List<MapFeature> mapFeatures = ((MapStates.CameraState.CenterAndZoomMapFeatures) cameraState).getMapFeatures();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = mapFeatures.iterator();
        while (it.hasNext()) {
            EGLatLng latLng = ((MapFeature) it.next()).getLatLng();
            if (latLng != null) {
                arrayList.add(latLng);
            }
        }
        return getEGCameraState$default(getCenterFromLatLngList(arrayList), null, null, null, eGMapPresenter, 14, null);
    }

    private static final InterfaceC4139u lifecycleObserver(final EGMapView eGMapView, final boolean z14, final boolean z15, final EGMapLogger eGMapLogger) {
        return new InterfaceC4139u() { // from class: com.expedia.android.maps.view.e
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                ComposeEGMapViewKt.lifecycleObserver$lambda$22(eGMapLogger, z14, z15, eGMapView, interfaceC4149x, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lifecycleObserver$lambda$22(EGMapLogger eGMapLogger, boolean z14, boolean z15, EGMapView eGMapView, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
                if (eGMapLogger != null) {
                    LogEventsKt.mapObserverOnCreate(eGMapLogger);
                    break;
                }
                break;
            case 2:
                if (eGMapLogger != null) {
                    LogEventsKt.mapObserverOnStart(eGMapLogger);
                    break;
                }
                break;
            case 3:
                if (eGMapLogger != null) {
                    LogEventsKt.mapObserverOnResume(eGMapLogger);
                }
                if (z14 && !z15) {
                    try {
                        ViewTreeObserver viewTreeObserver = eGMapView.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            viewTreeObserver.dispatchOnGlobalLayout();
                            break;
                        }
                    } catch (Exception e14) {
                        if (eGMapLogger != null) {
                            String message = e14.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            LogEventsKt.composeMapViewError(eGMapLogger, message);
                            return;
                        }
                        return;
                    }
                }
                break;
            case 4:
                if (eGMapLogger != null) {
                    LogEventsKt.mapObserverOnPause(eGMapLogger);
                    break;
                }
                break;
            case 5:
                if (eGMapLogger != null) {
                    LogEventsKt.mapObserverOnStop(eGMapLogger);
                    break;
                }
                break;
            case 6:
                if (eGMapLogger != null) {
                    LogEventsKt.mapObserverOnDestroy(eGMapLogger);
                    break;
                }
                break;
            default:
                if (eGMapLogger != null) {
                    LogEventsKt.composeMapViewUnknownEvent(eGMapLogger);
                    break;
                }
                break;
        }
    }
}
