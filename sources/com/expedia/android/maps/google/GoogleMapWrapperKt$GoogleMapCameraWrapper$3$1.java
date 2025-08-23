package com.expedia.android.maps.google;

import com.expedia.android.maps.viewmodel.EGMapCameraState;
import com.google.android.gms.maps.CameraUpdate;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import wp3.C80151b;
import xv3.InterfaceC84103o0;

/* compiled from: GoogleMapWrapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.google.GoogleMapWrapperKt$GoogleMapCameraWrapper$3$1", m123675f = "GoogleMapWrapper.kt", m123676l = {317}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class GoogleMapWrapperKt$GoogleMapCameraWrapper$3$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C80151b $cameraPositionState;
    final /* synthetic */ EGMapCameraState $cameraState;
    final /* synthetic */ InterfaceC53449i1<CameraUpdate> $cameraUpdate$delegate;
    final /* synthetic */ InterfaceC53449i1<CameraUpdate> $lastCameraUpdate$delegate;
    final /* synthetic */ boolean $mapIsLaidOut;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleMapWrapperKt$GoogleMapCameraWrapper$3$1(boolean z14, InterfaceC53449i1<CameraUpdate> interfaceC53449i1, InterfaceC53449i1<CameraUpdate> interfaceC53449i12, EGMapCameraState eGMapCameraState, C80151b c80151b, Continuation<? super GoogleMapWrapperKt$GoogleMapCameraWrapper$3$1> continuation) {
        super(2, continuation);
        this.$mapIsLaidOut = z14;
        this.$cameraUpdate$delegate = interfaceC53449i1;
        this.$lastCameraUpdate$delegate = interfaceC53449i12;
        this.$cameraState = eGMapCameraState;
        this.$cameraPositionState = c80151b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleMapWrapperKt$GoogleMapCameraWrapper$3$1(this.$mapIsLaidOut, this.$cameraUpdate$delegate, this.$lastCameraUpdate$delegate, this.$cameraState, this.$cameraPositionState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CameraUpdate cameraUpdateGoogleMapCameraWrapper$lambda$37;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            if (this.$mapIsLaidOut && !Intrinsics.m123810e(GoogleMapWrapperKt.GoogleMapCameraWrapper$lambda$37(this.$cameraUpdate$delegate), GoogleMapWrapperKt.GoogleMapCameraWrapper$lambda$40(this.$lastCameraUpdate$delegate)) && (cameraUpdateGoogleMapCameraWrapper$lambda$37 = GoogleMapWrapperKt.GoogleMapCameraWrapper$lambda$37(this.$cameraUpdate$delegate)) != null) {
                EGMapCameraState eGMapCameraState = this.$cameraState;
                C80151b c80151b = this.$cameraPositionState;
                this.$lastCameraUpdate$delegate.setValue(cameraUpdateGoogleMapCameraWrapper$lambda$37);
                if (eGMapCameraState.getAnimateCamera()) {
                    int animationDuration = eGMapCameraState.getAnimationDuration();
                    this.label = 1;
                    if (c80151b.m253269i(cameraUpdateGoogleMapCameraWrapper$lambda$37, animationDuration, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    c80151b.m253279s(cameraUpdateGoogleMapCameraWrapper$lambda$37);
                }
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((GoogleMapWrapperKt$GoogleMapCameraWrapper$3$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
