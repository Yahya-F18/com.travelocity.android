package i13;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.ComponentActivity;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import c13.InterfaceC7375a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.SignInClient;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import d13.C21105c0;
import d13.C21107d0;
import d13.C21111f0;
import d13.C21117i0;
import e13.InterfaceC23842a;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28659n;
import t03.C71320v;

/* compiled from: OneTapSocialProvider.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 52\u00020\u0001:\u0001\u0013B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J!\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*R\u0016\u0010,\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010+R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u001e\u00104\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, m122960d2 = {"Li13/l;", "Le13/a;", "Landroid/content/Context;", "context", "Li13/b;", "gmsSignInClient", "Li13/f;", "oneTapSignInRequestBuilder", "<init>", "(Landroid/content/Context;Li13/b;Li13/f;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "d", "()V", "Lc13/a;", "handler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc13/a;)V", "l", "signOut", "", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "m", "Landroidx/activity/result/ActivityResult;", "activityResult", "n", "(Landroidx/activity/result/ActivityResult;)V", "Landroidx/activity/ComponentActivity;", "o", "(Landroidx/activity/ComponentActivity;Landroidx/activity/result/ActivityResult;)V", "Lcom/google/android/gms/auth/api/identity/BeginSignInResult;", "intentResult", "k", "(Lcom/google/android/gms/auth/api/identity/BeginSignInResult;)V", "Li13/b;", "Li13/f;", "Lc13/a;", "oneTapHandler", "Lcom/google/android/gms/auth/api/identity/SignInClient;", "Lcom/google/android/gms/auth/api/identity/SignInClient;", "googleSignInClient", "Lf/b;", "Landroidx/activity/result/IntentSenderRequest;", "e", "Lf/b;", "lifecycleCallbacksHandler", PhoneLaunchActivity.TAG, "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i13.l */
/* loaded from: classes3.dex */
public final class C33508l implements InterfaceC23842a {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC33498b gmsSignInClient;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC33502f oneTapSignInRequestBuilder;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC7375a oneTapHandler;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public SignInClient googleSignInClient;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC26144b<IntentSenderRequest> lifecycleCallbacksHandler;

