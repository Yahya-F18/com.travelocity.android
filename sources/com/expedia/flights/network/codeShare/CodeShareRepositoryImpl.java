package com.expedia.flights.network.codeShare;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource;
import com.expedia.flights.network.codeShare.dataSource.CodeShareNetworkDataSource;
import com.google.android.gms.maps.model.PinConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import to.AndroidFlightsSearchCodeShareResultsQuery;
import uz2.AbstractC76863d;

/* compiled from: CodeShareRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/network/codeShare/CodeShareRepositoryImpl;", "Lcom/expedia/flights/network/codeShare/CodeShareRepository;", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSource;", "codeShareNetworkDataSource", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSource;", "codeShareCacheDataSource", "<init>", "(Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSource;Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSource;)V", "Lto/a;", "query", "", "pageHeaderValue", "Law3/i;", "Luz2/d;", "Lto/a$b;", "getCodeShareFlightsData", "(Lto/a;Ljava/lang/String;)Law3/i;", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareNetworkDataSource;", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CodeShareRepositoryImpl implements CodeShareRepository {
    public static final int $stable = 0;

    @NotNull
    private final CodeShareCacheDataSource codeShareCacheDataSource;

    @NotNull
    private final CodeShareNetworkDataSource codeShareNetworkDataSource;

    /* compiled from: CodeShareRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lto/a$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.network.codeShare.CodeShareRepositoryImpl$getCodeShareFlightsData$1", m123675f = "CodeShareRepositoryImpl.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP, 31}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.network.codeShare.CodeShareRepositoryImpl$getCodeShareFlightsData$1 */
    public static final class C145711 extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends AndroidFlightsSearchCodeShareResultsQuery.Data>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cacheKey;
        final /* synthetic */ String $pageHeaderValue;
        final /* synthetic */ AndroidFlightsSearchCodeShareResultsQuery $query;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C145711(String str, AndroidFlightsSearchCodeShareResultsQuery androidFlightsSearchCodeShareResultsQuery, String str2, Continuation<? super C145711> continuation) {
            super(2, continuation);
            this.$cacheKey = str;
            this.$query = androidFlightsSearchCodeShareResultsQuery;
            this.$pageHeaderValue = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C145711 c145711 = CodeShareRepositoryImpl.this.new C145711(this.$cacheKey, this.$query, this.$pageHeaderValue, continuation);
            c145711.L$0 = obj;
            return c145711;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C145711) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
        
            if (r7 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        
            if (r1.emit(r7, r6) != r0) goto L21;
         */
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
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L6e
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r7)
                goto L51
            L22:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                com.expedia.flights.network.codeShare.CodeShareRepositoryImpl r7 = com.expedia.flights.network.codeShare.CodeShareRepositoryImpl.this
                com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource r7 = com.expedia.flights.network.codeShare.CodeShareRepositoryImpl.access$getCodeShareCacheDataSource$p(r7)
                java.lang.String r4 = r6.$cacheKey
                uz2.d r7 = r7.getFromCache(r4)
                if (r7 != 0) goto L62
                com.expedia.flights.network.codeShare.CodeShareRepositoryImpl r7 = com.expedia.flights.network.codeShare.CodeShareRepositoryImpl.this
                com.expedia.flights.network.codeShare.dataSource.CodeShareNetworkDataSource r7 = com.expedia.flights.network.codeShare.CodeShareRepositoryImpl.access$getCodeShareNetworkDataSource$p(r7)
                to.a r4 = r6.$query
                java.lang.String r5 = r6.$pageHeaderValue
                aw3.i r7 = r7.fetchCodeShareFlights(r4, r5)
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = aw3.C5608k.m25653D(r7, r6)
                if (r7 != r0) goto L51
                goto L6d
            L51:
                com.expedia.flights.network.codeShare.CodeShareRepositoryImpl r3 = com.expedia.flights.network.codeShare.CodeShareRepositoryImpl.this
                java.lang.String r4 = r6.$cacheKey
                uz2.d r7 = (uz2.AbstractC76863d) r7
                boolean r5 = r7 instanceof uz2.AbstractC76863d.Success
                if (r5 == 0) goto L62
                com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource r3 = com.expedia.flights.network.codeShare.CodeShareRepositoryImpl.access$getCodeShareCacheDataSource$p(r3)
                r3.saveToCache(r4, r7)
            L62:
                r3 = 0
                r6.L$0 = r3
                r6.label = r2
                java.lang.Object r6 = r1.emit(r7, r6)
                if (r6 != r0) goto L6e
            L6d:
                return r0
            L6e:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.network.codeShare.CodeShareRepositoryImpl.C145711.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AndroidFlightsSearchCodeShareResultsQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    public CodeShareRepositoryImpl(@NotNull CodeShareNetworkDataSource codeShareNetworkDataSource, @NotNull CodeShareCacheDataSource codeShareCacheDataSource) {
        Intrinsics.checkNotNullParameter(codeShareNetworkDataSource, "codeShareNetworkDataSource");
        Intrinsics.checkNotNullParameter(codeShareCacheDataSource, "codeShareCacheDataSource");
        this.codeShareNetworkDataSource = codeShareNetworkDataSource;
        this.codeShareCacheDataSource = codeShareCacheDataSource;
    }

    @Override // com.expedia.flights.network.codeShare.CodeShareRepository
    @NotNull
    public InterfaceC5604i<AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data>> getCodeShareFlightsData(@NotNull AndroidFlightsSearchCodeShareResultsQuery query, @NotNull String pageHeaderValue) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        return C5608k.m25659J(new C145711(this.codeShareCacheDataSource.generateCacheKey(query, pageHeaderValue), query, pageHeaderValue, null));
    }
}
