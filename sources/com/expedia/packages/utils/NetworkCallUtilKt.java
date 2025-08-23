package com.expedia.packages.utils;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.C84060e1;

/* compiled from: NetworkCallUtil.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ah\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042,\u0010\u000b\u001a(\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\b\u0012\u0004\u0012\u00028\u0000`\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f*H\u0010\u0010\u001a\u0004\b\u0000\u0010\u0001\"\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¨\u0006\u0011"}, m122960d2 = {"Lma/u0$a;", "T", "", "allowRetries", "", "numberOfRetries", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lma/e;", "", "Lcom/expedia/packages/utils/NetworkAPIInvoke;", "networkApiCall", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "performNetworkCall", "(ZILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NetworkAPIInvoke", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NetworkCallUtilKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: NetworkCallUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.utils.NetworkCallUtilKt$performNetworkCall$2", m123675f = "NetworkCallUtil.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP, 27, 30, 36, 47, 58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.utils.NetworkCallUtilKt$performNetworkCall$2 */
    public static final class C171112<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super NetworkResult<? extends T>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super C46469e<T>>, Object> $networkApiCall;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C171112(Function1<? super Continuation<? super C46469e<T>>, ? extends Object> function1, Continuation<? super C171112> continuation) {
            super(2, continuation);
            this.$networkApiCall = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C171112 c171112 = new C171112(this.$networkApiCall, continuation);
            c171112.L$0 = obj;
            return c171112;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C171112) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x012d, code lost:
        
            if (r2.emit(r13, r12) == r1) goto L53;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[Catch: Exception -> 0x0022, TryCatch #2 {Exception -> 0x0022, blocks: (B:8:0x001d, B:47:0x0108, B:13:0x002c, B:42:0x00dd, B:17:0x0040, B:32:0x0082, B:34:0x008a, B:36:0x008e, B:39:0x00b3, B:44:0x00e0), top: B:60:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00e0 A[Catch: Exception -> 0x0022, TryCatch #2 {Exception -> 0x0022, blocks: (B:8:0x001d, B:47:0x0108, B:13:0x002c, B:42:0x00dd, B:17:0x0040, B:32:0x0082, B:34:0x008a, B:36:0x008e, B:39:0x00b3, B:44:0x00e0), top: B:60:0x0008 }] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [aw3.j] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v4 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 326
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.utils.NetworkCallUtilKt.C171112.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: NetworkCallUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lma/u0$a;", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.utils.NetworkCallUtilKt$performNetworkCall$3", m123675f = "NetworkCallUtil.kt", m123676l = {67}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.utils.NetworkCallUtilKt$performNetworkCall$3 */
    public static final class C171123<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super NetworkResult<? extends T>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C171123(Continuation<? super C171123> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C171123 c171123 = new C171123(continuation);
            c171123.L$0 = interfaceC5606j;
            c171123.L$1 = th4;
            return c171123.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                NetworkResult networkResult = new NetworkResult(new AbstractC76863d.Error(null, new IOException("Exception during network API call: " + ((Throwable) this.L$1).getMessage()), null, null, C41077t.m123590j(), 12, null), null);
                this.L$0 = null;
                this.label = 1;
                if (interfaceC5606j.emit(networkResult, this) == objM68194g) {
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
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: NetworkCallUtil.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"Lma/u0$a;", "T", "Law3/j;", "Lcom/expedia/packages/utils/NetworkResult;", "", "cause", "", "attempt", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;J)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.utils.NetworkCallUtilKt$performNetworkCall$4", m123675f = "NetworkCallUtil.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.utils.NetworkCallUtilKt$performNetworkCall$4 */
    public static final class C171134<T> extends SuspendLambda implements Function4<InterfaceC5606j<? super NetworkResult<? extends T>>, Throwable, Long, Continuation<? super Boolean>, Object> {
        final /* synthetic */ boolean $allowRetries;
        final /* synthetic */ int $numberOfRetries;
        /* synthetic */ long J$0;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C171134(boolean z14, int i14, Continuation<? super C171134> continuation) {
            super(4, continuation);
            this.$allowRetries = z14;
            this.$numberOfRetries = i14;
        }

        public final Object invoke(InterfaceC5606j<? super NetworkResult<? extends T>> interfaceC5606j, Throwable th4, long j14, Continuation<? super Boolean> continuation) {
            C171134 c171134 = new C171134(this.$allowRetries, this.$numberOfRetries, continuation);
            c171134.L$0 = th4;
            c171134.J$0 = j14;
            return c171134.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return (this.$allowRetries && this.J$0 <= ((long) this.$numberOfRetries) && (((Throwable) this.L$0) instanceof IOException)) ? Boxing.m123669a(true) : Boxing.m123669a(false);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th4, Long l14, Continuation<? super Boolean> continuation) {
            return invoke((InterfaceC5606j) obj, th4, l14.longValue(), continuation);
        }
    }

    public static final <T extends InterfaceC46502u0.a> Object performNetworkCall(boolean z14, int i14, @NotNull Function1<? super Continuation<? super C46469e<T>>, ? extends Object> function1, @NotNull Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>> continuation) {
        return C5608k.m25663N(C5608k.m25675Z(C5608k.m25688g(C5608k.m25659J(new C171112(function1, null)), new C171123(null)), new C171134(z14, i14, null)), C84060e1.m264495b());
    }

    public static /* synthetic */ Object performNetworkCall$default(boolean z14, int i14, Function1 function1, Continuation continuation, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if ((i15 & 2) != 0) {
            i14 = 2;
        }
        return performNetworkCall(z14, i14, function1, continuation);
    }
}
