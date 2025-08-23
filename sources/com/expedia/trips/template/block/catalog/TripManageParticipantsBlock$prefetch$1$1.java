package com.expedia.trips.template.block.catalog;

import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import du3.C23268a;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import ra0.SharedUIAndroid_TripManageParticipantsQuery;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: TripManageParticipantsBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.TripManageParticipantsBlock$prefetch$1$1", m123675f = "TripManageParticipantsBlock.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripManageParticipantsBlock$prefetch$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateComponent $component;
    final /* synthetic */ Function3<Boolean, String, TemplateComponent, Unit> $onError;
    final /* synthetic */ Function2<String, TemplateComponent, Unit> $onLoadingComplete;
    final /* synthetic */ String $viewModelKey;
    final /* synthetic */ InterfaceC53426d3<AbstractC76863d<SharedUIAndroid_TripManageParticipantsQuery.Data>> $viewModelState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TripManageParticipantsBlock$prefetch$1$1(InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripManageParticipantsQuery.Data>> interfaceC53426d3, Function3<? super Boolean, ? super String, ? super TemplateComponent, Unit> function3, TemplateComponent templateComponent, String str, Function2<? super String, ? super TemplateComponent, Unit> function2, Continuation<? super TripManageParticipantsBlock$prefetch$1$1> continuation) {
        super(2, continuation);
        this.$viewModelState = interfaceC53426d3;
        this.$onError = function3;
        this.$component = templateComponent;
        this.$viewModelKey = str;
        this.$onLoadingComplete = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripManageParticipantsBlock$prefetch$1$1(this.$viewModelState, this.$onError, this.$component, this.$viewModelKey, this.$onLoadingComplete, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        AbstractC76863d<SharedUIAndroid_TripManageParticipantsQuery.Data> value = this.$viewModelState.getValue();
        if (value instanceof AbstractC76863d.Error) {
            this.$onError.invoke(Boxing.m123669a(TripsTemplateConfigExtensionsKt.getRequired(this.$component.getConfig())), this.$viewModelKey, this.$component);
        } else if (value instanceof AbstractC76863d.Success) {
            this.$onLoadingComplete.invoke(this.$viewModelKey, this.$component);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripManageParticipantsBlock$prefetch$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
