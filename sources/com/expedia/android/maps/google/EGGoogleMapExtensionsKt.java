package com.expedia.android.maps.google;

import android.view.View;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.BoundsExhaustive;
import com.expedia.android.maps.api.BoundsKt;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGPointOfInterest;
import com.expedia.android.maps.viewmodel.MapUIState;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.android.gms.maps.model.VisibleRegion;
import java.lang.reflect.Field;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.NoSuchFileException;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import wp3.EnumC80147a;
import wp3.MapProperties;
import wp3.MapUiSettings;
import xv3.InterfaceC84103o0;

/* compiled from: EGGoogleMapExtensions.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\f*\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0013H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a?\u0010(\u001a\u00020'*\u00020\u00012\b\b\u0001\u0010\u001f\u001a\u00020\u001e2\b\b\u0001\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010,\u001a\u00020+*\u00020*H\u0000¢\u0006\u0004\b,\u0010-\u001aO\u00103\u001a\u000201*\u00020.2\u0006\u0010/\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020100H\u0000¢\u0006\u0004\b3\u00104\u001a\u0013\u00107\u001a\u000206*\u000205H\u0000¢\u0006\u0004\b7\u00108\u001a\u0013\u00107\u001a\u000206*\u00020\u001eH\u0000¢\u0006\u0004\b7\u00109\u001a\\\u0010D\u001a\u0002012\b\u0010;\u001a\u0004\u0018\u00010:2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u000201002-\u0010C\u001a)\b\u0001\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@\u0012\n\u0012\b\u0012\u0004\u0012\u0002010A\u0012\u0006\u0012\u0004\u0018\u00010:0>¢\u0006\u0002\bBH\u0001¢\u0006\u0004\bD\u0010E¨\u0006F"}, m122960d2 = {"Lcom/google/android/gms/maps/model/LatLngBounds;", "Lcom/expedia/android/maps/api/Bounds;", "toEGBounds", "(Lcom/google/android/gms/maps/model/LatLngBounds;)Lcom/expedia/android/maps/api/Bounds;", "Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/google/android/gms/maps/model/LatLng;", "toLatLng", "(Lcom/expedia/android/maps/api/EGLatLng;)Lcom/google/android/gms/maps/model/LatLng;", "toEGLatLng", "(Lcom/google/android/gms/maps/model/LatLng;)Lcom/expedia/android/maps/api/EGLatLng;", "Lkotlin/Pair;", "", "Ld1/g;", "toOffset", "(Lkotlin/Pair;)J", "Lcom/google/android/gms/maps/model/VisibleRegion;", "Lcom/expedia/android/maps/api/BoundsExhaustive;", "toBounds", "(Lcom/google/android/gms/maps/model/VisibleRegion;)Lcom/expedia/android/maps/api/BoundsExhaustive;", "Lcom/expedia/android/maps/viewmodel/MapUIState;", "Lwp3/t0;", "toMapUiSettings", "(Lcom/expedia/android/maps/viewmodel/MapUIState;)Lwp3/t0;", "Lwp3/l0;", "toMapProperties", "(Lcom/expedia/android/maps/viewmodel/MapUIState;)Lwp3/l0;", "Lcom/google/android/gms/maps/model/PointOfInterest;", "Lcom/expedia/android/maps/api/EGPointOfInterest;", "toEGPointOfInterest", "(Lcom/google/android/gms/maps/model/PointOfInterest;)Lcom/expedia/android/maps/api/EGPointOfInterest;", "", "mapHeight", "mapWidth", "Ll2/d;", "density", "Landroidx/compose/foundation/layout/f1;", "mapPadding", "Ll2/t;", "layoutDirection", "Lcom/google/android/gms/maps/model/CameraPosition;", "toCameraPosition", "(Lcom/expedia/android/maps/api/Bounds;IILl2/d;Landroidx/compose/foundation/layout/f1;Ll2/t;)Lcom/google/android/gms/maps/model/CameraPosition;", "Landroid/view/View;", "", "hasHeightAndWidth", "(Landroid/view/View;)Z", "Lcom/google/android/gms/maps/GoogleMap;", "paddingValues", "Lkotlin/Function1;", "", "onPaddingUpdate", "setPadding", "(Lcom/google/android/gms/maps/GoogleMap;Landroidx/compose/foundation/layout/f1;Ll2/t;Ll2/d;IILkotlin/jvm/functions/Function1;)V", "Lwp3/a;", "Lcom/expedia/android/maps/api/CameraMoveReason;", "toCameraMoveReason", "(Lwp3/a;)Lcom/expedia/android/maps/api/CameraMoveReason;", "(I)Lcom/expedia/android/maps/api/CameraMoveReason;", "", "key1", "Lkotlin/io/NoSuchFileException;", "error", "Lkotlin/Function3;", "Lxv3/o0;", "Lcom/google/android/gms/maps/MapView;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "MapViewEffect", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGGoogleMapExtensionsKt {

    /* compiled from: EGGoogleMapExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC80147a.values().length];
            try {
                iArr[EnumC80147a.f331090h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void MapViewEffect(final Object obj, @NotNull final Function1<? super NoSuchFileException, Unit> error, @NotNull final Function3<? super InterfaceC84103o0, ? super MapView, ? super Continuation<? super Unit>, ? extends Object> block, InterfaceC3048a interfaceC3048a, final int i14) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i15;
        MapView mapView;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(662680054);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(obj) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(error) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(block) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(662680054, i15, -1, "com.expedia.android.maps.google.MapViewEffect (EGGoogleMapExtensions.kt:250)");
            }
            InterfaceC53427e<?> interfaceC53427eMo12178E = interfaceC3048aMo12172C.mo12178E();
            try {
                Field declaredField = interfaceC53427eMo12178E.getClass().getDeclaredField("mapView");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(interfaceC53427eMo12178E);
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type com.google.android.gms.maps.MapView");
                mapView = (MapView) obj2;
            } catch (NoSuchFileException e14) {
                error.invoke(e14);
                mapView = null;
            }
            if (mapView != null) {
                interfaceC3048aMo12172C.mo12197N(1049187667);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(block) | interfaceC3048aMo12172C.mo12203Q(mapView);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new EGGoogleMapExtensionsKt$MapViewEffect$1$1$1(block, mapView, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12221Z();
                C90423g0.m167427g(obj, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.android.maps.google.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return EGGoogleMapExtensionsKt.MapViewEffect$lambda$10(obj, error, block, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapViewEffect$lambda$10(Object obj, Function1 function1, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        MapViewEffect(obj, function1, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final boolean hasHeightAndWidth(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getMeasuredHeight() > 0 && view.getMeasuredWidth() > 0;
    }

    public static final void setPadding(@NotNull GoogleMap googleMap, @NotNull InterfaceC2006f1 paddingValues, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density, int i14, int i15, @NotNull Function1<? super InterfaceC2006f1, Unit> onPaddingUpdate) {
        Intrinsics.checkNotNullParameter(googleMap, "<this>");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(onPaddingUpdate, "onPaddingUpdate");
        if (i14 <= 0 || i15 <= 0) {
            return;
        }
        int iMo6757S0 = density.mo6757S0(paddingValues.mo7410b(layoutDirection));
        int iMo6757S02 = density.mo6757S0(paddingValues.mo7411c(layoutDirection));
        int iMo6757S03 = density.mo6757S0(paddingValues.getTop());
        int iMo6757S04 = density.mo6757S0(paddingValues.getBottom());
        if (iMo6757S0 + iMo6757S02 >= i14 || iMo6757S03 + iMo6757S04 >= i15) {
            return;
        }
        googleMap.setPadding(iMo6757S0, iMo6757S03, iMo6757S02, iMo6757S04);
        onPaddingUpdate.invoke(paddingValues);
    }

    @NotNull
    public static final BoundsExhaustive toBounds(@NotNull VisibleRegion visibleRegion) {
        Intrinsics.checkNotNullParameter(visibleRegion, "<this>");
        LatLng farRight = visibleRegion.farRight;
        Intrinsics.checkNotNullExpressionValue(farRight, "farRight");
        EGLatLng eGLatLng = toEGLatLng(farRight);
        LatLng nearLeft = visibleRegion.nearLeft;
        Intrinsics.checkNotNullExpressionValue(nearLeft, "nearLeft");
        EGLatLng eGLatLng2 = toEGLatLng(nearLeft);
        LatLng farLeft = visibleRegion.farLeft;
        Intrinsics.checkNotNullExpressionValue(farLeft, "farLeft");
        EGLatLng eGLatLng3 = toEGLatLng(farLeft);
        LatLng nearRight = visibleRegion.nearRight;
        Intrinsics.checkNotNullExpressionValue(nearRight, "nearRight");
        EGLatLng eGLatLng4 = toEGLatLng(nearRight);
        LatLng northeast = visibleRegion.latLngBounds.northeast;
        Intrinsics.checkNotNullExpressionValue(northeast, "northeast");
        EGLatLng eGLatLng5 = toEGLatLng(northeast);
        LatLng southwest = visibleRegion.latLngBounds.southwest;
        Intrinsics.checkNotNullExpressionValue(southwest, "southwest");
        return new BoundsExhaustive(eGLatLng, eGLatLng4, eGLatLng2, eGLatLng3, new Bounds(toEGLatLng(southwest), eGLatLng5));
    }

    @NotNull
    public static final CameraMoveReason toCameraMoveReason(@NotNull EnumC80147a enumC80147a) {
        Intrinsics.checkNotNullParameter(enumC80147a, "<this>");
        return WhenMappings.$EnumSwitchMapping$0[enumC80147a.ordinal()] == 1 ? CameraMoveReason.USER : CameraMoveReason.SDK;
    }

    @NotNull
    public static final CameraPosition toCameraPosition(@NotNull Bounds bounds, int i14, int i15, @NotNull InterfaceC42755d density, @NotNull InterfaceC2006f1 mapPadding, @NotNull EnumC42771t layoutDirection) {
        Intrinsics.checkNotNullParameter(bounds, "<this>");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(mapPadding, "mapPadding");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        float f14 = 256;
        float fMo6765w1 = density.mo6765w1(C42759h.m134762p(f14));
        float fMo6765w12 = density.mo6765w1(C42759h.m134762p(f14));
        if (fMo6765w1 == 0.0f || fMo6765w12 == 0.0f || i14 == 0 || i15 == 0) {
            CameraPosition cameraPositionFromLatLngZoom = CameraPosition.fromLatLngZoom(new LatLng(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE), 0.0f);
            Intrinsics.checkNotNullExpressionValue(cameraPositionFromLatLngZoom, "fromLatLngZoom(...)");
            return cameraPositionFromLatLngZoom;
        }
        float f15 = i15;
        float f16 = f15 / 2.0f;
        float fMin = Math.min(density.mo6765w1(mapPadding.mo7410b(layoutDirection)), f16);
        float f17 = i14;
        float f18 = f17 / 2.0f;
        float fMin2 = Math.min(density.mo6765w1(mapPadding.getTop()), f18);
        float fMin3 = Math.min(density.mo6765w1(mapPadding.mo7411c(layoutDirection)), f16) / f15;
        float f19 = 1;
        float f24 = f19 - (fMin / f15);
        float f25 = f19 - (fMin2 / f17);
        float f26 = f19 - fMin3;
        float fMin4 = f19 - (Math.min(density.mo6765w1(mapPadding.getBottom()), f18) / f17);
        double longitude = bounds.getSouthwest().getLongitude() - bounds.getNortheast().getLongitude();
        double latitude = bounds.getNortheast().getLatitude() - bounds.getSouthwest().getLatitude();
        double longitude2 = bounds.getNortheast().getLongitude() - bounds.getSouthwest().getLongitude();
        double latitude2 = (bounds.getSouthwest().getLatitude() - bounds.getNortheast().getLatitude()) / fMin4;
        EGLatLng eGLatLngCopy = bounds.getNortheast().copy(bounds.getSouthwest().getLatitude() + (latitude / f25), bounds.getSouthwest().getLongitude() + (longitude2 / f26));
        EGLatLng eGLatLngCopy2 = bounds.getSouthwest().copy(bounds.getNortheast().getLatitude() + latitude2, bounds.getNortheast().getLongitude() + (longitude / f24));
        double cameraPosition$latRad = (toCameraPosition$latRad(eGLatLngCopy.getLatitude()) - toCameraPosition$latRad(eGLatLngCopy2.getLatitude())) / 3.141592653589793d;
        double longitude3 = eGLatLngCopy.getLongitude() - eGLatLngCopy2.getLongitude();
        if (longitude3 < MapConstants.DEFAULT_COORDINATE) {
            longitude3 += 360;
        }
        CameraPosition cameraPositionFromLatLngZoom2 = CameraPosition.fromLatLngZoom(toLatLng(BoundsKt.toBoundsWithCenter(new Bounds(eGLatLngCopy2, eGLatLngCopy)).getCenter()), (float) C41123b.m123967e(C41123b.m123972j(C41123b.m123972j(toCameraPosition$zoom(0.6931471805599453d, i14, fMo6765w1, cameraPosition$latRad), toCameraPosition$zoom(0.6931471805599453d, i15, fMo6765w12, longitude3 / 360)), 21.0d), MapConstants.DEFAULT_COORDINATE));
        Intrinsics.checkNotNullExpressionValue(cameraPositionFromLatLngZoom2, "fromLatLngZoom(...)");
        return cameraPositionFromLatLngZoom2;
    }

    private static final double toCameraPosition$latRad(double d14) {
        double dSin = Math.sin((d14 * 3.141592653589793d) / 180);
        double d15 = 1;
        double dLog = Math.log((d15 + dSin) / (d15 - dSin));
        double d16 = 2;
        return C41123b.m123967e(C41123b.m123972j(dLog / d16, 3.141592653589793d), -3.141592653589793d) / d16;
    }

    private static final double toCameraPosition$zoom(double d14, int i14, float f14, double d15) {
        return Math.log((i14 / f14) / d15) / d14;
    }

    @NotNull
    public static final Bounds toEGBounds(@NotNull LatLngBounds latLngBounds) {
        Intrinsics.checkNotNullParameter(latLngBounds, "<this>");
        LatLng southwest = latLngBounds.southwest;
        Intrinsics.checkNotNullExpressionValue(southwest, "southwest");
        EGLatLng eGLatLng = toEGLatLng(southwest);
        LatLng northeast = latLngBounds.northeast;
        Intrinsics.checkNotNullExpressionValue(northeast, "northeast");
        return new Bounds(eGLatLng, toEGLatLng(northeast));
    }

    @NotNull
    public static final EGLatLng toEGLatLng(@NotNull LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<this>");
        return new EGLatLng(latLng.latitude, latLng.longitude);
    }

    @NotNull
    public static final EGPointOfInterest toEGPointOfInterest(@NotNull PointOfInterest pointOfInterest) {
        Intrinsics.checkNotNullParameter(pointOfInterest, "<this>");
        String placeId = pointOfInterest.placeId;
        Intrinsics.checkNotNullExpressionValue(placeId, "placeId");
        String name = pointOfInterest.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        LatLng latLng = pointOfInterest.latLng;
        Intrinsics.checkNotNullExpressionValue(latLng, "latLng");
        return new EGPointOfInterest(placeId, name, toEGLatLng(latLng));
    }

    @NotNull
    public static final LatLng toLatLng(@NotNull EGLatLng eGLatLng) {
        Intrinsics.checkNotNullParameter(eGLatLng, "<this>");
        return new LatLng(eGLatLng.getLatitude(), eGLatLng.getLongitude());
    }

    @NotNull
    public static final MapProperties toMapProperties(@NotNull MapUIState mapUIState) {
        Intrinsics.checkNotNullParameter(mapUIState, "<this>");
        return new MapProperties(mapUIState.getMapElementsState().getBuildingsEnabled(), mapUIState.getMapElementsState().getIndoorMapsEnabled(), mapUIState.getMapElementsState().getUserLocationEnabled(), false, null, null, null, 0.0f, 0.0f, 504, null);
    }

    @NotNull
    public static final MapUiSettings toMapUiSettings(@NotNull MapUIState mapUIState) {
        Intrinsics.checkNotNullParameter(mapUIState, "<this>");
        boolean zoomEnabled = mapUIState.getGestureState().getZoomEnabled();
        boolean rotationEnabled = mapUIState.getGestureState().getRotationEnabled();
        boolean tiltEnabled = mapUIState.getGestureState().getTiltEnabled();
        return new MapUiSettings(mapUIState.getMapElementsState().getCompassEnabled(), false, false, mapUIState.getMapElementsState().getMyLocationButtonEnabled(), rotationEnabled, mapUIState.getGestureState().getScrollEnabled(), false, tiltEnabled, false, zoomEnabled, 70, null);
    }

    public static final long toOffset(@NotNull Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return C21062h.m61909a(pair.m122970e().floatValue(), pair.m122971f().floatValue());
    }

    @NotNull
    public static final CameraMoveReason toCameraMoveReason(int i14) {
        if (i14 == 1) {
            return CameraMoveReason.USER;
        }
        return CameraMoveReason.SDK;
    }
}
