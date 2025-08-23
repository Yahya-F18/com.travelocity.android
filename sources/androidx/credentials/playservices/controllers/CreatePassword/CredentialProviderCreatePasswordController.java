package androidx.credentials.playservices.controllers.CreatePassword;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.CreateCredentialUnknownException;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SignInPassword;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p594s3.AbstractC67128c;
import p594s3.C67130d;
import p594s3.C67132e;
import p594s3.InterfaceC67144k;
import p691w3.AbstractC78784b;
import p691w3.C78783a;

/* compiled from: CredentialProviderCreatePasswordController.kt */
@Metadata(m122959d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\b\u0007*\u0001)\b\u0000\u0018\u0000 -2 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001:\u0001.B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR(\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f8\u0002@\u0002X\u0083.¢\u0006\f\n\u0004\b \u0010!\u0012\u0004\b\"\u0010#R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b&\u0010'\u0012\u0004\b(\u0010#R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/CreatePassword/CredentialProviderCreatePasswordController;", "Lw3/b;", "Ls3/d;", "Lcom/google/android/gms/auth/api/identity/SavePasswordRequest;", "", "Ls3/c;", "Landroidx/credentials/exceptions/CreateCredentialException;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", ReqResponseLog.KEY_REQUEST, "Ls3/k;", "callback", "Ljava/util/concurrent/Executor;", "executor", "Landroid/os/CancellationSignal;", "cancellationSignal", "r", "(Ls3/d;Ls3/k;Ljava/util/concurrent/Executor;Landroid/os/CancellationSignal;)V", "", "uniqueRequestCode", "resultCode", "q", "(II)V", "o", "(Ls3/d;)Lcom/google/android/gms/auth/api/identity/SavePasswordRequest;", ReqResponseLog.KEY_RESPONSE, "p", "(Lkotlin/Unit;)Ls3/c;", "g", "Landroid/content/Context;", "h", "Ls3/k;", "getCallback$annotations", "()V", "i", "Ljava/util/concurrent/Executor;", "j", "Landroid/os/CancellationSignal;", "getCancellationSignal$annotations", "androidx/credentials/playservices/controllers/CreatePassword/CredentialProviderCreatePasswordController$resultReceiver$1", "k", "Landroidx/credentials/playservices/controllers/CreatePassword/CredentialProviderCreatePasswordController$resultReceiver$1;", "resultReceiver", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class CredentialProviderCreatePasswordController extends AbstractC78784b<C67130d, SavePasswordRequest, Unit, AbstractC67128c, CreateCredentialException> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC67144k<AbstractC67128c, CreateCredentialException> callback;

    /* renamed from: i, reason: from kotlin metadata */
    public Executor executor;

    /* renamed from: j, reason: from kotlin metadata */
    public CancellationSignal cancellationSignal;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final CredentialProviderCreatePasswordController$resultReceiver$1 resultReceiver;

    /* compiled from: CredentialProviderCreatePasswordController.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/CreatePassword/CredentialProviderCreatePasswordController$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/credentials/playservices/controllers/CreatePassword/CredentialProviderCreatePasswordController;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/credentials/playservices/controllers/CreatePassword/CredentialProviderCreatePasswordController;", "", "TAG", "Ljava/lang/String;", "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final CredentialProviderCreatePasswordController m16734a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new CredentialProviderCreatePasswordController(context);
        }

        public Companion() {
        }
    }

    /* compiled from: CredentialProviderCreatePasswordController.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroid/os/CancellationSignal;", "s", "Lkotlin/Function0;", "", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/CancellationSignal;Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$b */
    public static final class C3824b extends Lambda implements Function2<CancellationSignal, Function0<? extends Unit>, Unit> {

        /* renamed from: d */
        public static final C3824b f21338d = new C3824b();

        public C3824b() {
            super(2);
        }

        /* renamed from: a */
        public final void m16735a(CancellationSignal cancellationSignal, @NotNull Function0<Unit> f14) {
            Intrinsics.checkNotNullParameter(f14, "f");
            AbstractC78784b.Companion aVar = AbstractC78784b.INSTANCE;
            AbstractC78784b.m247424f(cancellationSignal, f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(CancellationSignal cancellationSignal, Function0<? extends Unit> function0) {
            m16735a(cancellationSignal, function0);
            return Unit.f159932a;
        }
    }

    /* compiled from: CredentialProviderCreatePasswordController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/credentials/exceptions/CreateCredentialException;", "e", "", "g", "(Landroidx/credentials/exceptions/CreateCredentialException;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$c */
    public static final class C3825c extends Lambda implements Function1<CreateCredentialException, Unit> {
        public C3825c() {
            super(1);
        }

        /* renamed from: h */
        public static final void m16737h(CredentialProviderCreatePasswordController this$0, CreateCredentialException e14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(e14, "$e");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.mo210489a(e14);
        }

        /* renamed from: g */
        public final void m16738g(@NotNull final CreateCredentialException e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            Executor executor = CredentialProviderCreatePasswordController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = CredentialProviderCreatePasswordController.this;
            executor.execute(new Runnable() { // from class: y3.a
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePasswordController.C3825c.m16737h(credentialProviderCreatePasswordController, e14);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CreateCredentialException createCredentialException) {
            m16738g(createCredentialException);
            return Unit.f159932a;
        }
    }

    /* compiled from: CredentialProviderCreatePasswordController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$d */
    public static final class C3826d extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ AbstractC67128c f21341e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3826d(AbstractC67128c abstractC67128c) {
            super(0);
            this.f21341e = abstractC67128c;
        }

        /* renamed from: g */
        public static final void m16740g(CredentialProviderCreatePasswordController this$0, AbstractC67128c response) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(response, "$response");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.onResult(response);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePasswordController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = CredentialProviderCreatePasswordController.this;
            final AbstractC67128c abstractC67128c = this.f21341e;
            executor.execute(new Runnable() { // from class: y3.b
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePasswordController.C3826d.m16740g(credentialProviderCreatePasswordController, abstractC67128c);
                }
            });
        }
    }

    /* compiled from: CredentialProviderCreatePasswordController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$e */
    public static final class C3827e extends Lambda implements Function0<Unit> {
        public C3827e() {
            super(0);
        }

        /* renamed from: g */
        public static final void m16742g(CredentialProviderCreatePasswordController this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.mo210489a(new CreateCredentialUnknownException("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context."));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePasswordController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = CredentialProviderCreatePasswordController.this;
            executor.execute(new Runnable() { // from class: y3.c
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePasswordController.C3827e.m16742g(credentialProviderCreatePasswordController);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1] */
    public CredentialProviderCreatePasswordController(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.resultReceiver = new ResultReceiver(handler) { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1

            /* compiled from: CredentialProviderCreatePasswordController.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1$a */
            public /* synthetic */ class C3828a extends FunctionReferenceImpl implements Function2<String, String, CreateCredentialException> {
                public C3828a(Object obj) {
                    super(2, obj, C78783a.Companion.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0);
                }

                @Override // kotlin.jvm.functions.Function2
                @NotNull
                /* renamed from: r, reason: merged with bridge method [inline-methods] */
                public final CreateCredentialException invoke(String str, String str2) {
                    return ((C78783a.Companion) this.receiver).m247420a(str, str2);
                }
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, @NotNull Bundle resultData) {
                Executor executor;
                InterfaceC67144k interfaceC67144k;
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = this.f21343d;
                C3828a c3828a = new C3828a(C78783a.INSTANCE);
                Executor executor2 = this.f21343d.executor;
                if (executor2 == null) {
                    Intrinsics.m123828w("executor");
                    executor = null;
                } else {
                    executor = executor2;
                }
                InterfaceC67144k interfaceC67144k2 = this.f21343d.callback;
                if (interfaceC67144k2 == null) {
                    Intrinsics.m123828w("callback");
                    interfaceC67144k = null;
                } else {
                    interfaceC67144k = interfaceC67144k2;
                }
                if (credentialProviderCreatePasswordController.m247427g(resultData, c3828a, executor, interfaceC67144k, this.f21343d.cancellationSignal)) {
                    return;
                }
                this.f21343d.m16732q(resultData.getInt("ACTIVITY_REQUEST_CODE"), resultCode);
            }
        };
    }

    @NotNull
    /* renamed from: o */
    public SavePasswordRequest m16730o(@NotNull C67130d request) {
        Intrinsics.checkNotNullParameter(request, "request");
        SavePasswordRequest savePasswordRequestBuild = SavePasswordRequest.builder().setSignInPassword(new SignInPassword(request.getId(), request.getPassword())).build();
        Intrinsics.checkNotNullExpressionValue(savePasswordRequestBuild, "builder()\n            .s…rd))\n            .build()");
        return savePasswordRequestBuild;
    }

    @NotNull
    /* renamed from: p */
    public AbstractC67128c m16731p(@NotNull Unit response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return new C67132e();
    }

    /* renamed from: q */
    public final void m16732q(int uniqueRequestCode, int resultCode) {
        if (uniqueRequestCode == C78783a.m247417d()) {
            if (AbstractC78784b.m247425h(resultCode, C3824b.f21338d, new C3825c(), this.cancellationSignal)) {
                return;
            }
            AbstractC78784b.m247424f(this.cancellationSignal, new C3826d(m16731p(Unit.f159932a)));
            return;
        }
        Log.w("CreatePassword", "Returned request code " + C78783a.m247417d() + " which does not match what was given " + uniqueRequestCode);
    }

    /* renamed from: r */
    public void m16733r(@NotNull C67130d request, @NotNull InterfaceC67144k<AbstractC67128c, CreateCredentialException> callback, @NotNull Executor executor, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.cancellationSignal = cancellationSignal;
        this.callback = callback;
        this.executor = executor;
        if (CredentialProviderPlayServicesImpl.INSTANCE.m16674a(cancellationSignal)) {
            return;
        }
        SavePasswordRequest savePasswordRequestM16730o = m16730o(request);
        Intent intent = new Intent(this.context, (Class<?>) HiddenActivity.class);
        intent.putExtra("REQUEST_TYPE", savePasswordRequestM16730o);
        m247418c(this.resultReceiver, intent, "CREATE_PASSWORD");
        try {
            this.context.startActivity(intent);
        } catch (Exception unused) {
            AbstractC78784b.m247424f(cancellationSignal, new C3827e());
        }
    }
}
