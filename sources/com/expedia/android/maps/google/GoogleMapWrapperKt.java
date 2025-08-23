package com.expedia.android.maps.google;

import android.util.Log;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.google.GoogleMapWrapperKt;
import com.expedia.android.maps.polygons.MultiPolygon;
import com.expedia.android.maps.viewmodel.EGMapCameraState;
import com.expedia.android.maps.viewmodel.EGMapViewModel;
import com.expedia.android.maps.viewmodel.MapUIState;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileProvider;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.NoSuchFileException;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import wp3.C80151b;
import wp3.C80166e2;
import wp3.C80179i0;

/* compiled from: GoogleMapWrapper.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062 \b\u0002\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aK\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00132\u0006\u0010\u0015\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aO\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00062\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0013H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001aC\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00112\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b)\u0010*\"\u0014\u0010+\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010.\u001a\u00020-8\u0000X\u0080T¢\u0006\u0006\n\u0004\b.\u0010/¨\u00067²\u0006\u000e\u00100\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00103\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00105\u001a\u0004\u0018\u0001048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00106\u001a\u0004\u0018\u0001048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/android/maps/viewmodel/EGMapViewModel;", "viewModel", "", "contentDescription", "", "useLegacyRenderer", "Lkotlin/Function2;", "Lcom/google/android/gms/maps/GoogleMap;", "Lcom/google/android/gms/maps/MapView;", "", "debugMapRetriever", "GoogleMapWrapper", "(Landroidx/compose/ui/Modifier;Lcom/expedia/android/maps/viewmodel/EGMapViewModel;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "paddingUpdates", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lkotlin/Pair;", "mapSize", "mapIsLoaded", "Lkotlin/Function0;", "onPaddingUpdate", "GoogleMapPaddingWrapper", "(ILandroidx/compose/foundation/layout/f1;Lkotlin/Pair;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lwp3/b;", "cameraPositionState", "mapIsLaidOut", "GoogleMapCameraWrapper", "(Lcom/expedia/android/maps/viewmodel/EGMapViewModel;Lwp3/b;ZIZLkotlin/Pair;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/android/maps/viewmodel/EGMapCameraState;", "cameraState", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Ll2/d;", "density", "mapPadding", "Ll2/t;", "layoutDirection", "Lcom/google/android/gms/maps/model/CameraPosition;", "generateInitialCameraPosition", "(Lcom/expedia/android/maps/viewmodel/EGMapCameraState;IILl2/d;Landroidx/compose/foundation/layout/f1;Ll2/t;)Lcom/google/android/gms/maps/model/CameraPosition;", "GOOGLE_CAMERA_WRAPPER_UPDATES_MAX_RETRIES", "I", "", "GOOGLE_CAMERA_WRAPPER_UPDATES_RETRIES_DELAY", "J", "isMapMeasured", "isMapLoaded", "lastPaddingUpdate", "cameraUpdateRetries", "Lcom/google/android/gms/maps/CameraUpdate;", "cameraUpdate", "lastCameraUpdate", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GoogleMapWrapperKt {
    public static final int GOOGLE_CAMERA_WRAPPER_UPDATES_MAX_RETRIES = 5;
    public static final long GOOGLE_CAMERA_WRAPPER_UPDATES_RETRIES_DELAY = 500;

    /* compiled from: GoogleMapWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.android.maps.google.GoogleMapWrapperKt$GoogleMapWrapper$8 */
    public static final class C97898 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function2<GoogleMap, MapView, Unit> $debugMapRetriever;
        final /* synthetic */ InterfaceC53449i1<Boolean> $isMapLoaded$delegate;
        final /* synthetic */ InterfaceC53449i1<Pair<Integer, Integer>> $mapSize$delegate;
        final /* synthetic */ InterfaceC53434f1 $paddingUpdates$delegate;
        final /* synthetic */ TileProvider $tileProvider;
        final /* synthetic */ MapUIState $uiState;
        final /* synthetic */ EGMapViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C97898(EGMapViewModel eGMapViewModel, Function2<? super GoogleMap, ? super MapView, Unit> function2, MapUIState mapUIState, TileProvider tileProvider, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1<Pair<Integer, Integer>> interfaceC53449i12) {
            this.$viewModel = eGMapViewModel;
            this.$debugMapRetriever = function2;
            this.$uiState = mapUIState;
            this.$tileProvider = tileProvider;
            this.$isMapLoaded$delegate = interfaceC53449i1;
            this.$paddingUpdates$delegate = interfaceC53434f1;
            this.$mapSize$delegate = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(MapUIState mapUIState, InterfaceC53434f1 interfaceC53434f1) {
            if (mapUIState.getUpdateCameraOnPaddingUpdate()) {
                GoogleMapWrapperKt.GoogleMapWrapper$lambda$14(interfaceC53434f1, GoogleMapWrapperKt.GoogleMapWrapper$lambda$13(interfaceC53434f1) + 1);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(EGMapViewModel eGMapViewModel, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, NoSuchFileException it) {
            Intrinsics.checkNotNullParameter(it, "it");
            eGMapViewModel.logMapViewEffectException$com_expedia_android_maps(it, GoogleMapWrapperKt.GoogleMapWrapper$lambda$10(interfaceC53449i1), GoogleMapWrapperKt.GoogleMapWrapper$lambda$7(interfaceC53449i12));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(EGMapViewModel eGMapViewModel, MultiPolygon multiPolygon) {
            eGMapViewModel.handlePolygonClick$com_expedia_android_maps(multiPolygon);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$4$lambda$3(EGMapViewModel eGMapViewModel, EGMarker it) {
            Intrinsics.checkNotNullParameter(it, "it");
            eGMapViewModel.handleMapFeatureClickAction$com_expedia_android_maps(it);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(EGMapViewModel eGMapViewModel, EGMarker it) {
            Intrinsics.checkNotNullParameter(it, "it");
            eGMapViewModel.handleMapFeatureClickAction$com_expedia_android_maps(it);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
            Function2<GoogleMap, MapView, Unit> function2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1073007531, i14, -1, "com.expedia.android.maps.google.GoogleMapWrapper.<anonymous> (GoogleMapWrapper.kt:143)");
            }
            interfaceC3048a.mo12197N(-1760446720);
            List<MultiPolygon> visiblePolygons$com_expedia_android_maps = this.$viewModel.getVisiblePolygons$com_expedia_android_maps();
            final EGMapViewModel eGMapViewModel = this.$viewModel;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(visiblePolygons$com_expedia_android_maps, 10));
            for (final MultiPolygon multiPolygon : visiblePolygons$com_expedia_android_maps) {
                interfaceC3048a.mo12197N(-1236731075);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(eGMapViewModel) | interfaceC3048a.mo12203Q(multiPolygon);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.android.maps.google.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GoogleMapWrapperKt.C97898.invoke$lambda$2$lambda$1$lambda$0(eGMapViewModel, multiPolygon);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12221Z();
                GooglePolygonKt.GooglePolygon(multiPolygon, (Function0) objMo12199O, interfaceC3048a, 0);
                arrayList.add(Unit.f159932a);
            }
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12197N(-1760442020);
            List<EGMarker> visibleMarkers$com_expedia_android_maps = this.$viewModel.getVisibleMarkers$com_expedia_android_maps();
            MapUIState mapUIState = this.$uiState;
            final EGMapViewModel eGMapViewModel2 = this.$viewModel;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(visibleMarkers$com_expedia_android_maps, 10));
            for (EGMarker eGMarker : visibleMarkers$com_expedia_android_maps) {
                if (mapUIState.getUseAdvancedMarkers()) {
                    interfaceC3048a.mo12197N(-1236726306);
                    interfaceC3048a.mo12197N(-1236725345);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(eGMapViewModel2);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.android.maps.google.d0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GoogleMapWrapperKt.C97898.invoke$lambda$7$lambda$4$lambda$3(eGMapViewModel2, (EGMarker) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12221Z();
                    GoogleAdvancedMarkerKt.GoogleAdvancedMarker(eGMarker, (Function1) objMo12199O2, interfaceC3048a, 0);
                    interfaceC3048a.mo12221Z();
                } else {
                    interfaceC3048a.mo12197N(-1236723306);
                    interfaceC3048a.mo12197N(-1236722593);
                    boolean zMo12203Q3 = interfaceC3048a.mo12203Q(eGMapViewModel2);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: com.expedia.android.maps.google.e0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GoogleMapWrapperKt.C97898.invoke$lambda$7$lambda$6$lambda$5(eGMapViewModel2, (EGMarker) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12221Z();
                    GoogleMarkerKt.GoogleMarker(eGMarker, (Function1) objMo12199O3, interfaceC3048a, 0);
                    interfaceC3048a.mo12221Z();
                }
                arrayList2.add(Unit.f159932a);
            }
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12197N(-1760434336);
            if (GoogleMapWrapperKt.GoogleMapWrapper$lambda$10(this.$isMapLoaded$delegate) && (function2 = this.$debugMapRetriever) != null) {
                interfaceC3048a.mo12197N(-1236717155);
                boolean zMo12268t = interfaceC3048a.mo12268t(function2);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new GoogleMapWrapperKt$GoogleMapWrapper$8$3$1$1(function2, null);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12221Z();
                C80179i0.m253371a(function2, (Function3) objMo12199O4, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12221Z();
            int iGoogleMapWrapper$lambda$13 = GoogleMapWrapperKt.GoogleMapWrapper$lambda$13(this.$paddingUpdates$delegate);
            InterfaceC2006f1 contentPadding = this.$uiState.getContentPadding();
            Pair pairGoogleMapWrapper$lambda$7 = GoogleMapWrapperKt.GoogleMapWrapper$lambda$7(this.$mapSize$delegate);
            boolean zGoogleMapWrapper$lambda$10 = GoogleMapWrapperKt.GoogleMapWrapper$lambda$10(this.$isMapLoaded$delegate);
            interfaceC3048a.mo12197N(-1760419804);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$uiState);
            final MapUIState mapUIState2 = this.$uiState;
            final InterfaceC53434f1 interfaceC53434f1 = this.$paddingUpdates$delegate;
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.expedia.android.maps.google.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GoogleMapWrapperKt.C97898.invoke$lambda$11$lambda$10(mapUIState2, interfaceC53434f1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12221Z();
            GoogleMapWrapperKt.GoogleMapPaddingWrapper(iGoogleMapWrapper$lambda$13, contentPadding, pairGoogleMapWrapper$lambda$7, zGoogleMapWrapper$lambda$10, (Function0) objMo12199O5, interfaceC3048a, 0);
            Boolean boolValueOf = Boolean.valueOf(this.$uiState.getMergeDescendants());
            interfaceC3048a.mo12197N(-1760404268);
            boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.$viewModel);
            final EGMapViewModel eGMapViewModel3 = this.$viewModel;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isMapLoaded$delegate;
            final InterfaceC53449i1<Pair<Integer, Integer>> interfaceC53449i12 = this.$mapSize$delegate;
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12203Q4 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function1() { // from class: com.expedia.android.maps.google.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GoogleMapWrapperKt.C97898.invoke$lambda$13$lambda$12(eGMapViewModel3, interfaceC53449i1, interfaceC53449i12, (NoSuchFileException) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            Function1 function1 = (Function1) objMo12199O6;
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12197N(-1760401473);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.$uiState) | interfaceC3048a.mo12268t(this.$debugMapRetriever);
            MapUIState mapUIState3 = this.$uiState;
            Function2<GoogleMap, MapView, Unit> function22 = this.$debugMapRetriever;
            InterfaceC53449i1<Boolean> interfaceC53449i13 = this.$isMapLoaded$delegate;
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new GoogleMapWrapperKt$GoogleMapWrapper$8$6$1(mapUIState3, function22, interfaceC53449i13, null);
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12221Z();
            EGGoogleMapExtensionsKt.MapViewEffect(boolValueOf, function1, (Function3) objMo12199O7, interfaceC3048a, 0);
            if (this.$viewModel.getTileServerEnabled()) {
                C80166e2.m253312a(this.$tileProvider, null, false, 0.0f, false, 0.0f, null, interfaceC3048a, 0, WebSocketProtocol.PAYLOAD_SHORT);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0164  */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v2, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void GoogleMapCameraWrapper(@org.jetbrains.annotations.NotNull com.expedia.android.maps.viewmodel.EGMapViewModel r21, @org.jetbrains.annotations.NotNull final wp3.C80151b r22, final boolean r23, int r24, boolean r25, kotlin.Pair<java.lang.Integer, java.lang.Integer> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.maps.google.GoogleMapWrapperKt.GoogleMapCameraWrapper(com.expedia.android.maps.viewmodel.EGMapViewModel, wp3.b, boolean, int, boolean, kotlin.Pair, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CameraUpdate GoogleMapCameraWrapper$lambda$37(InterfaceC53449i1<CameraUpdate> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CameraUpdate GoogleMapCameraWrapper$lambda$40(InterfaceC53449i1<CameraUpdate> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 GoogleMapCameraWrapper$lambda$47$lambda$46(final EGMapViewModel eGMapViewModel, final CameraMoveReason cameraMoveReason, final float f14, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new InterfaceC53418c0() { // from class: com.expedia.android.maps.google.GoogleMapWrapperKt$GoogleMapCameraWrapper$lambda$47$lambda$46$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                eGMapViewModel.handleCameraMoveEnded$com_expedia_android_maps(cameraMoveReason);
                eGMapViewModel.handleCameraUpdateEnded$com_expedia_android_maps(f14);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapCameraWrapper$lambda$48(EGMapViewModel eGMapViewModel, C80151b c80151b, boolean z14, int i14, boolean z15, Pair pair, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        GoogleMapCameraWrapper(eGMapViewModel, c80151b, z14, i14, z15, pair, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void GoogleMapPaddingWrapper(final int i14, final InterfaceC2006f1 interfaceC2006f1, @NotNull final Pair<Integer, Integer> mapSize, final boolean z14, @NotNull final Function0<Unit> onPaddingUpdate, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(mapSize, "mapSize");
        Intrinsics.checkNotNullParameter(onPaddingUpdate, "onPaddingUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1232325817);
        if ((i15 & 6) == 0) {
            i16 = i14;
            i17 = (interfaceC3048aMo12172C.mo12283y(i16) ? 4 : 2) | i15;
        } else {
            i16 = i14;
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(mapSize) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onPaddingUpdate) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i17;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1232325817, i18, -1, "com.expedia.android.maps.google.GoogleMapPaddingWrapper (GoogleMapWrapper.kt:204)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
            int iIntValue = mapSize.m122970e().intValue();
            int iIntValue2 = mapSize.m122971f().intValue();
            interfaceC3048aMo12172C.mo12197N(-490523699);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C1998d1.m7340c(0.0f, 0.0f, 3, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(-490520489);
            boolean zMo12268t = ((i18 & 7168) == 2048) | ((i18 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(enumC42771t) | interfaceC3048aMo12172C.mo12268t(interfaceC42755d) | interfaceC3048aMo12172C.mo12283y(iIntValue) | interfaceC3048aMo12172C.mo12283y(iIntValue2) | ((i18 & 14) == 4) | ((57344 & i18) == 16384);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1 googleMapWrapperKt$GoogleMapPaddingWrapper$1$1 = new GoogleMapWrapperKt$GoogleMapPaddingWrapper$1$1(z14, interfaceC2006f1, enumC42771t, interfaceC53449i1, interfaceC42755d, iIntValue, iIntValue2, i16, onPaddingUpdate, null);
                interfaceC3048aMo12172C.mo12187I(googleMapWrapperKt$GoogleMapPaddingWrapper$1$1);
                objMo12199O2 = googleMapWrapperKt$GoogleMapPaddingWrapper$1$1;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C80179i0.m253371a(interfaceC2006f1, (Function3) objMo12199O2, interfaceC3048aMo12172C, (i18 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.android.maps.google.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GoogleMapWrapperKt.GoogleMapPaddingWrapper$lambda$32(i14, interfaceC2006f1, mapSize, z14, onPaddingUpdate, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2006f1 GoogleMapPaddingWrapper$lambda$29(InterfaceC53449i1<InterfaceC2006f1> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapPaddingWrapper$lambda$32(int i14, InterfaceC2006f1 interfaceC2006f1, Pair pair, boolean z14, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        GoogleMapPaddingWrapper(i14, interfaceC2006f1, pair, z14, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void GoogleMapWrapper(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final com.expedia.android.maps.viewmodel.EGMapViewModel r31, java.lang.String r32, boolean r33, kotlin.jvm.functions.Function2<? super com.google.android.gms.maps.GoogleMap, ? super com.google.android.gms.maps.MapView, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.maps.google.GoogleMapWrapperKt.GoogleMapWrapper(androidx.compose.ui.Modifier, com.expedia.android.maps.viewmodel.EGMapViewModel, java.lang.String, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapWrapper$lambda$0(Modifier modifier, EGMapViewModel eGMapViewModel, String str, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        GoogleMapWrapper(modifier, eGMapViewModel, str, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GoogleMapWrapper$lambda$10(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void GoogleMapWrapper$lambda$11(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GoogleMapWrapper$lambda$13(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GoogleMapWrapper$lambda$14(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Tile GoogleMapWrapper$lambda$16$lambda$15(EGMapViewModel eGMapViewModel, int i14, int i15, int i16) {
        eGMapViewModel.getTile$com_expedia_android_maps(i16, i14, i15);
        return TileProvider.NO_TILE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapWrapper$lambda$18$lambda$17(C80151b c80151b, EGMapViewModel eGMapViewModel, InterfaceC42755d interfaceC42755d, MapUIState mapUIState, EnumC42771t enumC42771t, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        boolean zGoogleMapWrapper$lambda$4 = GoogleMapWrapper$lambda$4(interfaceC53449i1);
        GoogleMapWrapper$lambda$5(interfaceC53449i1, C42769r.m134845f(coordinates.mo14052b()) > 0 && C42769r.m134846g(coordinates.mo14052b()) > 0);
        interfaceC53449i12.setValue(new Pair(Integer.valueOf(C42769r.m134846g(coordinates.mo14052b())), Integer.valueOf(C42769r.m134845f(coordinates.mo14052b()))));
        if (GoogleMapWrapper$lambda$4(interfaceC53449i1) && !zGoogleMapWrapper$lambda$4) {
            c80151b.m253267A(generateInitialCameraPosition(eGMapViewModel.getCameraState$com_expedia_android_maps().getValue(), C42769r.m134846g(coordinates.mo14052b()), C42769r.m134845f(coordinates.mo14052b()), interfaceC42755d, mapUIState.getContentPadding(), enumC42771t));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GoogleMapWrapper$lambda$2$lambda$1(MapsInitializer.Renderer renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Log.d("EGMap", "The " + renderer.name() + " version of the renderer is used.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GoogleMapOptions GoogleMapWrapper$lambda$20$lambda$19(MapUIState mapUIState) {
        GoogleMapOptions googleMapOptionsMapId = new GoogleMapOptions().mapId(mapUIState.getStyleId());
        Intrinsics.checkNotNullExpressionValue(googleMapOptionsMapId, "mapId(...)");
        return googleMapOptionsMapId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapWrapper$lambda$22$lambda$21(EGMapViewModel eGMapViewModel, LatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        eGMapViewModel.handleMapClick$com_expedia_android_maps(EGGoogleMapExtensionsKt.toEGLatLng(it));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapWrapper$lambda$24$lambda$23(EGMapViewModel eGMapViewModel, InterfaceC53449i1 interfaceC53449i1) {
        eGMapViewModel.handleMapLoaded$com_expedia_android_maps();
        GoogleMapWrapper$lambda$11(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapWrapper$lambda$26$lambda$25(EGMapViewModel eGMapViewModel, PointOfInterest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        eGMapViewModel.handlePointOfInterestClick$com_expedia_android_maps(EGGoogleMapExtensionsKt.toEGPointOfInterest(it));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMapWrapper$lambda$27(Modifier modifier, EGMapViewModel eGMapViewModel, String str, boolean z14, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        GoogleMapWrapper(modifier, eGMapViewModel, str, z14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final boolean GoogleMapWrapper$lambda$4(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void GoogleMapWrapper$lambda$5(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Integer, Integer> GoogleMapWrapper$lambda$7(InterfaceC53449i1<Pair<Integer, Integer>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    @NotNull
    public static final CameraPosition generateInitialCameraPosition(@NotNull EGMapCameraState cameraState, int i14, int i15, @NotNull InterfaceC42755d density, InterfaceC2006f1 interfaceC2006f1, @NotNull EnumC42771t layoutDirection) {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        if (!(cameraState instanceof EGMapCameraState.BoundedCamera)) {
            if (!(cameraState instanceof EGMapCameraState.CenteredCamera)) {
                throw new NoWhenBranchMatchedException();
            }
            EGMapCameraState.CenteredCamera centeredCamera = (EGMapCameraState.CenteredCamera) cameraState;
            CameraPosition cameraPositionBuild = CameraPosition.builder().target(EGGoogleMapExtensionsKt.toLatLng(centeredCamera.getCenter())).zoom(centeredCamera.getZoomLevel()).bearing(centeredCamera.getBearing()).tilt(centeredCamera.getTilt()).build();
            Intrinsics.m123812g(cameraPositionBuild);
            return cameraPositionBuild;
        }
        EGMapCameraState.BoundedCamera boundedCamera = (EGMapCameraState.BoundedCamera) cameraState;
        Bounds bounds = boundedCamera.getBounds();
        int padding = boundedCamera.getPadding() + i15;
        int padding2 = i14 + boundedCamera.getPadding();
        if (interfaceC2006f1 == null) {
            interfaceC2006f1 = C1998d1.m7340c(0.0f, 0.0f, 3, null);
        }
        return EGGoogleMapExtensionsKt.toCameraPosition(bounds, padding, padding2, density, interfaceC2006f1, layoutDirection);
    }

    public static /* synthetic */ CameraPosition generateInitialCameraPosition$default(EGMapCameraState eGMapCameraState, int i14, int i15, InterfaceC42755d interfaceC42755d, InterfaceC2006f1 interfaceC2006f1, EnumC42771t enumC42771t, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            interfaceC2006f1 = null;
        }
        return generateInitialCameraPosition(eGMapCameraState, i14, i15, interfaceC42755d, interfaceC2006f1, enumC42771t);
    }
}
