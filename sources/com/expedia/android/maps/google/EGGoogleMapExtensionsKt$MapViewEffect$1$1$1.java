package com.expedia.android.maps.google;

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

/* compiled from: EGGoogleMapExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.android.maps.google.EGGoogleMapExtensionsKt$MapViewEffect$1$1$1", m123675f = "EGGoogleMapExtensions.kt", m123676l = {263}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class EGGoogleMapExtensionsKt$MapViewEffect$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3<InterfaceC84103o0, MapView, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ MapView $mapView;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EGGoogleMapExtensionsKt$MapViewEffect$1$1$1(Function3<? super InterfaceC84103o0, ? super MapView, ? super Continuation<? super Unit>, ? extends Object> function3, MapView mapView, Continuation<? super EGGoogleMapExtensionsKt$MapViewEffect$1$1$1> continuation) {
        super(2, continuation);
        this.$block = function3;
        this.$mapView = mapView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EGGoogleMapExtensionsKt$MapViewEffect$1$1$1 eGGoogleMapExtensionsKt$MapViewEffect$1$1$1 = new EGGoogleMapExtensionsKt$MapViewEffect$1$1$1(this.$block, this.$mapView, continuation);
        eGGoogleMapExtensionsKt$MapViewEffect$1$1$1.L$0 = obj;
        return eGGoogleMapExtensionsKt$MapViewEffect$1$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            Function3<InterfaceC84103o0, MapView, Continuation<? super Unit>, Object> function3 = this.$block;
            MapView mapView = this.$mapView;
            this.label = 1;
            if (function3.invoke(interfaceC84103o0, mapView, this) == objM68194g) {
                return objM68194g;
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
        return ((EGGoogleMapExtensionsKt$MapViewEffect$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
