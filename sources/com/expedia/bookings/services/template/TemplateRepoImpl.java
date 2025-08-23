package com.expedia.bookings.services.template;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: TemplateRepo.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJP\u0010&\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00130\u001e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\b&\u0010'J*\u0010(\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0096@¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R&\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/services/template/TemplateRepoImpl;", "Lcom/expedia/bookings/services/template/TemplateRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/template/TemplateOfflineDataSource;", "offlineDataSource", "Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;", "remoteDataSource", "Lcom/expedia/bookings/cache/RateLimiter;", "Lkotlin/Pair;", "", "rateLimiter", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/template/TemplateOfflineDataSource;Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;Lcom/expedia/bookings/cache/RateLimiter;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "uri", "destination", "expUserId", "", "isOffline", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/template/Template;", "load", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Law3/i;", "templateId", "forceFetch", "loadExternal", "(Ljava/lang/String;Ljava/lang/String;Z)Law3/i;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "template", "shouldRefresh", "Lkotlin/Function0;", "", "onSuccess", "refreshExternal", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "fetch", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/services/template/TemplateOfflineDataSource;", "Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;", "Lcom/expedia/bookings/cache/RateLimiter;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TemplateRepoImpl implements TemplateRepo {

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final TemplateOfflineDataSource offlineDataSource;

    @NotNull
    private final RateLimiter<Pair<String, String>> rateLimiter;

    @NotNull
    private final TemplateRemoteDataSource remoteDataSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: TemplateRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl", m123675f = "TemplateRepo.kt", m123676l = {193, 194}, m123677m = "fetch")
    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$fetch$1 */
    public static final class C125911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C125911(Continuation<? super C125911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TemplateRepoImpl.this.fetch(null, null, null, this);
        }
    }

    /* compiled from: TemplateRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/template/Template;", "Lkotlin/internal/Exact;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl$load$1", m123675f = "TemplateRepo.kt", m123676l = {53, 56, 59, 60, Constants.MERCH_WEB_VIEW_REQUEST_CODE, TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$load$1 */
    public static final class C125921 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends Template>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $destination;
        final /* synthetic */ String $expUserId;
        final /* synthetic */ boolean $isOffline;
        final /* synthetic */ String $uri;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125921(String str, String str2, String str3, boolean z14, Continuation<? super C125921> continuation) {
            super(2, continuation);
            this.$uri = str;
            this.$destination = str2;
            this.$expUserId = str3;
            this.$isOffline = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125921 c125921 = TemplateRepoImpl.this.new C125921(this.$uri, this.$destination, this.$expUserId, this.$isOffline, continuation);
            c125921.L$0 = obj;
            return c125921;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<Template>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C125921) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00f5, code lost:
        
            if (aw3.C5608k.m25712y(r1, r5, r9) == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0115, code lost:
        
            if (r1.emit(r11, r11) != r0) goto L42;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00a7 A[PHI: r1 r12
  0x00a7: PHI (r1v12 aw3.j) = (r1v9 aw3.j), (r1v14 aw3.j) binds: [B:25:0x00a3, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r12v12 java.lang.Object) = (r12v11 java.lang.Object), (r12v0 java.lang.Object) binds: [B:25:0x00a3, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0100  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.template.TemplateRepoImpl.C125921.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends Template>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<Template>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: TemplateRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u00030\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/template/Template;", "Lkotlin/internal/Exact;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl$load$2", m123675f = "TemplateRepo.kt", m123676l = {88}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$load$2 */
    public static final class C125932 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends Template>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $destination;
        final /* synthetic */ String $expUserId;
        final /* synthetic */ String $uri;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125932(String str, String str2, String str3, Continuation<? super C125932> continuation) {
            super(3, continuation);
            this.$uri = str;
            this.$expUserId = str2;
            this.$destination = str3;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<Template>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C125932 c125932 = TemplateRepoImpl.this.new C125932(this.$uri, this.$expUserId, this.$destination, continuation);
            c125932.L$0 = interfaceC5606j;
            c125932.L$1 = th4;
            return c125932.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                final Throwable th4 = (Throwable) this.L$1;
                TemplateRepoImpl.this.rateLimiter.reset(TuplesKt.m122991a(this.$uri, this.$expUserId));
                final InterfaceC5604i<Template> interfaceC5604iLoadTemplate = TemplateRepoImpl.this.offlineDataSource.loadTemplate(this.$uri, this.$destination, this.$expUserId);
                InterfaceC5604i<EGResult.Error<? extends Template>> interfaceC5604i = new InterfaceC5604i<EGResult.Error<? extends Template>>() { // from class: com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1$2 */
                    public static final class C125872<T> implements InterfaceC5606j {
                        final /* synthetic */ Throwable $t$inlined;
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1$2", m123675f = "TemplateRepo.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                return C125872.this.emit(null, this);
                            }
                        }

                        public C125872(InterfaceC5606j interfaceC5606j, Throwable th4) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.$t$inlined = th4;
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
                                boolean r0 = r6 instanceof com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1.C125872.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1.C125872.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L48
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r6 = r4.$this_unsafeFlow
                                com.expedia.bookings.data.template.Template r5 = (com.expedia.bookings.data.template.Template) r5
                                com.expedia.bookings.platformfeatures.result.EGResult$Error r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                                java.lang.Throwable r4 = r4.$t$inlined
                                r2.<init>(r5, r4)
                                r0.label = r3
                                java.lang.Object r4 = r6.emit(r2, r0)
                                if (r4 != r1) goto L48
                                return r1
                            L48:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.template.TemplateRepoImpl$load$2$invokeSuspend$$inlined$map$1.C125872.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super EGResult.Error<? extends Template>> interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoadTemplate.collect(new C125872(interfaceC5606j2, th4), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                this.L$0 = null;
                this.label = 1;
                if (C5608k.m25712y(interfaceC5606j, interfaceC5604i, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends Template>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<Template>>) interfaceC5606j, th4, continuation);
        }
    }

    /* compiled from: TemplateRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/template/Template;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$1", m123675f = "TemplateRepo.kt", m123676l = {106, 108, 109, 112, 119, 134}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$1 */
    public static final class C125941 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends Template>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $expUserId;
        final /* synthetic */ boolean $forceFetch;
        final /* synthetic */ String $templateId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125941(String str, String str2, boolean z14, Continuation<? super C125941> continuation) {
            super(2, continuation);
            this.$templateId = str;
            this.$expUserId = str2;
            this.$forceFetch = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125941 c125941 = TemplateRepoImpl.this.new C125941(this.$templateId, this.$expUserId, this.$forceFetch, continuation);
            c125941.L$0 = obj;
            return c125941;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<Template>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C125941) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00a2, code lost:
        
            if (aw3.C5608k.m25712y(r0, r3, r16) == r6) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0122, code lost:
        
            if (aw3.C5608k.m25712y(r9, r10, r16) != r6) goto L42;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00b8 A[PHI: r0
  0x00b8: PHI (r0v7 aw3.j) = (r0v3 aw3.j), (r0v9 aw3.j) binds: [B:25:0x00b4, B:10:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0031 A[PHI: r0 r1
  0x0031: PHI (r0v10 aw3.j) = (r0v7 aw3.j), (r0v18 aw3.j) binds: [B:28:0x00c9, B:8:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x0031: PHI (r1v13 java.lang.Object) = (r1v12 java.lang.Object), (r1v16 java.lang.Object) binds: [B:28:0x00c9, B:8:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.template.TemplateRepoImpl.C125941.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends Template>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<Template>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: TemplateRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/template/Template;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2", m123675f = "TemplateRepo.kt", m123676l = {147}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2 */
    public static final class C125952 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends Template>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $expUserId;
        final /* synthetic */ String $templateId;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C125952(String str, String str2, Continuation<? super C125952> continuation) {
            super(3, continuation);
            this.$templateId = str;
            this.$expUserId = str2;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<Template>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C125952 c125952 = TemplateRepoImpl.this.new C125952(this.$templateId, this.$expUserId, continuation);
            c125952.L$0 = interfaceC5606j;
            c125952.L$1 = th4;
            return c125952.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                final Throwable th4 = (Throwable) this.L$1;
                TemplateRepoImpl.this.rateLimiter.reset(TuplesKt.m122991a(this.$templateId, this.$expUserId));
                final InterfaceC5604i<Template> interfaceC5604iLoadTemplate = TemplateRepoImpl.this.offlineDataSource.loadTemplate(this.$templateId, "", this.$expUserId);
                InterfaceC5604i<EGResult.Error<? extends Template>> interfaceC5604i = new InterfaceC5604i<EGResult.Error<? extends Template>>() { // from class: com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1$2 */
                    public static final class C125902<T> implements InterfaceC5606j {
                        final /* synthetic */ Throwable $t$inlined;
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1$2", m123675f = "TemplateRepo.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                return C125902.this.emit(null, this);
                            }
                        }

                        public C125902(InterfaceC5606j interfaceC5606j, Throwable th4) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.$t$inlined = th4;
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
                                boolean r0 = r6 instanceof com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1.C125902.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1.C125902.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L48
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r6 = r4.$this_unsafeFlow
                                com.expedia.bookings.data.template.Template r5 = (com.expedia.bookings.data.template.Template) r5
                                com.expedia.bookings.platformfeatures.result.EGResult$Error r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                                java.lang.Throwable r4 = r4.$t$inlined
                                r2.<init>(r5, r4)
                                r0.label = r3
                                java.lang.Object r4 = r6.emit(r2, r0)
                                if (r4 != r1) goto L48
                                return r1
                            L48:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.template.TemplateRepoImpl$loadExternal$2$invokeSuspend$$inlined$map$1.C125902.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j<? super EGResult.Error<? extends Template>> interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoadTemplate.collect(new C125902(interfaceC5606j2, th4), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                this.L$0 = null;
                this.label = 1;
                if (C5608k.m25712y(interfaceC5606j, interfaceC5604i, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends Template>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<Template>>) interfaceC5606j, th4, continuation);
        }
    }

    /* compiled from: TemplateRepo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.template.TemplateRepoImpl$refreshExternal$1", m123675f = "TemplateRepo.kt", m123676l = {166, 169}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.template.TemplateRepoImpl$refreshExternal$1 */
    public static final class C125961 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $expUserId;
        final /* synthetic */ Function0<Unit> $onSuccess;
        final /* synthetic */ Function1<Template, Boolean> $shouldRefresh;
        final /* synthetic */ String $templateId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C125961(String str, Function1<? super Template, Boolean> function1, String str2, Function0<Unit> function0, Continuation<? super C125961> continuation) {
            super(2, continuation);
            this.$templateId = str;
            this.$shouldRefresh = function1;
            this.$expUserId = str2;
            this.$onSuccess = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TemplateRepoImpl.this.new C125961(this.$templateId, this.$shouldRefresh, this.$expUserId, this.$onSuccess, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
        
            if (r3.saveTemplate(r4, "", r6, r7, r8) == r0) goto L27;
         */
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L13
                r8 = r9
                goto L6c
            L13:
                r0 = move-exception
                r10 = r0
                r8 = r9
                goto L78
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1f:
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L13
                goto L37
            L23:
                kotlin.ResultKt.m122984b(r10)
                com.expedia.bookings.services.template.TemplateRepoImpl r10 = com.expedia.bookings.services.template.TemplateRepoImpl.this     // Catch: java.lang.Exception -> L75
                com.expedia.bookings.services.template.TemplateRemoteDataSource r10 = com.expedia.bookings.services.template.TemplateRepoImpl.access$getRemoteDataSource$p(r10)     // Catch: java.lang.Exception -> L75
                java.lang.String r1 = r9.$templateId     // Catch: java.lang.Exception -> L75
                r9.label = r3     // Catch: java.lang.Exception -> L75
                java.lang.Object r10 = r10.fetchExternalTemplate(r1, r9)     // Catch: java.lang.Exception -> L75
                if (r10 != r0) goto L37
                goto L6b
            L37:
                retrofit2.Response r10 = (retrofit2.Response) r10     // Catch: java.lang.Exception -> L75
                java.lang.Object r1 = r10.body()     // Catch: java.lang.Exception -> L75
                r7 = r1
                com.expedia.bookings.data.template.Template r7 = (com.expedia.bookings.data.template.Template) r7     // Catch: java.lang.Exception -> L75
                boolean r10 = r10.isSuccessful()     // Catch: java.lang.Exception -> L75
                if (r10 == 0) goto La7
                if (r7 == 0) goto La7
                kotlin.jvm.functions.Function1<com.expedia.bookings.data.template.Template, java.lang.Boolean> r10 = r9.$shouldRefresh     // Catch: java.lang.Exception -> L75
                java.lang.Object r10 = r10.invoke(r7)     // Catch: java.lang.Exception -> L75
                java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Exception -> L75
                boolean r10 = r10.booleanValue()     // Catch: java.lang.Exception -> L75
                if (r10 == 0) goto La7
                com.expedia.bookings.services.template.TemplateRepoImpl r10 = com.expedia.bookings.services.template.TemplateRepoImpl.this     // Catch: java.lang.Exception -> L75
                com.expedia.bookings.services.template.TemplateOfflineDataSource r3 = com.expedia.bookings.services.template.TemplateRepoImpl.access$getOfflineDataSource$p(r10)     // Catch: java.lang.Exception -> L75
                java.lang.String r4 = r9.$templateId     // Catch: java.lang.Exception -> L75
                java.lang.String r5 = ""
                java.lang.String r6 = r9.$expUserId     // Catch: java.lang.Exception -> L75
                r9.label = r2     // Catch: java.lang.Exception -> L75
                r8 = r9
                java.lang.Object r9 = r3.saveTemplate(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L72
                if (r9 != r0) goto L6c
            L6b:
                return r0
            L6c:
                kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r8.$onSuccess     // Catch: java.lang.Exception -> L72
                r9.invoke()     // Catch: java.lang.Exception -> L72
                goto La7
            L72:
                r0 = move-exception
            L73:
                r10 = r0
                goto L78
            L75:
                r0 = move-exception
                r8 = r9
                goto L73
            L78:
                java.lang.String r9 = "Error refreshing template"
                com.expedia.bookings.platformfeatures.Log.m41489e(r9)
                com.expedia.bookings.services.template.TemplateRepoImpl r9 = com.expedia.bookings.services.template.TemplateRepoImpl.this
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger r0 = com.expedia.bookings.services.template.TemplateRepoImpl.access$getSystemEventLogger$p(r9)
                com.expedia.bookings.services.template.TemplateRefreshFailure r1 = com.expedia.bookings.services.template.TemplateRefreshFailure.INSTANCE
                java.lang.String r9 = "stackTrace"
                java.lang.String r10 = au3.C5427b.m25158c(r10)
                kotlin.Pair r9 = kotlin.TuplesKt.m122991a(r9, r10)
                java.lang.String r10 = "templateId"
                java.lang.String r2 = r8.$templateId
                kotlin.Pair r10 = kotlin.TuplesKt.m122991a(r10, r2)
                kotlin.Pair[] r9 = new kotlin.Pair[]{r9, r10}
                java.util.Map r2 = kotlin.collections.C41077t.m123594n(r9)
                r4 = 4
                r5 = 0
                r3 = 0
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger.DefaultImpls.log$default(r0, r1, r2, r3, r4, r5)
            La7:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.template.TemplateRepoImpl.C125961.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C125961) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TemplateRepoImpl(@NotNull CoroutineContext coroutineContext, @NotNull TemplateOfflineDataSource offlineDataSource, @NotNull TemplateRemoteDataSource remoteDataSource, @NotNull RateLimiter<Pair<String, String>> rateLimiter, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.coroutineContext = coroutineContext;
        this.offlineDataSource = offlineDataSource;
        this.remoteDataSource = remoteDataSource;
        this.rateLimiter = rateLimiter;
        this.systemEventLogger = systemEventLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.expedia.bookings.services.template.TemplateRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetch(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.data.template.Template> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.expedia.bookings.services.template.TemplateRepoImpl.C125911
            if (r0 == 0) goto L14
            r0 = r11
            com.expedia.bookings.services.template.TemplateRepoImpl$fetch$1 r0 = (com.expedia.bookings.services.template.TemplateRepoImpl.C125911) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.expedia.bookings.services.template.TemplateRepoImpl$fetch$1 r0 = new com.expedia.bookings.services.template.TemplateRepoImpl$fetch$1
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L5a
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r7 = r6.L$0
            com.expedia.bookings.data.template.Template r7 = (com.expedia.bookings.data.template.Template) r7
            kotlin.ResultKt.m122984b(r11)
            return r7
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r7 = r6.L$4
            com.expedia.bookings.data.template.Template r7 = (com.expedia.bookings.data.template.Template) r7
            java.lang.Object r8 = r6.L$3
            r10 = r8
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r8 = r6.L$2
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r6.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r1 = r6.L$0
            com.expedia.bookings.services.template.TemplateRepoImpl r1 = (com.expedia.bookings.services.template.TemplateRepoImpl) r1
            kotlin.ResultKt.m122984b(r11)
            r3 = r11
            r11 = r7
            r7 = r1
            r1 = r3
        L57:
            r3 = r9
            r4 = r10
            goto L88
        L5a:
            kotlin.ResultKt.m122984b(r11)
            com.expedia.bookings.services.template.TemplateOfflineDataSource r11 = r7.offlineDataSource
            com.expedia.bookings.data.template.Template r11 = r11.fetchTemplate(r8, r9, r10)
            com.expedia.bookings.cache.RateLimiter<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r7.rateLimiter
            kotlin.Pair r4 = kotlin.TuplesKt.m122991a(r8, r10)
            boolean r1 = r1.shouldFetch(r4)
            if (r1 != 0) goto L73
            if (r11 != 0) goto L72
            goto L73
        L72:
            return r11
        L73:
            com.expedia.bookings.services.template.TemplateRemoteDataSource r1 = r7.remoteDataSource
            r6.L$0 = r7
            r6.L$1 = r8
            r6.L$2 = r9
            r6.L$3 = r10
            r6.L$4 = r11
            r6.label = r3
            java.lang.Object r1 = r1.fetchTemplate(r8, r9, r6)
            if (r1 != r0) goto L57
            goto La9
        L88:
            retrofit2.Response r1 = (retrofit2.Response) r1
            java.lang.Object r9 = r1.body()
            r5 = r9
            com.expedia.bookings.data.template.Template r5 = (com.expedia.bookings.data.template.Template) r5
            if (r5 == 0) goto Lab
            com.expedia.bookings.services.template.TemplateOfflineDataSource r1 = r7.offlineDataSource
            r6.L$0 = r5
            r7 = 0
            r6.L$1 = r7
            r6.L$2 = r7
            r6.L$3 = r7
            r6.L$4 = r7
            r6.label = r2
            r2 = r8
            java.lang.Object r7 = r1.saveTemplate(r2, r3, r4, r5, r6)
            if (r7 != r0) goto Laa
        La9:
            return r0
        Laa:
            return r5
        Lab:
            r2 = r8
            com.expedia.bookings.cache.RateLimiter<kotlin.Pair<java.lang.String, java.lang.String>> r7 = r7.rateLimiter
            kotlin.Pair r8 = kotlin.TuplesKt.m122991a(r2, r4)
            r7.reset(r8)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.template.TemplateRepoImpl.fetch(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.services.template.TemplateRepo
    @NotNull
    public InterfaceC5604i<EGResult<Template>> load(@NotNull String uri, @NotNull String destination, @NotNull String expUserId, boolean isOffline) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        return C5608k.m25663N(C5608k.m25688g(C5608k.m25707t(C5608k.m25659J(new C125921(uri, destination, expUserId, isOffline, null))), new C125932(uri, expUserId, destination, null)), this.coroutineContext);
    }

    @Override // com.expedia.bookings.services.template.TemplateRepo
    @NotNull
    public InterfaceC5604i<EGResult<Template>> loadExternal(@NotNull String templateId, @NotNull String expUserId, boolean forceFetch) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        return C5608k.m25663N(C5608k.m25688g(C5608k.m25707t(C5608k.m25659J(new C125941(templateId, expUserId, forceFetch, null))), new C125952(templateId, expUserId, null)), this.coroutineContext);
    }

    @Override // com.expedia.bookings.services.template.TemplateRepo
    public void refreshExternal(@NotNull String templateId, @NotNull String expUserId, @NotNull Function1<? super Template, Boolean> shouldRefresh, @NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(shouldRefresh, "shouldRefresh");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C84086k.m264625d(C84107p0.m264714a(this.coroutineContext), null, null, new C125961(templateId, shouldRefresh, expUserId, onSuccess, null), 3, null);
    }
}
