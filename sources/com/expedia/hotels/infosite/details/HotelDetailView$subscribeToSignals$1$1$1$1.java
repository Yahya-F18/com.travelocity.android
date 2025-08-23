package com.expedia.hotels.infosite.details;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.infosite.details.HotelDetailView;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import rf2.C65354b0;
import tv2.C74237f0;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: HotelDetailView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$subscribeToSignals$1$1$1$1", m123675f = "HotelDetailView.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelDetailView$subscribeToSignals$1$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC77835d $egSignalProvider;
    final /* synthetic */ InterfaceC53449i1<Boolean> $showDialog$delegate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HotelDetailView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailView$subscribeToSignals$1$1$1$1(InterfaceC77835d interfaceC77835d, HotelDetailView hotelDetailView, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super HotelDetailView$subscribeToSignals$1$1$1$1> continuation) {
        super(2, continuation);
        this.$egSignalProvider = interfaceC77835d;
        this.this$0 = hotelDetailView;
        this.$showDialog$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(HotelDetailView hotelDetailView, C65354b0 c65354b0) {
        hotelDetailView.toggleStandoutStaysRibbonVisibility(c65354b0.getPayload().booleanValue());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(HotelDetailView hotelDetailView, InterfaceC53449i1 interfaceC53449i1, C74237f0 c74237f0) {
        if (Intrinsics.m123810e(c74237f0.getPayload().getSubscriberId(), Constants.PDP_SUBSCRIBER_ID)) {
            if (c74237f0.getPayload() != null) {
                hotelDetailView.getViewmodel().setSaveSheetData(c74237f0.getPayload());
            }
            HotelDetailView.C152531.AnonymousClass1.invoke$lambda$2(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HotelDetailView$subscribeToSignals$1$1$1$1 hotelDetailView$subscribeToSignals$1$1$1$1 = new HotelDetailView$subscribeToSignals$1$1$1$1(this.$egSignalProvider, this.this$0, this.$showDialog$delegate, continuation);
        hotelDetailView$subscribeToSignals$1$1$1$1.L$0 = obj;
        return hotelDetailView$subscribeToSignals$1$1$1$1;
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
        KClass kClassM123839c = Reflection.m123839c(C65354b0.class);
        final HotelDetailView hotelDetailView = this.this$0;
        InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: com.expedia.hotels.infosite.details.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return HotelDetailView$subscribeToSignals$1$1$1$1.invokeSuspend$lambda$0(hotelDetailView, (C65354b0) obj2);
            }
        }, 12, null);
        InterfaceC77835d interfaceC77835d2 = this.$egSignalProvider;
        KClass kClassM123839c2 = Reflection.m123839c(C74237f0.class);
        final HotelDetailView hotelDetailView2 = this.this$0;
        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showDialog$delegate;
        InterfaceC77835d.a.m244739a(interfaceC77835d2, kClassM123839c2, interfaceC84103o0, null, null, new Function1() { // from class: com.expedia.hotels.infosite.details.u0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return HotelDetailView$subscribeToSignals$1$1$1$1.invokeSuspend$lambda$2(hotelDetailView2, interfaceC53449i1, (C74237f0) obj2);
            }
        }, 12, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelDetailView$subscribeToSignals$1$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
