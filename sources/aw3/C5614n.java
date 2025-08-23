package aw3;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C7173q;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: Collect.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001aS\u0010\u0011\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u000021\u0010\u0010\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012\u001a.\u0010\u0015\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Law3/i;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lxv3/o0;", "scope", "Lxv3/b2;", "d", "(Law3/i;Lxv3/o0;)Lxv3/b2;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "action", "b", "(Law3/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/j;", CancelUrlParams.flow, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/j;Law3/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: aw3.n */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5614n {

    /* compiled from: Collect.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", m123675f = "Collect.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: aw3.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29849d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5604i<T> f29850e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29850e = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29850e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f29849d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<T> interfaceC5604i = this.f29850e;
                this.f29849d = 1;
                if (C5608k.m25694j(interfaceC5604i, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final Object m25738a(@NotNull InterfaceC5604i<?> interfaceC5604i, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = interfaceC5604i.collect(C7173q.f37367d, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: b */
    public static final <T> Object m25739b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM25694j = C5608k.m25694j(C5618p.m25751b(C5608k.m25665P(interfaceC5604i, function2), 0, null, 2, null), continuation);
        return objM25694j == C23268a.m68194g() ? objM25694j : Unit.f159932a;
    }

    /* renamed from: c */
    public static final <T> Object m25740c(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Continuation<? super Unit> continuation) {
        C5608k.m25651B(interfaceC5606j);
        Object objCollect = interfaceC5604i.collect(interfaceC5606j, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC84046b2 m25741d(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull InterfaceC84103o0 interfaceC84103o0) {
        return C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC5604i, null), 3, null);
    }
}
