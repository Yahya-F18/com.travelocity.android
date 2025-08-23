package com.expedia.android.maps.api;

import android.content.Context;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapRoutesConfiguration;
import com.expedia.android.maps.api.delegate.EGMapGesturesDelegate;
import com.expedia.android.maps.api.delegate.EGMapStyleDelegate;
import com.expedia.android.maps.common.MapState;
import com.expedia.android.maps.logger.LogMarkerEvents;
import com.expedia.android.maps.view.MapProviderConfig;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMap.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u00012\u00020\u0002J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0011H&J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J\b\u0010\u0015\u001a\u00020\tH&J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0018H&J*\u0010\u001b\u001a\u00020\u00072\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0004\u0012\u00020 0\u001d2\u0006\u0010!\u001a\u00020\"H&J(\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H&J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+H&J\u0010\u0010,\u001a\u00020\u00072\u0006\u0010*\u001a\u00020-H&J8\u0010.\u001a\u0004\u0018\u00010/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u0004H&J,\u00105\u001a\u0004\u0018\u00010/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u0004H&J\u0012\u00106\u001a\u0004\u0018\u00010\u000e2\u0006\u00107\u001a\u00020\u001fH&J*\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020/2\b\b\u0002\u0010;\u001a\u00020\u0004H&J$\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010=H&J-\u0010>\u001a\u0004\u0018\u00010\u000e2\u0006\u0010?\u001a\u00020\u000e2\b\b\u0002\u00103\u001a\u00020\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0002\u0010@J\n\u0010A\u001a\u0004\u0018\u00010\u000eH&J\n\u0010B\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020EH&J\b\u0010F\u001a\u00020\u0007H&J\u0010\u0010G\u001a\u00020\u00072\u0006\u0010D\u001a\u00020HH&J\b\u0010I\u001a\u00020\u0007H&J\u0010\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020LH&J\b\u0010M\u001a\u00020\u0007H&J\u0010\u0010N\u001a\u00020\u00072\u0006\u0010K\u001a\u00020OH&J\b\u0010P\u001a\u00020\u0007H&J\u0010\u0010Q\u001a\u00020\u00072\u0006\u0010K\u001a\u00020RH&J\b\u0010S\u001a\u00020\u0007H&J\u0010\u0010T\u001a\u00020\u00072\u0006\u0010K\u001a\u00020UH&J\b\u0010V\u001a\u00020\u0007H&J\u0010\u0010W\u001a\u00020\u00072\u0006\u0010K\u001a\u00020XH&J\b\u0010Y\u001a\u00020\u0007H&J\u0010\u0010Z\u001a\u00020\u00072\u0006\u0010K\u001a\u00020[H&J\b\u0010\\\u001a\u00020\u0007H&J\u0010\u0010]\u001a\u00020\u00072\u0006\u0010K\u001a\u00020^H&J\b\u0010_\u001a\u00020\u0007H&J\u0010\u0010`\u001a\u00020\u00072\u0006\u0010K\u001a\u00020aH&J\b\u0010b\u001a\u00020\u0007H&J\u0010\u0010c\u001a\u00020\u00072\u0006\u0010K\u001a\u00020dH&J\b\u0010e\u001a\u00020\u0007H&J\u0010\u0010f\u001a\u00020\u00072\u0006\u0010K\u001a\u00020gH&J\b\u0010h\u001a\u00020\u0007H&J\u0010\u0010i\u001a\u00020\u00072\u0006\u0010K\u001a\u00020jH&J\b\u0010k\u001a\u00020\u0007H&J\u000e\u0010l\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&J\u0010\u0010m\u001a\u00020\u00072\u0006\u0010K\u001a\u00020nH&J\b\u0010o\u001a\u00020\u0007H&JW\u0010p\u001a\u00020/2\u0006\u0010q\u001a\u00020r2\u0010\b\u0002\u0010s\u001a\n\u0018\u00010tj\u0004\u0018\u0001`u2\n\b\u0002\u0010v\u001a\u0004\u0018\u00010t2\n\b\u0002\u0010w\u001a\u0004\u0018\u00010t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010x\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u0010yJW\u0010p\u001a\u00020/2\u0006\u0010?\u001a\u00020\u000e2\u0010\b\u0002\u0010s\u001a\n\u0018\u00010tj\u0004\u0018\u0001`u2\n\b\u0002\u0010v\u001a\u0004\u0018\u00010t2\n\b\u0002\u0010w\u001a\u0004\u0018\u00010t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010x\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u0010zJ?\u0010p\u001a\u00020/2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010x\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u0010}J?\u0010~\u001a\u00020/2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020r0\r2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010x\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u0010}J^\u0010\u007f\u001a\u00020/2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u0083\u0001\u001a\u00020\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010x\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010%H&¢\u0006\u0003\u0010\u0084\u0001J;\u0010\u0085\u0001\u001a\u00020/2\u0006\u0010:\u001a\u00020/2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010x\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010%H&¢\u0006\u0003\u0010\u0086\u0001J\n\u0010\u0087\u0001\u001a\u00030\u0088\u0001H&J\t\u0010\u0089\u0001\u001a\u00020rH&J\r\u0010\u008a\u0001\u001a\u00060tj\u0002`uH&J\t\u0010\u008b\u0001\u001a\u00020tH&J\t\u0010\u008c\u0001\u001a\u00020tH&J\n\u0010\u008d\u0001\u001a\u00030\u008e\u0001H&J5\u0010\u008f\u0001\u001a\u00020\u00072\u0011\b\u0002\u0010\u0090\u0001\u001a\n\u0018\u00010tj\u0004\u0018\u0001`u2\u0011\b\u0002\u0010\u0091\u0001\u001a\n\u0018\u00010tj\u0004\u0018\u0001`uH&¢\u0006\u0003\u0010\u0092\u0001J;\u0010\u0093\u0001\u001a\u0004\u0018\u00010/2\u000e\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\r2\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u0004H&J/\u0010\u0096\u0001\u001a\u0004\u0018\u00010/2\u000e\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\r2\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u0004H&J\t\u0010\u0097\u0001\u001a\u00020\u0007H&J2\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00012\b\u0010\u0099\u0001\u001a\u00030\u0095\u00012\b\b\u0002\u00103\u001a\u00020\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0003\u0010\u009a\u0001J\f\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0095\u0001H&J\f\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u0001H&J\u0015\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0095\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u001fH&J)\u0010\u009f\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\r2\u0017\b\u0002\u0010<\u001a\u0011\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010=H&J\u0012\u0010 \u0001\u001a\u00020\u00072\u0007\u0010\b\u001a\u00030¡\u0001H&J{\u0010¢\u0001\u001a\u00020\u00072\u0007\u0010£\u0001\u001a\u00020r2\u0007\u0010¤\u0001\u001a\u00020r2\u000b\b\u0002\u0010¥\u0001\u001a\u0004\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\u000b\b\u0002\u0010¦\u0001\u001a\u0004\u0018\u00010%2\u0012\b\u0002\u0010§\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010¨\u00012\u0012\b\u0002\u0010©\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010¨\u0001H&¢\u0006\u0003\u0010ª\u0001J\n\u0010«\u0001\u001a\u00030¬\u0001H&J\u0013\u0010\u00ad\u0001\u001a\u00020\u00072\b\u0010®\u0001\u001a\u00030¬\u0001H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005¨\u0006¯\u0001"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMap;", "Lcom/expedia/android/maps/api/delegate/EGMapGesturesDelegate;", "Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;", "isInitialized", "", "()Z", "init", "", "configuration", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "context", "Landroid/content/Context;", "markerList", "", "Lcom/expedia/android/maps/api/MapFeature;", "switchMapProvider", "mapProviderConfig", "Lcom/expedia/android/maps/view/MapProviderConfig;", "getMapProviderConfig", "setConfiguration", "egMapConfiguration", "getConfiguration", "setPlaceFeatureConfiguration", "placeFeatureConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "setPropertyFeatureConfiguration", "propertyFeatureConfiguration", "setClusteringConfiguration", "clusteringConfiguration", "", "", "", "Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "type", "Lcom/expedia/android/maps/api/MapFeature$Type;", "setMapPadding", "paddingLeft", "", "paddingTop", "paddingRight", "paddingBottom", "setMarkerFactory", "factory", "Lcom/expedia/android/maps/api/MarkerFactory;", "setPopupFactory", "Lcom/expedia/android/maps/api/PopupFactory;", "pushFeatureData", "Lcom/expedia/android/maps/api/Bounds;", "data", "action", "Lcom/expedia/android/maps/api/PushDataAction;", "centerCamera", "animateCamera", LogMarkerEvents.REMOVE_FEATURE_DATA, "getMapFeature", "mapFeatureId", "getMapFeatures", "visibleOnly", "bounds", "inclusive", "test", "Lkotlin/Function1;", "setSelectedMapFeature", "mapFeature", "(Lcom/expedia/android/maps/api/MapFeature;ZLjava/lang/Boolean;)Lcom/expedia/android/maps/api/MapFeature;", "getSelectedMapFeature", "clearSelectedMapFeature", "setEGMapLoadedCallback", "callback", "Lcom/expedia/android/maps/api/EGMapLoadedCallback;", "clearEGMapLoadedCallback", "setEGMapSnapshotCallback", "Lcom/expedia/android/maps/api/EGMapSnapshotCallback;", "clearEGMapSnapshotCallback", "setEGMapCameraMoveStartedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/android/maps/api/EGMapCameraMoveStartedListener;", "clearEGMapCameraMoveStartedListener", "setEGMapCameraMoveListener", "Lcom/expedia/android/maps/api/EGMapCameraMoveListener;", "clearEGMapCameraMoveListener", "setEGMapCameraMoveEndedListener", "Lcom/expedia/android/maps/api/EGMapCameraMoveEndedListener;", "clearEGMapCameraMoveEndedListener", "setEGMapFeatureClickedListener", "Lcom/expedia/android/maps/api/EGMapFeatureClickedListener;", "clearEGMapFeatureClickedListener", "setEGMapClickedListener", "Lcom/expedia/android/maps/api/EGMapClickedListener;", "clearEGMapClickedListener", "setEGRouteClickedListener", "Lcom/expedia/android/maps/api/EGRouteClickedListener;", "clearEGRouteClickedListener", "setEGMapZoomChangedListener", "Lcom/expedia/android/maps/api/EGMapZoomChangeListener;", "clearEGMapZoomChangeListener", "setEGMapTiltChangedListener", "Lcom/expedia/android/maps/api/EGMapTiltChangeListener;", "clearEGMapTiltChangeListener", "setEGMapBearingChangedListener", "Lcom/expedia/android/maps/api/EGMapBearingChangeListener;", "clearEGMapBearingChangeListener", "setEGMapCenterChangedListener", "Lcom/expedia/android/maps/api/EGMapCenterChangeListener;", "clearEGMapCenterChangeListener", "setEGClusterClickedListener", "Lcom/expedia/android/maps/api/EGClusterClickedListener;", "clearEGClusterClickedListener", "getUnClusteredMapFeatures", "setEGPopupClickedListener", "Lcom/expedia/android/maps/api/EGPopupClickedListener;", "clearEGPopupCLickedListener", "centerAndZoomMap", "latLng", "Lcom/expedia/android/maps/api/EGLatLng;", "zoom", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "bearing", "tilt", "animationDuration", "(Lcom/expedia/android/maps/api/EGLatLng;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/expedia/android/maps/api/Bounds;", "(Lcom/expedia/android/maps/api/MapFeature;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/expedia/android/maps/api/Bounds;", "features", SpacingElement.JSON_PROPERTY_PADDING, "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/expedia/android/maps/api/Bounds;", "centerAndZoomMapEGLatLng", "fitAllMapIdentifiables", "includeMapFeatures", "includeRoutes", "visibleMapFeaturesOnly", "visibleRoutesOnly", "(ZZZZLjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/expedia/android/maps/api/Bounds;", "moveCamera", "(Lcom/expedia/android/maps/api/Bounds;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/expedia/android/maps/api/Bounds;", "getCurrentViewPort", "Lcom/expedia/android/maps/api/BoundsExhaustive;", "getMapCenter", "getZoom", "getBearing", "getTilt", "getCameraState", "Lcom/expedia/android/maps/api/EGCameraState;", "changeCameraBounds", "minZoom", "maxZoom", "(Ljava/lang/Float;Ljava/lang/Float;)V", "pushRouteData", "routes", "Lcom/expedia/android/maps/api/Route;", "removeRouteData", "clearRoutes", "setSelectedRoute", PlaceTypes.ROUTE, "(Lcom/expedia/android/maps/api/Route;ZLjava/lang/Boolean;)Lcom/expedia/android/maps/api/Route;", "getSelectedRoute", "clearSelectedRoute", "getRoute", "routeId", "getRoutes", "setEGMapRoutesConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;", "pushNavigation", "origin", "destination", "pushDataAction", "navigationWalkingLimit", "onSuccess", "Lkotlin/Function0;", "onError", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/PushDataAction;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getMapState", "Lcom/expedia/android/maps/common/MapState;", "setMapState", "mapState", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMap extends EGMapGesturesDelegate, EGMapStyleDelegate {

    /* compiled from: EGMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Bounds centerAndZoomMap$default(EGMap eGMap, EGLatLng eGLatLng, Float f14, Float f15, Float f16, Boolean bool, Integer num, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: centerAndZoomMap");
            }
            if ((i14 & 2) != 0) {
                f14 = null;
            }
            if ((i14 & 4) != 0) {
                f15 = null;
            }
            if ((i14 & 8) != 0) {
                f16 = null;
            }
            if ((i14 & 16) != 0) {
                bool = null;
            }
            if ((i14 & 32) != 0) {
                num = null;
            }
            return eGMap.centerAndZoomMap(eGLatLng, f14, f15, f16, bool, num);
        }

        public static /* synthetic */ Bounds centerAndZoomMapEGLatLng$default(EGMap eGMap, List list, Boolean bool, Integer num, Integer num2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: centerAndZoomMapEGLatLng");
            }
            if ((i14 & 2) != 0) {
                bool = null;
            }
            if ((i14 & 4) != 0) {
                num = null;
            }
            if ((i14 & 8) != 0) {
                num2 = null;
            }
            return eGMap.centerAndZoomMapEGLatLng(list, bool, num, num2);
        }

        public static /* synthetic */ void changeCameraBounds$default(EGMap eGMap, Float f14, Float f15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeCameraBounds");
            }
            if ((i14 & 1) != 0) {
                f14 = null;
            }
            if ((i14 & 2) != 0) {
                f15 = null;
            }
            eGMap.changeCameraBounds(f14, f15);
        }

        public static /* synthetic */ Bounds fitAllMapIdentifiables$default(EGMap eGMap, boolean z14, boolean z15, boolean z16, boolean z17, Boolean bool, Integer num, Integer num2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fitAllMapIdentifiables");
            }
            if ((i14 & 1) != 0) {
                z14 = true;
            }
            if ((i14 & 2) != 0) {
                z15 = true;
            }
            if ((i14 & 4) != 0) {
                z16 = true;
            }
            if ((i14 & 8) != 0) {
                z17 = true;
            }
            if ((i14 & 16) != 0) {
                bool = null;
            }
            if ((i14 & 32) != 0) {
                num = null;
            }
            if ((i14 & 64) != 0) {
                num2 = null;
            }
            return eGMap.fitAllMapIdentifiables(z14, z15, z16, z17, bool, num, num2);
        }

        public static /* synthetic */ List getMapFeatures$default(EGMap eGMap, boolean z14, Bounds bounds, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMapFeatures");
            }
            if ((i14 & 1) != 0) {
                z14 = true;
            }
            if ((i14 & 4) != 0) {
                z15 = true;
            }
            return eGMap.getMapFeatures(z14, bounds, z15);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List getRoutes$default(EGMap eGMap, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRoutes");
            }
            if ((i14 & 1) != 0) {
                function1 = null;
            }
            return eGMap.getRoutes(function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void init$default(EGMap eGMap, EGMapConfiguration eGMapConfiguration, Context context, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
            }
            if ((i14 & 4) != 0) {
                list = C41063f.m123527n();
            }
            eGMap.init(eGMapConfiguration, context, list);
        }

        public static /* synthetic */ Bounds moveCamera$default(EGMap eGMap, Bounds bounds, Boolean bool, Integer num, Integer num2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moveCamera");
            }
            if ((i14 & 2) != 0) {
                bool = null;
            }
            if ((i14 & 4) != 0) {
                num = null;
            }
            if ((i14 & 8) != 0) {
                num2 = null;
            }
            return eGMap.moveCamera(bounds, bool, num, num2);
        }

        public static /* synthetic */ Bounds pushFeatureData$default(EGMap eGMap, List list, PushDataAction pushDataAction, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pushFeatureData");
            }
            if ((i14 & 2) != 0) {
                pushDataAction = null;
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            if ((i14 & 8) != 0) {
                z15 = false;
            }
            return eGMap.pushFeatureData(list, pushDataAction, z14, z15);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void pushNavigation$default(EGMap eGMap, EGLatLng eGLatLng, EGLatLng eGLatLng2, PushDataAction pushDataAction, Boolean bool, Boolean bool2, Integer num, Function0 function0, Function0 function02, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pushNavigation");
            }
            if ((i14 & 4) != 0) {
                pushDataAction = null;
            }
            if ((i14 & 8) != 0) {
                bool = null;
            }
            if ((i14 & 16) != 0) {
                bool2 = null;
            }
            if ((i14 & 32) != 0) {
                num = null;
            }
            if ((i14 & 64) != 0) {
                function0 = null;
            }
            if ((i14 & 128) != 0) {
                function02 = null;
            }
            eGMap.pushNavigation(eGLatLng, eGLatLng2, pushDataAction, bool, bool2, num, function0, function02);
        }

        public static /* synthetic */ Bounds pushRouteData$default(EGMap eGMap, List list, PushDataAction pushDataAction, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pushRouteData");
            }
            if ((i14 & 2) != 0) {
                pushDataAction = null;
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            if ((i14 & 8) != 0) {
                z15 = false;
            }
            return eGMap.pushRouteData(list, pushDataAction, z14, z15);
        }

        public static /* synthetic */ Bounds removeFeatureData$default(EGMap eGMap, List list, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFeatureData");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            return eGMap.removeFeatureData(list, z14, z15);
        }

        public static /* synthetic */ Bounds removeRouteData$default(EGMap eGMap, List list, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeRouteData");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            return eGMap.removeRouteData(list, z14, z15);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void setConfiguration$default(EGMap eGMap, EGMapConfiguration eGMapConfiguration, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setConfiguration");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            eGMap.setConfiguration(eGMapConfiguration, list);
        }

        public static /* synthetic */ MapFeature setSelectedMapFeature$default(EGMap eGMap, MapFeature mapFeature, boolean z14, Boolean bool, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedMapFeature");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            if ((i14 & 4) != 0) {
                bool = null;
            }
            return eGMap.setSelectedMapFeature(mapFeature, z14, bool);
        }

        public static /* synthetic */ Route setSelectedRoute$default(EGMap eGMap, Route route, boolean z14, Boolean bool, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedRoute");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            if ((i14 & 4) != 0) {
                bool = null;
            }
            return eGMap.setSelectedRoute(route, z14, bool);
        }

        public static /* synthetic */ Bounds centerAndZoomMap$default(EGMap eGMap, MapFeature mapFeature, Float f14, Float f15, Float f16, Boolean bool, Integer num, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: centerAndZoomMap");
            }
            if ((i14 & 2) != 0) {
                f14 = null;
            }
            if ((i14 & 4) != 0) {
                f15 = null;
            }
            if ((i14 & 8) != 0) {
                f16 = null;
            }
            if ((i14 & 16) != 0) {
                bool = null;
            }
            if ((i14 & 32) != 0) {
                num = null;
            }
            return eGMap.centerAndZoomMap(mapFeature, f14, f15, f16, bool, num);
        }

        public static /* synthetic */ Bounds centerAndZoomMap$default(EGMap eGMap, List list, Boolean bool, Integer num, Integer num2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: centerAndZoomMap");
            }
            if ((i14 & 2) != 0) {
                bool = null;
            }
            if ((i14 & 4) != 0) {
                num = null;
            }
            if ((i14 & 8) != 0) {
                num2 = null;
            }
            return eGMap.centerAndZoomMap(list, bool, num, num2);
        }
    }

    @NotNull
    Bounds centerAndZoomMap(@NotNull EGLatLng latLng, Float zoom, Float bearing, Float tilt, Boolean animateCamera, Integer animationDuration);

    @NotNull
    Bounds centerAndZoomMap(@NotNull MapFeature mapFeature, Float zoom, Float bearing, Float tilt, Boolean animateCamera, Integer animationDuration);

    @NotNull
    Bounds centerAndZoomMap(@NotNull List<MapFeature> features, Boolean animateCamera, Integer animationDuration, Integer padding);

    @NotNull
    Bounds centerAndZoomMapEGLatLng(@NotNull List<EGLatLng> features, Boolean animateCamera, Integer animationDuration, Integer padding);

    void changeCameraBounds(Float minZoom, Float maxZoom);

    void clearEGClusterClickedListener();

    void clearEGMapBearingChangeListener();

    void clearEGMapCameraMoveEndedListener();

    void clearEGMapCameraMoveListener();

    void clearEGMapCameraMoveStartedListener();

    void clearEGMapCenterChangeListener();

    void clearEGMapClickedListener();

    void clearEGMapFeatureClickedListener();

    void clearEGMapLoadedCallback();

    void clearEGMapSnapshotCallback();

    void clearEGMapTiltChangeListener();

    void clearEGMapZoomChangeListener();

    void clearEGPopupCLickedListener();

    void clearEGRouteClickedListener();

    void clearRoutes();

    MapFeature clearSelectedMapFeature();

    Route clearSelectedRoute();

    @NotNull
    Bounds fitAllMapIdentifiables(boolean includeMapFeatures, boolean includeRoutes, boolean visibleMapFeaturesOnly, boolean visibleRoutesOnly, Boolean animateCamera, Integer animationDuration, Integer padding);

    float getBearing();

    @NotNull
    EGCameraState getCameraState();

    @NotNull
    EGMapConfiguration getConfiguration();

    @NotNull
    BoundsExhaustive getCurrentViewPort();

    @NotNull
    EGLatLng getMapCenter();

    MapFeature getMapFeature(@NotNull String mapFeatureId);

    @NotNull
    List<MapFeature> getMapFeatures(Function1<? super MapFeature, Boolean> test);

    @NotNull
    List<MapFeature> getMapFeatures(boolean visibleOnly, @NotNull Bounds bounds, boolean inclusive);

    @NotNull
    MapProviderConfig getMapProviderConfig();

    @NotNull
    MapState getMapState();

    Route getRoute(@NotNull String routeId);

    @NotNull
    List<Route> getRoutes(Function1<? super Route, Boolean> test);

    MapFeature getSelectedMapFeature();

    Route getSelectedRoute();

    float getTilt();

    @NotNull
    List<MapFeature> getUnClusteredMapFeatures();

    float getZoom();

    void init(@NotNull EGMapConfiguration configuration, @NotNull Context context, @NotNull List<MapFeature> markerList);

    boolean isInitialized();

    @NotNull
    Bounds moveCamera(@NotNull Bounds bounds, Boolean animateCamera, Integer animationDuration, Integer padding);

    Bounds pushFeatureData(@NotNull List<MapFeature> data, PushDataAction action, boolean centerCamera, boolean animateCamera);

    void pushNavigation(@NotNull EGLatLng origin, @NotNull EGLatLng destination, PushDataAction pushDataAction, Boolean centerCamera, Boolean animateCamera, Integer navigationWalkingLimit, Function0<Unit> onSuccess, Function0<Unit> onError);

    Bounds pushRouteData(@NotNull List<Route> routes, PushDataAction action, boolean centerCamera, boolean animateCamera);

    Bounds removeFeatureData(@NotNull List<MapFeature> data, boolean centerCamera, boolean animateCamera);

    Bounds removeRouteData(@NotNull List<Route> routes, boolean centerCamera, boolean animateCamera);

    void setClusteringConfiguration(@NotNull Map<Set<String>, EGMapClusteringConfiguration> clusteringConfiguration, @NotNull MapFeature.Type type);

    void setConfiguration(@NotNull EGMapConfiguration egMapConfiguration, @NotNull List<MapFeature> markerList);

    void setEGClusterClickedListener(@NotNull EGClusterClickedListener listener);

    void setEGMapBearingChangedListener(@NotNull EGMapBearingChangeListener listener);

    void setEGMapCameraMoveEndedListener(@NotNull EGMapCameraMoveEndedListener listener);

    void setEGMapCameraMoveListener(@NotNull EGMapCameraMoveListener listener);

    void setEGMapCameraMoveStartedListener(@NotNull EGMapCameraMoveStartedListener listener);

    void setEGMapCenterChangedListener(@NotNull EGMapCenterChangeListener listener);

    void setEGMapClickedListener(@NotNull EGMapClickedListener listener);

    void setEGMapFeatureClickedListener(@NotNull EGMapFeatureClickedListener listener);

    void setEGMapLoadedCallback(@NotNull EGMapLoadedCallback callback);

    void setEGMapRoutesConfiguration(@NotNull EGMapRoutesConfiguration configuration);

    void setEGMapSnapshotCallback(@NotNull EGMapSnapshotCallback callback);

    void setEGMapTiltChangedListener(@NotNull EGMapTiltChangeListener listener);

    void setEGMapZoomChangedListener(@NotNull EGMapZoomChangeListener listener);

    void setEGPopupClickedListener(@NotNull EGPopupClickedListener listener);

    void setEGRouteClickedListener(@NotNull EGRouteClickedListener listener);

    void setMapPadding(int paddingLeft, int paddingTop, int paddingRight, int paddingBottom);

    void setMapState(@NotNull MapState mapState);

    void setMarkerFactory(@NotNull MarkerFactory factory);

    void setPlaceFeatureConfiguration(@NotNull EGMapFeatureConfiguration placeFeatureConfiguration);

    void setPopupFactory(@NotNull PopupFactory factory);

    void setPropertyFeatureConfiguration(@NotNull EGMapFeatureConfiguration propertyFeatureConfiguration);

    MapFeature setSelectedMapFeature(@NotNull MapFeature mapFeature, boolean centerCamera, Boolean animateCamera);

    Route setSelectedRoute(@NotNull Route route, boolean centerCamera, Boolean animateCamera);

    void switchMapProvider(@NotNull MapProviderConfig mapProviderConfig);
}
