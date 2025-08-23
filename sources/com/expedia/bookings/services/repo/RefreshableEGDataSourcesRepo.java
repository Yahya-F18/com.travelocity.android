package com.expedia.bookings.services.repo;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: RefreshableEGDataSourcesRepo.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0005BI\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/services/repo/RefreshableEGDataSourcesRepo;", "P", "R", "T", "Lcom/expedia/bookings/services/repo/EGDataSourcesRepo;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "offlineDataSource", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "networkDataSource", "Lcom/expedia/bookings/services/repo/EGNetworkDataSource;", "rateLimiter", "Lcom/expedia/bookings/cache/RateLimiter;", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/repo/EGOfflineDataSource;Lcom/expedia/bookings/services/repo/EGNetworkDataSource;Lcom/expedia/bookings/cache/RateLimiter;)V", "refresh", "", Navigation.CAR_SEARCH_PARAMS, "forceFetch", "", "(Ljava/lang/Object;Z)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class RefreshableEGDataSourcesRepo<P, R, T> extends EGDataSourcesRepo<P, R, T> implements RefreshableEGResultRepo<P, R> {

    @NotNull
    private final CoroutineContext coroutineContext;
    private final RateLimiter<P> rateLimiter;

    /* compiled from: RefreshableEGDataSourcesRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo$refresh$1", m123675f = "RefreshableEGDataSourcesRepo.kt", m123676l = {27, 29}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo$refresh$1 */
    public static final class C125781 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceFetch;
        final /* synthetic */ P $params;
        int label;
        final /* synthetic */ RefreshableEGDataSourcesRepo<P, R, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C125781(boolean z14, RefreshableEGDataSourcesRepo<? super P, R, T> refreshableEGDataSourcesRepo, P p14, Continuation<? super C125781> continuation) {
            super(2, continuation);
            this.$forceFetch = z14;
            this.this$0 = refreshableEGDataSourcesRepo;
            this.$params = p14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C125781(this.$forceFetch, this.this$0, this.$params, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        
            if (r1.save(r3, r5, r4) != r0) goto L27;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Exception -> L60
                goto L60
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Exception -> L60
                goto L4d
            L1e:
                kotlin.ResultKt.m122984b(r5)
                boolean r5 = r4.$forceFetch
                if (r5 == 0) goto L32
                com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo<P, R, T> r5 = r4.this$0
                com.expedia.bookings.cache.RateLimiter r5 = com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo.access$getRateLimiter$p(r5)
                if (r5 == 0) goto L32
                P r1 = r4.$params
                r5.reset(r1)
            L32:
                com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo<P, R, T> r5 = r4.this$0
                P r1 = r4.$params
                boolean r5 = r5.shouldFetch(r1)
                if (r5 != 0) goto L40
                boolean r5 = r4.$forceFetch
                if (r5 == 0) goto L60
            L40:
                com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo<P, R, T> r5 = r4.this$0     // Catch: java.lang.Exception -> L60
                P r1 = r4.$params     // Catch: java.lang.Exception -> L60
                r4.label = r3     // Catch: java.lang.Exception -> L60
                java.lang.Object r5 = r5.fetch(r1, r4)     // Catch: java.lang.Exception -> L60
                if (r5 != r0) goto L4d
                goto L5f
            L4d:
                com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo<P, R, T> r1 = r4.this$0     // Catch: java.lang.Exception -> L60
                java.lang.Object r5 = r1.parseResponse(r5)     // Catch: java.lang.Exception -> L60
                com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo<P, R, T> r1 = r4.this$0     // Catch: java.lang.Exception -> L60
                P r3 = r4.$params     // Catch: java.lang.Exception -> L60
                r4.label = r2     // Catch: java.lang.Exception -> L60
                java.lang.Object r4 = r1.save(r3, r5, r4)     // Catch: java.lang.Exception -> L60
                if (r4 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.repo.RefreshableEGDataSourcesRepo.C125781.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C125781) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ RefreshableEGDataSourcesRepo(CoroutineContext coroutineContext, EGOfflineDataSource eGOfflineDataSource, EGNetworkDataSource eGNetworkDataSource, RateLimiter rateLimiter, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, eGOfflineDataSource, eGNetworkDataSource, (i14 & 8) != 0 ? null : rateLimiter);
    }

    @Override // com.expedia.bookings.services.repo.Refreshable
    public void refresh(P params, boolean forceFetch) {
        C84086k.m264625d(C84107p0.m264714a(this.coroutineContext), null, null, new C125781(forceFetch, this, params, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshableEGDataSourcesRepo(@NotNull CoroutineContext coroutineContext, @NotNull EGOfflineDataSource<P, R> offlineDataSource, @NotNull EGNetworkDataSource<P, T> networkDataSource, RateLimiter<P> rateLimiter) {
        super(coroutineContext, offlineDataSource, networkDataSource, rateLimiter);
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.coroutineContext = coroutineContext;
        this.rateLimiter = rateLimiter;
    }
}