    /* compiled from: OneTapSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Li13/l$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/activity/result/ActivityResult;", CancelUrlParams.intent, "Li13/b;", "gmsSignInClient", "Lkotlin/Function1;", "Li13/e;", "", "onSuccess", "Lt03/v;", "onError", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Landroidx/activity/result/ActivityResult;Li13/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "CREDENTIALS", "Ljava/lang/String;", "ONE_TAP_ERROR", "RESULT_CODE", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i13.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m99406a(@NotNull Context context, @NotNull ActivityResult intent, @NotNull InterfaceC33498b gmsSignInClient, @NotNull Function1<? super OneTapCredentials, Unit> onSuccess, @NotNull Function1<? super C71320v, Unit> onError) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(gmsSignInClient, "gmsSignInClient");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            try {
                SignInCredential signInCredentialFromIntent = gmsSignInClient.getSignInClient(context).getSignInCredentialFromIntent(intent.m4784a());
                Intrinsics.checkNotNullExpressionValue(signInCredentialFromIntent, "getSignInCredentialFromIntent(...)");
                String googleIdToken = signInCredentialFromIntent.getGoogleIdToken();
                String id4 = signInCredentialFromIntent.getId();
                String password = signInCredentialFromIntent.getPassword();
                if (googleIdToken == null && password == null) {
                    onError.invoke(new C21105c0(C41077t.m123595o(TuplesKt.m122991a("CREDENTIALS", signInCredentialFromIntent.toString()))));
                } else {
                    onSuccess.invoke(new OneTapCredentials(googleIdToken, id4, password));
                }
            } catch (ApiException e14) {
                onError.invoke(new C21117i0(e14));
            }
        }

        public Companion() {
        }
    }

    /* compiled from: OneTapSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li13/e;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li13/e;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i13.l$b */
    public static final class b extends Lambda implements Function1<OneTapCredentials, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m99407a(@NotNull OneTapCredentials it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC7375a interfaceC7375a = C33508l.this.oneTapHandler;
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("oneTapHandler");
                interfaceC7375a = null;
            }
            interfaceC7375a.onSuccess(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OneTapCredentials oneTapCredentials) {
            m99407a(oneTapCredentials);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneTapSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lt03/v;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/v;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i13.l$c */
    public static final class c extends Lambda implements Function1<C71320v, Unit> {
        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m99408a(@NotNull C71320v it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC7375a interfaceC7375a = C33508l.this.oneTapHandler;
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("oneTapHandler");
                interfaceC7375a = null;
            }
            interfaceC7375a.mo31045a(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C71320v c71320v) {
            m99408a(c71320v);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneTapSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/google/android/gms/auth/api/identity/BeginSignInResult;", "kotlin.jvm.PlatformType", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/auth/api/identity/BeginSignInResult;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i13.l$d */
    public static final class d extends Lambda implements Function1<BeginSignInResult, Unit> {
        public d() {
            super(1);
        }

        /* renamed from: a */
        public final void m99409a(BeginSignInResult beginSignInResult) {
            C33508l c33508l = C33508l.this;
            Intrinsics.m123812g(beginSignInResult);
            c33508l.m99401k(beginSignInResult);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BeginSignInResult beginSignInResult) {
            m99409a(beginSignInResult);
            return Unit.f159932a;
        }
    }

    public C33508l(@NotNull Context context, @NotNull InterfaceC33498b gmsSignInClient, @NotNull InterfaceC33502f oneTapSignInRequestBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gmsSignInClient, "gmsSignInClient");
        Intrinsics.checkNotNullParameter(oneTapSignInRequestBuilder, "oneTapSignInRequestBuilder");
        this.gmsSignInClient = gmsSignInClient;
        this.oneTapSignInRequestBuilder = oneTapSignInRequestBuilder;
        this.googleSignInClient = gmsSignInClient.getSignInClient(context);
    }

    /* renamed from: p */
    public static final void m99397p(C33508l this$0, AppCompatActivity activity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        int iM4785b = activityResult.m4785b();
        if (iM4785b == -1) {
            Intrinsics.m123812g(activityResult);
            this$0.m99405o(activity, activityResult);
        } else if (iM4785b == 0) {
            this$0.m99403m();
        } else {
            Intrinsics.m123812g(activityResult);
            this$0.m99404n(activityResult);
        }
    }

    /* renamed from: q */
    public static final void m99398q(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* renamed from: r */
    public static final void m99399r(C33508l this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC7375a interfaceC7375a = this$0.oneTapHandler;
        if (interfaceC7375a == null) {
            Intrinsics.m123828w("oneTapHandler");
            interfaceC7375a = null;
        }
        interfaceC7375a.mo31047c();
    }

    /* renamed from: s */
    public static final void m99400s(C33508l this$0, Exception it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC7375a interfaceC7375a = this$0.oneTapHandler;
        if (interfaceC7375a == null) {
            Intrinsics.m123828w("oneTapHandler");
            interfaceC7375a = null;
        }
        interfaceC7375a.mo31045a(new C21107d0(it));
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: a */
    public void mo70110a(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.oneTapHandler = handler;
        Task<BeginSignInResult> taskBeginSignIn = this.googleSignInClient.beginSignIn(this.oneTapSignInRequestBuilder.mo99390a());
        final d dVar = new d();
        taskBeginSignIn.addOnSuccessListener(new OnSuccessListener() { // from class: i13.h
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                C33508l.m99398q(dVar, obj);
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: i13.i
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                C33508l.m99399r(this.f126548a);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: i13.j
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                C33508l.m99400s(this.f126549a, exc);
            }
        });
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: b */
    public void mo70111b(@NotNull final AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.lifecycleCallbacksHandler = activity.registerForActivityResult(new C28659n(), new InterfaceC26143a() { // from class: i13.k
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                C33508l.m99397p(this.f126550a, activity, (ActivityResult) obj);
            }
        });
    }

    /* renamed from: k */
    public final void m99401k(BeginSignInResult intentResult) {
        AbstractC26144b<IntentSenderRequest> abstractC26144b = this.lifecycleCallbacksHandler;
        if (abstractC26144b != null) {
            abstractC26144b.m77483a(new IntentSenderRequest.C1521a(intentResult.getPendingIntent()).m4792a());
        }
    }

    /* renamed from: l */
    public final void m99402l() {
        AbstractC26144b<IntentSenderRequest> abstractC26144b = this.lifecycleCallbacksHandler;
        if (abstractC26144b != null) {
            abstractC26144b.mo18043c();
        }
        this.lifecycleCallbacksHandler = null;
    }

    /* renamed from: m */
    public final void m99403m() {
        InterfaceC7375a interfaceC7375a = this.oneTapHandler;
        if (interfaceC7375a == null) {
            Intrinsics.m123828w("oneTapHandler");
            interfaceC7375a = null;
        }
        interfaceC7375a.mo31047c();
    }

    /* renamed from: n */
    public final void m99404n(ActivityResult activityResult) {
        InterfaceC7375a interfaceC7375a = this.oneTapHandler;
        if (interfaceC7375a == null) {
            Intrinsics.m123828w("oneTapHandler");
            interfaceC7375a = null;
        }
        interfaceC7375a.mo31045a(new C21111f0(C41077t.m123595o(TuplesKt.m122991a("ONE_TAP_ERROR", String.valueOf(activityResult.m4784a())), TuplesKt.m122991a("RESULT_CODE", String.valueOf(activityResult.m4785b())))));
    }

    /* renamed from: o */
    public final void m99405o(ComponentActivity activity, ActivityResult activityResult) {
        INSTANCE.m99406a(activity, activityResult, this.gmsSignInClient, new b(), new c());
    }

    @Override // e13.InterfaceC23842a
    public void signOut() {
        this.googleSignInClient.signOut();
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: d */
    public void mo70113d() {
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: c */
    public void mo70112c(int resultCode, Intent data) {
    }
}
