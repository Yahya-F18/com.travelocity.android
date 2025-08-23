package com.expedia.android.maps.google;

import android.os.Build;
import com.expedia.android.maps.viewmodel.EGMapCameraState;
import com.expedia.android.maps.viewmodel.EGMapViewModel;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import du3.C23268a;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: GoogleMapWrapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.google.GoogleMapWrapperKt$GoogleMapCameraWrapper$2$1", m123675f = "GoogleMapWrapper.kt", m123676l = {284}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class GoogleMapWrapperKt$GoogleMapCameraWrapper$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ EGMapCameraState $cameraState;
    final /* synthetic */ InterfaceC53449i1<CameraUpdate> $cameraUpdate$delegate;
    final /* synthetic */ InterfaceC53434f1 $cameraUpdateRetries$delegate;
    final /* synthetic */ boolean $mapIsLaidOut;
    final /* synthetic */ boolean $mapIsLoaded;
    final /* synthetic */ Pair<Integer, Integer> $mapSize;
    final /* synthetic */ EGMapViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleMapWrapperKt$GoogleMapCameraWrapper$2$1(boolean z14, EGMapCameraState eGMapCameraState, EGMapViewModel eGMapViewModel, boolean z15, Pair<Integer, Integer> pair, InterfaceC53449i1<CameraUpdate> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super GoogleMapWrapperKt$GoogleMapCameraWrapper$2$1> continuation) {
        super(2, continuation);
        this.$mapIsLaidOut = z14;
        this.$cameraState = eGMapCameraState;
        this.$viewModel = eGMapViewModel;
        this.$mapIsLoaded = z15;
        this.$mapSize = pair;
        this.$cameraUpdate$delegate = interfaceC53449i1;
        this.$cameraUpdateRetries$delegate = interfaceC53434f1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleMapWrapperKt$GoogleMapCameraWrapper$2$1(this.$mapIsLaidOut, this.$cameraState, this.$viewModel, this.$mapIsLoaded, this.$mapSize, this.$cameraUpdate$delegate, this.$cameraUpdateRetries$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CameraUpdate cameraUpdateNewCameraPosition;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            if (this.$mapIsLaidOut) {
                try {
                    InterfaceC53449i1<CameraUpdate> interfaceC53449i1 = this.$cameraUpdate$delegate;
                    EGMapCameraState eGMapCameraState = this.$cameraState;
                    if (eGMapCameraState instanceof EGMapCameraState.BoundedCamera) {
                        cameraUpdateNewCameraPosition = CameraUpdateFactory.newLatLngBounds(new LatLngBounds(EGGoogleMapExtensionsKt.toLatLng(((EGMapCameraState.BoundedCamera) this.$cameraState).getBounds().getSouthwest()), EGGoogleMapExtensionsKt.toLatLng(((EGMapCameraState.BoundedCamera) this.$cameraState).getBounds().getNortheast())), ((EGMapCameraState.BoundedCamera) this.$cameraState).getPadding());
                    } else {
                        if (!(eGMapCameraState instanceof EGMapCameraState.CenteredCamera)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        cameraUpdateNewCameraPosition = CameraUpdateFactory.newCameraPosition(CameraPosition.builder().target(EGGoogleMapExtensionsKt.toLatLng(((EGMapCameraState.CenteredCamera) this.$cameraState).getCenter())).zoom(((EGMapCameraState.CenteredCamera) this.$cameraState).getZoomLevel()).bearing(((EGMapCameraState.CenteredCamera) this.$cameraState).getBearing()).tilt(((EGMapCameraState.CenteredCamera) this.$cameraState).getTilt()).build());
                    }
                    interfaceC53449i1.setValue(cameraUpdateNewCameraPosition);
                } catch (NullPointerException e14) {
                    e = e14;
                    if (this.$cameraUpdateRetries$delegate.getIntValue() <= 5) {
                        this.L$0 = e;
                        this.label = 1;
                        if (C84143y0.m264760b(500L, this) == objM68194g) {
                            return objM68194g;
                        }
                    }
                }
            }
            return Unit.f159932a;
        }
        if (i14 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e = (NullPointerException) this.L$0;
        ResultKt.m122984b(obj);
        NullPointerException nullPointerException = e;
        this.$cameraUpdateRetries$delegate.setIntValue(this.$cameraUpdateRetries$delegate.getIntValue() + 1);
        if (this.$cameraUpdateRetries$delegate.getIntValue() == 5) {
            EGMapViewModel eGMapViewModel = this.$viewModel;
            boolean z14 = this.$mapIsLoaded;
            Pair<Integer, Integer> pair = this.$mapSize;
            int intValue = this.$cameraUpdateRetries$delegate.getIntValue();
            int i15 = Build.VERSION.SDK_INT;
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            eGMapViewModel.logNullPointerException$com_expedia_android_maps(nullPointerException, z14, pair, intValue, i15, MANUFACTURER, Build.MODEL + " - " + Build.PRODUCT + " - " + Build.DEVICE);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((GoogleMapWrapperKt$GoogleMapCameraWrapper$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
