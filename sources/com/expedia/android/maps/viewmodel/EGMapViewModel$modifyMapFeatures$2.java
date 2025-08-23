package com.expedia.android.maps.viewmodel;

import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.PushDataAction;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: EGMapViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.viewmodel.EGMapViewModel$modifyMapFeatures$2", m123675f = "EGMapViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class EGMapViewModel$modifyMapFeatures$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<MapFeature> $newFeatures;
    final /* synthetic */ List<MapFeature> $removedFeatures;
    final /* synthetic */ List<MapFeature> $updatedFeatures;
    int label;
    final /* synthetic */ EGMapViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGMapViewModel$modifyMapFeatures$2(List<MapFeature> list, EGMapViewModel eGMapViewModel, List<MapFeature> list2, List<MapFeature> list3, Continuation<? super EGMapViewModel$modifyMapFeatures$2> continuation) {
        super(2, continuation);
        this.$removedFeatures = list;
        this.this$0 = eGMapViewModel;
        this.$updatedFeatures = list2;
        this.$newFeatures = list3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EGMapViewModel$modifyMapFeatures$2(this.$removedFeatures, this.this$0, this.$updatedFeatures, this.$newFeatures, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (!this.$removedFeatures.isEmpty()) {
            this.this$0.mapFeatureManager.removeFeatureData(this.$removedFeatures);
        }
        if (!this.$updatedFeatures.isEmpty()) {
            this.this$0.mapFeatureManager.updateFeatureData(this.$updatedFeatures);
        }
        if (!this.$newFeatures.isEmpty()) {
            this.this$0.mapFeatureManager.pushFeatureData(this.$newFeatures, PushDataAction.MERGE);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((EGMapViewModel$modifyMapFeatures$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
