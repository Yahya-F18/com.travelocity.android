package com.expedia.bookings.universallogin.oneidentityonboarding;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import md0.qh2;
import org.jetbrains.annotations.NotNull;
import p456nw.OneIdentityOnboardingQuery;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: OneIdentityOnboardingService.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingServiceImpl;", "Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingService;", "Lxv3/k0;", "iODispatcher", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lxv3/k0;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lmd0/qh2;", "fetchOneIdentityOnboardingData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/k0;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneIdentityOnboardingServiceImpl implements OneIdentityOnboardingService {
    public static final int $stable = 8;

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final AbstractC84087k0 iODispatcher;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: OneIdentityOnboardingService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lmd0/qh2;", "<anonymous>", "(Lxv3/o0;)Lmd0/qh2;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingServiceImpl$fetchOneIdentityOnboardingData$2", m123675f = "OneIdentityOnboardingService.kt", m123676l = {30}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingServiceImpl$fetchOneIdentityOnboardingData$2 */
    public static final class C128142 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super qh2>, Object> {
        int label;

        public C128142(Continuation<? super C128142> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneIdentityOnboardingServiceImpl.this.new C128142(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C128142 c128142;
            OneIdentityOnboardingQuery c56316b;
            GraphQLCoroutinesClient graphQLCoroutinesClient;
            Exception exc;
            OneIdentityOnboardingQuery.OneIdentityOnboarding cVarM175481a;
            qh2 qh2VarM175482a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                try {
                    c56316b = new OneIdentityOnboardingQuery(OneIdentityOnboardingServiceImpl.this.contextInputProvider.getContextInput());
                    graphQLCoroutinesClient = OneIdentityOnboardingServiceImpl.this.client;
                    this.label = 1;
                    c128142 = this;
                } catch (Exception e14) {
                    e = e14;
                    c128142 = this;
                    exc = e;
                    SystemEventLogger.DefaultImpls.log$default(OneIdentityOnboardingServiceImpl.this.systemEventLogger, new OneIdentityOnboardingFetchFailedEvent(), null, exc, 2, null);
                    return qh2.f198391i;
                }
                try {
                    obj = GraphQLCoroutinesClient.DefaultImpls.query$default(graphQLCoroutinesClient, c56316b, null, null, c128142, 6, null);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } catch (Exception e15) {
                    e = e15;
                    exc = e;
                    SystemEventLogger.DefaultImpls.log$default(OneIdentityOnboardingServiceImpl.this.systemEventLogger, new OneIdentityOnboardingFetchFailedEvent(), null, exc, 2, null);
                    return qh2.f198391i;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.m122984b(obj);
                    c128142 = this;
                } catch (Exception e16) {
                    exc = e16;
                    c128142 = this;
                    SystemEventLogger.DefaultImpls.log$default(OneIdentityOnboardingServiceImpl.this.systemEventLogger, new OneIdentityOnboardingFetchFailedEvent(), null, exc, 2, null);
                    return qh2.f198391i;
                }
            }
            OneIdentityOnboardingQuery.Data bVar = (OneIdentityOnboardingQuery.Data) ((C46469e) obj).data;
            if (bVar != null && (cVarM175481a = bVar.getOneIdentityOnboarding()) != null && (qh2VarM175482a = cVarM175481a.getResponseType()) != null) {
                return qh2VarM175482a;
            }
            return qh2.f198391i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super qh2> continuation) {
            return ((C128142) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public OneIdentityOnboardingServiceImpl(@NotNull AbstractC84087k0 iODispatcher, @NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(iODispatcher, "iODispatcher");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.iODispatcher = iODispatcher;
        this.client = client;
        this.contextInputProvider = contextInputProvider;
        this.systemEventLogger = systemEventLogger;
    }

    @Override // com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingService
    public Object fetchOneIdentityOnboardingData(@NotNull Continuation<? super qh2> continuation) {
        return C84078i.m264606g(this.iODispatcher, new C128142(null), continuation);
    }
}
