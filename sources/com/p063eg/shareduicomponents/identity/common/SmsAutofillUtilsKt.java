package com.p063eg.shareduicomponents.identity.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.result.ActivityResult;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import com.p063eg.shareduicomponents.identity.common.SmsAutofillUtilsKt;
import du3.C23268a;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28658m;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: SmsAutofillUtils.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001aQ\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00072\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aO\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00072\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aE\u0010\u001a\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00072\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*\u001a+\u0010,\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010/\u001a\u0004\u0018\u00010(2\u0006\u0010.\u001a\u00020(H\u0002¢\u0006\u0004\b/\u00100\u001a3\u00101\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00020\u0007H\u0007¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/common/g1;", "smsRetrieverWrapper", "", "s", "(Lcom/eg/shareduicomponents/identity/common/g1;)V", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroid/content/Intent;", "onConsentIntentReceived", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onError", "Lkotlin/Function0;", "onTimeout", "Landroid/content/BroadcastReceiver;", "r", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroid/content/BroadcastReceiver;", CancelUrlParams.intent, "n", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "extras", "Lcom/google/android/gms/common/api/Status;", "l", "(Landroid/os/Bundle;)Lcom/google/android/gms/common/api/Status;", "o", "(Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "receiver", "Ltz2/u;", "telemetryProvider", "t", "(Landroid/content/Context;Landroid/content/BroadcastReceiver;Ltz2/u;)V", "Ltz2/o;", "experimentProvider", "", "p", "(Ltz2/o;)Z", "Landroidx/activity/result/ActivityResult;", "result", "", "k", "(Landroidx/activity/result/ActivityResult;)Ljava/lang/String;", "onAutofillOtpAction", "m", "(Landroidx/activity/result/ActivityResult;Lkotlin/jvm/functions/Function1;)V", "sms", "q", "(Ljava/lang/String;)Ljava/lang/String;", "d", "(Landroid/content/Context;Lcom/eg/shareduicomponents/identity/common/g1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes19.dex */
public final class SmsAutofillUtilsKt {

    /* compiled from: SmsAutofillUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.common.SmsAutofillUtilsKt$PerformSmsAutofill$1", m123675f = "SmsAutofillUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.identity.common.SmsAutofillUtilsKt$a */
    public static final class C9258a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45510d;

        /* renamed from: e */
        public final /* synthetic */ C9280g1 f45511e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<BroadcastReceiver> f45512f;

        /* renamed from: g */
        public final /* synthetic */ Context f45513g;

        /* renamed from: h */
        public final /* synthetic */ C21024h<Intent, ActivityResult> f45514h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f45515i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9258a(C9280g1 c9280g1, Ref.ObjectRef<BroadcastReceiver> objectRef, Context context, C21024h<Intent, ActivityResult> c21024h, InterfaceC74589u interfaceC74589u, Continuation<? super C9258a> continuation) {
            super(2, continuation);
            this.f45511e = c9280g1;
            this.f45512f = objectRef;
            this.f45513g = context;
            this.f45514h = c21024h;
            this.f45515i = interfaceC74589u;
        }

        /* renamed from: C */
        public static final Unit m36430C(InterfaceC74589u interfaceC74589u) {
            InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("SmsOtpAutoFillTimeout", EnumC86408b.f356602g), C41077t.m123590j(), null, null, 12, null);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m36434x(C21024h c21024h, Intent intent) {
            c21024h.m77483a(intent);
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m36435y(InterfaceC74589u interfaceC74589u, Exception exc) {
            InterfaceC74589u.a.m234665b(interfaceC74589u, new SystemEvent("SmsOtpAutoFillError", EnumC86408b.f356602g), C41076s.m123584f(TuplesKt.m122991a("SmsOtpAutoFillErrorValue", exc.getMessage())), null, exc, 4, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C9258a(this.f45511e, this.f45512f, this.f45513g, this.f45514h, this.f45515i, continuation);
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, android.content.BroadcastReceiver] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f45510d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            SmsAutofillUtilsKt.m36428s(this.f45511e);
            Ref.ObjectRef<BroadcastReceiver> objectRef = this.f45512f;
            Context context = this.f45513g;
            final C21024h<Intent, ActivityResult> c21024h = this.f45514h;
            Function1 function1 = new Function1() { // from class: com.eg.shareduicomponents.identity.common.d1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SmsAutofillUtilsKt.C9258a.m36434x(c21024h, (Intent) obj2);
                }
            };
            final InterfaceC74589u interfaceC74589u = this.f45515i;
            Function1 function12 = new Function1() { // from class: com.eg.shareduicomponents.identity.common.e1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SmsAutofillUtilsKt.C9258a.m36435y(interfaceC74589u, (Exception) obj2);
                }
            };
            final InterfaceC74589u interfaceC74589u2 = this.f45515i;
            objectRef.f160328d = SmsAutofillUtilsKt.m36427r(context, function1, function12, new Function0() { // from class: com.eg.shareduicomponents.identity.common.f1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SmsAutofillUtilsKt.C9258a.m36430C(interfaceC74589u2);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C9258a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/eg/shareduicomponents/identity/common/SmsAutofillUtilsKt$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.identity.common.SmsAutofillUtilsKt$b */
    public static final class C9259b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Context f45516a;

        /* renamed from: b */
        public final /* synthetic */ Ref.ObjectRef f45517b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC74589u f45518c;

        public C9259b(Context context, Ref.ObjectRef objectRef, InterfaceC74589u interfaceC74589u) {
            this.f45516a = context;
            this.f45517b = objectRef;
            this.f45518c = interfaceC74589u;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            SmsAutofillUtilsKt.m36429t(this.f45516a, (BroadcastReceiver) this.f45517b.f160328d, this.f45518c);
        }
    }

    /* renamed from: d */
    public static final void m36413d(@NotNull Context context, @NotNull C9280g1 smsRetrieverWrapper, @NotNull final Function1<? super String, Unit> onAutofillOtpAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Context context2;
        final C9280g1 c9280g1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(smsRetrieverWrapper, "smsRetrieverWrapper");
        Intrinsics.checkNotNullParameter(onAutofillOtpAction, "onAutofillOtpAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1579666573);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(smsRetrieverWrapper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAutofillOtpAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            context2 = context;
            c9280g1 = smsRetrieverWrapper;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1579666573, i15, -1, "com.eg.shareduicomponents.identity.common.PerformSmsAutofill (SmsAutofillUtils.kt:142)");
            }
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            C28658m c28658m = new C28658m();
            interfaceC3048aMo12172C.mo12271u(-2109369173);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.identity.common.a1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmsAutofillUtilsKt.m36414e(onAutofillOtpAction, (ActivityResult) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21024h c21024hM61603a = C21019c.m61603a(c28658m, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Unit unit = Unit.f159932a;
            context2 = context;
            c9280g1 = smsRetrieverWrapper;
            C90423g0.m167427g(unit, new C9258a(c9280g1, objectRef, context2, c21024hM61603a, interfaceC74589u, null), interfaceC3048aMo12172C, 6);
            C90423g0.m167423c(unit, new Function1() { // from class: com.eg.shareduicomponents.identity.common.b1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SmsAutofillUtilsKt.m36415f(context2, objectRef, interfaceC74589u, (C53423d0) obj);
                }
            }, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmsAutofillUtilsKt.m36416g(context2, c9280g1, onAutofillOtpAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m36414e(Function1 function1, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        m36422m(result, function1);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final InterfaceC53418c0 m36415f(Context context, Ref.ObjectRef objectRef, InterfaceC74589u interfaceC74589u, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new C9259b(context, objectRef, interfaceC74589u);
    }

    /* renamed from: g */
    public static final Unit m36416g(Context context, C9280g1 c9280g1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36413d(context, c9280g1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final String m36420k(@NotNull ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.m4785b() == -1 && result.m4784a() != null) {
            Intent intentM4784a = result.m4784a();
            String stringExtra = intentM4784a != null ? intentM4784a.getStringExtra(SmsRetriever.EXTRA_SMS_MESSAGE) : null;
            if (stringExtra != null) {
                return m36426q(stringExtra);
            }
        }
        return null;
    }

    /* renamed from: l */
    public static final Status m36421l(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 33) {
            if (bundle != null) {
                return (Status) bundle.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_STATUS", Status.class);
            }
            return null;
        }
        Object obj = bundle != null ? bundle.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
        if (obj instanceof Status) {
            return (Status) obj;
        }
        return null;
    }

    /* renamed from: m */
    public static final void m36422m(ActivityResult activityResult, Function1<? super String, Unit> function1) {
        String strM36420k = m36420k(activityResult);
        if (strM36420k != null) {
            function1.invoke(strM36420k);
        }
    }

    /* renamed from: n */
    public static final void m36423n(@NotNull Intent intent, @NotNull Function1<? super Intent, Unit> onConsentIntentReceived, @NotNull Function1<? super Exception, Unit> onError, @NotNull Function0<Unit> onTimeout) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(onConsentIntentReceived, "onConsentIntentReceived");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        Bundle extras = intent.getExtras();
        Status statusM36421l = m36421l(extras);
        Integer numValueOf = statusM36421l != null ? Integer.valueOf(statusM36421l.getStatusCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            m36424o(extras, onConsentIntentReceived, onError);
        } else if (numValueOf != null && numValueOf.intValue() == 15) {
            onTimeout.invoke();
        }
    }

    /* renamed from: o */
    public static final void m36424o(Bundle bundle, Function1<? super Intent, Unit> function1, Function1<? super Exception, Unit> function12) {
        Intent intent = null;
        if (Build.VERSION.SDK_INT >= 33) {
            if (bundle != null) {
                intent = (Intent) bundle.getParcelable(SmsRetriever.EXTRA_CONSENT_INTENT, Intent.class);
            }
        } else if (bundle != null) {
            intent = (Intent) bundle.getParcelable(SmsRetriever.EXTRA_CONSENT_INTENT);
        }
        if (intent != null) {
            try {
                function1.invoke(intent);
            } catch (Exception e14) {
                function12.invoke(e14);
            }
        }
    }

    /* renamed from: p */
    public static final boolean m36425p(@NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return experimentProvider.resolveExperiment(EnumC78671a.f322498b4.getId()).isVariant1();
    }

    /* renamed from: q */
    public static final String m36426q(String str) {
        MatchResult matchResultM130247d = Regex.m130247d(new Regex("\\d{6}"), str, 0, 2, null);
        if (matchResultM130247d != null) {
            return matchResultM130247d.getValue();
        }
        return null;
    }

    /* renamed from: r */
    public static final BroadcastReceiver m36427r(Context context, final Function1<? super Intent, Unit> function1, final Function1<? super Exception, Unit> function12, final Function0<Unit> function0) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.eg.shareduicomponents.identity.common.SmsAutofillUtilsKt$registerSmsReceiver$smsReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.m123810e(SmsRetriever.SMS_RETRIEVED_ACTION, intent.getAction())) {
                    SmsAutofillUtilsKt.m36423n(intent, function1, function12, function0);
                }
            }
        };
        C0149a.registerReceiver(context, broadcastReceiver, new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION), "com.google.android.gms.auth.api.phone.permission.SEND", null, 2);
        return broadcastReceiver;
    }

    /* renamed from: s */
    public static final void m36428s(C9280g1 c9280g1) {
        c9280g1.m36440a().startSmsUserConsent(null);
    }

    /* renamed from: t */
    public static final void m36429t(Context context, BroadcastReceiver broadcastReceiver, InterfaceC74589u interfaceC74589u) {
        if (broadcastReceiver != null) {
            try {
                context.unregisterReceiver(broadcastReceiver);
            } catch (Exception unused) {
                InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("SmsOtpAutoFillUnregisterError", EnumC86408b.f356602g), C41077t.m123590j(), null, null, 12, null);
            }
        }
    }
}
