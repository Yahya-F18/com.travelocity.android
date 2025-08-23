package com.expedia.productdetails.template.repository;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import cm.PageLayoutQuery;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventTypes;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.google.gson.C19427e;
import com.p063eg.android.core.template.models.TemplateComponent;
import com.p063eg.android.core.template.models.TemplateState;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.C46469e;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import tj0.EnumC72667v;
import tj0.Error;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tp3.C73923a;

/* compiled from: ProductDetailsTemplateRepository.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJM\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0010\b\u0002\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b$\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*R\u001c\u0010-\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lcom/expedia/productdetails/template/repository/ProductDetailsTemplateRepositoryImpl;", "Lcom/expedia/productdetails/template/repository/ProductDetailsTemplateRepository;", "Lla/c;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "Ltj0/c0;", "rumTrackingProvider", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lla/c;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Ltj0/c0;Lcom/google/gson/e;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", GrowthMobileProviderImpl.MESSAGE, "Ltj0/v;", "errorSource", "Lmd0/jx2;", "productIdentifierInput", ProductTemplateFailureEventKeys.FAILURE_TYPE, "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "templateId", "", "logErrorForRemoteTemplate", "(Ljava/lang/String;Ltj0/v;Lmd0/jx2;Ljava/lang/String;Ljava/lang/Exception;Ljava/lang/String;)V", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Law3/i;", "Lcom/expedia/productdetails/template/repository/PageLayoutResponse;", "getLocalStaticTemplateId", "(Lmd0/jx2;)Law3/i;", "Lcom/eg/android/core/template/models/TemplateState;", "getRemoteTemplateState", "Lla/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Ltj0/c0;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ljava/lang/reflect/Type;", "kotlin.jvm.PlatformType", "templateComponentType", "Ljava/lang/reflect/Type;", "Companion", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductDetailsTemplateRepositoryImpl implements ProductDetailsTemplateRepository {
    private static final int TEMPLATE_ID_REQUEST_TIMEOUT = 3000;

    @NotNull
    private static final String TIMEOUT_ERROR_KEY = "PageLayoutQueryTimeout";

    @NotNull
    private static final String TIMEOUT_ERROR_VALUE = "PageLayout query timed out fetching [templateName] for Lodging Details";

    @NotNull
    private final C43325c client;

    @NotNull
    private final BexApiContextInputProvider contextProvider;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private final InterfaceC72640c0 rumTrackingProvider;
    private final Type templateComponentType;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    public static final int $stable = 8;

    /* compiled from: ProductDetailsTemplateRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lcom/expedia/productdetails/template/repository/PageLayoutResponse;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1", m123675f = "ProductDetailsTemplateRepository.kt", m123676l = {56, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE, 71, 73}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1 */
    public static final class C173981 extends SuspendLambda implements Function2<InterfaceC5606j<? super PageLayoutResponse>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProductIdentifierInput $identifier;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: ProductDetailsTemplateRepository.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ InterfaceC5606j<PageLayoutResponse> $$this$flow;

            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC5606j<? super PageLayoutResponse> interfaceC5606j) {
                this.$$this$flow = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((C46469e<PageLayoutQuery.Data>) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
            
                if (r2.emit(r3, r0) == r1) goto L28;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
            
                if (r5.emit(r6, r0) == r1) goto L28;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(ma.C46469e<cm.PageLayoutQuery.Data> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.expedia.productdetails.template.repository.C17399x91a50e65
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1$emit$1 r0 = (com.expedia.productdetails.template.repository.C17399x91a50e65) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1$emit$1 r0 = new com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1$emit$1
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r7)
                    goto L74
                L2c:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L34:
                    java.lang.Object r5 = r0.L$0
                    com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1 r5 = (com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.C173981.AnonymousClass1) r5
                    kotlin.ResultKt.m122984b(r7)
                    goto L62
                L3c:
                    kotlin.ResultKt.m122984b(r7)
                    D extends ma.u0$a r6 = r6.data
                    cm.a$b r6 = (cm.PageLayoutQuery.Data) r6
                    r7 = 0
                    if (r6 == 0) goto L65
                    aw3.j<com.expedia.productdetails.template.repository.PageLayoutResponse> r2 = r5.$$this$flow
                    com.expedia.productdetails.template.repository.PageLayoutResponse$Success r3 = new com.expedia.productdetails.template.repository.PageLayoutResponse$Success
                    cm.a$c r6 = r6.getPageLayout()
                    if (r6 == 0) goto L54
                    java.lang.String r7 = r6.getTemplateName()
                L54:
                    r3.<init>(r7)
                    r0.L$0 = r5
                    r0.label = r4
                    java.lang.Object r5 = r2.emit(r3, r0)
                    if (r5 != r1) goto L62
                    goto L73
                L62:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                L65:
                    aw3.j<com.expedia.productdetails.template.repository.PageLayoutResponse> r5 = r5.$$this$flow
                    com.expedia.productdetails.template.repository.PageLayoutResponse$Error r6 = com.expedia.productdetails.template.repository.PageLayoutResponse.Error.INSTANCE
                    r0.L$0 = r7
                    r0.label = r3
                    java.lang.Object r5 = r5.emit(r6, r0)
                    if (r5 != r1) goto L74
                L73:
                    return r1
                L74:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.C173981.AnonymousClass1.emit(ma.e, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C173981(ProductIdentifierInput productIdentifierInput, Continuation<? super C173981> continuation) {
            super(2, continuation);
            this.$identifier = productIdentifierInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C173981 c173981 = ProductDetailsTemplateRepositoryImpl.this.new C173981(this.$identifier, continuation);
            c173981.L$0 = obj;
            return c173981;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super PageLayoutResponse> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C173981) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0083, code lost:
        
            if (r13 == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
        
            if (r1.emit(r14, r13) != r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
        
            if (r1.emit(r14, r13) != r0) goto L28;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v0, types: [com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r13v1, types: [com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r13v10 */
        /* JADX WARN: Type inference failed for: r13v3, types: [com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r13v7 */
        /* JADX WARN: Type inference failed for: r13v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [aw3.j] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v2, types: [aw3.j] */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r13.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L22
                if (r1 == r3) goto L15
                if (r1 != r2) goto L1a
            L15:
                kotlin.ResultKt.m122984b(r14)
                goto Lbd
            L1a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L22:
                java.lang.Object r1 = r13.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r14)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                goto Lbd
            L2b:
                java.lang.Object r1 = r13.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r14)
                goto L49
            L33:
                kotlin.ResultKt.m122984b(r14)
                java.lang.Object r14 = r13.L$0
                aw3.j r14 = (aw3.InterfaceC5606j) r14
                com.expedia.productdetails.template.repository.PageLayoutResponse$Loading r1 = com.expedia.productdetails.template.repository.PageLayoutResponse.Loading.INSTANCE
                r13.L$0 = r14
                r13.label = r5
                java.lang.Object r1 = r14.emit(r1, r13)
                if (r1 != r0) goto L48
                goto Lbc
            L48:
                r1 = r14
            L49:
                com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl r14 = com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.this     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                la.c r14 = com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.access$getClient$p(r14)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                cm.a r7 = new cm.a     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl r8 = com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.this     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                com.expedia.bookings.services.graphql.BexApiContextInputProvider r8 = com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.access$getContextProvider$p(r8)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                md0.u40 r8 = r8.getContextInput()     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                md0.jx2 r9 = r13.$identifier     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                r7.<init>(r8, r9)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                la.a r14 = r14.m136657x(r7)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                aw3.i r14 = r14.m136642k()     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                kotlin.time.Duration$Companion r7 = kotlin.time.Duration.INSTANCE     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                kotlin.time.DurationUnit r7 = kotlin.time.DurationUnit.f164533g     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                r8 = 3000(0xbb8, float:4.204E-42)
                long r7 = kotlin.time.DurationKt.m130508s(r8, r7)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                aw3.i r14 = aw3.C5608k.m25689g0(r14, r7)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1 r7 = new com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getLocalStaticTemplateId$1$1     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                r7.<init>(r1)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                r13.L$0 = r1     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                r13.label = r4     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                java.lang.Object r13 = r14.collect(r7, r13)     // Catch: java.lang.Exception -> L86 kotlinx.coroutines.TimeoutCancellationException -> L93
                if (r13 != r0) goto Lbd
                goto Lbc
            L86:
                com.expedia.productdetails.template.repository.PageLayoutResponse$Error r14 = com.expedia.productdetails.template.repository.PageLayoutResponse.Error.INSTANCE
                r13.L$0 = r6
                r13.label = r2
                java.lang.Object r13 = r1.emit(r14, r13)
                if (r13 != r0) goto Lbd
                goto Lbc
            L93:
                com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl r14 = com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.this
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger r7 = com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.access$getLogger$p(r14)
                com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$Companion$PageLayoutQueryTimeout r8 = new com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$Companion$PageLayoutQueryTimeout
                r8.<init>(r6, r5, r6)
                java.lang.String r14 = "PageLayoutQueryTimeout"
                java.lang.String r2 = "PageLayout query timed out fetching [templateName] for Lodging Details"
                kotlin.Pair r14 = kotlin.TuplesKt.m122991a(r14, r2)
                java.util.Map r9 = kotlin.collections.C41076s.m123584f(r14)
                r11 = 4
                r12 = 0
                r10 = 0
                com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger.DefaultImpls.log$default(r7, r8, r9, r10, r11, r12)
                com.expedia.productdetails.template.repository.PageLayoutResponse$Error r14 = com.expedia.productdetails.template.repository.PageLayoutResponse.Error.INSTANCE
                r13.L$0 = r6
                r13.label = r3
                java.lang.Object r13 = r1.emit(r14, r13)
                if (r13 != r0) goto Lbd
            Lbc:
                return r0
            Lbd:
                kotlin.Unit r13 = kotlin.Unit.f159932a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.C173981.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: ProductDetailsTemplateRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lcom/eg/android/core/template/models/TemplateState;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getRemoteTemplateState$1", m123675f = "ProductDetailsTemplateRepository.kt", m123676l = {82, 88, Constants.SWIPE_MIN_DISTANCE, 131}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$getRemoteTemplateState$1 */
    public static final class C174001 extends SuspendLambda implements Function2<InterfaceC5606j<? super TemplateState>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProductIdentifierInput $productIdentifierInput;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C174001(ProductIdentifierInput productIdentifierInput, Continuation<? super C174001> continuation) {
            super(2, continuation);
            this.$productIdentifierInput = productIdentifierInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C174001 c174001 = ProductDetailsTemplateRepositoryImpl.this.new C174001(this.$productIdentifierInput, continuation);
            c174001.L$0 = obj;
            return c174001;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super TemplateState> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C174001) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(6:0|2|(1:(3:(1:(1:8)(2:9|10))(3:11|37|12)|35|36)(1:18))(3:19|(0)|34)|39|22|(2:(0)|(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
        
            if (r0.collect(r6, r14) == r1) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
        
            r6 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        
            r7 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
        
            if (r15.emit(r4, r14) == r1) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00e2, code lost:
        
            if (r15.emit(r5, r14) == r1) goto L34;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl.C174001.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ProductDetailsTemplateRepositoryImpl(@NotNull C43325c client, @NotNull BexApiContextInputProvider contextProvider, @NotNull SystemEventLogger logger, @NotNull InterfaceC72640c0 rumTrackingProvider, @NotNull C19427e gson, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(rumTrackingProvider, "rumTrackingProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.client = client;
        this.contextProvider = contextProvider;
        this.logger = logger;
        this.rumTrackingProvider = rumTrackingProvider;
        this.gson = gson;
        this.tnLEvaluator = tnLEvaluator;
        this.templateComponentType = new C73923a<ArrayList<TemplateComponent>>() { // from class: com.expedia.productdetails.template.repository.ProductDetailsTemplateRepositoryImpl$templateComponentType$1
        }.getType();
    }

    private final void logErrorForRemoteTemplate(String message, EnumC72667v errorSource, ProductIdentifierInput productIdentifierInput, String failureType, Exception exception, String templateId) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.LODGING_PDP_CONTAINER_REMOTE_TEMPLATE_SPLUNK_LOGGING, false, 2, null)) {
            this.rumTrackingProvider.trackEvent(new Error(ScreenId.UNIVERSAL_LODGING_PDP.getId(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, C41077t.m123594n(TuplesKt.m122991a(ProductTemplateFailureEventKeys.SEARCH_PARAM, productIdentifierInput.toString()), TuplesKt.m122991a(RumPerformanceTrackerConstants.TEMPLATE_ID, templateId), TuplesKt.m122991a(ProductTemplateFailureEventKeys.FAILURE_TYPE, failureType), TuplesKt.m122991a(ProductTemplateFailureEventKeys.EVENT_TYPE, ProductTemplateFailureEventTypes.PRODUCT_REMOTE_TEMPLATE_FAILURE)))), message, errorSource, exception));
        }
    }

    public static /* synthetic */ void logErrorForRemoteTemplate$default(ProductDetailsTemplateRepositoryImpl productDetailsTemplateRepositoryImpl, String str, EnumC72667v enumC72667v, ProductIdentifierInput productIdentifierInput, String str2, Exception exc, String str3, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            exc = null;
        }
        if ((i14 & 32) != 0) {
            str3 = null;
        }
        productDetailsTemplateRepositoryImpl.logErrorForRemoteTemplate(str, enumC72667v, productIdentifierInput, str2, exc, str3);
    }

    @Override // com.expedia.productdetails.template.repository.ProductDetailsTemplateRepository
    @NotNull
    public InterfaceC5604i<PageLayoutResponse> getLocalStaticTemplateId(@NotNull ProductIdentifierInput identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return C5608k.m25659J(new C173981(identifier, null));
    }

    @Override // com.expedia.productdetails.template.repository.ProductDetailsTemplateRepository
    @NotNull
    public InterfaceC5604i<TemplateState> getRemoteTemplateState(@NotNull ProductIdentifierInput productIdentifierInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        return C5608k.m25659J(new C174001(productIdentifierInput, null));
    }
}
