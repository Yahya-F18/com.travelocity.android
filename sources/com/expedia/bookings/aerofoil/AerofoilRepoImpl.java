package com.expedia.bookings.aerofoil;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.services.repo.EGCacheDataSource;
import com.expedia.bookings.storefront.mojo.SDUIMojoData;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModulesRequest;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AerofoilRepo.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/aerofoil/AerofoilRepoImpl;", "Lcom/expedia/bookings/aerofoil/AerofoilRepo;", "Lcom/expedia/bookings/services/repo/EGCacheDataSource;", "", "cache", "Lcom/expedia/bookings/aerofoil/AerofoilRemoteDataSource;", "remoteDataSource", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "mojoFactory", "<init>", "(Lcom/expedia/bookings/services/repo/EGCacheDataSource;Lcom/expedia/bookings/aerofoil/AerofoilRemoteDataSource;Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;)V", "path", "", ModulesRequest.JSON_PROPERTY_API_LEVEL, "xPageId", "", "fetchPlacement", "(Ljava/lang/String;ILjava/lang/String;)V", "Law3/i;", "Lcom/expedia/bookings/storefront/mojo/SDUIMojoData;", "loadPlacement", "(Ljava/lang/String;)Law3/i;", "Lcom/expedia/bookings/services/repo/EGCacheDataSource;", "Lcom/expedia/bookings/aerofoil/AerofoilRemoteDataSource;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/storefront/mojo/mojofactory/SDUIMojoDataFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AerofoilRepoImpl implements AerofoilRepo {
    public static final int $stable = 8;

    @NotNull
    private final EGCacheDataSource<String, String> cache;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final SDUIMojoDataFactory mojoFactory;

    @NotNull
    private final AerofoilRemoteDataSource remoteDataSource;

    /* compiled from: AerofoilRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.aerofoil.AerofoilRepoImpl$fetchPlacement$1", m123675f = "AerofoilRepo.kt", m123676l = {25, Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.aerofoil.AerofoilRepoImpl$fetchPlacement$1 */
    public static final class C99711 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $apiLevel;
        final /* synthetic */ String $path;
        final /* synthetic */ String $xPageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C99711(String str, int i14, String str2, Continuation<? super C99711> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$apiLevel = i14;
            this.$xPageId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AerofoilRepoImpl.this.new C99711(this.$path, this.$apiLevel, this.$xPageId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
        
            if (r1.save(r3, r7, r6) == r0) goto L29;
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
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L7b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L36
            L1e:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.aerofoil.AerofoilRepoImpl r7 = com.expedia.bookings.aerofoil.AerofoilRepoImpl.this
                com.expedia.bookings.aerofoil.AerofoilRemoteDataSource r7 = com.expedia.bookings.aerofoil.AerofoilRepoImpl.access$getRemoteDataSource$p(r7)
                java.lang.String r1 = r6.$path
                int r4 = r6.$apiLevel
                java.lang.String r5 = r6.$xPageId
                r6.label = r3
                java.lang.Object r7 = r7.fetchRemoteData(r1, r4, r5, r6)
                if (r7 != r0) goto L36
                goto L7a
            L36:
                retrofit2.Response r7 = (retrofit2.Response) r7
                if (r7 == 0) goto L7b
                com.expedia.bookings.aerofoil.AerofoilRepoImpl r1 = com.expedia.bookings.aerofoil.AerofoilRepoImpl.this
                java.lang.String r3 = r6.$path
                java.lang.Object r7 = r7.body()
                com.google.gson.m r7 = (com.google.gson.C19435m) r7
                if (r7 == 0) goto L69
                java.lang.String r4 = "modules"
                com.google.gson.k r7 = r7.m53965D(r4)
                if (r7 == 0) goto L69
                com.google.gson.h r7 = r7.m53955j()
                if (r7 == 0) goto L69
                r4 = 0
                com.google.gson.k r7 = r7.m53953y(r4)
                if (r7 == 0) goto L69
                com.google.gson.m r7 = r7.m53956k()
                if (r7 == 0) goto L69
                java.lang.String r4 = "element"
                com.google.gson.k r7 = r7.m53965D(r4)
                goto L6a
            L69:
                r7 = 0
            L6a:
                java.lang.String r7 = java.lang.String.valueOf(r7)
                com.expedia.bookings.services.repo.EGCacheDataSource r1 = com.expedia.bookings.aerofoil.AerofoilRepoImpl.access$getCache$p(r1)
                r6.label = r2
                java.lang.Object r6 = r1.save(r3, r7, r6)
                if (r6 != r0) goto L7b
            L7a:
                return r0
            L7b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.aerofoil.AerofoilRepoImpl.C99711.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C99711) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AerofoilRepoImpl(@NotNull EGCacheDataSource<String, String> cache, @NotNull AerofoilRemoteDataSource remoteDataSource, @NotNull CoroutineContext coroutineContext, @NotNull SDUIMojoDataFactory mojoFactory) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(mojoFactory, "mojoFactory");
        this.cache = cache;
        this.remoteDataSource = remoteDataSource;
        this.coroutineContext = coroutineContext;
        this.mojoFactory = mojoFactory;
    }

    @Override // com.expedia.bookings.aerofoil.AerofoilRepo
    public void fetchPlacement(@NotNull String path, int apiLevel, @NotNull String xPageId) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(xPageId, "xPageId");
        C84086k.m264625d(C84107p0.m264714a(this.coroutineContext), null, null, new C99711(path, apiLevel, xPageId, null), 3, null);
    }

    @Override // com.expedia.bookings.aerofoil.AerofoilRepo
    @NotNull
    public InterfaceC5604i<SDUIMojoData> loadPlacement(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        final InterfaceC5604i<String> interfaceC5604iLoad = this.cache.load(path);
        return new InterfaceC5604i<SDUIMojoData>() { // from class: com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1$2 */
            public static final class C99702<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ AerofoilRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1$2", m123675f = "AerofoilRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C99702.this.emit(null, this);
                    }
                }

                public C99702(InterfaceC5606j interfaceC5606j, AerofoilRepoImpl aerofoilRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = aerofoilRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1.C99702.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1$2$1 r0 = (com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1.C99702.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1$2$1 r0 = new com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4f
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.$this_unsafeFlow
                        java.lang.String r5 = (java.lang.String) r5
                        if (r5 == 0) goto L45
                        com.expedia.bookings.aerofoil.AerofoilRepoImpl r4 = r4.this$0
                        com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory r4 = com.expedia.bookings.aerofoil.AerofoilRepoImpl.access$getMojoFactory$p(r4)
                        com.expedia.bookings.storefront.mojo.SDUIMojoData r4 = r4.createMojoData(r5)
                        goto L46
                    L45:
                        r4 = 0
                    L46:
                        r0.label = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L4f
                        return r1
                    L4f:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.aerofoil.AerofoilRepoImpl$loadPlacement$$inlined$map$1.C99702.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUIMojoData> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C99702(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
    }
}
