package com.expedia.flights.flightsInfoSite.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: UseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\u0006\u0010\b\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H¦@¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/domain/UseCase;", "T", "P", "", "Lxv3/k0;", "dispatcher", "<init>", "(Lxv3/k0;)V", "input", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "execute", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Lxv3/k0;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class UseCase<T, P> {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    /* compiled from: UseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.domain.UseCase", m123675f = "UseCase.kt", m123676l = {13}, m123677m = "execute")
    /* renamed from: com.expedia.flights.flightsInfoSite.domain.UseCase$execute$1 */
    public static final class C144841 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ UseCase<T, P> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C144841(UseCase<? super T, ? extends P> useCase, Continuation<? super C144841> continuation) {
            super(continuation);
            this.this$0 = useCase;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.execute(null, this);
        }
    }

    public UseCase(@NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    public abstract Object doWork(T t14, @NotNull Continuation<? super P> continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object execute(T r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.platformfeatures.result.EGResult<? extends P>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.flights.flightsInfoSite.domain.UseCase.C144841
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.flights.flightsInfoSite.domain.UseCase$execute$1 r0 = (com.expedia.flights.flightsInfoSite.domain.UseCase.C144841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.flightsInfoSite.domain.UseCase$execute$1 r0 = new com.expedia.flights.flightsInfoSite.domain.UseCase$execute$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L2a
            goto L47
        L2a:
            r5 = move-exception
            goto L52
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.m122984b(r7)
            xv3.k0 r7 = r5.dispatcher     // Catch: java.lang.Exception -> L2a
            com.expedia.flights.flightsInfoSite.domain.UseCase$execute$result$1 r2 = new com.expedia.flights.flightsInfoSite.domain.UseCase$execute$result$1     // Catch: java.lang.Exception -> L2a
            r2.<init>(r5, r6, r3)     // Catch: java.lang.Exception -> L2a
            r0.label = r4     // Catch: java.lang.Exception -> L2a
            java.lang.Object r7 = xv3.C84078i.m264606g(r7, r2, r0)     // Catch: java.lang.Exception -> L2a
            if (r7 != r1) goto L47
            return r1
        L47:
            if (r7 == 0) goto L4f
            com.expedia.bookings.platformfeatures.result.EGResult$Success r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Exception -> L2a
            r5.<init>(r7)     // Catch: java.lang.Exception -> L2a
            return r5
        L4f:
            com.expedia.flights.flightsInfoSite.domain.DataNotPresentException r5 = com.expedia.flights.flightsInfoSite.domain.DataNotPresentException.INSTANCE     // Catch: java.lang.Exception -> L2a
            throw r5     // Catch: java.lang.Exception -> L2a
        L52:
            com.expedia.bookings.platformfeatures.result.EGResult$Error r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            r6.<init>(r3, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.domain.UseCase.execute(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
