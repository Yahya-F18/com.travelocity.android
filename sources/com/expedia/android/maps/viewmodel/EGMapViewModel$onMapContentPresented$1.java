package com.expedia.android.maps.viewmodel;

import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.BoundsExhaustive;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGLatLngKt;
import com.expedia.android.maps.api.EGMapLifecycleEventListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.android.maps.markers.MapFeatureManager;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: EGMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.viewmodel.EGMapViewModel$onMapContentPresented$1", m123675f = "EGMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGMapViewModel$onMapContentPresented$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EGMapViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGMapViewModel$onMapContentPresented$1(EGMapViewModel eGMapViewModel, Continuation<? super EGMapViewModel$onMapContentPresented$1> continuation) {
        super(2, continuation);
        this.this$0 = eGMapViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EGMapViewModel$onMapContentPresented$1 eGMapViewModel$onMapContentPresented$1 = new EGMapViewModel$onMapContentPresented$1(this.this$0, continuation);
        eGMapViewModel$onMapContentPresented$1.L$0 = obj;
        return eGMapViewModel$onMapContentPresented$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BoundsExhaustive bounds;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        CameraStateProvider cameraStateProvider = this.this$0.getCameraStateProvider();
        if (cameraStateProvider == null || (bounds = cameraStateProvider.getBounds()) == null) {
            this.this$0.contentPresentedPending = true;
        } else {
            EGMapViewModel eGMapViewModel = this.this$0;
            EGMapLifecycleEventListener mapLifecycleEventListener = eGMapViewModel.configuration.getMapLifecycleEventListener();
            if (mapLifecycleEventListener != null) {
                List allMapFeatures$default = MapFeatureManager.getAllMapFeatures$default(eGMapViewModel.mapFeatureManager, false, false, 2, null);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : allMapFeatures$default) {
                    MapFeature mapFeature = (MapFeature) obj2;
                    EGLatLng latLng = mapFeature.getLatLng();
                    if (latLng != null && EGLatLngKt.isWithinBounds$default(latLng, bounds.getBounds(), false, 2, null) && mapFeature.getConfiguration$com_expedia_android_maps().getMarkerConfiguration().getShow()) {
                        arrayList.add(obj2);
                    }
                }
                List<EGMapCluster> visibleClusters = eGMapViewModel.mapFeatureManager.getVisibleClusters(bounds.getBounds());
                Bounds bounds2 = bounds.getBounds();
                CameraStateProvider cameraStateProvider2 = eGMapViewModel.getCameraStateProvider();
                float cameraZoom = cameraStateProvider2 != null ? cameraStateProvider2.getCameraZoom() : 0.0f;
                CameraStateProvider cameraStateProvider3 = eGMapViewModel.getCameraStateProvider();
                mapLifecycleEventListener.onMapContentPresented(arrayList, visibleClusters, bounds2, cameraZoom, EGLatLngKt.orNullIsland(cameraStateProvider3 != null ? cameraStateProvider3.getCameraCenter() : null));
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((EGMapViewModel$onMapContentPresented$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
