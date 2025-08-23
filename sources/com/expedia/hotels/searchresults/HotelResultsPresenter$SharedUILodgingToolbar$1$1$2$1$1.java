package com.expedia.hotels.searchresults;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationState;
import du3.C23268a;
import hz2.C33416e;
import kotlin.InterfaceC53449i1;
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
import tv2.C74245j0;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1", m123675f = "HotelResultsPresenter.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<TripsIconAnimationState> $tripsIconAnimationState$delegate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HotelResultsPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1(HotelResultsPresenter hotelResultsPresenter, InterfaceC53449i1<TripsIconAnimationState> interfaceC53449i1, Continuation<? super HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = hotelResultsPresenter;
        this.$tripsIconAnimationState$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(HotelResultsPresenter hotelResultsPresenter, InterfaceC53449i1 interfaceC53449i1, C74245j0 c74245j0) {
        interfaceC53449i1.setValue(hotelResultsPresenter.getViewModel().getTripsIconAnimationState(c74245j0.getPayload()));
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1 hotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1 = new HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1(this.this$0, this.$tripsIconAnimationState$delegate, continuation);
        hotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1.L$0 = obj;
        return hotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
        InterfaceC77835d interfaceC77835dM99023f = C33416e.f126056a.m99023f();
        KClass kClassM123839c = Reflection.m123839c(C74245j0.class);
        final HotelResultsPresenter hotelResultsPresenter = this.this$0;
        final InterfaceC53449i1<TripsIconAnimationState> interfaceC53449i1 = this.$tripsIconAnimationState$delegate;
        InterfaceC77835d.a.m244739a(interfaceC77835dM99023f, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: com.expedia.hotels.searchresults.j1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1.invokeSuspend$lambda$0(hotelResultsPresenter, interfaceC53449i1, (C74245j0) obj2);
            }
        }, 12, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
