package m82;

import a03.C0083j;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import bw.IdentitySendOTPSubmitMutation;
import bw.IdentityVerifyPasswordAuthenticateSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import e82.C24332a;
import g82.AbstractC29130b;
import g82.EnumC29133e;
import h82.MigrationIdentifiers;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityAccountTakeOverInput;
import md0.IdentityClientContextInput;
import md0.IdentitySendOTPAuthenticationRequestInput;
import md0.IdentityVerifyPasswordPAuthenticationRequestInput;
import md0.hk1;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByPasswordFormResponse;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentitySendEmailOTPAction;
import p191dw.IdentityVerifyPasswordAuthenticationFailureResponse;
import p191dw.IdentityVerifyPasswordAuthenticationSuccessResponse;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityErrorSummaryBannerFragment;
import p251fw.IdentitySecondaryButton;
import p251fw.IdentitySendSMSOTPAction;
import p251fw.IdentityVerifyPasswordAction;
import p251fw.LoginPrimaryButton;
import t72.C71867l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: ConfirmPasswordViewModel.kt */
@Metadata(m122959d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J_\u0010\u001f\u001a\u00020\u00192\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 JS\u0010%\u001a\u00020\u00192:\u0010\u001a\u001a6\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00190!2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b,\u0010)JQ\u0010-\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2:\u0010\u001a\u001a6\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00190!¢\u0006\u0004\b-\u0010.J9\u00101\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b1\u00102J9\u00103\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b3\u00102J\u0017\u00106\u001a\u00020\u00192\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u001b\u00109\u001a\u00020\u00192\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\u00192\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u001b\u0010?\u001a\u00020\u00192\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b?\u0010:J\u0015\u0010@\u001a\u00020\u00192\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b@\u0010>J\u001b\u0010A\u001a\u00020\u00192\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\bA\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001f\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0M8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00160T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00160X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00160T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010VR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00160X8\u0006¢\u0006\f\n\u0004\b`\u0010Z\u001a\u0004\ba\u0010\\R.\u0010f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001d\u0012\u0004\u0012\u00020d\u0018\u00010c0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010VR1\u0010i\u001a\u001c\u0012\u0018\u0012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001d\u0012\u0004\u0012\u00020d\u0018\u00010c0X8\u0006¢\u0006\f\n\u0004\bg\u0010Z\u001a\u0004\bh\u0010\\R\u001c\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010VR\u001f\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0X8\u0006¢\u0006\f\n\u0004\bm\u0010Z\u001a\u0004\bn\u0010\\R\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020p0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010VR(\u0010w\u001a\b\u0012\u0004\u0012\u00020p0X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010Z\u001a\u0004\bt\u0010\\\"\u0004\bu\u0010vR\u001d\u0010~\u001a\b\u0012\u0004\u0012\u00020y0x8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001f\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120x8\u0006¢\u0006\r\n\u0004\b\u007f\u0010{\u001a\u0005\b\u0080\u0001\u0010}R \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020y0x8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010{\u001a\u0005\b\u0083\u0001\u0010}R \u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120x8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010{\u001a\u0005\b\u0086\u0001\u0010}R \u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020y0x8\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010{\u001a\u0005\b\u0089\u0001\u0010}R \u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120x8\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010{\u001a\u0005\b\u008c\u0001\u0010}R\u001a\u0010+\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0090\u0001"}, m122960d2 = {"Lm82/f;", "Lg82/b;", "Lmd0/u40;", "context", "Lmd0/rj1;", "identityClientContextInput", "Ldw/d2;", "stateResponse", "La03/j;", "verifyPasswordMutationViewModel", "sendCodeMutationViewModel", "Lt72/l;", "atoProcessor", "Ltz2/u;", "telemetry", "<init>", "(Lmd0/u40;Lmd0/rj1;Ldw/d2;La03/j;La03/j;Lt72/l;Ltz2/u;)V", "", "Lmd0/yh1;", "atoInputs", "Lg82/e;", "type", "", "sendOTPContext", "Lkotlin/Function1;", "", "onSuccess", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "retry", "O3", "(Ljava/util/List;Lg82/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ltz2/v;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function6;", "Ldw/m6$c;", "Ldw/m6$b;", "Lh82/a;", "Q3", "(Lkotlin/jvm/functions/Function6;Ltz2/v;)V", "password", "a4", "(Ljava/lang/String;)V", "b4", "emailInput", "V3", "H3", "(Ltz2/v;Lkotlin/jvm/functions/Function6;)V", "Lfw/o5$a;", "action", "I3", "(Lfw/o5$a;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "L3", "Lfw/a9;", "loginPrimaryButton", "T3", "(Lfw/a9;)V", "atoList", "U3", "(Ljava/util/List;)V", "Lfw/o5;", "identitySecondaryButton", "Y3", "(Lfw/o5;)V", "Z3", "W3", "X3", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lmd0/rj1;", "g", "Ldw/d2;", "h", "La03/j;", "i", "j", "Ltz2/u;", "Ln0/i1;", "Ldw/t2$a;", "k", "Ln0/i1;", "y3", "()Ln0/i1;", "bottomSheetButtonLoadingState", "Law3/e0;", "l", "Law3/e0;", "_enteredPasswordState", "Law3/s0;", "m", "Law3/s0;", "B3", "()Law3/s0;", "enteredPasswordState", "n", "_passwordErrorState", "o", "E3", "passwordErrorState", "Lkotlin/Pair;", "", "p", "_errorScreenState", "q", "D3", "errorScreenState", "Lke/h3;", "r", "_errorBannerState", "s", "C3", "errorBannerState", "", "t", "_showLoading", "u", "G3", "setShowLoading", "(Law3/s0;)V", "showLoading", "", "", Defaults.ABLY_VERSION_PARAM, "Ljava/util/List;", "z3", "()Ljava/util/List;", "confirmPasswordDefaultAtoList", "w", "getConfirmPasswordVerifiedAtoList", "confirmPasswordVerifiedAtoList", "x", "F3", "phoneOtpDefaultAtoList", "y", "getPhoneOtpVerifiedAtoList", "phoneOtpVerifiedAtoList", "z", "A3", "emailOtpDefaultAtoList", "A", "getEmailOtpVerifiedAtoList", "emailOtpVerifiedAtoList", "B", "Ljava/lang/String;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m82.f */
/* loaded from: classes19.dex */
public final class C46412f extends AbstractC29130b {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> emailOtpVerifiedAtoList;

    /* renamed from: B, reason: from kotlin metadata */
    public String emailInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final IdentityClientContextInput identityClientContextInput;

    /* renamed from: g, reason: from kotlin metadata */
    public final IdentityAuthenticateByPasswordFormResponse stateResponse;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C0083j verifyPasswordMutationViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C0083j sendCodeMutationViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<IdentityButtonsSheet.Button> bottomSheetButtonLoadingState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _enteredPasswordState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> enteredPasswordState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _passwordErrorState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> passwordErrorState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Pair<Function0<Unit>, Throwable>> _errorScreenState;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Pair<Function0<Unit>, Throwable>> errorScreenState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<UiBanner> _errorBannerState;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<UiBanner> errorBannerState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showLoading;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<Boolean> showLoading;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final List<Object> confirmPasswordDefaultAtoList;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> confirmPasswordVerifiedAtoList;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final List<Object> phoneOtpDefaultAtoList;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> phoneOtpVerifiedAtoList;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final List<Object> emailOtpDefaultAtoList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46412f(@NotNull ContextInput context, @NotNull IdentityClientContextInput identityClientContextInput, IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, @NotNull C0083j verifyPasswordMutationViewModel, @NotNull C0083j sendCodeMutationViewModel, @NotNull C71867l atoProcessor, @NotNull InterfaceC74589u telemetry) {
        super(atoProcessor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientContextInput, "identityClientContextInput");
        Intrinsics.checkNotNullParameter(verifyPasswordMutationViewModel, "verifyPasswordMutationViewModel");
        Intrinsics.checkNotNullParameter(sendCodeMutationViewModel, "sendCodeMutationViewModel");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.context = context;
        this.identityClientContextInput = identityClientContextInput;
        this.stateResponse = identityAuthenticateByPasswordFormResponse;
        this.verifyPasswordMutationViewModel = verifyPasswordMutationViewModel;
        this.sendCodeMutationViewModel = sendCodeMutationViewModel;
        this.telemetry = telemetry;
        this.bottomSheetButtonLoadingState = C53513x2.m167685f(null, null, 2, null);
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a("");
        this._enteredPasswordState = interfaceC5597e0M25784a;
        this.enteredPasswordState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<String> interfaceC5597e0M25784a2 = C5629u0.m25784a("");
        this._passwordErrorState = interfaceC5597e0M25784a2;
        this.passwordErrorState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Pair<Function0<Unit>, Throwable>> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this._errorScreenState = interfaceC5597e0M25784a3;
        this.errorScreenState = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<UiBanner> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this._errorBannerState = interfaceC5597e0M25784a4;
        this.errorBannerState = C5608k.m25678b(interfaceC5597e0M25784a4);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a5 = C5629u0.m25784a(Boolean.FALSE);
        this._showLoading = interfaceC5597e0M25784a5;
        this.showLoading = C5608k.m25678b(interfaceC5597e0M25784a5);
        this.confirmPasswordDefaultAtoList = new ArrayList();
        this.confirmPasswordVerifiedAtoList = new ArrayList();
        this.phoneOtpDefaultAtoList = new ArrayList();
        this.phoneOtpVerifiedAtoList = new ArrayList();
        this.emailOtpDefaultAtoList = new ArrayList();
        this.emailOtpVerifiedAtoList = new ArrayList();
    }

    /* renamed from: J3 */
    public static /* synthetic */ void m146191J3(C46412f c46412f, IdentitySecondaryButton.Action action, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC74590v = null;
        }
        c46412f.m146211I3(action, interfaceC74590v, function1);
    }

    /* renamed from: K3 */
    public static final Unit m146192K3(C46412f c46412f, IdentitySecondaryButton.Action action, InterfaceC74590v interfaceC74590v, Function1 function1) {
        c46412f.m146211I3(action, interfaceC74590v, function1);
        return Unit.f159932a;
    }

    /* renamed from: M3 */
    public static /* synthetic */ void m146193M3(C46412f c46412f, IdentitySecondaryButton.Action action, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC74590v = null;
        }
        c46412f.m146212L3(action, interfaceC74590v, function1);
    }

    /* renamed from: N3 */
    public static final Unit m146194N3(C46412f c46412f, IdentitySecondaryButton.Action action, InterfaceC74590v interfaceC74590v, Function1 function1) {
        c46412f.m146212L3(action, interfaceC74590v, function1);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* renamed from: P3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m146195P3(m82.C46412f r4, kotlin.jvm.functions.Function0 r5, kotlin.jvm.functions.Function1 r6, tz2.InterfaceC74590v r7, g82.EnumC29133e r8, uz2.AbstractC76863d r9) {
        /*
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9 instanceof uz2.AbstractC76863d.Error
            java.lang.String r1 = "LoginTelemetry.OtherWaysEmailSmsOtpMutation"
            r2 = 0
            if (r0 == 0) goto L28
            aw3.e0<kotlin.Pair<kotlin.jvm.functions.Function0<kotlin.Unit>, java.lang.Throwable>> r6 = r4._errorScreenState
            kotlin.Pair r7 = new kotlin.Pair
            uz2.d$a r9 = (uz2.AbstractC76863d.Error) r9
            java.lang.Throwable r8 = r9.getThrowable()
            r7.<init>(r5, r8)
            r6.setValue(r7)
            n0.i1<dw.t2$a> r5 = r4.bottomSheetButtonLoadingState
            r5.setValue(r2)
            tz2.u r4 = r4.telemetry
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36444d(r4, r1, r9)
            goto Lea
        L28:
            boolean r5 = r9 instanceof uz2.AbstractC76863d.Success
            if (r5 == 0) goto Lea
            tz2.u r5 = r4.telemetry
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36446f(r5, r1)
            n0.i1<dw.t2$a> r5 = r4.bottomSheetButtonLoadingState
            r5.setValue(r2)
            uz2.d$c r9 = (uz2.AbstractC76863d.Success) r9
            java.lang.Object r5 = r9.mo240752a()
            bw.k$b r5 = (bw.IdentitySendOTPSubmitMutation.Data) r5
            bw.k$c r5 = r5.getIdentitySendOTPAuthenticateSubmit()
            r0 = 0
            if (r5 == 0) goto L77
            dw.y3 r5 = r5.getIdentitySendOTPAuthenticationResponse()
            if (r5 == 0) goto L77
            dw.a4 r5 = r5.getIdentitySendOTPAuthenticationSuccessResponse()
            if (r5 == 0) goto L77
            java.lang.String r3 = r5.getSendOTPContext()
            r6.invoke(r3)
            if (r7 == 0) goto L74
            java.util.List r5 = r5.m68278a()
            if (r5 == 0) goto L74
            java.lang.Object r5 = kotlin.collections.CollectionsKt.m123365x0(r5, r0)
            dw.a4$a r5 = (p191dw.IdentitySendOTPAuthenticationSuccessResponse.Analytic) r5
            if (r5 == 0) goto L74
            fw.v7 r5 = r5.getLoginAnalyticsInteractionEvent()
            if (r5 == 0) goto L74
            com.p063eg.shareduicomponents.identity.common.C9318y0.m36584d(r5, r7)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            goto L75
        L74:
            r5 = r2
        L75:
            if (r5 != 0) goto Lea
        L77:
            java.lang.Object r5 = r9.mo240752a()
            bw.k$b r5 = (bw.IdentitySendOTPSubmitMutation.Data) r5
            bw.k$c r5 = r5.getIdentitySendOTPAuthenticateSubmit()
            if (r5 == 0) goto Le4
            dw.y3 r5 = r5.getIdentitySendOTPAuthenticationResponse()
            if (r5 == 0) goto Le4
            dw.t3 r5 = r5.getIdentitySendOTPAuthenticationFailureResponse()
            if (r5 == 0) goto Le4
            if (r7 == 0) goto La8
            java.util.List r6 = r5.m69073b()
            if (r6 == 0) goto La8
            java.lang.Object r6 = kotlin.collections.CollectionsKt.m123365x0(r6, r0)
            dw.t3$b r6 = (p191dw.IdentitySendOTPAuthenticationFailureResponse.Analytic) r6
            if (r6 == 0) goto La8
            fw.v7 r6 = r6.getLoginAnalyticsInteractionEvent()
            if (r6 == 0) goto La8
            com.p063eg.shareduicomponents.identity.common.C9318y0.m36584d(r6, r7)
        La8:
            aw3.e0<ke.h3> r6 = r4._errorBannerState
            dw.t3$c r7 = r5.getBanner()
            if (r7 == 0) goto Lc1
            fw.c3 r7 = r7.getIdentityErrorSummaryBannerFragment()
            if (r7 == 0) goto Lc1
            fw.c3$a r7 = r7.getSummary()
            if (r7 == 0) goto Lc1
            ke.h3 r7 = r7.getUiBanner()
            goto Lc2
        Lc1:
            r7 = r2
        Lc2:
            r6.setValue(r7)
            java.util.List r5 = r5.m69072a()
            if (r5 == 0) goto Ld0
            java.util.List r5 = e82.C24332a.m71903g(r5)
            goto Ld1
        Ld0:
            r5 = r2
        Ld1:
            g82.e r6 = g82.EnumC29133e.f108134f
            if (r8 != r6) goto Ldd
            if (r5 == 0) goto Le4
            java.util.List<java.lang.Object> r6 = r4.phoneOtpDefaultAtoList
            e82.C24332a.m71898b(r6, r5)
            goto Le4
        Ldd:
            if (r5 == 0) goto Le4
            java.util.List<java.lang.Object> r6 = r4.emailOtpDefaultAtoList
            e82.C24332a.m71898b(r6, r5)
        Le4:
            tz2.u r4 = r4.telemetry
            r5 = 2
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36445e(r4, r1, r2, r5, r2)
        Lea:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: m82.C46412f.m146195P3(m82.f, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, tz2.v, g82.e, uz2.d):kotlin.Unit");
    }

    /* renamed from: R3 */
    public static final Unit m146196R3(final C46412f c46412f, final Function6 function6, final InterfaceC74590v interfaceC74590v, AbstractC76863d result) {
        IdentityVerifyPasswordAuthenticationFailureResponse identityVerifyPasswordAuthenticationFailureResponse;
        IdentityVerifyPasswordAuthenticationFailureResponse.Analytic analytic;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        List<Object> listM71902f;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        IdentityVerifyPasswordAuthenticationSuccessResponse identityVerifyPasswordAuthenticationSuccessResponse;
        IdentityVerifyPasswordAuthenticationSuccessResponse.Analytic analytic2;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c46412f._showLoading.setValue(Boolean.FALSE);
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            c46412f._errorScreenState.setValue(new Pair<>(new Function0() { // from class: m82.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C46412f.m146197S3(this.f186126d, function6, interfaceC74590v);
                }
            }, error.getThrowable()));
            C9286i1.m36444d(c46412f.telemetry, "LoginTelemetry.ConfirmPasswordMutation", error);
        } else if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            IdentityVerifyPasswordAuthenticateSubmitMutation.IdentityVerifyPasswordAuthenticateSubmit identityVerifyPasswordAuthenticateSubmit = ((IdentityVerifyPasswordAuthenticateSubmitMutation.Data) success.mo240752a()).getIdentityVerifyPasswordAuthenticateSubmit();
            if (identityVerifyPasswordAuthenticateSubmit == null || (identityVerifyPasswordAuthenticationSuccessResponse = identityVerifyPasswordAuthenticateSubmit.getIdentityVerifyPasswordAuthenticationSuccessResponse()) == null) {
                c46412f._showLoading.setValue(Boolean.FALSE);
                IdentityVerifyPasswordAuthenticateSubmitMutation.IdentityVerifyPasswordAuthenticateSubmit identityVerifyPasswordAuthenticateSubmit2 = ((IdentityVerifyPasswordAuthenticateSubmitMutation.Data) success.mo240752a()).getIdentityVerifyPasswordAuthenticateSubmit();
                if (identityVerifyPasswordAuthenticateSubmit2 != null && (identityVerifyPasswordAuthenticationFailureResponse = identityVerifyPasswordAuthenticateSubmit2.getIdentityVerifyPasswordAuthenticationFailureResponse()) != null) {
                    InterfaceC5597e0<UiBanner> interfaceC5597e0 = c46412f._errorBannerState;
                    IdentityVerifyPasswordAuthenticationFailureResponse.Banner banner = identityVerifyPasswordAuthenticationFailureResponse.getBanner();
                    interfaceC5597e0.setValue((banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) ? null : summary.getUiBanner());
                    List<IdentityVerifyPasswordAuthenticationFailureResponse.AccountTakeOverWidget> listM68586a = identityVerifyPasswordAuthenticationFailureResponse.m68586a();
                    if (listM68586a != null && (listM71902f = C24332a.m71902f(listM68586a)) != null) {
                        C24332a.m71898b(c46412f.confirmPasswordDefaultAtoList, listM71902f);
                    }
                    List<IdentityVerifyPasswordAuthenticationFailureResponse.Analytic> listM68587b = identityVerifyPasswordAuthenticationFailureResponse.m68587b();
                    if (listM68587b != null && (analytic = (IdentityVerifyPasswordAuthenticationFailureResponse.Analytic) CollectionsKt.m123365x0(listM68587b, 0)) != null && (identityAnalyticsOutcomeEvent = analytic.getIdentityAnalyticsOutcomeEvent()) != null) {
                        C9318y0.m36582b(identityAnalyticsOutcomeEvent, interfaceC74590v);
                    }
                }
                C9286i1.m36445e(c46412f.telemetry, "LoginTelemetry.ConfirmPasswordMutation", null, 2, null);
            } else {
                String redirectionContext = identityVerifyPasswordAuthenticationSuccessResponse.getRedirectionContext();
                hk1 loginType = identityVerifyPasswordAuthenticationSuccessResponse.getLoginType();
                function6.mo10115p(redirectionContext, loginType != null ? loginType.getRawValue() : null, null, identityVerifyPasswordAuthenticationSuccessResponse.getProfile(), identityVerifyPasswordAuthenticationSuccessResponse.getLoyaltyMembershipInfo(), new MigrationIdentifiers(identityVerifyPasswordAuthenticationSuccessResponse.getLoginStepIdentifier(), identityVerifyPasswordAuthenticationSuccessResponse.getAuthStepVariant(), identityVerifyPasswordAuthenticationSuccessResponse.getCmsToken(), identityVerifyPasswordAuthenticationSuccessResponse.getFlowScenario()));
                List<IdentityVerifyPasswordAuthenticationSuccessResponse.Analytic> listM68802a = identityVerifyPasswordAuthenticationSuccessResponse.m68802a();
                if (listM68802a != null && (analytic2 = (IdentityVerifyPasswordAuthenticationSuccessResponse.Analytic) CollectionsKt.m123365x0(listM68802a, 0)) != null && (identityAnalyticsOutcomeEvent2 = analytic2.getIdentityAnalyticsOutcomeEvent()) != null) {
                    C9318y0.m36582b(identityAnalyticsOutcomeEvent2, interfaceC74590v);
                }
                C9286i1.m36446f(c46412f.telemetry, "LoginTelemetry.ConfirmPasswordMutation");
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: S3 */
    public static final Unit m146197S3(C46412f c46412f, Function6 function6, InterfaceC74590v interfaceC74590v) {
        c46412f.m146214Q3(function6, interfaceC74590v);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: A3 */
    public final List<Object> m146203A3() {
        return this.emailOtpDefaultAtoList;
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5625s0<String> m146204B3() {
        return this.enteredPasswordState;
    }

    @NotNull
    /* renamed from: C3 */
    public final InterfaceC5625s0<UiBanner> m146205C3() {
        return this.errorBannerState;
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5625s0<Pair<Function0<Unit>, Throwable>> m146206D3() {
        return this.errorScreenState;
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC5625s0<String> m146207E3() {
        return this.passwordErrorState;
    }

    @NotNull
    /* renamed from: F3 */
    public final List<Object> m146208F3() {
        return this.phoneOtpDefaultAtoList;
    }

    @NotNull
    /* renamed from: G3 */
    public final InterfaceC5625s0<Boolean> m146209G3() {
        return this.showLoading;
    }

    /* renamed from: H3 */
    public final void m146210H3(@NotNull InterfaceC74590v tracking, @NotNull Function6<? super String, ? super String, ? super String, ? super IdentityVerifyPasswordAuthenticationSuccessResponse.Profile, ? super IdentityVerifyPasswordAuthenticationSuccessResponse.LoyaltyMembershipInfo, ? super MigrationIdentifiers, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this._showLoading.setValue(Boolean.TRUE);
        m146214Q3(onSuccess, tracking);
    }

    /* renamed from: I3 */
    public final void m146211I3(final IdentitySecondaryButton.Action action, final InterfaceC74590v tracking, @NotNull final Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (action == null) {
            return;
        }
        IdentitySendEmailOTPAction identitySendEmailOTPAction = action.getIdentitySendEmailOTPAction();
        m146213O3(this.emailOtpVerifiedAtoList, EnumC29133e.f108135g, identitySendEmailOTPAction != null ? identitySendEmailOTPAction.getSendEmailOTPContext() : null, onSuccess, tracking, new Function0() { // from class: m82.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C46412f.m146192K3(this.f186114d, action, tracking, onSuccess);
            }
        });
    }

    /* renamed from: L3 */
    public final void m146212L3(final IdentitySecondaryButton.Action action, final InterfaceC74590v tracking, @NotNull final Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (action == null) {
            return;
        }
        IdentitySendSMSOTPAction identitySendSMSOTPAction = action.getIdentitySendSMSOTPAction();
        m146213O3(this.phoneOtpVerifiedAtoList, EnumC29133e.f108134f, identitySendSMSOTPAction != null ? identitySendSMSOTPAction.getSendSMSOTPContext() : null, onSuccess, tracking, new Function0() { // from class: m82.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C46412f.m146194N3(this.f186110d, action, tracking, onSuccess);
            }
        });
    }

    /* renamed from: O3 */
    public final void m146213O3(List<IdentityAccountTakeOverInput> atoInputs, final EnumC29133e type, String sendOTPContext, final Function1<? super String, Unit> onSuccess, final InterfaceC74590v tracking, final Function0<Unit> retry) {
        C0083j.m233s3(this.sendCodeMutationViewModel, new IdentitySendOTPSubmitMutation(this.context, new IdentitySendOTPAuthenticationRequestInput(atoInputs, null, null, null, AbstractC46506w0.INSTANCE.m146518b(sendOTPContext), 14, null)), null, new Function1() { // from class: m82.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C46412f.m146195P3(this.f186118d, retry, onSuccess, tracking, type, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: Q3 */
    public final void m146214Q3(final Function6<? super String, ? super String, ? super String, ? super IdentityVerifyPasswordAuthenticationSuccessResponse.Profile, ? super IdentityVerifyPasswordAuthenticationSuccessResponse.LoyaltyMembershipInfo, ? super MigrationIdentifiers, Unit> onSuccess, final InterfaceC74590v tracking) {
        IdentityAuthenticateByPasswordFormResponse.SignInButton signInButton;
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action;
        IdentityVerifyPasswordAction identityVerifyPasswordAction;
        IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse = this.stateResponse;
        String str = null;
        String verifyPasswordContext = (identityAuthenticateByPasswordFormResponse == null || (signInButton = identityAuthenticateByPasswordFormResponse.getSignInButton()) == null || (loginPrimaryButton = signInButton.getLoginPrimaryButton()) == null || (action = loginPrimaryButton.getAction()) == null || (identityVerifyPasswordAction = action.getIdentityVerifyPasswordAction()) == null) ? null : identityVerifyPasswordAction.getVerifyPasswordContext();
        List<IdentityAccountTakeOverInput> list = this.confirmPasswordVerifiedAtoList;
        String value = this._enteredPasswordState.getValue();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(verifyPasswordContext);
        String str2 = this.emailInput;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        C0083j.m233s3(this.verifyPasswordMutationViewModel, new IdentityVerifyPasswordAuthenticateSubmitMutation(this.context, companion.m146518b(this.identityClientContextInput), new IdentityVerifyPasswordPAuthenticationRequestInput(list, companion.m146519c(str), null, value, null, null, presentM146518b, 52, null)), null, new Function1() { // from class: m82.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C46412f.m146196R3(this.f186123d, onSuccess, tracking, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: T3 */
    public final void m146215T3(LoginPrimaryButton loginPrimaryButton) {
        LoginPrimaryButton.Action action;
        IdentityVerifyPasswordAction identityVerifyPasswordAction;
        List<IdentityVerifyPasswordAction.AccountTakeOverWidget> listM84074a;
        List<Object> listM71901e;
        if (loginPrimaryButton == null || (action = loginPrimaryButton.getAction()) == null || (identityVerifyPasswordAction = action.getIdentityVerifyPasswordAction()) == null || (listM84074a = identityVerifyPasswordAction.m84074a()) == null || (listM71901e = C24332a.m71901e(listM84074a)) == null) {
            return;
        }
        C24332a.m71898b(this.confirmPasswordDefaultAtoList, listM71901e);
    }

    /* renamed from: U3 */
    public final void m146216U3(@NotNull List<IdentityAccountTakeOverInput> atoList) {
        Intrinsics.checkNotNullParameter(atoList, "atoList");
        C24332a.m71898b(this.confirmPasswordVerifiedAtoList, atoList);
    }

    /* renamed from: V3 */
    public final void m146217V3(String emailInput) {
        this.emailInput = emailInput;
    }

    /* renamed from: W3 */
    public final void m146218W3(@NotNull IdentitySecondaryButton identitySecondaryButton) {
        List<IdentitySendEmailOTPAction.AccountTakeOverWidget> listM68898a;
        List<Object> listM71917u;
        Intrinsics.checkNotNullParameter(identitySecondaryButton, "identitySecondaryButton");
        IdentitySendEmailOTPAction identitySendEmailOTPAction = identitySecondaryButton.getAction().getIdentitySendEmailOTPAction();
        if (identitySendEmailOTPAction == null || (listM68898a = identitySendEmailOTPAction.m68898a()) == null || (listM71917u = C24332a.m71917u(listM68898a)) == null) {
            return;
        }
        C24332a.m71899c(this.emailOtpDefaultAtoList, listM71917u);
    }

    /* renamed from: X3 */
    public final void m146219X3(@NotNull List<IdentityAccountTakeOverInput> atoList) {
        Intrinsics.checkNotNullParameter(atoList, "atoList");
        C24332a.m71898b(this.emailOtpVerifiedAtoList, atoList);
    }

    /* renamed from: Y3 */
    public final void m146220Y3(@NotNull IdentitySecondaryButton identitySecondaryButton) {
        List<IdentitySendSMSOTPAction.AccountTakeOverWidget> listM84458a;
        List<Object> listM71918v;
        Intrinsics.checkNotNullParameter(identitySecondaryButton, "identitySecondaryButton");
        IdentitySendSMSOTPAction identitySendSMSOTPAction = identitySecondaryButton.getAction().getIdentitySendSMSOTPAction();
        if (identitySendSMSOTPAction == null || (listM84458a = identitySendSMSOTPAction.m84458a()) == null || (listM71918v = C24332a.m71918v(listM84458a)) == null) {
            return;
        }
        C24332a.m71899c(this.phoneOtpDefaultAtoList, listM71918v);
    }

    /* renamed from: Z3 */
    public final void m146221Z3(@NotNull List<IdentityAccountTakeOverInput> atoList) {
        Intrinsics.checkNotNullParameter(atoList, "atoList");
        C24332a.m71898b(this.phoneOtpVerifiedAtoList, atoList);
    }

    /* renamed from: a4 */
    public final void m146222a4(@NotNull String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this._enteredPasswordState.setValue(password);
    }

    /* renamed from: b4 */
    public final void m146223b4(@NotNull String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this._passwordErrorState.setValue(password);
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC53449i1<IdentityButtonsSheet.Button> m146224y3() {
        return this.bottomSheetButtonLoadingState;
    }

    @NotNull
    /* renamed from: z3 */
    public final List<Object> m146225z3() {
        return this.confirmPasswordDefaultAtoList;
    }
}
