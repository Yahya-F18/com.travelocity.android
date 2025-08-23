package com.expedia.trips.template.block.catalog;

import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import tv2.C74272x;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyTripListSegmentsBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.LegacyTripListSegmentsBlock$compose$1$1", m123675f = "LegacyTripListSegmentsBlock.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class LegacyTripListSegmentsBlock$compose$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC77835d $egSignalProvider;
    final /* synthetic */ TripsTemplateLoadingStateProvider $loadingProvider;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyTripListSegmentsBlock$compose$1$1(InterfaceC77835d interfaceC77835d, TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, Continuation<? super LegacyTripListSegmentsBlock$compose$1$1> continuation) {
        super(2, continuation);
        this.$egSignalProvider = interfaceC77835d;
        this.$loadingProvider = tripsTemplateLoadingStateProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, C74272x c74272x) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(LegacyTripListSegmentsBlock.INSTANCE.getBlockId());
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LegacyTripListSegmentsBlock$compose$1$1 legacyTripListSegmentsBlock$compose$1$1 = new LegacyTripListSegmentsBlock$compose$1$1(this.$egSignalProvider, this.$loadingProvider, continuation);
        legacyTripListSegmentsBlock$compose$1$1.L$0 = obj;
        return legacyTripListSegmentsBlock$compose$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
        InterfaceC77835d interfaceC77835d = this.$egSignalProvider;
        KClass kClassM123839c = Reflection.m123839c(C74272x.class);
        final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = this.$loadingProvider;
        InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: com.expedia.trips.template.block.catalog.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LegacyTripListSegmentsBlock$compose$1$1.invokeSuspend$lambda$0(tripsTemplateLoadingStateProvider, (C74272x) obj2);
            }
        }, 12, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((LegacyTripListSegmentsBlock$compose$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
