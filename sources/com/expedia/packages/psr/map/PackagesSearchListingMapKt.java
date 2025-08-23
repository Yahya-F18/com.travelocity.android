package com.expedia.packages.psr.map;

import ae2.C0739w0;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk2.AbstractC6678a;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.packages.psr.common.MapConstants;
import com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData;
import com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt;
import com.p063eg.shareduicomponents.common.C9064R;
import ir1.EnumC35430a;
import java.util.Map;
import java.util.Set;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zj2.AbstractC87886a;

/* compiled from: PackagesSearchListingMap.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¦\u0001\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001d0\u001aH\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "mapData", "", "isLoading", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lkotlin/Function1;", "Lzj2/a;", "Lkotlin/ParameterName;", "name", "data", "", "handleCardInteractions", "Lbk2/a;", "handleMapInteractions", "Lcom/expedia/android/maps/api/MapFeature;", "markerPinClickedCallback", "", "markerClickedCallback", "PackagesListingMap", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;ZLcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "getEGMapConfiguration", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "", "", "", "Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "getEGMapClusteringConfiguration", "()Ljava/util/Map;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSearchListingMapKt {
    public static final void PackagesListingMap(final PackagesMapData packagesMapData, final boolean z14, @NotNull final EGMapMemoryLogger egMapMemoryLogger, @NotNull final Function1<? super AbstractC87886a, Unit> handleCardInteractions, @NotNull final Function1<? super AbstractC6678a, Unit> handleMapInteractions, @NotNull final Function1<? super MapFeature, Unit> markerPinClickedCallback, @NotNull final Function1<? super Integer, Unit> markerClickedCallback, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Context context;
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(handleCardInteractions, "handleCardInteractions");
        Intrinsics.checkNotNullParameter(handleMapInteractions, "handleMapInteractions");
        Intrinsics.checkNotNullParameter(markerPinClickedCallback, "markerPinClickedCallback");
        Intrinsics.checkNotNullParameter(markerClickedCallback, "markerClickedCallback");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-947687217);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(packagesMapData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(egMapMemoryLogger) : interfaceC3048aMo12172C.mo12203Q(egMapMemoryLogger) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleCardInteractions) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleMapInteractions) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(markerPinClickedCallback) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(markerClickedCallback) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-947687217, i15, -1, "com.expedia.packages.psr.map.PackagesListingMap (PackagesSearchListingMap.kt:37)");
            }
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(901885);
            if (packagesMapData == null) {
                context = context2;
                i16 = i15;
            } else {
                EGMapConfiguration eGMapConfiguration = getEGMapConfiguration(context2, egMapMemoryLogger);
                interfaceC3048aMo12172C.mo12271u(1872893383);
                boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.packages.psr.map.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesSearchListingMapKt.PackagesListingMap$lambda$8$lambda$1$lambda$0(coroutineScope, handleCardInteractions, (AbstractC87886a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function1 function1 = (Function1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1872902988);
                boolean z15 = (3670016 & i15) == 1048576;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: com.expedia.packages.psr.map.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesSearchListingMapKt.PackagesListingMap$lambda$8$lambda$3$lambda$2(markerClickedCallback, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function1 function12 = (Function1) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1872904908);
                boolean z16 = (57344 & i15) == 16384;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: com.expedia.packages.psr.map.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesSearchListingMapKt.PackagesListingMap$lambda$8$lambda$5$lambda$4(handleMapInteractions, (AbstractC6678a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function13 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1872906895);
                boolean z17 = (458752 & i15) == 131072;
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: com.expedia.packages.psr.map.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesSearchListingMapKt.PackagesListingMap$lambda$8$lambda$7$lambda$6(markerPinClickedCallback, (MapFeature) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i15;
                context = context2;
                PackagesMapKt.PackagesMap(packagesMapData, eGMapConfiguration, function1, function12, function13, (Function1) objMo12199O5, interfaceC3048aMo12172C, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C0739w0.m2397b(null, context.getText(C9064R.string.packages_loading_footer_loader_message).toString(), z14, false, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 3072, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.map.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesSearchListingMapKt.PackagesListingMap$lambda$9(packagesMapData, z14, egMapMemoryLogger, handleCardInteractions, handleMapInteractions, markerPinClickedCallback, markerClickedCallback, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesListingMap$lambda$8$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, Function1 function1, AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C84086k.m264625d(interfaceC84103o0, null, null, new PackagesSearchListingMapKt$PackagesListingMap$1$1$1$1(function1, it, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesListingMap$lambda$8$lambda$3$lambda$2(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesListingMap$lambda$8$lambda$5$lambda$4(Function1 function1, AbstractC6678a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesListingMap$lambda$8$lambda$7$lambda$6(Function1 function1, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesListingMap$lambda$9(PackagesMapData packagesMapData, boolean z14, EGMapMemoryLogger eGMapMemoryLogger, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackagesListingMap(packagesMapData, z14, eGMapMemoryLogger, function1, function12, function13, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final Map<Set<String>, EGMapClusteringConfiguration> getEGMapClusteringConfiguration() {
        return C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135354o.getValue()), new EGMapClusteringConfiguration(C41062e.m123518e(ActionOnClusterClick.ZOOM_TO_EXTENT), ClusterAlgorithm.NON_HIERARCHICAL_DISTANCE_BASED, 0.0f, 12.0f, 5, true, 0.0f, null, 75, null, 704, null)));
    }

    @NotNull
    public static final EGMapConfiguration getEGMapConfiguration(@NotNull Context context, @NotNull EGMapMemoryLogger egMapMemoryLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        PackagesListingMapMarkerFactory packagesListingMapMarkerFactory = new PackagesListingMapMarkerFactory(context);
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        return new EGMapConfiguration(0.0f, null, null, true, true, 0, 0, MapConstants.MAP_PADDING, MapConstants.MAP_PADDING, MapConstants.MAP_PADDING, MapConstants.MAP_PADDING, 0.0f, 0.0f, 0, null, packagesListingMapMarkerFactory, setM123628d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, egMapMemoryLogger, null, new EGMapFeatureConfiguration(C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), MapFeature.MarkerType.PRICE)), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41063f.m123530q(MapIdentifiable.ActionOnClick.SELECT, MapIdentifiable.ActionOnClick.CENTER_CAMERA))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT))), null, null, null, null, null, null, null, null, null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), 3)), null, getEGMapClusteringConfiguration(), null, 90096, null), null, new EGMapStyleConfiguration(false, false, false, PermissionsUtils.INSTANCE.havePermissionToAccessLocation(context), false, null, null, null, null, null, 1014, null), null, null, -100249, 427, null);
    }
}
