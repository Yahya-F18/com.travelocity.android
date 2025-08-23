package k82;

import a03.C0083j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import com.expedia.cars.utils.ReqResponseLog;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import e82.C24332a;
import g82.AbstractC29130b;
import j82.C36241a;
import j82.EnumC36266z;
import java.util.ArrayList;
import java.util.List;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.IdentityAccountTakeOverInput;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentitySendEmailOTPAction;
import p191dw.IdentitySendOTPAuthenticationFailureResponse;
import p191dw.IdentitySendOTPAuthenticationSuccessResponse;
import p191dw.IdentityUserAuthenticatorsListSuccessResponse;
import p251fw.IdentitySendSMSOTPAction;
import p251fw.LoginAnalyticsInteractionEvent;
import q82.C62105a;
import t72.C71867l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: ConfirmNumberViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J^\u0010\u0018\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010*J%\u0010,\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020+0\u001eH\u0002¢\u0006\u0004\b,\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u001f0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R*\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010?R*\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00107\u001a\u0004\bB\u00109\"\u0004\bC\u0010?R\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E058\u0006¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\bG\u00109R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020+0/8\u0006¢\u0006\f\n\u0004\bI\u00101\u001a\u0004\bJ\u0010KR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020+0/8\u0006¢\u0006\f\n\u0004\bM\u00101\u001a\u0004\bN\u0010K¨\u0006P"}, m122960d2 = {"Lk82/b;", "Lg82/b;", "La03/j;", "sharedUIMutationsViewModel", "Lt72/l;", "atoProcessor", "<init>", "(La03/j;Lt72/l;)V", "Lmd0/u40;", "contextInput", "", "otpContext", "Lj82/z;", "type", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetry", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "context", "", "onSuccess", "C3", "(Lmd0/u40;Ljava/lang/String;Lj82/z;Ltz2/v;Ltz2/u;Lkotlin/jvm/functions/Function1;)V", "Ldw/w4;", ReqResponseLog.KEY_RESPONSE, "E3", "(Ldw/w4;Lj82/z;)V", "", "Lmd0/yh1;", "B3", "(Lj82/z;)Ljava/util/List;", "list", "G3", "(Lj82/z;Ljava/util/List;)V", "", "value", "F3", "(Ljava/lang/Throwable;)V", "u3", "(Lj82/z;)V", "", "H3", "e", "La03/j;", "", PhoneLaunchActivity.TAG, "Ljava/util/List;", "sendCodeNumberATOInputs", "g", "sendCodeEmailATOInputs", "Ln0/i1;", "h", "Ln0/i1;", "A3", "()Ln0/i1;", "showLoading", "Lke/h3;", "i", "y3", "setErrorState", "(Ln0/i1;)V", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "j", "z3", "setExceptionState", "exceptionState", "Ldw/t2$a;", "k", "v3", "bottomSheetButtonLoadingState", "l", "x3", "()Ljava/util/List;", "defaultAtoListSendSmsOtp", "m", "w3", "defaultAtoListSendEmailOtp", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k82.b */
/* loaded from: classes19.dex */
public final class C38876b extends AbstractC29130b {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> sendCodeNumberATOInputs;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> sendCodeEmailATOInputs;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC36266z> showLoading;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<UiBanner> errorState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Throwable> exceptionState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<IdentityButtonsSheet.Button> bottomSheetButtonLoadingState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<Object> defaultAtoListSendSmsOtp;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<Object> defaultAtoListSendEmailOtp;

    /* compiled from: ConfirmNumberViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k82.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f150605a;

        static {
            int[] iArr = new int[EnumC36266z.values().length];
            try {
                iArr[EnumC36266z.f139194d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC36266z.f139195e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f150605a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38876b(@NotNull C0083j sharedUIMutationsViewModel, @NotNull C71867l atoProcessor) {
        super(atoProcessor);
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.sendCodeNumberATOInputs = new ArrayList();
        this.sendCodeEmailATOInputs = new ArrayList();
        this.showLoading = C53513x2.m167685f(null, null, 2, null);
        this.errorState = C53513x2.m167685f(null, null, 2, null);
        this.exceptionState = C53513x2.m167685f(null, null, 2, null);
        this.bottomSheetButtonLoadingState = C53513x2.m167685f(null, null, 2, null);
        this.defaultAtoListSendSmsOtp = new ArrayList();
        this.defaultAtoListSendEmailOtp = new ArrayList();
    }

    /* renamed from: D3 */
    public static final Unit m116127D3(C38876b c38876b, InterfaceC74589u interfaceC74589u, EnumC36266z enumC36266z, InterfaceC74590v interfaceC74590v, Function1 function1, AbstractC76863d result) {
        List<? extends Object> listM71903g;
        List<IdentitySendOTPAuthenticationFailureResponse.Analytic> listM69073b;
        IdentitySendOTPAuthenticationFailureResponse.Analytic analytic;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        List<? extends Object> listM71919w;
        List<IdentitySendOTPAuthenticationSuccessResponse.Analytic> listM68278a;
        IdentitySendOTPAuthenticationSuccessResponse.Analytic analytic2;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c38876b.showLoading.setValue(null);
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            c38876b.exceptionState.setValue(error.getThrowable());
            c38876b.bottomSheetButtonLoadingState.setValue(null);
            C9286i1.m36444d(interfaceC74589u, "LoginTelemetry.AuthenticatorListMutation", error);
        } else if (result instanceof AbstractC76863d.Success) {
            IdentitySendOTPAuthenticationSuccessResponse identitySendOTPAuthenticationSuccessResponseM108403m = C36241a.m108403m(result);
            if (identitySendOTPAuthenticationSuccessResponseM108403m != null) {
                if (interfaceC74590v != null && (listM68278a = identitySendOTPAuthenticationSuccessResponseM108403m.m68278a()) != null && (analytic2 = (IdentitySendOTPAuthenticationSuccessResponse.Analytic) CollectionsKt.m123365x0(listM68278a, 0)) != null && (loginAnalyticsInteractionEvent2 = analytic2.getLoginAnalyticsInteractionEvent()) != null) {
                    C9318y0.m36584d(loginAnalyticsInteractionEvent2, interfaceC74590v);
                }
                c38876b.m116136u3(enumC36266z);
                List<IdentitySendOTPAuthenticationSuccessResponse.BackButtonATOWidget> listM68279b = identitySendOTPAuthenticationSuccessResponseM108403m.m68279b();
                if (listM68279b != null && (listM71919w = C24332a.m71919w(listM68279b)) != null) {
                    c38876b.m116135H3(enumC36266z, listM71919w);
                }
                String sendOTPContext = identitySendOTPAuthenticationSuccessResponseM108403m.getSendOTPContext();
                if (sendOTPContext == null) {
                    sendOTPContext = "";
                }
                function1.invoke(sendOTPContext);
                C9286i1.m36446f(interfaceC74589u, "LoginTelemetry.AuthenticatorListMutation");
            } else {
                IdentitySendOTPAuthenticationFailureResponse identitySendOTPAuthenticationFailureResponseM108395e = C36241a.m108395e(result);
                if (identitySendOTPAuthenticationFailureResponseM108395e != null) {
                    if (interfaceC74590v != null && (listM69073b = identitySendOTPAuthenticationFailureResponseM108395e.m69073b()) != null && (analytic = (IdentitySendOTPAuthenticationFailureResponse.Analytic) CollectionsKt.m123365x0(listM69073b, 0)) != null && (loginAnalyticsInteractionEvent = analytic.getLoginAnalyticsInteractionEvent()) != null) {
                        C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74590v);
                    }
                    c38876b.errorState.setValue(C36241a.m108396f(result));
                    c38876b.m116136u3(enumC36266z);
                    List<IdentitySendOTPAuthenticationFailureResponse.AccountTakeOverWidget> listM69072a = identitySendOTPAuthenticationFailureResponseM108395e.m69072a();
                    if (listM69072a != null && (listM71903g = C24332a.m71903g(listM69072a)) != null) {
                        c38876b.m116135H3(enumC36266z, listM71903g);
                    }
                }
                C9286i1.m36445e(interfaceC74589u, "LoginTelemetry.AuthenticatorListMutation", null, 2, null);
            }
            c38876b.bottomSheetButtonLoadingState.setValue(null);
            c38876b.showLoading.setValue(null);
        } else {
            if (!(result instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            c38876b.showLoading.setValue(enumC36266z);
            c38876b.errorState.setValue(null);
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC53449i1<EnumC36266z> m116129A3() {
        return this.showLoading;
    }

    @NotNull
    /* renamed from: B3 */
    public final List<IdentityAccountTakeOverInput> m116130B3(@NotNull EnumC36266z type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i14 = a.f150605a[type.ordinal()];
        if (i14 == 1) {
            return this.sendCodeNumberATOInputs;
        }
        if (i14 == 2) {
            return this.sendCodeEmailATOInputs;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: C3 */
    public final void m116131C3(@NotNull ContextInput contextInput, @NotNull String otpContext, @NotNull final EnumC36266z type, final InterfaceC74590v tracking, @NotNull final InterfaceC74589u telemetry, @NotNull final Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(otpContext, "otpContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.showLoading.setValue(EnumC36266z.f139195e);
        C0083j.m233s3(this.sharedUIMutationsViewModel, C62105a.f246947a.m193519a(contextInput, m116130B3(type), otpContext), null, new Function1() { // from class: k82.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38876b.m116127D3(this.f150591d, telemetry, type, tracking, onSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: E3 */
    public final void m116132E3(@NotNull IdentityUserAuthenticatorsListSuccessResponse response, @NotNull EnumC36266z type) {
        Iterable iterableM108401k;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(type, "type");
        int i14 = a.f150605a[type.ordinal()];
        if (i14 == 1) {
            iterableM108401k = C36241a.m108401k(response);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iterableM108401k = C36241a.m108400j(response);
        }
        if (iterableM108401k != null) {
            for (Object obj : iterableM108401k) {
                if (obj instanceof IdentitySendSMSOTPAction.AccountTakeOverWidget) {
                    if (this.defaultAtoListSendSmsOtp.isEmpty()) {
                        C24332a.m71897a(((IdentitySendSMSOTPAction.AccountTakeOverWidget) obj).getIdentityAccountTakeOverWidgetAction(), this.defaultAtoListSendSmsOtp);
                    }
                } else if ((obj instanceof IdentitySendEmailOTPAction.AccountTakeOverWidget) && this.defaultAtoListSendEmailOtp.isEmpty()) {
                    C24332a.m71897a(((IdentitySendEmailOTPAction.AccountTakeOverWidget) obj).getIdentityAccountTakeOverWidgetAction(), this.defaultAtoListSendEmailOtp);
                }
            }
        }
    }

    /* renamed from: F3 */
    public final void m116133F3(Throwable value) {
        this.exceptionState.setValue(value);
    }

    /* renamed from: G3 */
    public final void m116134G3(@NotNull EnumC36266z type, @NotNull List<IdentityAccountTakeOverInput> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(list, "list");
        int i14 = a.f150605a[type.ordinal()];
        if (i14 == 1) {
            C24332a.m71898b(this.sendCodeNumberATOInputs, list);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            C24332a.m71898b(this.sendCodeEmailATOInputs, list);
        }
    }

    /* renamed from: H3 */
    public final void m116135H3(EnumC36266z type, List<? extends Object> list) {
        int i14 = a.f150605a[type.ordinal()];
        if (i14 == 1) {
            this.defaultAtoListSendSmsOtp.addAll(list);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.defaultAtoListSendEmailOtp.addAll(list);
        }
    }

    /* renamed from: u3 */
    public final void m116136u3(EnumC36266z type) {
        int i14 = a.f150605a[type.ordinal()];
        if (i14 == 1) {
            this.defaultAtoListSendSmsOtp.clear();
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.defaultAtoListSendEmailOtp.clear();
        }
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC53449i1<IdentityButtonsSheet.Button> m116137v3() {
        return this.bottomSheetButtonLoadingState;
    }

    @NotNull
    /* renamed from: w3 */
    public final List<Object> m116138w3() {
        return this.defaultAtoListSendEmailOtp;
    }

    @NotNull
    /* renamed from: x3 */
    public final List<Object> m116139x3() {
        return this.defaultAtoListSendSmsOtp;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC53449i1<UiBanner> m116140y3() {
        return this.errorState;
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC53449i1<Throwable> m116141z3() {
        return this.exceptionState;
    }
}
