package com.expedia.bookings.universallogin.ulSharedUI;

import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.expedia.universalloginv2.provider.AccountMergeScreen;
import com.expedia.universalloginv2.provider.BackPress;
import com.expedia.universalloginv2.provider.ConfirmEmailScreen;
import com.expedia.universalloginv2.provider.ConfirmPasswordScreen;
import com.expedia.universalloginv2.provider.ConfirmPhoneScreen;
import com.expedia.universalloginv2.provider.InputPhoneScreen;
import com.expedia.universalloginv2.provider.NavigationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationState;
import com.expedia.universalloginv2.provider.VerifyOtpScreen;
import com.expedia.universalloginv2.provider.WebViewScreen;
import d23.InterfaceC21200b;
import du3.C23268a;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import h82.MigrationIdentifiers;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47821fm;
import md0.ak1;
import md0.d73;
import md0.hk1;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;
import t03.EnumC71302d;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ULNavigationActionHandler.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ_\u0010 \u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010\u001aJU\u0010-\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u000f2\b\u0010$\u001a\u0004\u0018\u00010\u001e2\b\u0010%\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0016H\u0016¢\u0006\u0004\b4\u0010\u001aJ.\u00108\u001a\u00020\u00162\u0006\u0010$\u001a\u0002052\u0006\u0010,\u001a\u00020\u000f2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001606H\u0096@¢\u0006\u0004\b8\u00109R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010:R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010;R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010<R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010=R\u0014\u0010>\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/ulSharedUI/ULNavigationActionHandler;", "Lg82/d;", "Ld23/b;", "Lcom/expedia/universalloginv2/provider/NavigationProvider;", "navigationProvider", "Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "userAuthenticationProvider", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/universalloginv2/provider/NavigationProvider;Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;)V", "Lh82/a;", "migrationIdentifiers", "", "loginScenarioType", "destinationUri", "Lfw/u4;", "otpProfile", "Lfw/x3;", "otpMembershipInfo", "", "authenticateUserWithProfileMemberShipData", "(Lh82/a;Ljava/lang/String;Ljava/lang/String;Lfw/u4;Lfw/x3;)V", "onBackButtonClicked", "()V", "onNoActionReceived", "redirectContext", "toast", "Lg82/e;", "nextScreenIdentifier", "onPageCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfw/u4;Lfw/x3;Ljava/lang/String;Lh82/a;Lg82/e;)V", "onSkip", "context", "screen", "email", "phoneNumber", "Lmd0/hk1;", "loginType", "Lmd0/ak1;", "flowType", "Lmd0/d73;", ULScreensKt.SCENARIO, "onGoToScreen", "(Ljava/lang/String;Lg82/e;Ljava/lang/String;Ljava/lang/String;Lmd0/hk1;Lmd0/ak1;Lmd0/d73;)V", "url", "goToWebView", "(Ljava/lang/String;)V", "getSuccessType", "(Lh82/a;)Ljava/lang/String;", "navigateBack", "Ld23/e;", "Lkotlin/Function0;", "onSkipClicked", "navigateToSharedUIScreenInULV2Flow", "(Ld23/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/universalloginv2/provider/NavigationProvider;", "Lcom/expedia/universalloginv2/provider/UserAuthenticationProvider;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lxv3/k0;", "loginSignInScenario", "Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ULNavigationActionHandler implements InterfaceC29132d, InterfaceC21200b {
    public static final int $stable = 8;

    @NotNull
    private CoroutineHelper coroutineHelper;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final String loginSignInScenario;

    @NotNull
    private final NavigationProvider navigationProvider;

    @NotNull
    private final UserAuthenticationProvider userAuthenticationProvider;

    /* compiled from: ULNavigationActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC47821fm.values().length];
            try {
                iArr[EnumC47821fm.f191164g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47821fm.f191168k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC47821fm.f191167j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC47821fm.f191165h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC29133e.values().length];
            try {
                iArr2[EnumC29133e.f108134f.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC29133e.f108135g.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC29133e.f108137i.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC29133e.f108133e.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC29133e.f108136h.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC29133e.f108132d.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: ULNavigationActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler", m123675f = "ULNavigationActionHandler.kt", m123676l = {242}, m123677m = "navigateToSharedUIScreenInULV2Flow")
    /* renamed from: com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$navigateToSharedUIScreenInULV2Flow$1 */
    public static final class C128151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C128151(Continuation<? super C128151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ULNavigationActionHandler.this.navigateToSharedUIScreenInULV2Flow(null, null, null, this);
        }
    }

    /* compiled from: ULNavigationActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$onPageCompleted$1", m123675f = "ULNavigationActionHandler.kt", m123676l = {88}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$onPageCompleted$1 */
    public static final class C128171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $destinationUri;
        final /* synthetic */ String $loginScenarioType;
        final /* synthetic */ MigrationIdentifiers $migrationIdentifiers;
        final /* synthetic */ IdentityLoyaltyMembershipInfo $otpMembershipInfo;
        final /* synthetic */ IdentityProfile $otpProfile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C128171(MigrationIdentifiers migrationIdentifiers, String str, String str2, IdentityProfile identityProfile, IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo, Continuation<? super C128171> continuation) {
            super(2, continuation);
            this.$migrationIdentifiers = migrationIdentifiers;
            this.$loginScenarioType = str;
            this.$destinationUri = str2;
            this.$otpProfile = identityProfile;
            this.$otpMembershipInfo = identityLoyaltyMembershipInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ULNavigationActionHandler.this.new C128171(this.$migrationIdentifiers, this.$loginScenarioType, this.$destinationUri, this.$otpProfile, this.$otpMembershipInfo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<Boolean> interfaceC5597e0NavigateToOneKeyOrigin = ULNavigationActionHandler.this.navigationProvider.navigateToOneKeyOrigin();
                final ULNavigationActionHandler uLNavigationActionHandler = ULNavigationActionHandler.this;
                final MigrationIdentifiers migrationIdentifiers = this.$migrationIdentifiers;
                final String str = this.$loginScenarioType;
                final String str2 = this.$destinationUri;
                final IdentityProfile identityProfile = this.$otpProfile;
                final IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo = this.$otpMembershipInfo;
                InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler.onPageCompleted.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        if (z14) {
                            uLNavigationActionHandler.authenticateUserWithProfileMemberShipData(migrationIdentifiers, str, str2, identityProfile, identityLoyaltyMembershipInfo);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5597e0NavigateToOneKeyOrigin.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C128171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ULNavigationActionHandler(@NotNull NavigationProvider navigationProvider, @NotNull UserAuthenticationProvider userAuthenticationProvider, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(userAuthenticationProvider, "userAuthenticationProvider");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.navigationProvider = navigationProvider;
        this.userAuthenticationProvider = userAuthenticationProvider;
        this.coroutineHelper = coroutineHelper;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.loginSignInScenario = OneKeyLoyaltyFragment.SIGN_IN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void authenticateUserWithProfileMemberShipData(MigrationIdentifiers migrationIdentifiers, String loginScenarioType, String destinationUri, IdentityProfile otpProfile, IdentityLoyaltyMembershipInfo otpMembershipInfo) {
        this.userAuthenticationProvider.updateAuthenticationState(new UserAuthenticationState.AuthenticateUser(getSuccessType(migrationIdentifiers), loginScenarioType, destinationUri, otpProfile, otpMembershipInfo));
    }

    @NotNull
    public final String getSuccessType(@NotNull MigrationIdentifiers migrationIdentifiers) {
        Intrinsics.checkNotNullParameter(migrationIdentifiers, "migrationIdentifiers");
        return migrationIdentifiers.getAuthStepIdentifier() == EnumC47821fm.f191167j ? EnumC71302d.f285689d.toString() : EnumC71302d.f285690e.toString();
    }

    @Override // g82.InterfaceC29132d
    public void goToWebView(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.navigationProvider.updateNavigationState(new WebViewScreen(url));
    }

    @Override // d23.InterfaceC21200b
    public void navigateBack() {
        this.navigationProvider.updateNavigationState(BackPress.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // d23.InterfaceC21200b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object navigateToSharedUIScreenInULV2Flow(@org.jetbrains.annotations.NotNull d23.EnumC21203e r4, @org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r3 = this;
            boolean r4 = r7 instanceof com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler.C128151
            if (r4 == 0) goto L13
            r4 = r7
            com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$navigateToSharedUIScreenInULV2Flow$1 r4 = (com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler.C128151) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.label = r0
            goto L18
        L13:
            com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$navigateToSharedUIScreenInULV2Flow$1 r4 = new com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$navigateToSharedUIScreenInULV2Flow$1
            r4.<init>(r7)
        L18:
            java.lang.Object r7 = r4.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 == r2) goto L2d
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L2d:
            kotlin.ResultKt.m122984b(r7)
            goto L56
        L31:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.universalloginv2.provider.NavigationProvider r7 = r3.navigationProvider
            com.expedia.universalloginv2.provider.InputPhoneScreen r1 = new com.expedia.universalloginv2.provider.InputPhoneScreen
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            r7.updateNavigationState(r1)
            com.expedia.universalloginv2.provider.NavigationProvider r3 = r3.navigationProvider
            aw3.e0 r3 = r3.navigateToOneKeyOrigin()
            com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$navigateToSharedUIScreenInULV2Flow$2 r5 = new com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler$navigateToSharedUIScreenInULV2Flow$2
            r5.<init>()
            r4.label = r2
            java.lang.Object r3 = r3.collect(r5, r4)
            if (r3 != r0) goto L56
            return r0
        L56:
            kotlin.KotlinNothingValueException r3 = new kotlin.KotlinNothingValueException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.universallogin.ulSharedUI.ULNavigationActionHandler.navigateToSharedUIScreenInULV2Flow(d23.e, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // g82.InterfaceC29132d
    public void onBackButtonClicked() {
        this.navigationProvider.updateNavigationState(BackPress.INSTANCE);
    }

    @Override // g82.InterfaceC29132d
    public void onGoToScreen(String context, EnumC29133e screen, String email, String phoneNumber, hk1 loginType, ak1 flowType, d73 scenario) {
        String strName;
        switch (screen == null ? -1 : WhenMappings.$EnumSwitchMapping$1[screen.ordinal()]) {
            case 1:
            case 2:
                NavigationProvider navigationProvider = this.navigationProvider;
                strName = scenario != null ? scenario.name() : null;
                if (strName == null) {
                    strName = "";
                }
                if (email == null) {
                    email = "";
                }
                navigationProvider.updateNavigationState(new ConfirmEmailScreen(strName, email, String.valueOf(context)));
                break;
            case 3:
                NavigationProvider navigationProvider2 = this.navigationProvider;
                String strValueOf = String.valueOf(context);
                if (email == null) {
                    email = "";
                }
                navigationProvider2.updateNavigationState(new ConfirmPasswordScreen(strValueOf, email));
                break;
            case 4:
                this.navigationProvider.updateNavigationState(new VerifyOtpScreen(String.valueOf(context)));
                break;
            case 5:
                this.navigationProvider.updateNavigationState(new ConfirmPhoneScreen(String.valueOf(email), String.valueOf(phoneNumber)));
                break;
            case 6:
                NavigationProvider navigationProvider3 = this.navigationProvider;
                strName = scenario != null ? scenario.name() : null;
                navigationProvider3.updateNavigationState(new InputPhoneScreen(strName != null ? strName : ""));
                break;
        }
    }

    @Override // g82.InterfaceC29132d
    public void onNoActionReceived() {
        this.navigationProvider.updateOneKeyOriginNavigationFlag(true);
    }

    @Override // g82.InterfaceC29132d
    public void onPageCompleted(String redirectContext, String loginScenarioType, String destinationUri, IdentityProfile otpProfile, IdentityLoyaltyMembershipInfo otpMembershipInfo, String toast, MigrationIdentifiers migrationIdentifiers, EnumC29133e nextScreenIdentifier) {
        EnumC47821fm authStepIdentifier = migrationIdentifiers != null ? migrationIdentifiers.getAuthStepIdentifier() : null;
        int i14 = authStepIdentifier == null ? -1 : WhenMappings.$EnumSwitchMapping$0[authStepIdentifier.ordinal()];
        if (i14 == 1) {
            NavigationProvider navigationProvider = this.navigationProvider;
            String cmsToken = migrationIdentifiers.getCmsToken();
            if (cmsToken == null) {
                cmsToken = "";
            }
            String authStepVariant = migrationIdentifiers.getAuthStepVariant();
            if (authStepVariant == null) {
                authStepVariant = "";
            }
            d73 scenario = migrationIdentifiers.getScenario();
            String strName = scenario != null ? scenario.name() : null;
            navigationProvider.updateNavigationState(new AccountMergeScreen(cmsToken, authStepVariant, strName != null ? strName : ""));
            return;
        }
        if (i14 == 2 || i14 == 3) {
            authenticateUserWithProfileMemberShipData(migrationIdentifiers, loginScenarioType, destinationUri, otpProfile, otpMembershipInfo);
            return;
        }
        if (i14 == 4) {
            this.navigationProvider.updateNavigationState(new InputPhoneScreen(this.loginSignInScenario));
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C128171(migrationIdentifiers, loginScenarioType, destinationUri, otpProfile, otpMembershipInfo, null), 3, null);
        } else if (nextScreenIdentifier == EnumC29133e.f108133e) {
            this.navigationProvider.updateNavigationState(new VerifyOtpScreen(String.valueOf(redirectContext)));
        } else if (nextScreenIdentifier == EnumC29133e.f108139k) {
            this.navigationProvider.updateOneKeyOriginNavigationFlag(true);
        } else if (migrationIdentifiers != null) {
            authenticateUserWithProfileMemberShipData(migrationIdentifiers, loginScenarioType, destinationUri, otpProfile, otpMembershipInfo);
        }
    }

    @Override // g82.InterfaceC29132d
    public void onSkip() {
        this.navigationProvider.updateOneKeyOriginNavigationFlag(true);
    }
}
