package s82;

import a03.C0083j;
import androidx.compose.material.C2749h3;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import bw.IdentityAddPhoneResendOTPSubmitMutation;
import bw.IdentityAddPhoneVerifyOTPSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import e82.C24332a;
import g82.AbstractC29130b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityAccountTakeOverInput;
import md0.IdentityAddPhoneResendOTPSubmitRequestInput;
import md0.IdentityAddPhoneVerifyOTPSubmitRequestInput;
import md0.IdentityClientInfoInput;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddIdentifierByOTPFormSuccessResponse;
import p191dw.IdentityAddPhoneResendOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneResendOTPSubmitSuccessResponse;
import p191dw.IdentityAddPhoneVerifyOTPSubmitFailureResponse;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentityResendOTPAction;
import p251fw.IdentityVerifyOTPAction;
import p251fw.LoginNumberInputField;
import p251fw.LoginRegexValidationRule;
import p251fw.LoginUITertiaryButton;
import t72.C71867l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: VerifyOTPViewModel.kt */
@Metadata(m122959d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JM\u0010\u001e\u001a\u00020\u001c2<\b\u0002\u0010\u001d\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\u001c2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020*0%H\u0002¢\u0006\u0004\b+\u0010)J\u001d\u0010-\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020,0%H\u0002¢\u0006\u0004\b-\u0010)J\u0015\u0010.\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b.\u0010$JK\u0010/\u001a\u00020\u001c2<\b\u0002\u0010\u001d\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u0017¢\u0006\u0004\b/\u0010\u001fJ\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u0010!J=\u00107\u001a\u00020\u001c2\b\b\u0002\u00102\u001a\u0002012\u0014\b\u0002\u00104\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001c032\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u001c05¢\u0006\u0004\b7\u00108J\u001b\u0010;\u001a\u00020\u001c2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090%¢\u0006\u0004\b;\u0010)J\u001d\u0010=\u001a\u00020\u001c2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010%¢\u0006\u0004\b=\u0010)J\u001b\u0010?\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020>0%¢\u0006\u0004\b?\u0010)J\u001b\u0010@\u001a\u00020\u001c2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090%¢\u0006\u0004\b@\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010R\u001a\u0004\u0018\u00010O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u001c\u0010[\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010]\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010TR\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00130b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00110b8\u0006¢\u0006\f\n\u0004\bh\u0010d\u001a\u0004\bi\u0010fR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00130b8\u0006¢\u0006\f\n\u0004\bk\u0010d\u001a\u0004\bl\u0010fR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00130b8\u0006¢\u0006\f\n\u0004\bn\u0010d\u001a\u0004\bo\u0010fR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00110b8\u0006¢\u0006\f\n\u0004\bq\u0010d\u001a\u0004\br\u0010fR\u001f\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010t0b8\u0006¢\u0006\f\n\u0004\bu\u0010d\u001a\u0004\bv\u0010fR+\u0010}\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020z\u0018\u00010x0b8\u0006¢\u0006\f\n\u0004\b{\u0010d\u001a\u0004\b|\u0010fR\u001f\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020~0b8\u0006¢\u0006\r\n\u0004\b\u007f\u0010d\u001a\u0005\b\u0080\u0001\u0010fR%\u0010\u0087\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001d\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010ZR\u001d\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u0002090\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010ZR#\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010\u0098\u00018\u0006¢\u0006\u000f\n\u0005\b\u009e\u0001\u0010Z\u001a\u0006\b\u009f\u0001\u0010 \u0001R#\u0010¤\u0001\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010\u0098\u00018\u0006¢\u0006\u000f\n\u0005\b¢\u0001\u0010Z\u001a\u0006\b£\u0001\u0010 \u0001R \u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110b8\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010d\u001a\u0005\b¦\u0001\u0010f¨\u0006¨\u0001"}, m122960d2 = {"Ls82/d0;", "Lg82/b;", "Lmd0/u40;", "contextInput", "Lmd0/sj1;", "identityClientInfo", "La03/j;", "verifyMutationViewModel", "resendMutationViewModel", "Ldw/s;", "identityAddIdentifierByOTPFormSuccessResponse", "Lxv3/k0;", "dispatcher", "Lt72/l;", "atoProcessor", "<init>", "(Lmd0/u40;Lmd0/sj1;La03/j;La03/j;Ldw/s;Lxv3/k0;Lt72/l;)V", "", "value", "", "showErrorMessage", "h4", "(Ljava/lang/String;Z)Z", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "redirectContext", "toast", "", "onSuccess", "T3", "(Lkotlin/jvm/functions/Function2;)V", "R3", "()V", "msg", "d4", "(Ljava/lang/String;)V", "", "Ldw/k1$a;", "accountTakeOverWidgets", "g4", "(Ljava/util/List;)V", "Ldw/v0$a;", "f4", "Ldw/q0$a;", "e4", "P3", "O3", "Q3", "", "total", "Lkotlin/Function1;", "onStart", "Lkotlin/Function0;", "onFinish", "Z3", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lmd0/yh1;", "identityAccountTakeOverInputs", "Y3", "Lfw/h7$a;", "B3", "Lfw/g5$a;", "C3", "V3", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lmd0/sj1;", "g", "La03/j;", "h", "i", "Ldw/s;", "j", "Lxv3/k0;", "k", "I", "maxTimerSecond", "Lfw/q9;", "l", "Lfw/q9;", "resendButton", "m", "Ljava/lang/String;", "timerPlaceHolder", "n", "timerTextTemplate", "Lfw/q8$d;", "o", "Ljava/util/List;", "validations", "p", "resendButtonPrimary", "Ls82/c;", "q", "Ls82/c;", "countDownTimer", "Ln0/i1;", "r", "Ln0/i1;", "E3", "()Ln0/i1;", "continueButtonLoadingState", "s", "G3", "errorMessageState", "t", "D3", "continueButtonEnableState", "u", "K3", "resendButtonEnableState", Defaults.ABLY_VERSION_PARAM, "L3", "resendButtonTextState", "Lke/h3;", "w", "F3", "errorBannerState", "Lkotlin/Pair;", "Ls82/a;", "", "x", "H3", "errorScreenState", "Landroidx/compose/material/h3;", "y", "getToastState", "toastState", "Law3/e0;", "z", "Law3/e0;", "J3", "()Law3/e0;", "otpContext", "Ltz2/v;", "A", "Ltz2/v;", "getTracking", "()Ltz2/v;", "X3", "(Ltz2/v;)V", "tracking", "Ltz2/u;", "B", "Ltz2/u;", "getTelemetry", "()Ltz2/u;", "W3", "(Ltz2/u;)V", "telemetry", "", "C", "verifyOtpAtoList", "D", "resendOtpAtoList", "", "E", "N3", "()Ljava/util/List;", "verifyOtpInitialAtoList", "F", "M3", "resendOtpInitialAtoList", "G", "I3", "numberInputState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s82.d0 */
/* loaded from: classes19.dex */
public final class C68059d0 extends AbstractC29130b {

    /* renamed from: A, reason: from kotlin metadata */
    public InterfaceC74590v tracking;

    /* renamed from: B, reason: from kotlin metadata */
    public InterfaceC74589u telemetry;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> verifyOtpAtoList;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> resendOtpAtoList;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final List<Object> verifyOtpInitialAtoList;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final List<Object> resendOtpInitialAtoList;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> numberInputState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final IdentityClientInfoInput identityClientInfo;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j verifyMutationViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C0083j resendMutationViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: k, reason: from kotlin metadata */
    public final int maxTimerSecond;

    /* renamed from: l, reason: from kotlin metadata */
    public final LoginUITertiaryButton resendButton;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String timerPlaceHolder;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String timerTextTemplate;

    /* renamed from: o, reason: from kotlin metadata */
    public final List<LoginNumberInputField.Validation> validations;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String resendButtonPrimary;

    /* renamed from: q, reason: from kotlin metadata */
    public C68056c countDownTimer;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> continueButtonLoadingState;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> errorMessageState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> continueButtonEnableState;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> resendButtonEnableState;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> resendButtonTextState;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<UiBanner> errorBannerState;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Pair<EnumC68052a, Throwable>> errorScreenState;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<C2749h3> toastState;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> otpContext;

    /* compiled from: VerifyOTPViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"s82/d0$a", "Ls82/c;", "", "secondsUntilFinished", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "b", "()V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s82.d0$a */
    public static final class a extends C68056c {

        /* renamed from: e */
        public final /* synthetic */ C68059d0 f272190e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f272191f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, C68059d0 c68059d0, Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, AbstractC84087k0 abstractC84087k0) {
            super(i14, interfaceC84103o0, abstractC84087k0);
            this.f272190e = c68059d0;
            this.f272191f = function0;
        }

        @Override // s82.C68056c
        /* renamed from: b */
        public void mo100807b() {
            this.f272191f.invoke();
            this.f272190e.m213615L3().setValue(this.f272190e.resendButtonPrimary);
            this.f272190e.countDownTimer = null;
        }

        @Override // s82.C68056c
        /* renamed from: c */
        public void mo100808c(int secondsUntilFinished) {
            this.f272190e.m213615L3().setValue(C41405k.m130407J(this.f272190e.timerTextTemplate, this.f272190e.timerPlaceHolder, String.valueOf(secondsUntilFinished), false, 4, null));
        }
    }

    /* compiled from: VerifyOTPViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.verifyOTP.VerifyOTPViewModel$showToast$1$1", m123675f = "VerifyOTPViewModel.kt", m123676l = {276}, m123677m = "invokeSuspend")
    /* renamed from: s82.d0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f272192d;

        /* renamed from: f */
        public final /* synthetic */ String f272194f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f272194f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C68059d0.this.new b(this.f272194f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f272192d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 value = C68059d0.this.getToastState().getValue();
                String str = this.f272194f;
                this.f272192d = 1;
                if (C2749h3.m10859e(value, str, null, null, this, 6, null) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C68059d0(@NotNull ContextInput contextInput, @NotNull IdentityClientInfoInput identityClientInfo, @NotNull C0083j verifyMutationViewModel, @NotNull C0083j resendMutationViewModel, @NotNull IdentityAddIdentifierByOTPFormSuccessResponse identityAddIdentifierByOTPFormSuccessResponse, @NotNull AbstractC84087k0 dispatcher, @NotNull C71867l atoProcessor) {
        String timerText;
        super(atoProcessor);
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(identityClientInfo, "identityClientInfo");
        Intrinsics.checkNotNullParameter(verifyMutationViewModel, "verifyMutationViewModel");
        Intrinsics.checkNotNullParameter(resendMutationViewModel, "resendMutationViewModel");
        Intrinsics.checkNotNullParameter(identityAddIdentifierByOTPFormSuccessResponse, "identityAddIdentifierByOTPFormSuccessResponse");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        this.contextInput = contextInput;
        this.identityClientInfo = identityClientInfo;
        this.verifyMutationViewModel = verifyMutationViewModel;
        this.resendMutationViewModel = resendMutationViewModel;
        this.identityAddIdentifierByOTPFormSuccessResponse = identityAddIdentifierByOTPFormSuccessResponse;
        this.dispatcher = dispatcher;
        IdentityResendCodeButton identityResendCodeButtonM213579k = C68054b.m213579k(identityAddIdentifierByOTPFormSuccessResponse);
        int maxTimerInSeconds = identityResendCodeButtonM213579k != null ? identityResendCodeButtonM213579k.getMaxTimerInSeconds() : 30;
        this.maxTimerSecond = maxTimerInSeconds;
        IdentityResendCodeButton identityResendCodeButtonM213579k2 = C68054b.m213579k(identityAddIdentifierByOTPFormSuccessResponse);
        LoginUITertiaryButton loginUITertiaryButtonM213584p = identityResendCodeButtonM213579k2 != null ? C68054b.m213584p(identityResendCodeButtonM213579k2) : null;
        this.resendButton = loginUITertiaryButtonM213584p;
        this.timerPlaceHolder = "RESEND_TIMER";
        IdentityResendCodeButton identityResendCodeButtonM213579k3 = C68054b.m213579k(identityAddIdentifierByOTPFormSuccessResponse);
        String str = (identityResendCodeButtonM213579k3 == null || (timerText = identityResendCodeButtonM213579k3.getTimerText()) == null) ? "Resend code in RESEND_TIMERs" : timerText;
        this.timerTextTemplate = str;
        this.validations = C68054b.m213578j(identityAddIdentifierByOTPFormSuccessResponse);
        String primary = loginUITertiaryButtonM213584p != null ? loginUITertiaryButtonM213584p.getPrimary() : null;
        primary = primary == null ? "" : primary;
        this.resendButtonPrimary = primary;
        Boolean bool = Boolean.FALSE;
        this.continueButtonLoadingState = C53513x2.m167685f(bool, null, 2, null);
        this.errorMessageState = C53513x2.m167685f("", null, 2, null);
        this.continueButtonEnableState = C53513x2.m167685f(bool, null, 2, null);
        this.resendButtonEnableState = C53513x2.m167685f(Boolean.valueOf(!(loginUITertiaryButtonM213584p != null ? loginUITertiaryButtonM213584p.getDisabled() : false)), null, 2, null);
        InterfaceC53449i1<String> interfaceC53449i1M167685f = C53513x2.m167685f(primary, null, 2, null);
        this.resendButtonTextState = interfaceC53449i1M167685f;
        this.errorBannerState = C53513x2.m167685f(null, null, 2, null);
        this.errorScreenState = C53513x2.m167685f(null, null, 2, null);
        this.toastState = C53513x2.m167685f(new C2749h3(), null, 2, null);
        this.otpContext = C5629u0.m25784a(null);
        this.verifyOtpAtoList = new ArrayList();
        this.resendOtpAtoList = new ArrayList();
        this.verifyOtpInitialAtoList = new ArrayList();
        this.resendOtpInitialAtoList = new ArrayList();
        this.numberInputState = C53513x2.m167685f("", null, 2, null);
        interfaceC53449i1M167685f.setValue(C41405k.m130407J(str, "RESEND_TIMER", String.valueOf(maxTimerInSeconds), false, 4, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* renamed from: S3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m213591S3(s82.C68059d0 r6, uz2.AbstractC76863d r7) {
        /*
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7 instanceof uz2.AbstractC76863d.Error
            java.lang.String r1 = "LoginTelemetry.ResendSmsOtpMutation"
            if (r0 == 0) goto L28
            n0.i1<kotlin.Pair<s82.a, java.lang.Throwable>> r0 = r6.errorScreenState
            kotlin.Pair r2 = new kotlin.Pair
            s82.a r3 = s82.EnumC68052a.f272142e
            uz2.d$a r7 = (uz2.AbstractC76863d.Error) r7
            java.lang.Throwable r4 = r7.getThrowable()
            r2.<init>(r3, r4)
            r0.setValue(r2)
            tz2.u r6 = r6.telemetry
            if (r6 == 0) goto Lbf
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36444d(r6, r1, r7)
            kotlin.Unit r6 = kotlin.Unit.f159932a
            goto Lbf
        L28:
            boolean r0 = r7 instanceof uz2.AbstractC76863d.Success
            if (r0 == 0) goto Lbd
            dw.v0 r0 = s82.C68054b.m213582n(r7)
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L77
            aw3.e0<java.lang.String> r4 = r6.otpContext
            java.lang.String r5 = r0.getResendOTPContext()
            r4.setValue(r5)
            java.lang.String r4 = s82.C68054b.m213585q(r0)
            if (r4 == 0) goto L46
            r6.m213596d4(r4)
        L46:
            tz2.v r4 = r6.tracking
            if (r4 == 0) goto L61
            java.util.List r5 = r0.m69160b()
            if (r5 == 0) goto L61
            java.lang.Object r5 = kotlin.collections.CollectionsKt.m123365x0(r5, r2)
            dw.v0$b r5 = (p191dw.IdentityAddPhoneResendOTPSubmitSuccessResponse.Analytic) r5
            if (r5 == 0) goto L61
            fw.u0 r5 = r5.getIdentityAnalyticsOutcomeEvent()
            if (r5 == 0) goto L61
            com.p063eg.shareduicomponents.identity.common.C9318y0.m36582b(r5, r4)
        L61:
            java.util.List r0 = r0.m69159a()
            if (r0 == 0) goto L6a
            r6.m213629f4(r0)
        L6a:
            tz2.u r0 = r6.telemetry
            if (r0 == 0) goto L74
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36446f(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f159932a
            goto L75
        L74:
            r0 = r3
        L75:
            if (r0 != 0) goto Lbf
        L77:
            dw.q0 r0 = s82.C68054b.m213572d(r7)
            if (r0 == 0) goto L91
            java.util.List r4 = r0.m68934a()
            if (r4 == 0) goto L86
            r6.m213628e4(r4)
        L86:
            ke.h3 r0 = s82.C68054b.m213570b(r0)
            if (r0 == 0) goto L91
            n0.i1<ke.h3> r4 = r6.errorBannerState
            r4.setValue(r0)
        L91:
            tz2.v r0 = r6.tracking
            if (r0 == 0) goto Lb2
            dw.q0 r7 = s82.C68054b.m213572d(r7)
            if (r7 == 0) goto Lb2
            java.util.List r7 = r7.m68935b()
            if (r7 == 0) goto Lb2
            java.lang.Object r7 = kotlin.collections.CollectionsKt.m123365x0(r7, r2)
            dw.q0$b r7 = (p191dw.IdentityAddPhoneResendOTPSubmitFailureResponse.Analytic) r7
            if (r7 == 0) goto Lb2
            fw.u0 r7 = r7.getIdentityAnalyticsOutcomeEvent()
            if (r7 == 0) goto Lb2
            com.p063eg.shareduicomponents.identity.common.C9318y0.m36582b(r7, r0)
        Lb2:
            tz2.u r6 = r6.telemetry
            if (r6 == 0) goto Lbf
            r7 = 2
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36445e(r6, r1, r3, r7, r3)
            kotlin.Unit r6 = kotlin.Unit.f159932a
            goto Lbf
        Lbd:
            kotlin.Unit r6 = kotlin.Unit.f159932a
        Lbf:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s82.C68059d0.m213591S3(s82.d0, uz2.d):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* renamed from: U3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m213592U3(s82.C68059d0 r6, kotlin.jvm.functions.Function2 r7, uz2.AbstractC76863d r8) {
        /*
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8 instanceof uz2.AbstractC76863d.Success
            java.lang.String r1 = "LoginTelemetry.VerifySmsOtpMutation"
            if (r0 == 0) goto La8
            dw.p1 r0 = s82.C68054b.m213583o(r8)
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L5d
            aw3.e0<java.lang.String> r4 = r6.otpContext
            java.lang.String r5 = r0.getRedirectionContext()
            r4.setValue(r5)
            java.lang.String r4 = r0.getRedirectionContext()
            dw.p1$b r5 = r0.getToast()
            if (r5 == 0) goto L31
            ge.ua r5 = r5.getEgdsToast()
            if (r5 == 0) goto L31
            java.lang.String r5 = r5.getText()
            goto L32
        L31:
            r5 = r3
        L32:
            r7.invoke(r4, r5)
            tz2.v r7 = r6.tracking
            if (r7 == 0) goto L50
            java.util.List r0 = r0.m68888a()
            if (r0 == 0) goto L50
            java.lang.Object r0 = kotlin.collections.CollectionsKt.m123365x0(r0, r2)
            dw.p1$a r0 = (p191dw.IdentityAddPhoneVerifyOTPSubmitSuccessResponse.Analytic) r0
            if (r0 == 0) goto L50
            fw.u0 r0 = r0.getIdentityAnalyticsOutcomeEvent()
            if (r0 == 0) goto L50
            com.p063eg.shareduicomponents.identity.common.C9318y0.m36582b(r0, r7)
        L50:
            tz2.u r7 = r6.telemetry
            if (r7 == 0) goto L5a
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36446f(r7, r1)
            kotlin.Unit r7 = kotlin.Unit.f159932a
            goto L5b
        L5a:
            r7 = r3
        L5b:
            if (r7 != 0) goto Lce
        L5d:
            dw.k1 r7 = s82.C68054b.m213573e(r8)
            if (r7 == 0) goto L7c
            java.util.List r0 = r7.m68672a()
            r6.m213630g4(r0)
            ke.h3 r7 = s82.C68054b.m213571c(r7)
            if (r7 == 0) goto L7c
            n0.i1<ke.h3> r0 = r6.errorBannerState
            r0.setValue(r7)
            n0.i1<java.lang.Boolean> r7 = r6.continueButtonLoadingState
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.setValue(r0)
        L7c:
            tz2.v r7 = r6.tracking
            if (r7 == 0) goto L9d
            dw.k1 r8 = s82.C68054b.m213573e(r8)
            if (r8 == 0) goto L9d
            java.util.List r8 = r8.m68673b()
            if (r8 == 0) goto L9d
            java.lang.Object r8 = kotlin.collections.CollectionsKt.m123365x0(r8, r2)
            dw.k1$b r8 = (p191dw.IdentityAddPhoneVerifyOTPSubmitFailureResponse.Analytic) r8
            if (r8 == 0) goto L9d
            fw.u0 r8 = r8.getIdentityAnalyticsOutcomeEvent()
            if (r8 == 0) goto L9d
            com.p063eg.shareduicomponents.identity.common.C9318y0.m36582b(r8, r7)
        L9d:
            tz2.u r6 = r6.telemetry
            if (r6 == 0) goto Lce
            r7 = 2
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36445e(r6, r1, r3, r7, r3)
            kotlin.Unit r6 = kotlin.Unit.f159932a
            goto Lce
        La8:
            boolean r7 = r8 instanceof uz2.AbstractC76863d.Error
            if (r7 == 0) goto Lcc
            n0.i1<kotlin.Pair<s82.a, java.lang.Throwable>> r7 = r6.errorScreenState
            kotlin.Pair r0 = new kotlin.Pair
            s82.a r2 = s82.EnumC68052a.f272141d
            uz2.d$a r8 = (uz2.AbstractC76863d.Error) r8
            java.lang.Throwable r3 = r8.getThrowable()
            r0.<init>(r2, r3)
            r7.setValue(r0)
            n0.i1<java.lang.Boolean> r7 = r6.continueButtonLoadingState
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.setValue(r0)
            tz2.u r6 = r6.telemetry
            if (r6 == 0) goto Lce
            com.p063eg.shareduicomponents.identity.common.C9286i1.m36444d(r6, r1, r8)
        Lcc:
            kotlin.Unit r6 = kotlin.Unit.f159932a
        Lce:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s82.C68059d0.m213592U3(s82.d0, kotlin.jvm.functions.Function2, uz2.d):kotlin.Unit");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a4 */
    public static /* synthetic */ void m213593a4(final C68059d0 c68059d0, int i14, Function1 function1, Function0 function0, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = c68059d0.maxTimerSecond;
        }
        if ((i15 & 2) != 0) {
            function1 = new Function1() { // from class: s82.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C68059d0.m213594b4(this.f272145d, ((Integer) obj2).intValue());
                }
            };
        }
        if ((i15 & 4) != 0) {
            function0 = new Function0() { // from class: s82.b0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C68059d0.m213595c4(this.f272146d);
                }
            };
        }
        c68059d0.m213627Z3(i14, function1, function0);
    }

    /* renamed from: b4 */
    public static final Unit m213594b4(C68059d0 c68059d0, int i14) {
        c68059d0.resendButtonEnableState.setValue(Boolean.FALSE);
        c68059d0.resendButtonTextState.setValue(C41405k.m130407J(c68059d0.timerTextTemplate, c68059d0.timerPlaceHolder, String.valueOf(i14), false, 4, null));
        return Unit.f159932a;
    }

    /* renamed from: c4 */
    public static final Unit m213595c4(C68059d0 c68059d0) {
        c68059d0.resendButtonEnableState.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: d4 */
    private final void m213596d4(String msg) {
        if (msg != null) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(msg, null), 3, null);
        }
    }

    /* renamed from: i4 */
    public static /* synthetic */ boolean m213597i4(C68059d0 c68059d0, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return c68059d0.m213631h4(str, z14);
    }

    /* renamed from: B3 */
    public final void m213605B3(List<IdentityVerifyOTPAction.AccountTakeOverWidget> accountTakeOverWidgets) {
        List<Object> listM71921y;
        this.verifyOtpAtoList.clear();
        if (accountTakeOverWidgets == null || (listM71921y = C24332a.m71921y(accountTakeOverWidgets)) == null) {
            return;
        }
        C24332a.m71898b(this.verifyOtpInitialAtoList, listM71921y);
    }

    /* renamed from: C3 */
    public final void m213606C3(@NotNull List<IdentityResendOTPAction.AccountTakeOverWidget> accountTakeOverWidgets) {
        Intrinsics.checkNotNullParameter(accountTakeOverWidgets, "accountTakeOverWidgets");
        this.resendOtpInitialAtoList.addAll(C24332a.m71910n(accountTakeOverWidgets));
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC53449i1<Boolean> m213607D3() {
        return this.continueButtonEnableState;
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC53449i1<Boolean> m213608E3() {
        return this.continueButtonLoadingState;
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC53449i1<UiBanner> m213609F3() {
        return this.errorBannerState;
    }

    @NotNull
    /* renamed from: G3 */
    public final InterfaceC53449i1<String> m213610G3() {
        return this.errorMessageState;
    }

    @NotNull
    /* renamed from: H3 */
    public final InterfaceC53449i1<Pair<EnumC68052a, Throwable>> m213611H3() {
        return this.errorScreenState;
    }

    @NotNull
    /* renamed from: I3 */
    public final InterfaceC53449i1<String> m213612I3() {
        return this.numberInputState;
    }

    @NotNull
    /* renamed from: J3 */
    public final InterfaceC5597e0<String> m213613J3() {
        return this.otpContext;
    }

    @NotNull
    /* renamed from: K3 */
    public final InterfaceC53449i1<Boolean> m213614K3() {
        return this.resendButtonEnableState;
    }

    @NotNull
    /* renamed from: L3 */
    public final InterfaceC53449i1<String> m213615L3() {
        return this.resendButtonTextState;
    }

    @NotNull
    /* renamed from: M3 */
    public final List<Object> m213616M3() {
        return this.resendOtpInitialAtoList;
    }

    @NotNull
    /* renamed from: N3 */
    public final List<Object> m213617N3() {
        return this.verifyOtpInitialAtoList;
    }

    /* renamed from: O3 */
    public final void m213618O3(@NotNull Function2<? super String, ? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (m213597i4(this, this.numberInputState.getValue(), false, 2, null)) {
            m213622T3(onSuccess);
        }
    }

    /* renamed from: P3 */
    public final void m213619P3(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.numberInputState.setValue(value);
        this.continueButtonEnableState.setValue(Boolean.valueOf(m213631h4(value, true)));
    }

    /* renamed from: Q3 */
    public final void m213620Q3() {
        m213593a4(this, 0, null, null, 7, null);
        m213621R3();
    }

    /* renamed from: R3 */
    public final void m213621R3() {
        C0083j.m233s3(this.resendMutationViewModel, new IdentityAddPhoneResendOTPSubmitMutation(this.contextInput, this.identityClientInfo, new IdentityAddPhoneResendOTPSubmitRequestInput(this.resendOtpAtoList, AbstractC46506w0.INSTANCE.m146518b(this.otpContext.getValue()))), null, new Function1() { // from class: s82.c0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C68059d0.m213591S3(this.f272159d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: T3 */
    public final void m213622T3(final Function2<? super String, ? super String, Unit> onSuccess) {
        this.errorBannerState.setValue(null);
        this.continueButtonLoadingState.setValue(Boolean.TRUE);
        C0083j.m233s3(this.verifyMutationViewModel, new IdentityAddPhoneVerifyOTPSubmitMutation(this.contextInput, this.identityClientInfo, new IdentityAddPhoneVerifyOTPSubmitRequestInput(this.verifyOtpAtoList, this.numberInputState.getValue(), AbstractC46506w0.INSTANCE.m146518b(this.otpContext.getValue()))), null, new Function1() { // from class: s82.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C68059d0.m213592U3(this.f272313d, onSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: V3 */
    public final void m213623V3(@NotNull List<IdentityAccountTakeOverInput> identityAccountTakeOverInputs) {
        Intrinsics.checkNotNullParameter(identityAccountTakeOverInputs, "identityAccountTakeOverInputs");
        C24332a.m71898b(this.resendOtpAtoList, identityAccountTakeOverInputs);
    }

    /* renamed from: W3 */
    public final void m213624W3(InterfaceC74589u interfaceC74589u) {
        this.telemetry = interfaceC74589u;
    }

    /* renamed from: X3 */
    public final void m213625X3(InterfaceC74590v interfaceC74590v) {
        this.tracking = interfaceC74590v;
    }

    /* renamed from: Y3 */
    public final void m213626Y3(@NotNull List<IdentityAccountTakeOverInput> identityAccountTakeOverInputs) {
        Intrinsics.checkNotNullParameter(identityAccountTakeOverInputs, "identityAccountTakeOverInputs");
        C24332a.m71898b(this.verifyOtpAtoList, identityAccountTakeOverInputs);
    }

    /* renamed from: Z3 */
    public final void m213627Z3(int total, @NotNull Function1<? super Integer, Unit> onStart, @NotNull Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (this.countDownTimer == null) {
            onStart.invoke(Integer.valueOf(total));
            a aVar = new a(total, this, onFinish, C4089e1.m18680a(this), this.dispatcher);
            this.countDownTimer = aVar;
            aVar.m213589d();
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: e4 */
    public final void m213628e4(List<IdentityAddPhoneResendOTPSubmitFailureResponse.AccountTakeOverWidget> accountTakeOverWidgets) {
        this.resendOtpAtoList.clear();
        C24332a.m71898b(this.resendOtpInitialAtoList, C24332a.m71911o(accountTakeOverWidgets));
    }

    /* renamed from: f4 */
    public final void m213629f4(List<IdentityAddPhoneResendOTPSubmitSuccessResponse.AccountTakeOverWidget> accountTakeOverWidgets) {
        this.resendOtpAtoList.clear();
        C24332a.m71898b(this.resendOtpInitialAtoList, C24332a.m71912p(accountTakeOverWidgets));
    }

    /* renamed from: g4 */
    public final void m213630g4(List<IdentityAddPhoneVerifyOTPSubmitFailureResponse.AccountTakeOverWidget> accountTakeOverWidgets) {
        List<Object> listM71920x;
        this.verifyOtpAtoList.clear();
        if (accountTakeOverWidgets == null || (listM71920x = C24332a.m71920x(accountTakeOverWidgets)) == null) {
            return;
        }
        C24332a.m71898b(this.verifyOtpInitialAtoList, listM71920x);
    }

    @NotNull
    public final InterfaceC53449i1<C2749h3> getToastState() {
        return this.toastState;
    }

    /* renamed from: h4 */
    public final boolean m213631h4(String value, boolean showErrorMessage) {
        List<LoginNumberInputField.Validation> list = this.validations;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LoginRegexValidationRule loginRegexValidationRule = ((LoginNumberInputField.Validation) it.next()).getLoginRegexValidationRule();
                if (loginRegexValidationRule != null && !new Regex(loginRegexValidationRule.getRegex()).m130249b(value)) {
                    if (!showErrorMessage) {
                        return false;
                    }
                    InterfaceC53449i1<String> interfaceC53449i1 = this.errorMessageState;
                    String errorMessage = loginRegexValidationRule.getErrorMessage();
                    if (errorMessage == null) {
                        errorMessage = "Error";
                    }
                    interfaceC53449i1.setValue(errorMessage);
                    return false;
                }
            }
        }
        this.errorMessageState.setValue("");
        return true;
    }
}
