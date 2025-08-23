package com.expedia.bookings.privacy.gdpr;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.server.OipCookieManager;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.expedia.bookings.utils.WaitForTrackingInitialized;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AdTrackingController.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/AdTrackingController;", "", "Lcom/expedia/bookings/utils/WaitForTrackingInitialized;", "waitForTrackingInitialized", "Lcom/expedia/bookings/server/OipCookieManager;", "oipCookieManager", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "gdprConsentManager", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "persistentCookieManager", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "egCookieHandler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "cookieManagementRefactorFeatureController", "<init>", "(Lcom/expedia/bookings/utils/WaitForTrackingInitialized;Lcom/expedia/bookings/server/OipCookieManager;Lxv3/o0;Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;Lcom/expedia/bookings/utils/PersistentCookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;)V", "", "tcString", "", "setCookieValue", "(Ljava/lang/String;)V", "Lxv3/b2;", "start", "()Lxv3/b2;", "Lcom/expedia/bookings/utils/WaitForTrackingInitialized;", "Lcom/expedia/bookings/server/OipCookieManager;", "Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AdTrackingController {

    @NotNull
    private static final String IABTCF_TCSTRING_COOKIE_NAME = "eupubconsent-v2";

    @NotNull
    private final CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController;

    @NotNull
    private final EGCookieHandler egCookieHandler;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final GdprConsentManager gdprConsentManager;

    @NotNull
    private final OipCookieManager oipCookieManager;

    @NotNull
    private final PersistentCookieManager persistentCookieManager;

    @NotNull
    private final InterfaceC84103o0 scope;

    @NotNull
    private final WaitForTrackingInitialized waitForTrackingInitialized;
    public static final int $stable = 8;

    /* compiled from: AdTrackingController.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1", m123675f = "AdTrackingController.kt", m123676l = {31, 42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1 */
    public static final class C121061 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: AdTrackingController.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$1", m123675f = "AdTrackingController.kt", m123676l = {36}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AdTrackingController this$0;

            /* compiled from: AdTrackingController.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$1$1", m123675f = "AdTrackingController.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894121 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ AdTrackingController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C894121(AdTrackingController adTrackingController, Continuation<? super C894121> continuation) {
                    super(2, continuation);
                    this.this$0 = adTrackingController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C894121 c894121 = new C894121(this.this$0, continuation);
                    c894121.L$0 = obj;
                    return c894121;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    String str = (String) this.L$0;
                    if (str.length() > 0) {
                        this.this$0.setCookieValue(str);
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C894121) create(str, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AdTrackingController adTrackingController, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = adTrackingController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i<String> interfaceC5604iTcString = this.this$0.gdprConsentManager.tcString();
                    C894121 c894121 = new C894121(this.this$0, null);
                    this.label = 1;
                    if (C5608k.m25696k(interfaceC5604iTcString, c894121, this) == objM68194g) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AdTrackingController.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$2", m123675f = "AdTrackingController.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ AdTrackingController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AdTrackingController adTrackingController, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = adTrackingController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.oipCookieManager.setGdpr(Boxing.m123669a(this.Z$0));
                return Unit.f159932a;
            }

            public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C121061(Continuation<? super C121061> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C121061 c121061 = AdTrackingController.this.new C121061(continuation);
            c121061.L$0 = obj;
            return c121061;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
        
            if (aw3.C5608k.m25696k(r10, r3, r9) == r0) goto L19;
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
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r10)
                goto L81
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1a:
                java.lang.Object r1 = r9.L$0
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r10)
            L21:
                r3 = r1
                goto L40
            L23:
                kotlin.ResultKt.m122984b(r10)
                java.lang.Object r10 = r9.L$0
                r1 = r10
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                com.expedia.bookings.privacy.gdpr.AdTrackingController r10 = com.expedia.bookings.privacy.gdpr.AdTrackingController.this
                com.expedia.bookings.utils.WaitForTrackingInitialized r10 = com.expedia.bookings.privacy.gdpr.AdTrackingController.access$getWaitForTrackingInitialized$p(r10)
                ws3.z r10 = r10.trackingInitialized()
                r9.L$0 = r1
                r9.label = r3
                java.lang.Object r10 = fw3.C28464e.m84795b(r10, r9)
                if (r10 != r0) goto L21
                goto L80
            L40:
                com.expedia.bookings.privacy.gdpr.AdTrackingController r10 = com.expedia.bookings.privacy.gdpr.AdTrackingController.this
                com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager r10 = com.expedia.bookings.privacy.gdpr.AdTrackingController.access$getGdprConsentManager$p(r10)
                boolean r10 = r10.isGdprApplicable()
                r1 = 0
                if (r10 != 0) goto L57
                com.expedia.bookings.privacy.gdpr.AdTrackingController r9 = com.expedia.bookings.privacy.gdpr.AdTrackingController.this
                com.expedia.bookings.server.OipCookieManager r9 = com.expedia.bookings.privacy.gdpr.AdTrackingController.access$getOipCookieManager$p(r9)
                r9.setGdpr(r1)
                goto L81
            L57:
                com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$1 r6 = new com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$1
                com.expedia.bookings.privacy.gdpr.AdTrackingController r10 = com.expedia.bookings.privacy.gdpr.AdTrackingController.this
                r6.<init>(r10, r1)
                r7 = 3
                r8 = 0
                r4 = 0
                r5 = 0
                xv3.C84078i.m264603d(r3, r4, r5, r6, r7, r8)
                com.expedia.bookings.privacy.gdpr.AdTrackingController r10 = com.expedia.bookings.privacy.gdpr.AdTrackingController.this
                com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager r10 = com.expedia.bookings.privacy.gdpr.AdTrackingController.access$getGdprConsentManager$p(r10)
                aw3.i r10 = r10.isAdvertisingAllowed()
                com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$2 r3 = new com.expedia.bookings.privacy.gdpr.AdTrackingController$start$1$2
                com.expedia.bookings.privacy.gdpr.AdTrackingController r4 = com.expedia.bookings.privacy.gdpr.AdTrackingController.this
                r3.<init>(r4, r1)
                r9.L$0 = r1
                r9.label = r2
                java.lang.Object r9 = aw3.C5608k.m25696k(r10, r3, r9)
                if (r9 != r0) goto L81
            L80:
                return r0
            L81:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.privacy.gdpr.AdTrackingController.C121061.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C121061) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AdTrackingController(@NotNull WaitForTrackingInitialized waitForTrackingInitialized, @NotNull OipCookieManager oipCookieManager, @NotNull InterfaceC84103o0 scope, @NotNull GdprConsentManager gdprConsentManager, @NotNull PersistentCookieManager persistentCookieManager, @NotNull EndpointProviderInterface endpointProvider, @NotNull EGCookieHandler egCookieHandler, @NotNull CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        Intrinsics.checkNotNullParameter(waitForTrackingInitialized, "waitForTrackingInitialized");
        Intrinsics.checkNotNullParameter(oipCookieManager, "oipCookieManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(gdprConsentManager, "gdprConsentManager");
        Intrinsics.checkNotNullParameter(persistentCookieManager, "persistentCookieManager");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(egCookieHandler, "egCookieHandler");
        Intrinsics.checkNotNullParameter(cookieManagementRefactorFeatureController, "cookieManagementRefactorFeatureController");
        this.waitForTrackingInitialized = waitForTrackingInitialized;
        this.oipCookieManager = oipCookieManager;
        this.scope = scope;
        this.gdprConsentManager = gdprConsentManager;
        this.persistentCookieManager = persistentCookieManager;
        this.endpointProvider = endpointProvider;
        this.egCookieHandler = egCookieHandler;
        this.cookieManagementRefactorFeatureController = cookieManagementRefactorFeatureController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCookieValue(String tcString) {
        if (this.cookieManagementRefactorFeatureController.isRefactoredEnabledForAdTrackingController()) {
            this.egCookieHandler.removeCookie(IABTCF_TCSTRING_COOKIE_NAME);
            this.egCookieHandler.setCookie(IABTCF_TCSTRING_COOKIE_NAME, tcString);
        } else {
            this.persistentCookieManager.setTransparencyConsentCookie(tcString, this.endpointProvider.getE3EndpointAsHttpUrl().host());
        }
    }

    @NotNull
    public final InterfaceC84046b2 start() {
        return C84086k.m264625d(this.scope, null, null, new C121061(null), 3, null);
    }
}
