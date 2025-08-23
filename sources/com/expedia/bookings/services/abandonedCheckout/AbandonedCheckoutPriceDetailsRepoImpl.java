package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import com.expedia.bookings.services.repo.GraphDataParser;
import com.expedia.bookings.services.repo.GraphSourceRepo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import ss.AbandonedCheckoutPriceDetailsQuery;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AbandonedCheckoutPriceDetailsRepo.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004BA\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepoImpl;", "Lcom/expedia/bookings/services/repo/GraphSourceRepo;", "", "Lss/a$c;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "offlineDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsDataSource;", "networkDataSource", "Lcom/expedia/bookings/cache/RateLimiter;", "rateLimiter", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/repo/EGOfflineDataSource;Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutPriceDetailsDataSource;Lcom/expedia/bookings/cache/RateLimiter;)V", "id", "", "clearDetailPrice", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isError", "onResponse", "refreshData", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "Lcom/expedia/bookings/cache/RateLimiter;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AbandonedCheckoutPriceDetailsRepoImpl extends GraphSourceRepo<String, AbandonedCheckoutPriceDetailsQuery.Data, AbandonedCheckoutPriceDetailsQuery.Data> implements AbandonedCheckoutPriceDetailsRepo {

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final EGOfflineDataSource<String, AbandonedCheckoutPriceDetailsQuery.Data> offlineDataSource;
    private final RateLimiter<String> rateLimiter;

    /* compiled from: AbandonedCheckoutPriceDetailsRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl", m123675f = "AbandonedCheckoutPriceDetailsRepo.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "clearDetailPrice")
    /* renamed from: com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl$clearDetailPrice$1 */
    public static final class C125241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C125241(Continuation<? super C125241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbandonedCheckoutPriceDetailsRepoImpl.this.clearDetailPrice(null, this);
        }
    }

    /* compiled from: AbandonedCheckoutPriceDetailsRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl$refreshData$1", m123675f = "AbandonedCheckoutPriceDetailsRepo.kt", m123676l = {44, 46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl$refreshData$1 */
    public static final class C125251 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ Function1<Boolean, Unit> $onResponse;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C125251(String str, Function1<? super Boolean, Unit> function1, Continuation<? super C125251> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$onResponse = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbandonedCheckoutPriceDetailsRepoImpl.this.new C125251(this.$id, this.$onResponse, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:7:0x0016, B:24:0x0060, B:27:0x0068, B:29:0x006e, B:33:0x0077, B:11:0x0022, B:19:0x0043, B:16:0x0036), top: B:38:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r0 = r6.L$1
                ss.a$c r0 = (ss.AbandonedCheckoutPriceDetailsQuery.Data) r0
                java.lang.Object r1 = r6.L$0
                ma.e r1 = (ma.C46469e) r1
                kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L81
                goto L5e
            L1a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L22:
                kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L81
                goto L43
            L26:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl r7 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.this
                com.expedia.bookings.cache.RateLimiter r7 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.access$getRateLimiter$p(r7)
                if (r7 == 0) goto L36
                java.lang.String r1 = r6.$id
                r7.reset(r1)
            L36:
                com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl r7 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.this     // Catch: java.lang.Exception -> L81
                java.lang.String r1 = r6.$id     // Catch: java.lang.Exception -> L81
                r6.label = r3     // Catch: java.lang.Exception -> L81
                java.lang.Object r7 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.access$fetch(r7, r1, r6)     // Catch: java.lang.Exception -> L81
                if (r7 != r0) goto L43
                goto L5c
            L43:
                r1 = r7
                ma.e r1 = (ma.C46469e) r1     // Catch: java.lang.Exception -> L81
                com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl r7 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.this     // Catch: java.lang.Exception -> L81
                ss.a$c r7 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.access$parseResponse(r7, r1)     // Catch: java.lang.Exception -> L81
                com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl r4 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.this     // Catch: java.lang.Exception -> L81
                java.lang.String r5 = r6.$id     // Catch: java.lang.Exception -> L81
                r6.L$0 = r1     // Catch: java.lang.Exception -> L81
                r6.L$1 = r7     // Catch: java.lang.Exception -> L81
                r6.label = r2     // Catch: java.lang.Exception -> L81
                java.lang.Object r2 = com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.access$save(r4, r5, r7, r6)     // Catch: java.lang.Exception -> L81
                if (r2 != r0) goto L5d
            L5c:
                return r0
            L5d:
                r0 = r7
            L5e:
                if (r0 == 0) goto L65
                ss.a$a r7 = r0.getAbandonedCheckoutPriceDetails()     // Catch: java.lang.Exception -> L81
                goto L66
            L65:
                r7 = 0
            L66:
                if (r7 == 0) goto L76
                java.util.List<ma.h0> r7 = r1.errors     // Catch: java.lang.Exception -> L81
                java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Exception -> L81
                if (r7 == 0) goto L74
                boolean r7 = r7.isEmpty()     // Catch: java.lang.Exception -> L81
                if (r7 == 0) goto L76
            L74:
                r7 = 0
                goto L77
            L76:
                r7 = r3
            L77:
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = r6.$onResponse     // Catch: java.lang.Exception -> L81
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r7)     // Catch: java.lang.Exception -> L81
                r0.invoke(r7)     // Catch: java.lang.Exception -> L81
                goto L8a
            L81:
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r6 = r6.$onResponse
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                r6.invoke(r7)
            L8a:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.C125251.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C125251) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ AbandonedCheckoutPriceDetailsRepoImpl(CoroutineContext coroutineContext, EGOfflineDataSource eGOfflineDataSource, AbandonedCheckoutPriceDetailsDataSource abandonedCheckoutPriceDetailsDataSource, RateLimiter rateLimiter, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, eGOfflineDataSource, abandonedCheckoutPriceDetailsDataSource, (i14 & 8) != 0 ? null : rateLimiter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbandonedCheckoutPriceDetailsQuery.Data _init_$lambda$0(AbandonedCheckoutPriceDetailsQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static final /* synthetic */ AbandonedCheckoutPriceDetailsQuery.Data access$parseResponse(AbandonedCheckoutPriceDetailsRepoImpl abandonedCheckoutPriceDetailsRepoImpl, C46469e c46469e) {
        return abandonedCheckoutPriceDetailsRepoImpl.parseResponse(c46469e);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clearDetailPrice(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.C125241
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl$clearDetailPrice$1 r0 = (com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.C125241) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl$clearDetailPrice$1 r0 = new com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl$clearDetailPrice$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Exception -> L45
            goto L4f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.services.repo.EGOfflineDataSource<java.lang.String, ss.a$c> r4 = r4.offlineDataSource     // Catch: java.lang.Exception -> L45
            ss.a$c r6 = new ss.a$c     // Catch: java.lang.Exception -> L45
            r2 = 0
            r6.<init>(r2)     // Catch: java.lang.Exception -> L45
            r0.label = r3     // Catch: java.lang.Exception -> L45
            java.lang.Object r4 = r4.save(r5, r6, r0)     // Catch: java.lang.Exception -> L45
            if (r4 != r1) goto L4f
            return r1
        L45:
            r4 = move-exception
            java.lang.String r5 = "Finish your booking clear offline price details data"
            java.lang.String r4 = r4.toString()
            com.expedia.bookings.platformfeatures.Log.m41490e(r5, r4)
        L4f:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepoImpl.clearDetailPrice(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepo
    public void refreshData(@NotNull String id4, @NotNull Function1<? super Boolean, Unit> onResponse) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(onResponse, "onResponse");
        C84086k.m264625d(C84107p0.m264714a(this.coroutineContext), null, null, new C125251(id4, onResponse, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbandonedCheckoutPriceDetailsRepoImpl(@NotNull CoroutineContext coroutineContext, @NotNull EGOfflineDataSource<String, AbandonedCheckoutPriceDetailsQuery.Data> offlineDataSource, @NotNull AbandonedCheckoutPriceDetailsDataSource networkDataSource, RateLimiter<String> rateLimiter) {
        super(coroutineContext, offlineDataSource, networkDataSource, new GraphDataParser() { // from class: com.expedia.bookings.services.abandonedCheckout.a
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return AbandonedCheckoutPriceDetailsRepoImpl._init_$lambda$0((AbandonedCheckoutPriceDetailsQuery.Data) aVar);
            }
        }, rateLimiter);
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.coroutineContext = coroutineContext;
        this.offlineDataSource = offlineDataSource;
        this.rateLimiter = rateLimiter;
    }
}
