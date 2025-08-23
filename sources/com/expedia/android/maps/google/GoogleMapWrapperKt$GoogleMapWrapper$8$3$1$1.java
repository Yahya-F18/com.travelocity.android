package com.expedia.android.maps.google;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import xv3.InterfaceC84103o0;

/* compiled from: GoogleMapWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Lcom/google/android/gms/maps/GoogleMap;", "googleMap", "", "<anonymous>", "(Lxv3/o0;Lcom/google/android/gms/maps/GoogleMap;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.google.GoogleMapWrapperKt$GoogleMapWrapper$8$3$1$1", m123675f = "GoogleMapWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class GoogleMapWrapperKt$GoogleMapWrapper$8$3$1$1 extends SuspendLambda implements Function3<InterfaceC84103o0, GoogleMap, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<GoogleMap, MapView, Unit> $retriever;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GoogleMapWrapperKt$GoogleMapWrapper$8$3$1$1(Function2<? super GoogleMap, ? super MapView, Unit> function2, Continuation<? super GoogleMapWrapperKt$GoogleMapWrapper$8$3$1$1> continuation) {
        super(3, continuation);
        this.$retriever = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$retriever.invoke((GoogleMap) this.L$0, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, GoogleMap googleMap, Continuation<? super Unit> continuation) {
        GoogleMapWrapperKt$GoogleMapWrapper$8$3$1$1 googleMapWrapperKt$GoogleMapWrapper$8$3$1$1 = new GoogleMapWrapperKt$GoogleMapWrapper$8$3$1$1(this.$retriever, continuation);
        googleMapWrapperKt$GoogleMapWrapper$8$3$1$1.L$0 = googleMap;
        return googleMapWrapperKt$GoogleMapWrapper$8$3$1$1.invokeSuspend(Unit.f159932a);
    }
}
