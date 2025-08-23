package com.expedia.bookings.universallogin.oneidentityonboarding;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.loyalty.onboarding.OnboardingSection;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlags;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.qh2;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: OneIdentityOnboardingSection.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingSection;", "Lcom/expedia/bookings/loyalty/onboarding/OnboardingSection;", "Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingService;", "service", "Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityOnboardingFlags;", "oiOnboardingFlags", "Lxv3/o0;", "mainScope", "Lcom/expedia/account/user/IUserStateManager;", "userSateManager", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "<init>", "(Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingService;Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityOnboardingFlags;Lxv3/o0;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "", "eventName", "", "logEvent", "(Ljava/lang/String;)V", "", "shouldShowSection", "()Z", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "endSectionCallback", "showSection", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/bookings/universallogin/oneidentityonboarding/OneIdentityOnboardingService;", "Lcom/expedia/bookings/loyalty/onboarding/oneidentityonboarding/OneIdentityOnboardingFlags;", "Lxv3/o0;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneIdentityOnboardingSection implements OnboardingSection {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 mainScope;

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private final OneIdentityOnboardingFlags oiOnboardingFlags;

    @NotNull
    private final OneIdentityOnboardingService service;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final IUserStateManager userSateManager;

    /* compiled from: OneIdentityOnboardingSection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingSection$showSection$1", m123675f = "OneIdentityOnboardingSection.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingSection$showSection$1 */
    public static final class C128131 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Unit> $endSectionCallback;
        int label;

        /* compiled from: OneIdentityOnboardingSection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.bookings.universallogin.oneidentityonboarding.OneIdentityOnboardingSection$showSection$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[qh2.values().length];
                try {
                    iArr[qh2.f198391i.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[qh2.f198393k.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[qh2.f198390h.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[qh2.f198392j.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[qh2.f198389g.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C128131(Function0<Unit> function0, Context context, Continuation<? super C128131> continuation) {
            super(2, continuation);
            this.$endSectionCallback = function0;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneIdentityOnboardingSection.this.new C128131(this.$endSectionCallback, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                OneIdentityOnboardingSection.this.logEvent("CALLING_OI_ONBOARDING_QUERY");
                OneIdentityOnboardingService oneIdentityOnboardingService = OneIdentityOnboardingSection.this.service;
                this.label = 1;
                obj = oneIdentityOnboardingService.fetchOneIdentityOnboardingData(this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            int i15 = WhenMappings.$EnumSwitchMapping$0[((qh2) obj).ordinal()];
            if (i15 == 1 || i15 == 2) {
                OneIdentityOnboardingSection.this.logEvent("ACTION_NONE");
                this.$endSectionCallback.invoke();
            } else if (i15 == 3) {
                OneIdentityOnboardingSection.this.logEvent("ACTION_LOGOUT");
                OneIdentityOnboardingSection.this.userSateManager.signOut("OneIdentityOnboardingSection ACTION_LOGOUT");
                this.$endSectionCallback.invoke();
            } else if (i15 == 4) {
                OneIdentityOnboardingSection.this.logEvent("ACTION_MARK_IO_ONBOARDING_AS_SEEN");
                OneIdentityOnboardingSection.this.oiOnboardingFlags.markOnboardingAsSeen();
                this.$endSectionCallback.invoke();
            } else {
                if (i15 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                OneIdentityOnboardingSection.this.logEvent("ACTION_SHOW_IDENTITY_MERGE");
                OneIdentityOnboardingSection.this.navUtils.goToOneIdentityAccountMerge(this.$context);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C128131) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public OneIdentityOnboardingSection(@NotNull OneIdentityOnboardingService service, @NotNull OneIdentityOnboardingFlags oiOnboardingFlags, @NotNull InterfaceC84103o0 mainScope, @NotNull IUserStateManager userSateManager, @NotNull SystemEventLogger systemEventLogger, @NotNull INavUtilsWrapper navUtils) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(oiOnboardingFlags, "oiOnboardingFlags");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        Intrinsics.checkNotNullParameter(userSateManager, "userSateManager");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        this.service = service;
        this.oiOnboardingFlags = oiOnboardingFlags;
        this.mainScope = mainScope;
        this.userSateManager = userSateManager;
        this.systemEventLogger = systemEventLogger;
        this.navUtils = navUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logEvent(String eventName) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new OneIdentityOnboardingEvent(null, 1, null), C41076s.m123584f(TuplesKt.m122991a("event", eventName)), null, 4, null);
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public boolean shouldShowSection() {
        boolean zHasUserSeenOnboarding = this.oiOnboardingFlags.hasUserSeenOnboarding();
        if (this.userSateManager.isUserAuthenticated()) {
            logEvent("ONBOARDING_" + (zHasUserSeenOnboarding ? "SEEN" : "NOT_SEEN"));
        }
        return this.userSateManager.isUserAuthenticated() && !zHasUserSeenOnboarding;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.OnboardingSection
    public void showSection(@NotNull Context context, @NotNull Function0<Unit> endSectionCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endSectionCallback, "endSectionCallback");
        C84086k.m264625d(this.mainScope, null, null, new C128131(endSectionCallback, context, null), 3, null);
    }
}
