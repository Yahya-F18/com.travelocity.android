package wk1;

import al1.InterfaceC1305j;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import hm1.C32389a;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BookingServicingAcceptFlightInput;
import p061cj.BookingServicingAcceptConfirmationMutation;
import re.BookingServicingClientActionFragment;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: AcceptConfirmationQuery.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/bo;", "criteriaInput", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "Lcj/d$a;", "onQuerySuccess", "g", "(Landroidx/compose/ui/Modifier;Lmd0/bo;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wk1.i */
/* loaded from: classes18.dex */
public final class C79957i {

    /* compiled from: AcceptConfirmationQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingaccept.views.confirmation.AcceptConfirmationQueryKt$AcceptConfirmationQuery$2$1", m123675f = "AcceptConfirmationQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wk1.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f329968d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1305j f329969e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1305j interfaceC1305j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f329969e = interfaceC1305j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f329969e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f329968d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f329969e.mo4185a();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m252240g(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final md0.BookingServicingAcceptFlightInput r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r18, kotlin.jvm.functions.Function1<? super p061cj.BookingServicingAcceptConfirmationMutation.AcceptConfirmation, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wk1.C79957i.m252240g(androidx.compose.ui.Modifier, md0.bo, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m252241h(BookingServicingAcceptConfirmationMutation.AcceptConfirmation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m252242i(InterfaceC1305j interfaceC1305j) {
        interfaceC1305j.mo4185a();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m252243j(Modifier modifier, BookingServicingAcceptFlightInput bookingServicingAcceptFlightInput, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m252240g(modifier, bookingServicingAcceptFlightInput, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m252244k(InterfaceC53449i1 interfaceC53449i1, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m252245l(Function1 function1, InterfaceC74590v interfaceC74590v, final InterfaceC1305j interfaceC1305j, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C32389a.m95908b(action, new Function0() { // from class: wk1.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C79957i.m252246m(interfaceC1305j);
            }
        }, function1, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m252246m(InterfaceC1305j interfaceC1305j) {
        interfaceC1305j.mo4185a();
        return Unit.f159932a;
    }
}
