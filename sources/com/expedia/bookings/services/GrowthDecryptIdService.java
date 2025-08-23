package com.expedia.bookings.services;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.DecryptIdResponse;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.google.android.gms.maps.model.PinConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: GrowthDecryptIdService.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/GrowthDecryptIdService;", "Lcom/expedia/bookings/services/IGrowthDecryptIdService;", "Lcom/expedia/bookings/services/GrowthDecryptIdApi;", "api", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/bookings/services/GrowthDecryptIdApi;Lxv3/k0;)V", "", "tripId", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/DecryptIdResponse;", "decryptTripId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/GrowthDecryptIdApi;", "Lxv3/k0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GrowthDecryptIdService implements IGrowthDecryptIdService {

    @NotNull
    private final GrowthDecryptIdApi api;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    /* compiled from: GrowthDecryptIdService.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/DecryptIdResponse;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.GrowthDecryptIdService$decryptTripId$2", m123675f = "GrowthDecryptIdService.kt", m123676l = {19, 21, 24, PinConfig.BITMAP_WIDTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.GrowthDecryptIdService$decryptTripId$2 */
    public static final class C125132 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends DecryptIdResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tripId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125132(String str, Continuation<? super C125132> continuation) {
            super(2, continuation);
            this.$tripId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125132 c125132 = GrowthDecryptIdService.this.new C125132(this.$tripId, continuation);
            c125132.L$0 = obj;
            return c125132;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<DecryptIdResponse>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C125132) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
        
            if (r1.emit(r4, r9) != r0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
        
            if (r1.emit(r3, r9) != r0) goto L33;
         */
        /* JADX WARN: Type inference failed for: r1v0, types: [aw3.j, int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L3c
                if (r1 == r5) goto L34
                if (r1 == r4) goto L2c
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                kotlin.ResultKt.m122984b(r10)
                goto L90
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L22:
                java.lang.Object r1 = r9.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L2a
                goto L90
            L2a:
                r10 = move-exception
                goto L80
            L2c:
                java.lang.Object r1 = r9.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L2a
                goto L6e
            L34:
                java.lang.Object r1 = r9.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)
                goto L54
            L3c:
                kotlin.ResultKt.m122984b(r10)
                java.lang.Object r10 = r9.L$0
                aw3.j r10 = (aw3.InterfaceC5606j) r10
                com.expedia.bookings.platformfeatures.result.EGResult$Loading r1 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
                r1.<init>(r6)
                r9.L$0 = r10
                r9.label = r5
                java.lang.Object r1 = r10.emit(r1, r9)
                if (r1 != r0) goto L53
                goto L8f
            L53:
                r1 = r10
            L54:
                com.expedia.bookings.services.GrowthDecryptIdService r10 = com.expedia.bookings.services.GrowthDecryptIdService.this     // Catch: java.lang.Exception -> L2a
                xv3.k0 r10 = com.expedia.bookings.services.GrowthDecryptIdService.access$getDispatcher$p(r10)     // Catch: java.lang.Exception -> L2a
                com.expedia.bookings.services.GrowthDecryptIdService$decryptTripId$2$response$1 r5 = new com.expedia.bookings.services.GrowthDecryptIdService$decryptTripId$2$response$1     // Catch: java.lang.Exception -> L2a
                com.expedia.bookings.services.GrowthDecryptIdService r7 = com.expedia.bookings.services.GrowthDecryptIdService.this     // Catch: java.lang.Exception -> L2a
                java.lang.String r8 = r9.$tripId     // Catch: java.lang.Exception -> L2a
                r5.<init>(r7, r8, r6)     // Catch: java.lang.Exception -> L2a
                r9.L$0 = r1     // Catch: java.lang.Exception -> L2a
                r9.label = r4     // Catch: java.lang.Exception -> L2a
                java.lang.Object r10 = xv3.C84078i.m264606g(r10, r5, r9)     // Catch: java.lang.Exception -> L2a
                if (r10 != r0) goto L6e
                goto L8f
            L6e:
                com.expedia.bookings.data.DecryptIdResponse r10 = (com.expedia.bookings.data.DecryptIdResponse) r10     // Catch: java.lang.Exception -> L2a
                com.expedia.bookings.platformfeatures.result.EGResult$Success r4 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Exception -> L2a
                r4.<init>(r10)     // Catch: java.lang.Exception -> L2a
                r9.L$0 = r1     // Catch: java.lang.Exception -> L2a
                r9.label = r3     // Catch: java.lang.Exception -> L2a
                java.lang.Object r9 = r1.emit(r4, r9)     // Catch: java.lang.Exception -> L2a
                if (r9 != r0) goto L90
                goto L8f
            L80:
                com.expedia.bookings.platformfeatures.result.EGResult$Error r3 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                r3.<init>(r6, r10)
                r9.L$0 = r6
                r9.label = r2
                java.lang.Object r9 = r1.emit(r3, r9)
                if (r9 != r0) goto L90
            L8f:
                return r0
            L90:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.GrowthDecryptIdService.C125132.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends DecryptIdResponse>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<DecryptIdResponse>>) interfaceC5606j, continuation);
        }
    }

    public GrowthDecryptIdService(@NotNull GrowthDecryptIdApi api, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.api = api;
        this.dispatcher = dispatcher;
    }

    @Override // com.expedia.bookings.services.IGrowthDecryptIdService
    public Object decryptTripId(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<DecryptIdResponse>>> continuation) {
        return C5608k.m25659J(new C125132(str, null));
    }
}
