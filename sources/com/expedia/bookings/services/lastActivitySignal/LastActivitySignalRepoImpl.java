package com.expedia.bookings.services.lastActivitySignal;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.C46469e;
import ma.Error;
import org.jetbrains.annotations.NotNull;
import p550qs.LatestActivitySignalQuery;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: LastActivitySignalRepo.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u001c\u0010\u0017J\u0017\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u001f\u0010\u0017J\u0017\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepoImpl;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;", "lastActivitySignalDataParser", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSource;", "lastActivitySignalOfflineDataSource", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSource;", "lastActivitySignalRemoteDataSource", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSource;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "localOfflineData", "", "expUserId", "", "shouldFetchData", "(Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;Ljava/lang/String;)Z", "", "fetchAndCacheData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", "load", "(Ljava/lang/String;)Law3/i;", "refreshSignal", "getNewSignalStream", "()Law3/i;", "refreshNewSignal", "offlineDataExpiryTimestamp", "isExpired", "(Ljava/lang/String;)Z", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalOfflineDataSource;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRemoteDataSource;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "", C20312i.a.f69511n, "Ljava/util/List;", "Law3/e0;", "_newSignalFlow", "Law3/e0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LastActivitySignalRepoImpl implements LastActivitySignalRepo {

    @NotNull
    private final InterfaceC5597e0<LastActivitySignalData> _newSignalFlow;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final List<String> keys;

    @NotNull
    private final LastActivitySignalDataParser lastActivitySignalDataParser;

    @NotNull
    private final LastActivitySignalOfflineDataSource lastActivitySignalOfflineDataSource;

    @NotNull
    private final LastActivitySignalRemoteDataSource lastActivitySignalRemoteDataSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: LastActivitySignalRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl", m123675f = "LastActivitySignalRepo.kt", m123676l = {104, 113}, m123677m = "fetchAndCacheData")
    /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$fetchAndCacheData$1 */
    public static final class C125591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C125591(Continuation<? super C125591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LastActivitySignalRepoImpl.this.fetchAndCacheData(null, this);
        }
    }

    /* compiled from: LastActivitySignalRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$refreshNewSignal$2", m123675f = "LastActivitySignalRepo.kt", m123676l = {67}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$refreshNewSignal$2 */
    public static final class C125602 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $expUserId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125602(String str, Continuation<? super C125602> continuation) {
            super(2, continuation);
            this.$expUserId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LastActivitySignalRepoImpl.this.new C125602(this.$expUserId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LastActivitySignalDataModel lastActivitySignalDataModel;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LastActivitySignalRemoteDataSource lastActivitySignalRemoteDataSource = LastActivitySignalRepoImpl.this.lastActivitySignalRemoteDataSource;
                this.label = 1;
                obj = lastActivitySignalRemoteDataSource.fetchNewSignal(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C46469e c46469e = (C46469e) obj;
            LatestActivitySignalQuery.Data data = (LatestActivitySignalQuery.Data) c46469e.data;
            if (data != null) {
                LastActivitySignalDataModel newSignal = LastActivitySignalRepoImpl.this.lastActivitySignalDataParser.parseNewSignal(data);
                lastActivitySignalDataModel = new LastActivitySignalDataModel(this.$expUserId, newSignal.getSignal(), newSignal.getExpiryTimestamp());
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("response.data", "response.data from query is null");
                Ref.IntRef intRef = new Ref.IntRef();
                List<Error> list = c46469e.errors;
                if (list != null) {
                    for (Error error : list) {
                        int i15 = intRef.f160326d;
                        intRef.f160326d = i15 + 1;
                        linkedHashMap.put("error-" + i15, error.getMessage());
                    }
                }
                SystemEventLogger.DefaultImpls.log$default(LastActivitySignalRepoImpl.this.systemEventLogger, new NullLastActivitySignalEvent(), linkedHashMap, null, 4, null);
                lastActivitySignalDataModel = null;
            }
            LastActivitySignalRepoImpl.this._newSignalFlow.setValue(lastActivitySignalDataModel);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C125602) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LastActivitySignalRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Result;", "", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$refreshSignal$2", m123675f = "LastActivitySignalRepo.kt", m123676l = {53, 55}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$refreshSignal$2 */
    public static final class C125612 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ String $expUserId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125612(String str, Continuation<? super C125612> continuation) {
            super(2, continuation);
            this.$expUserId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125612 c125612 = LastActivitySignalRepoImpl.this.new C125612(this.$expUserId, continuation);
            c125612.L$0 = obj;
            return c125612;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
        
            if (r3.fetchAndCacheData(r1, r7) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L6c
                goto L65
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.L$1
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r3 = r7.L$0
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl r3 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl) r3
                kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L6c
                goto L4f
            L26:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.L$0
                xv3.o0 r8 = (xv3.InterfaceC84103o0) r8
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl r8 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.this
                java.lang.String r1 = r7.$expUserId
                kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L6c
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSource r4 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.access$getLastActivitySignalOfflineDataSource$p(r8)     // Catch: java.lang.Throwable -> L6c
                java.util.List r5 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.access$getKeys$p(r8)     // Catch: java.lang.Throwable -> L6c
                aw3.i r4 = r4.load(r5)     // Catch: java.lang.Throwable -> L6c
                r7.L$0 = r8     // Catch: java.lang.Throwable -> L6c
                r7.L$1 = r1     // Catch: java.lang.Throwable -> L6c
                r7.label = r3     // Catch: java.lang.Throwable -> L6c
                java.lang.Object r3 = aw3.C5608k.m25655F(r4, r7)     // Catch: java.lang.Throwable -> L6c
                if (r3 != r0) goto L4c
                goto L64
            L4c:
                r6 = r3
                r3 = r8
                r8 = r6
            L4f:
                com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel r8 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel) r8     // Catch: java.lang.Throwable -> L6c
                boolean r8 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.access$shouldFetchData(r3, r8, r1)     // Catch: java.lang.Throwable -> L6c
                if (r8 == 0) goto L65
                r8 = 0
                r7.L$0 = r8     // Catch: java.lang.Throwable -> L6c
                r7.L$1 = r8     // Catch: java.lang.Throwable -> L6c
                r7.label = r2     // Catch: java.lang.Throwable -> L6c
                java.lang.Object r7 = com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.access$fetchAndCacheData(r3, r1, r7)     // Catch: java.lang.Throwable -> L6c
                if (r7 != r0) goto L65
            L64:
                return r0
            L65:
                kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L6c
                java.lang.Object r7 = kotlin.Result.m122974b(r7)     // Catch: java.lang.Throwable -> L6c
                goto L77
            L6c:
                r7 = move-exception
                kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
                java.lang.Object r7 = kotlin.ResultKt.m122983a(r7)
                java.lang.Object r7 = kotlin.Result.m122974b(r7)
            L77:
                kotlin.Result r7 = kotlin.Result.m122973a(r7)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.C125612.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<Unit>> continuation) {
            return ((C125612) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LastActivitySignalRepoImpl(@NotNull CoroutineContext coroutineContext, @NotNull LastActivitySignalDataParser lastActivitySignalDataParser, @NotNull LastActivitySignalOfflineDataSource lastActivitySignalOfflineDataSource, @NotNull LastActivitySignalRemoteDataSource lastActivitySignalRemoteDataSource, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(lastActivitySignalDataParser, "lastActivitySignalDataParser");
        Intrinsics.checkNotNullParameter(lastActivitySignalOfflineDataSource, "lastActivitySignalOfflineDataSource");
        Intrinsics.checkNotNullParameter(lastActivitySignalRemoteDataSource, "lastActivitySignalRemoteDataSource");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.coroutineContext = coroutineContext;
        this.lastActivitySignalDataParser = lastActivitySignalDataParser;
        this.lastActivitySignalOfflineDataSource = lastActivitySignalOfflineDataSource;
        this.lastActivitySignalRemoteDataSource = lastActivitySignalRemoteDataSource;
        this.systemEventLogger = systemEventLogger;
        this.keys = C41063f.m123530q(LastActivitySignalDataKt.LAST_ACTIVITY_SIGNAL_KEY, LastActivitySignalDataKt.LAST_ACTIVITY_EPOCH_MILLISECONDS_KEY, LastActivitySignalDataKt.EXPEDIA_USER_ID_KEY);
        this._newSignalFlow = C5629u0.m25784a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (r6.save(r5, r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchAndCacheData(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.C125591
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$fetchAndCacheData$1 r0 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.C125591) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$fetchAndCacheData$1 r0 = new com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$fetchAndCacheData$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r7)
            goto L84
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.L$1
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl r5 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl) r5
            kotlin.ResultKt.m122984b(r7)
            goto L55
        L41:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRemoteDataSource r7 = r5.lastActivitySignalRemoteDataSource
            kotlin.Unit r2 = kotlin.Unit.f159932a
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r7.fetch(r2, r0)
            if (r7 != r1) goto L55
            goto L83
        L55:
            ma.e r7 = (ma.C46469e) r7
            D extends ma.u0$a r7 = r7.data
            qs.a$b r7 = (p550qs.LatestActivitySignalQuery.Data) r7
            if (r7 == 0) goto L87
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParser r2 = r5.lastActivitySignalDataParser
            java.lang.Object r7 = r2.parse(r7)
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel r7 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel) r7
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel r2 = new com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel
            java.lang.String r4 = r7.getSignal()
            java.lang.String r7 = r7.getExpiryTimestamp()
            r2.<init>(r6, r4, r7)
            com.expedia.bookings.services.lastActivitySignal.LastActivitySignalOfflineDataSource r6 = r5.lastActivitySignalOfflineDataSource
            java.util.List<java.lang.String> r5 = r5.keys
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r5 = r6.save(r5, r2, r0)
            if (r5 != r1) goto L84
        L83:
            return r1
        L84:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L87:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl.fetchAndCacheData(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldFetchData(LastActivitySignalDataModel localOfflineData, String expUserId) {
        return localOfflineData == null || Intrinsics.m123810e(localOfflineData.getSignal(), "COLD") || !Intrinsics.m123810e(localOfflineData.getExpediaUserId(), expUserId) || isExpired(localOfflineData.getExpiryTimestamp());
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo
    @NotNull
    public InterfaceC5604i<LastActivitySignalData> getNewSignalStream() {
        return C5608k.m25678b(this._newSignalFlow);
    }

    public final boolean isExpired(String offlineDataExpiryTimestamp) {
        if (Intrinsics.m123810e(offlineDataExpiryTimestamp, "null") || offlineDataExpiryTimestamp == null || StringsKt.m130339n0(offlineDataExpiryTimestamp)) {
            return true;
        }
        return Instant.ofEpochMilli(Long.parseLong(offlineDataExpiryTimestamp)).isBefore(Instant.now());
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo
    @NotNull
    public InterfaceC5604i<LastActivitySignalData> load(@NotNull final String expUserId) {
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        final InterfaceC5604i<LastActivitySignalDataModel> interfaceC5604iLoad = this.lastActivitySignalOfflineDataSource.load(this.keys);
        return new InterfaceC5604i<LastActivitySignalDataModel>() { // from class: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1$2 */
            public static final class C125582<T> implements InterfaceC5606j {
                final /* synthetic */ String $expUserId$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1$2", m123675f = "LastActivitySignalRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C125582.this.emit(null, this);
                    }
                }

                public C125582(InterfaceC5606j interfaceC5606j, String str) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.$expUserId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1.C125582.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1$2$1 r0 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1.C125582.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1$2$1 r0 = new com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L54
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel r6 = (com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataModel) r6
                        r2 = 0
                        if (r6 == 0) goto L40
                        java.lang.String r4 = r6.getExpediaUserId()
                        goto L41
                    L40:
                        r4 = r2
                    L41:
                        java.lang.String r5 = r5.$expUserId$inlined
                        boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
                        if (r5 == 0) goto L4a
                        goto L4b
                    L4a:
                        r6 = r2
                    L4b:
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r6, r0)
                        if (r5 != r1) goto L54
                        return r1
                    L54:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepoImpl$load$$inlined$map$1.C125582.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super LastActivitySignalDataModel> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C125582(interfaceC5606j, expUserId), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo
    public Object refreshNewSignal(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.coroutineContext, new C125602(str, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalRepo
    public Object refreshSignal(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.coroutineContext, new C125612(str, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }
}
