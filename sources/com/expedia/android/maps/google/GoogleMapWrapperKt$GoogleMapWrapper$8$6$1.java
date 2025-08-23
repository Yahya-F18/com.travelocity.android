package com.expedia.android.maps.google;

import com.expedia.android.maps.viewmodel.MapUIState;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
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
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Lcom/google/android/gms/maps/MapView;", "mapView", "", "<anonymous>", "(Lxv3/o0;Lcom/google/android/gms/maps/MapView;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.google.GoogleMapWrapperKt$GoogleMapWrapper$8$6$1", m123675f = "GoogleMapWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class GoogleMapWrapperKt$GoogleMapWrapper$8$6$1 extends SuspendLambda implements Function3<InterfaceC84103o0, MapView, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<GoogleMap, MapView, Unit> $debugMapRetriever;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isMapLoaded$delegate;
    final /* synthetic */ MapUIState $uiState;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GoogleMapWrapperKt$GoogleMapWrapper$8$6$1(MapUIState mapUIState, Function2<? super GoogleMap, ? super MapView, Unit> function2, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super GoogleMapWrapperKt$GoogleMapWrapper$8$6$1> continuation) {
        super(3, continuation);
        this.$uiState = mapUIState;
        this.$debugMapRetriever = function2;
        this.$isMapLoaded$delegate = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function2<GoogleMap, MapView, Unit> function2;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        MapView mapView = (MapView) this.L$0;
        mapView.setImportantForAccessibility(this.$uiState.getMergeDescendants() ? 4 : 0);
        if (GoogleMapWrapperKt.GoogleMapWrapper$lambda$10(this.$isMapLoaded$delegate) && (function2 = this.$debugMapRetriever) != null) {
            function2.invoke(null, mapView);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, MapView mapView, Continuation<? super Unit> continuation) {
        GoogleMapWrapperKt$GoogleMapWrapper$8$6$1 googleMapWrapperKt$GoogleMapWrapper$8$6$1 = new GoogleMapWrapperKt$GoogleMapWrapper$8$6$1(this.$uiState, this.$debugMapRetriever, this.$isMapLoaded$delegate, continuation);
        googleMapWrapperKt$GoogleMapWrapper$8$6$1.L$0 = mapView;
        return googleMapWrapperKt$GoogleMapWrapper$8$6$1.invokeSuspend(Unit.f159932a);
    }
}
