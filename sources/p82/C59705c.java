package p82;

import a03.C0083j;
import a82.C0341c;
import a82.InterfaceC0339a;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import bw.IdentityAddPhoneSendOTPSubmitMutation;
import bw.IdentitySendOTPSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import com.expedia.flights.shared.FlightsConstants;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import du3.C23268a;
import e82.C24332a;
import g82.AbstractC29130b;
import java.util.ArrayList;
import java.util.List;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.IdentityAccountTakeOverInput;
import md0.IdentityClientInfoInput;
import o82.EnumC57125a;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneReAuthenticationResponse;
import p191dw.IdentityAddPhoneSendOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneSendOTPSubmitResponse;
import p191dw.IdentityAddPhoneSendOTPSubmitSuccessResponse;
import p191dw.IdentitySendOTPAuthenticationFailureResponse;
import p191dw.IdentitySendOTPAuthenticationResponse;
import p191dw.IdentitySendOTPAuthenticationSuccessResponse;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityCancelAction;
import p251fw.IdentityDeleteAction;
import p251fw.IdentityDeleteDialog;
import p251fw.IdentityErrorSummaryBannerFragment;
import p251fw.IdentitySendCodeAction;
import p251fw.LoginBasicSelect;
import p251fw.LoginNumberInputField;
import p251fw.LoginPrimaryButton;
import q82.C62105a;
import r82.C63873b;
import r82.CustomValidationMessage;
import t72.C71867l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: InputPhoneViewModel.kt */
@Metadata(m122959d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\"0\u000b¢\u0006\u0004\b#\u0010\u0010J3\u0010*\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\u00112\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u000e0'¢\u0006\u0004\b*\u0010+JC\u00103\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,2\u0006\u0010%\u001a\u00020$2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u000e0'¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b¢\u0006\u0004\b5\u0010\u0010J\u0015\u00107\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u0011¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u000e¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\u001d\u0010A\u001a\u00020\u000e2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010\u000b¢\u0006\u0004\bA\u0010\u0010J\u0018\u0010D\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020BH\u0096\u0001¢\u0006\u0004\bD\u0010EJ=\u0010L\u001a\u00020\u000e2\b\u0010G\u001a\u0004\u0018\u00010F2!\u0010K\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020\u000e0'H\u0096\u0001¢\u0006\u0004\bL\u0010MJ\u001a\u0010O\u001a\u00020\u000e2\b\u0010G\u001a\u0004\u0018\u00010NH\u0096\u0001¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bQ\u0010:R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR$\u0010[\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u00108R$\u0010_\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010Y\"\u0004\b^\u00108R$\u0010c\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010W\u001a\u0004\ba\u0010Y\"\u0004\bb\u00108R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00110d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR \u0010m\u001a\b\u0012\u0004\u0012\u00020\u00110h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001c\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010n0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010fR\u001c\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010fR*\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010j\u001a\u0004\bt\u0010l\"\u0004\bu\u0010vR\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001b0h8\u0006¢\u0006\f\n\u0004\bx\u0010j\u001a\u0004\by\u0010lR$\u0010~\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010W\u001a\u0004\b|\u0010Y\"\u0004\b}\u00108R\"\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R#\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\f0\u0085\u00018\u0006¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\"0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0087\u0001R\u0016\u0010\u008e\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010YR\u001e\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010n0h8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010lR\u001e\u0010\u0092\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0h8\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010lR\u001d\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u007f8\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0083\u0001R*\u0010\u0099\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0095\u00010\u007f8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0083\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009d\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009a\u00010\u007f8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u009b\u0001\u0010\u0083\u0001\"\u0006\b\u009c\u0001\u0010\u0098\u0001¨\u0006\u009e\u0001"}, m122960d2 = {"Lp82/c;", "La82/a;", "Lg82/b;", "La03/j;", "sharedUIMutationsViewModel", "La82/c;", "deleteMobileNumberDialogViewModelDelegate", "Lt72/l;", "atoProcessor", "<init>", "(La03/j;La82/c;Lt72/l;)V", "", "", "list", "", "v3", "(Ljava/util/List;)V", "", "defaultValue", "Lfw/q8$b;", "customValidations", "K3", "(Ljava/lang/String;Ljava/util/List;)V", "Lfw/x7$a;", "countryOptions", "J3", "(Ljava/util/List;Ljava/util/List;)V", "", "isLoading", "()Z", "Lo82/a;", "button", "X3", "(Lo82/a;)V", "Lmd0/yh1;", "W3", "Lmd0/u40;", "contextInput", "sendOTPContext", "Lkotlin/Function1;", "Ldw/a4;", "onSuccess", "M3", "(Lmd0/u40;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lmd0/sj1;", "identityClientInfoInput", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetry", "Ldw/g1;", "O3", "(Lmd0/sj1;Lmd0/u40;Ltz2/v;Ltz2/u;Lkotlin/jvm/functions/Function1;)V", "H3", "value", "Z3", "(Ljava/lang/String;)V", "I3", "()V", "Lfw/a9;", "loginPrimaryButton", "V3", "(Lfw/a9;)V", "Ldw/n0$a;", "accountTakeOverWidgets", "U3", "Lfw/i2;", "dialog", "Y3", "(Lfw/i2;)V", "Lfw/e2;", "action", "Lkotlin/ParameterName;", "name", "toast", "onSuccessDelete", "D1", "(Lfw/e2;Lkotlin/jvm/functions/Function1;)V", "Lfw/n1;", "I", "(Lfw/n1;)V", "B", "e", "La03/j;", PhoneLaunchActivity.TAG, "La82/c;", "g", "Ljava/lang/String;", "A3", "()Ljava/lang/String;", "S3", "countryCodeLabel", "h", "z3", "R3", "countryCode", "i", "y3", "Q3", "contactNumber", "Law3/e0;", "j", "Law3/e0;", "_numberFieldErrorState", "Law3/s0;", "k", "Law3/s0;", "E3", "()Law3/s0;", "numberFieldErrorState", "Lr82/a;", "l", "_numberFieldMessageState", "m", "_showLoading", "n", "G3", "setShowLoading", "(Law3/s0;)V", "showLoading", "o", "L3", "isSendCodeButtonEnabled", "p", "getOtpContext", "T3", "otpContext", "Ln0/i1;", "q", "Ln0/i1;", "x3", "()Ln0/i1;", "closeState", "", "r", "Ljava/util/List;", "w3", "()Ljava/util/List;", "atoList", "s", "sendCodeATOInputs", "D3", "formattedPhoneNumber", "F3", "numberFieldMessageState", "T1", "deletePhoneNumberDialogState", "O0", "showDeletePhoneLoading", "Lke/h3;", "B3", "setErrorState", "(Ln0/i1;)V", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "", "C3", "setExceptionState", "exceptionState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p82.c */
/* loaded from: classes19.dex */
public final class C59705c extends AbstractC29130b implements InterfaceC0339a {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C0341c deleteMobileNumberDialogViewModelDelegate;

    /* renamed from: g, reason: from kotlin metadata */
    public String countryCodeLabel;

    /* renamed from: h, reason: from kotlin metadata */
    public String countryCode;

    /* renamed from: i, reason: from kotlin metadata */
    public String contactNumber;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _numberFieldErrorState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> numberFieldErrorState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CustomValidationMessage> _numberFieldMessageState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC57125a> _showLoading;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<? extends EnumC57125a> showLoading;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isSendCodeButtonEnabled;

    /* renamed from: p, reason: from kotlin metadata */
    public String otpContext;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> closeState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<Object> atoList;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> sendCodeATOInputs;

    /* compiled from: InputPhoneViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lo82/a;", "showLoading", "Lr82/a;", "numberFieldMessage", "", "<anonymous>", "(Lo82/a;Lr82/a;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.smsotp.inputPhoneNumber.viewModels.InputPhoneViewModel$isSendCodeButtonEnabled$1", m123675f = "InputPhoneViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: p82.c$a */
    public static final class a extends SuspendLambda implements Function3<EnumC57125a, CustomValidationMessage, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f237207d;

        /* renamed from: e */
        public /* synthetic */ Object f237208e;

        /* renamed from: f */
        public /* synthetic */ Object f237209f;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f237207d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EnumC57125a enumC57125a = (EnumC57125a) this.f237208e;
            CustomValidationMessage customValidationMessage = (CustomValidationMessage) this.f237209f;
            boolean z14 = false;
            boolean z15 = enumC57125a == null;
            boolean z16 = customValidationMessage != null && customValidationMessage.m198684c();
            if (z15 && !z16) {
                z14 = true;
            }
            return Boxing.m123669a(z14);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(EnumC57125a enumC57125a, CustomValidationMessage customValidationMessage, Continuation<? super Boolean> continuation) {
            a aVar = new a(continuation);
            aVar.f237208e = enumC57125a;
            aVar.f237209f = customValidationMessage;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59705c(@NotNull C0083j sharedUIMutationsViewModel, @NotNull C0341c deleteMobileNumberDialogViewModelDelegate, @NotNull C71867l atoProcessor) {
        super(atoProcessor);
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(deleteMobileNumberDialogViewModelDelegate, "deleteMobileNumberDialogViewModelDelegate");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.deleteMobileNumberDialogViewModelDelegate = deleteMobileNumberDialogViewModelDelegate;
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a("");
        this._numberFieldErrorState = interfaceC5597e0M25784a;
        this.numberFieldErrorState = C5608k.m25678b(interfaceC5597e0M25784a);
        this._numberFieldMessageState = C5629u0.m25784a(null);
        InterfaceC5597e0<EnumC57125a> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._showLoading = interfaceC5597e0M25784a2;
        InterfaceC5625s0<? extends EnumC57125a> interfaceC5625s0M25678b = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.showLoading = interfaceC5625s0M25678b;
        this.isSendCodeButtonEnabled = C5608k.m25683d0(C5608k.m25702o(interfaceC5625s0M25678b, m186647F3(), new a(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), Boolean.TRUE);
        this.closeState = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.atoList = new ArrayList();
        this.sendCodeATOInputs = new ArrayList();
    }

    /* renamed from: N3 */
    public static final Unit m186638N3(C59705c c59705c, Function1 function1, AbstractC76863d result) {
        IdentitySendOTPSubmitMutation.IdentitySendOTPAuthenticateSubmit identitySendOTPAuthenticateSubmit;
        Intrinsics.checkNotNullParameter(result, "result");
        IdentitySendOTPSubmitMutation.Data data = (IdentitySendOTPSubmitMutation.Data) result.mo240752a();
        IdentitySendOTPAuthenticationResponse identitySendOTPAuthenticationResponse = (data == null || (identitySendOTPAuthenticateSubmit = data.getIdentitySendOTPAuthenticateSubmit()) == null) ? null : identitySendOTPAuthenticateSubmit.getIdentitySendOTPAuthenticationResponse();
        if (result instanceof AbstractC76863d.Error) {
            c59705c.m186644C3().setValue(((AbstractC76863d.Error) result).getThrowable());
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            if ((identitySendOTPAuthenticationResponse != null ? identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationSuccessResponse() : null) != null) {
                function1.invoke(identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationSuccessResponse());
            } else {
                if ((identitySendOTPAuthenticationResponse != null ? identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationFailureResponse() : null) != null) {
                    List<IdentitySendOTPAuthenticationFailureResponse.AccountTakeOverWidget> listM69072a = identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationFailureResponse().m69072a();
                    List<? extends Object> listM71903g = listM69072a != null ? C24332a.m71903g(listM69072a) : null;
                    if (listM71903g == null) {
                        listM71903g = C41063f.m123527n();
                    }
                    c59705c.m186644C3().setValue(new IllegalStateException());
                    c59705c.m186666v3(listM71903g);
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: P3 */
    public static final Unit m186639P3(C59705c c59705c, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v, Function1 function1, AbstractC76863d result) {
        IdentityAddPhoneSendOTPSubmitFailureResponse.Analytic analytic;
        List<? extends Object> listM71915s;
        IdentityAddPhoneSendOTPSubmitResponse identityAddPhoneSendOTPSubmitResponse;
        IdentityAddPhoneSendOTPSubmitFailureResponse identityAddPhoneSendOTPSubmitFailureResponse;
        IdentityAddPhoneSendOTPSubmitFailureResponse.Banner banner;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        IdentityAddPhoneSendOTPSubmitResponse identityAddPhoneSendOTPSubmitResponse2;
        List<? extends Object> listM71900d;
        IdentityAddPhoneSendOTPSubmitSuccessResponse.Analytic analytic2;
        IdentityAddPhoneSendOTPSubmitResponse identityAddPhoneSendOTPSubmitResponse3;
        Intrinsics.checkNotNullParameter(result, "result");
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent = null;
        if (result instanceof AbstractC76863d.Error) {
            c59705c._showLoading.setValue(null);
            c59705c.m186644C3().setValue(((AbstractC76863d.Error) result).getThrowable());
            C9286i1.m36445e(interfaceC74589u, "LoginTelemetry.InputPhoneMutation", null, 2, null);
        } else if (result instanceof AbstractC76863d.Success) {
            c59705c._showLoading.setValue(null);
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            IdentityAddPhoneSendOTPSubmitMutation.IdentityAddPhoneSendOTPSubmit identityAddPhoneSendOTPSubmit = ((IdentityAddPhoneSendOTPSubmitMutation.Data) success.mo240752a()).getIdentityAddPhoneSendOTPSubmit();
            IdentityAddPhoneSendOTPSubmitSuccessResponse identityAddPhoneSendOTPSubmitSuccessResponse = (identityAddPhoneSendOTPSubmit == null || (identityAddPhoneSendOTPSubmitResponse3 = identityAddPhoneSendOTPSubmit.getIdentityAddPhoneSendOTPSubmitResponse()) == null) ? null : identityAddPhoneSendOTPSubmitResponse3.getIdentityAddPhoneSendOTPSubmitSuccessResponse();
            if (identityAddPhoneSendOTPSubmitSuccessResponse != null) {
                List<IdentityAddPhoneSendOTPSubmitSuccessResponse.Analytic> listM68519a = identityAddPhoneSendOTPSubmitSuccessResponse.m68519a();
                if (listM68519a != null && (analytic2 = (IdentityAddPhoneSendOTPSubmitSuccessResponse.Analytic) CollectionsKt.m123365x0(listM68519a, 0)) != null) {
                    identityAnalyticsOutcomeEvent = analytic2.getIdentityAnalyticsOutcomeEvent();
                }
                if (identityAnalyticsOutcomeEvent != null) {
                    C9318y0.m36582b(identityAnalyticsOutcomeEvent, interfaceC74590v);
                }
                c59705c.sendCodeATOInputs.clear();
                List<IdentityAddPhoneSendOTPSubmitSuccessResponse.BackButtonATOWidget> listM68520b = identityAddPhoneSendOTPSubmitSuccessResponse.m68520b();
                if (listM68520b != null && (listM71900d = C24332a.m71900d(listM68520b)) != null) {
                    c59705c.m186666v3(listM71900d);
                }
                function1.invoke(identityAddPhoneSendOTPSubmitSuccessResponse);
                C9286i1.m36446f(interfaceC74589u, "LoginTelemetry.InputPhoneMutation");
            } else {
                IdentityAddPhoneSendOTPSubmitMutation.IdentityAddPhoneSendOTPSubmit identityAddPhoneSendOTPSubmit2 = ((IdentityAddPhoneSendOTPSubmitMutation.Data) success.mo240752a()).getIdentityAddPhoneSendOTPSubmit();
                IdentityAddPhoneSendOTPSubmitFailureResponse identityAddPhoneSendOTPSubmitFailureResponse2 = (identityAddPhoneSendOTPSubmit2 == null || (identityAddPhoneSendOTPSubmitResponse2 = identityAddPhoneSendOTPSubmit2.getIdentityAddPhoneSendOTPSubmitResponse()) == null) ? null : identityAddPhoneSendOTPSubmitResponse2.getIdentityAddPhoneSendOTPSubmitFailureResponse();
                if (identityAddPhoneSendOTPSubmitFailureResponse2 != null) {
                    InterfaceC53449i1<UiBanner> interfaceC53449i1M186643B3 = c59705c.m186643B3();
                    IdentityAddPhoneSendOTPSubmitMutation.IdentityAddPhoneSendOTPSubmit identityAddPhoneSendOTPSubmit3 = ((IdentityAddPhoneSendOTPSubmitMutation.Data) success.mo240752a()).getIdentityAddPhoneSendOTPSubmit();
                    interfaceC53449i1M186643B3.setValue((identityAddPhoneSendOTPSubmit3 == null || (identityAddPhoneSendOTPSubmitResponse = identityAddPhoneSendOTPSubmit3.getIdentityAddPhoneSendOTPSubmitResponse()) == null || (identityAddPhoneSendOTPSubmitFailureResponse = identityAddPhoneSendOTPSubmitResponse.getIdentityAddPhoneSendOTPSubmitFailureResponse()) == null || (banner = identityAddPhoneSendOTPSubmitFailureResponse.getBanner()) == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) ? null : summary.getUiBanner());
                    c59705c.sendCodeATOInputs.clear();
                    List<IdentityAddPhoneSendOTPSubmitFailureResponse.AccountTakeOverWidget> listM69288a = identityAddPhoneSendOTPSubmitFailureResponse2.m69288a();
                    if (listM69288a != null && (listM71915s = C24332a.m71915s(listM69288a)) != null) {
                        c59705c.m186666v3(listM71915s);
                    }
                    List<IdentityAddPhoneSendOTPSubmitFailureResponse.Analytic> listM69289b = identityAddPhoneSendOTPSubmitFailureResponse2.m69289b();
                    IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent2 = (listM69289b == null || (analytic = (IdentityAddPhoneSendOTPSubmitFailureResponse.Analytic) CollectionsKt.m123365x0(listM69289b, 0)) == null) ? null : analytic.getIdentityAnalyticsOutcomeEvent();
                    if (identityAnalyticsOutcomeEvent2 != null) {
                        C9318y0.m36582b(identityAnalyticsOutcomeEvent2, interfaceC74590v);
                    }
                    C9286i1.m36445e(interfaceC74589u, "LoginTelemetry.InputPhoneMutation", null, 2, null);
                }
            }
        } else if (result instanceof AbstractC76863d.Loading) {
            c59705c._showLoading.setValue(EnumC57125a.f226393e);
            c59705c.m186643B3().setValue(null);
        }
        return Unit.f159932a;
    }

    /* renamed from: A3, reason: from getter */
    public final String getCountryCodeLabel() {
        return this.countryCodeLabel;
    }

    @Override // a82.InterfaceC0339a
    /* renamed from: B */
    public void mo936B() {
        this.deleteMobileNumberDialogViewModelDelegate.mo936B();
    }

    @NotNull
    /* renamed from: B3 */
    public InterfaceC53449i1<UiBanner> m186643B3() {
        return this.deleteMobileNumberDialogViewModelDelegate.m944q3();
    }

    @NotNull
    /* renamed from: C3 */
    public InterfaceC53449i1<Throwable> m186644C3() {
        return this.deleteMobileNumberDialogViewModelDelegate.m945r3();
    }

    @Override // a82.InterfaceC0339a
    /* renamed from: D1 */
    public void mo937D1(IdentityDeleteAction action, @NotNull Function1<? super String, Unit> onSuccessDelete) {
        Intrinsics.checkNotNullParameter(onSuccessDelete, "onSuccessDelete");
        this.deleteMobileNumberDialogViewModelDelegate.mo937D1(action, onSuccessDelete);
    }

    /* renamed from: D3 */
    public final String m186645D3() {
        String str = this.countryCode;
        if (str == null) {
            str = "";
        }
        String str2 = this.contactNumber;
        return FlightsConstants.PLUS_OPERATOR + str + (str2 != null ? str2 : "");
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC5625s0<String> m186646E3() {
        return this.numberFieldErrorState;
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC5625s0<CustomValidationMessage> m186647F3() {
        return C5608k.m25678b(this._numberFieldMessageState);
    }

    @NotNull
    /* renamed from: G3 */
    public final InterfaceC5625s0<EnumC57125a> m186648G3() {
        return this.showLoading;
    }

    /* renamed from: H3 */
    public final void m186649H3(@NotNull List<LoginNumberInputField.CustomValidation> customValidations) {
        Intrinsics.checkNotNullParameter(customValidations, "customValidations");
        this._numberFieldMessageState.setValue(C63873b.m198685a(m186645D3(), customValidations));
    }

    @Override // a82.InterfaceC0339a
    /* renamed from: I */
    public void mo938I(IdentityCancelAction action) {
        this.deleteMobileNumberDialogViewModelDelegate.mo938I(action);
    }

    /* renamed from: I3 */
    public final void m186650I3() {
        m186643B3().setValue(null);
    }

    /* renamed from: J3 */
    public final void m186651J3(@NotNull List<LoginBasicSelect.Option> countryOptions, @NotNull List<LoginNumberInputField.CustomValidation> customValidations) {
        String value;
        String label;
        Intrinsics.checkNotNullParameter(countryOptions, "countryOptions");
        Intrinsics.checkNotNullParameter(customValidations, "customValidations");
        if (this.countryCode == null || this.countryCodeLabel == null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : countryOptions) {
                if (Intrinsics.m123810e(((LoginBasicSelect.Option) obj).getSelected(), Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
            LoginBasicSelect.Option option = (LoginBasicSelect.Option) CollectionsKt.m123365x0(arrayList, 0);
            String str = "";
            if (option == null || (value = option.getValue()) == null) {
                value = "";
            }
            this.countryCode = value;
            if (option != null && (label = option.getLabel()) != null) {
                str = label;
            }
            this.countryCodeLabel = str;
            m186649H3(customValidations);
        }
    }

    /* renamed from: K3 */
    public final void m186652K3(@NotNull String defaultValue, @NotNull List<LoginNumberInputField.CustomValidation> customValidations) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(customValidations, "customValidations");
        if (this.contactNumber == null) {
            this.contactNumber = defaultValue;
            m186649H3(customValidations);
        }
    }

    @NotNull
    /* renamed from: L3 */
    public final InterfaceC5625s0<Boolean> m186653L3() {
        return this.isSendCodeButtonEnabled;
    }

    /* renamed from: M3 */
    public final void m186654M3(@NotNull ContextInput contextInput, String sendOTPContext, @NotNull final Function1<? super IdentitySendOTPAuthenticationSuccessResponse, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C0083j.m233s3(this.sharedUIMutationsViewModel, C62105a.f246947a.m193520b(contextInput, this.sendCodeATOInputs, sendOTPContext), null, new Function1() { // from class: p82.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C59705c.m186638N3(this.f237190d, onSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @Override // a82.InterfaceC0339a
    @NotNull
    /* renamed from: O0 */
    public InterfaceC53449i1<Boolean> mo939O0() {
        return this.deleteMobileNumberDialogViewModelDelegate.mo939O0();
    }

    /* renamed from: O3 */
    public final void m186655O3(@NotNull IdentityClientInfoInput identityClientInfoInput, @NotNull ContextInput contextInput, @NotNull final InterfaceC74590v tracking, @NotNull final InterfaceC74589u telemetry, @NotNull final Function1<? super IdentityAddPhoneSendOTPSubmitSuccessResponse, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(identityClientInfoInput, "identityClientInfoInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C0083j.m233s3(this.sharedUIMutationsViewModel, C62105a.f246947a.m193521c(contextInput, identityClientInfoInput, m186645D3(), this.sendCodeATOInputs, this.otpContext), null, new Function1() { // from class: p82.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C59705c.m186639P3(this.f237186d, telemetry, tracking, onSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: Q3 */
    public final void m186656Q3(String str) {
        this.contactNumber = str;
    }

    /* renamed from: R3 */
    public final void m186657R3(String str) {
        this.countryCode = str;
    }

    /* renamed from: S3 */
    public final void m186658S3(String str) {
        this.countryCodeLabel = str;
    }

    @Override // a82.InterfaceC0339a
    @NotNull
    /* renamed from: T1 */
    public InterfaceC5625s0<IdentityDeleteDialog> mo940T1() {
        return this.deleteMobileNumberDialogViewModelDelegate.mo940T1();
    }

    /* renamed from: T3 */
    public final void m186659T3(String str) {
        this.otpContext = str;
    }

    /* renamed from: U3 */
    public final void m186660U3(List<IdentityAddPhoneReAuthenticationResponse.AccountTakeOverWidget> accountTakeOverWidgets) {
        List<? extends Object> listM71916t;
        this.sendCodeATOInputs.clear();
        if (accountTakeOverWidgets == null || (listM71916t = C24332a.m71916t(accountTakeOverWidgets)) == null) {
            return;
        }
        m186666v3(listM71916t);
    }

    /* renamed from: V3 */
    public final void m186661V3(LoginPrimaryButton loginPrimaryButton) {
        List<? extends Object> listM71914r;
        LoginPrimaryButton.Action action;
        IdentitySendCodeAction identitySendCodeAction;
        this.sendCodeATOInputs.clear();
        List<IdentitySendCodeAction.AccountTakeOverWidget> listM84330a = (loginPrimaryButton == null || (action = loginPrimaryButton.getAction()) == null || (identitySendCodeAction = action.getIdentitySendCodeAction()) == null) ? null : identitySendCodeAction.m84330a();
        if (listM84330a == null || (listM71914r = C24332a.m71914r(listM84330a)) == null) {
            return;
        }
        m186666v3(listM71914r);
    }

    /* renamed from: W3 */
    public final void m186662W3(@NotNull List<IdentityAccountTakeOverInput> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C24332a.m71898b(this.sendCodeATOInputs, list);
    }

    /* renamed from: X3 */
    public final void m186663X3(@NotNull EnumC57125a button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this._showLoading.setValue(button);
    }

    /* renamed from: Y3 */
    public void m186664Y3(@NotNull IdentityDeleteDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.deleteMobileNumberDialogViewModelDelegate.m948v3(dialog);
    }

    /* renamed from: Z3 */
    public final void m186665Z3(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._numberFieldErrorState.setValue(value);
    }

    public final boolean isLoading() {
        return this._showLoading.getValue() != null;
    }

    /* renamed from: v3 */
    public final void m186666v3(List<? extends Object> list) {
        C24332a.m71898b(this.atoList, list);
    }

    @NotNull
    /* renamed from: w3 */
    public final List<Object> m186667w3() {
        return this.atoList;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<Boolean> m186668x3() {
        return this.closeState;
    }

    /* renamed from: y3, reason: from getter */
    public final String getContactNumber() {
        return this.contactNumber;
    }

    /* renamed from: z3, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }
}
