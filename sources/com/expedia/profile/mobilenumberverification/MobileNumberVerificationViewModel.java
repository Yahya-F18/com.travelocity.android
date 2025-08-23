package com.expedia.profile.mobilenumberverification;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import du3.C23268a;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import h82.MigrationIdentifiers;
import kotlin.C88680n0;
import kotlin.C88683o0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ak1;
import md0.d73;
import md0.hk1;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: MobileNumberVerificationViewModel.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000bJU\u0010\u001e\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ_\u0010+\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010\u00072\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0018038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u000200078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0;8F¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180;8F¢\u0006\u0006\u001a\u0004\b>\u0010=¨\u0006?"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationViewModel;", "Landroidx/lifecycle/d1;", "Lg82/d;", "Lvj0/d;", "signalProvider", "<init>", "(Lvj0/d;)V", "", "url", "", "openWebView", "(Ljava/lang/String;)V", "close", "()V", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "onClose", "onSkip", "onBackButtonClicked", "goToWebView", "context", "Lg82/e;", "screen", "email", "phoneNumber", "Lmd0/hk1;", "loginType", "Lmd0/ak1;", "flowType", "Lmd0/d73;", ULScreensKt.SCENARIO, "onGoToScreen", "(Ljava/lang/String;Lg82/e;Ljava/lang/String;Ljava/lang/String;Lmd0/hk1;Lmd0/ak1;Lmd0/d73;)V", "redirectContext", "loginScenarioType", "destinationUri", "Lfw/u4;", "otpProfile", "Lfw/x3;", "otpMembershipInfo", "toast", "Lh82/a;", "migrationIdentifiers", "nextScreenIdentifier", "onPageCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfw/u4;Lfw/x3;Ljava/lang/String;Lh82/a;Lg82/e;)V", "onNoActionReceived", "Lvj0/d;", "Law3/d0;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent;", "navigationEventFlow", "Law3/d0;", "Law3/e0;", "flowTypeState", "Law3/e0;", "loginTypeState", "Law3/i0;", "getNavigationEvent", "()Law3/i0;", "navigationEvent", "Law3/s0;", "getFlowType", "()Law3/s0;", "getLoginType", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class MobileNumberVerificationViewModel extends AbstractC4086d1 implements InterfaceC29132d {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<ak1> flowTypeState;

    @NotNull
    private final InterfaceC5597e0<hk1> loginTypeState;

    @NotNull
    private final InterfaceC5595d0<MobileNumberVerificationEvent> navigationEventFlow;

    @NotNull
    private final InterfaceC77835d signalProvider;

    /* compiled from: MobileNumberVerificationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$back$1", m123675f = "MobileNumberVerificationViewModel.kt", m123676l = {139}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$back$1 */
    public static final class C176811 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C176811(Continuation<? super C176811> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileNumberVerificationViewModel.this.new C176811(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = MobileNumberVerificationViewModel.this.navigationEventFlow;
                MobileNumberVerificationEvent.Back back = MobileNumberVerificationEvent.Back.INSTANCE;
                this.label = 1;
                if (interfaceC5595d0.emit(back, this) == objM68194g) {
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
            return ((C176811) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MobileNumberVerificationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$close$1", m123675f = "MobileNumberVerificationViewModel.kt", m123676l = {133}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$close$1 */
    public static final class C176821 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C176821(Continuation<? super C176821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileNumberVerificationViewModel.this.new C176821(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = MobileNumberVerificationViewModel.this.navigationEventFlow;
                MobileNumberVerificationEvent.Close close = MobileNumberVerificationEvent.Close.INSTANCE;
                this.label = 1;
                if (interfaceC5595d0.emit(close, this) == objM68194g) {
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
            return ((C176821) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MobileNumberVerificationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$onGoToScreen$1", m123675f = "MobileNumberVerificationViewModel.kt", m123676l = {69, 72, 80, 87, 93}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$onGoToScreen$1 */
    public static final class C176831 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $context;
        final /* synthetic */ ak1 $flowType;
        final /* synthetic */ hk1 $loginType;
        final /* synthetic */ EnumC29133e $screen;
        int label;
        final /* synthetic */ MobileNumberVerificationViewModel this$0;

        /* compiled from: MobileNumberVerificationViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$onGoToScreen$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[EnumC29133e.values().length];
                try {
                    iArr[EnumC29133e.f108134f.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC29133e.f108135g.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC29133e.f108132d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC29133e.f108133e.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C176831(ak1 ak1Var, hk1 hk1Var, EnumC29133e enumC29133e, String str, MobileNumberVerificationViewModel mobileNumberVerificationViewModel, Continuation<? super C176831> continuation) {
            super(2, continuation);
            this.$flowType = ak1Var;
            this.$loginType = hk1Var;
            this.$screen = enumC29133e;
            this.$context = str;
            this.this$0 = mobileNumberVerificationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C176831(this.$flowType, this.$loginType, this.$screen, this.$context, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a4, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00c0, code lost:
        
            if (r1.emit(r8, r7) != r0) goto L42;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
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
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L2c
                if (r1 == r6) goto L28
                if (r1 == r5) goto L24
                if (r1 == r4) goto L17
                if (r1 == r3) goto L17
                if (r1 != r2) goto L1c
            L17:
                kotlin.ResultKt.m122984b(r8)
                goto Lc3
            L1c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L24:
                kotlin.ResultKt.m122984b(r8)
                goto L56
            L28:
                kotlin.ResultKt.m122984b(r8)
                goto L43
            L2c:
                kotlin.ResultKt.m122984b(r8)
                md0.ak1 r8 = r7.$flowType
                if (r8 == 0) goto L43
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel r1 = r7.this$0
                aw3.e0 r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel.access$getFlowTypeState$p(r1)
                r7.label = r6
                java.lang.Object r8 = r1.emit(r8, r7)
                if (r8 != r0) goto L43
                goto Lc2
            L43:
                md0.hk1 r8 = r7.$loginType
                if (r8 == 0) goto L56
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel r1 = r7.this$0
                aw3.e0 r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel.access$getLoginTypeState$p(r1)
                r7.label = r5
                java.lang.Object r8 = r1.emit(r8, r7)
                if (r8 != r0) goto L56
                goto Lc2
            L56:
                g82.e r8 = r7.$screen
                if (r8 != 0) goto L5c
                r8 = -1
                goto L64
            L5c:
                int[] r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel.C176831.WhenMappings.$EnumSwitchMapping$0
                int r8 = r8.ordinal()
                r8 = r1[r8]
            L64:
                if (r8 == r6) goto La7
                if (r8 == r5) goto La7
                if (r8 == r4) goto L8b
                if (r8 == r3) goto L6d
                goto Lc3
            L6d:
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent$NavigateTo r8 = new com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent$NavigateTo
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationDestination$ConfirmPhoneNumberDestination r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationDestination.ConfirmPhoneNumberDestination.INSTANCE
                java.lang.String r3 = r7.$context
                java.lang.String r1 = r1.buildRoute(r3)
                r3 = 0
                r4 = 0
                r8.<init>(r1, r3, r5, r4)
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel r1 = r7.this$0
                aw3.d0 r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel.access$getNavigationEventFlow$p(r1)
                r7.label = r2
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lc3
                goto Lc2
            L8b:
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent$NavigateTo r8 = new com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent$NavigateTo
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationDestination$InputPhoneNumberDestination r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationDestination.InputPhoneNumberDestination.INSTANCE
                java.lang.String r2 = r7.$context
                java.lang.String r1 = r1.buildRoute(r2)
                r8.<init>(r1, r6)
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel r1 = r7.this$0
                aw3.d0 r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel.access$getNavigationEventFlow$p(r1)
                r7.label = r3
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lc3
                goto Lc2
            La7:
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent$NavigateTo r8 = new com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent$NavigateTo
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationDestination$VerifyByOTPDestination r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationDestination.VerifyByOTPDestination.INSTANCE
                java.lang.String r2 = r7.$context
                java.lang.String r1 = r1.buildRoute(r2)
                r8.<init>(r1, r6)
                com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel r1 = r7.this$0
                aw3.d0 r1 = com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel.access$getNavigationEventFlow$p(r1)
                r7.label = r4
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto Lc3
            Lc2:
                return r0
            Lc3:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel.C176831.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C176831) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MobileNumberVerificationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$onPageCompleted$1", m123675f = "MobileNumberVerificationViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$onPageCompleted$1 */
    public static final class C176841 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $toast;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C176841(String str, Continuation<? super C176841> continuation) {
            super(2, continuation);
            this.$toast = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileNumberVerificationViewModel.this.new C176841(this.$toast, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            MobileNumberVerificationViewModel.this.signalProvider.publish(new C88680n0());
            String str = this.$toast;
            if (str != null) {
                MobileNumberVerificationViewModel.this.signalProvider.publish(new C88683o0(str));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C176841) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MobileNumberVerificationViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$openWebView$1", m123675f = "MobileNumberVerificationViewModel.kt", m123676l = {127}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationViewModel$openWebView$1 */
    public static final class C176851 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C176851(String str, Continuation<? super C176851> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileNumberVerificationViewModel.this.new C176851(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = MobileNumberVerificationViewModel.this.navigationEventFlow;
                MobileNumberVerificationEvent.OpenWebView openWebView = new MobileNumberVerificationEvent.OpenWebView(this.$url);
                this.label = 1;
                if (interfaceC5595d0.emit(openWebView, this) == objM68194g) {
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
            return ((C176851) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public MobileNumberVerificationViewModel(@NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.signalProvider = signalProvider;
        this.navigationEventFlow = C5609k0.m25715b(0, 0, null, 7, null);
        this.flowTypeState = C5629u0.m25784a(null);
        this.loginTypeState = C5629u0.m25784a(hk1.f192321g);
    }

    private final void back() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C176811(null), 3, null);
    }

    private final void close() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C176821(null), 3, null);
    }

    private final void openWebView(String url) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C176851(url, null), 3, null);
    }

    @NotNull
    public final InterfaceC5625s0<ak1> getFlowType() {
        return this.flowTypeState;
    }

    @NotNull
    public final InterfaceC5625s0<hk1> getLoginType() {
        return this.loginTypeState;
    }

    @NotNull
    public final InterfaceC5605i0<MobileNumberVerificationEvent> getNavigationEvent() {
        return this.navigationEventFlow;
    }

    @Override // g82.InterfaceC29132d
    public void goToWebView(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        openWebView(url);
    }

    @Override // g82.InterfaceC29132d
    public void onBackButtonClicked() {
        back();
    }

    public final void onClose() {
        close();
    }

    @Override // g82.InterfaceC29132d
    public void onGoToScreen(String context, EnumC29133e screen, String email, String phoneNumber, hk1 loginType, ak1 flowType, d73 scenario) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C176831(flowType, loginType, screen, context, this, null), 3, null);
    }

    @Override // g82.InterfaceC29132d
    public void onNoActionReceived() {
        close();
    }

    @Override // g82.InterfaceC29132d
    public void onPageCompleted(String redirectContext, String loginScenarioType, String destinationUri, IdentityProfile otpProfile, IdentityLoyaltyMembershipInfo otpMembershipInfo, String toast, MigrationIdentifiers migrationIdentifiers, EnumC29133e nextScreenIdentifier) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C176841(toast, null), 3, null);
        close();
    }

    @Override // g82.InterfaceC29132d
    public void onSkip() {
        close();
    }
}
