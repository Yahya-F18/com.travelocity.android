package com.expedia.hotels.infosite.details;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p165d1.C21061g;
import p421m1.InterfaceC45853e0;

/* compiled from: HotelDetailView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$showBottomBar$1$1$1$1", m123675f = "HotelDetailView.kt", m123676l = {1098}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelDetailView$showBottomBar$1$1$1$1 extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: HotelDetailView.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$showBottomBar$1$1$1$1$2", m123675f = "HotelDetailView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.infosite.details.HotelDetailView$showBottomBar$1$1$1$1$2 */
    public static final class C152512 extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {
        int label;

        public C152512(Continuation<? super C152512> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
            return m279992invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
        }

        /* renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m279992invoked4ec7I(InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
            return new C152512(continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }
    }

    public HotelDetailView$showBottomBar$1$1$1$1(Continuation<? super HotelDetailView$showBottomBar$1$1$1$1> continuation) {
        super(2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(C21061g c21061g) {
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HotelDetailView$showBottomBar$1$1$1$1 hotelDetailView$showBottomBar$1$1$1$1 = new HotelDetailView$showBottomBar$1$1$1$1(continuation);
        hotelDetailView$showBottomBar$1$1$1$1.L$0 = obj;
        return hotelDetailView$showBottomBar$1$1$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.L$0;
            Function1 function1 = new Function1() { // from class: com.expedia.hotels.infosite.details.n0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HotelDetailView$showBottomBar$1$1$1$1.invokeSuspend$lambda$0((C21061g) obj2);
                }
            };
            C152512 c152512 = new C152512(null);
            this.label = 1;
            if (C1934q0.m7069j(interfaceC45853e0, function1, null, c152512, null, this, 10, null) == objM68194g) {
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
    public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
        return ((HotelDetailView$showBottomBar$1$1$1$1) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
