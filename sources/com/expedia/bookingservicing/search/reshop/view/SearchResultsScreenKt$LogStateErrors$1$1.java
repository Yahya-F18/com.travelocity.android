package com.expedia.bookingservicing.search.reshop.view;

import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import du3.C23268a;
import e62.AbstractC24249c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import tz2.InterfaceC74589u;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$LogStateErrors$1$1", m123675f = "SearchResultsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$LogStateErrors$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC24249c $flightListingsUIState;
    final /* synthetic */ InterfaceC74589u $telemetry;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultsScreenKt$LogStateErrors$1$1(AbstractC24249c abstractC24249c, InterfaceC74589u interfaceC74589u, Continuation<? super SearchResultsScreenKt$LogStateErrors$1$1> continuation) {
        super(2, continuation);
        this.$flightListingsUIState = abstractC24249c;
        this.$telemetry = interfaceC74589u;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultsScreenKt$LogStateErrors$1$1(this.$flightListingsUIState, this.$telemetry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (this.$flightListingsUIState instanceof AbstractC24249c.a) {
            InterfaceC74589u.a.m234666c(this.$telemetry, new SystemEvent(TelemetryTags.FLIGHT_LISTINGS_COMPONENT, EnumC86408b.f356602g), C41076s.m123584f(TuplesKt.m122991a(TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, ((AbstractC24249c.a) this.$flightListingsUIState).toString())), null, null, 12, null);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SearchResultsScreenKt$LogStateErrors$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
