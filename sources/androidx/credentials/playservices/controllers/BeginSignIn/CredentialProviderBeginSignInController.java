package androidx.credentials.playservices.controllers.BeginSignIn;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialInterruptedException;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.C3840a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import gl3.C30337c;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p594s3.AbstractC67138h;
import p594s3.C67153o0;
import p594s3.C67155p0;
import p594s3.C67163t0;
import p594s3.C67167v0;
import p594s3.InterfaceC67144k;
import p691w3.AbstractC78784b;
import p691w3.C78783a;

/* compiled from: CredentialProviderBeginSignInController.kt */
@Metadata(m122959d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\b\u0007*\u00018\b\u0000\u0018\u0000 <2 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001:\u0001=B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R4\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00108\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u0010-\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b5\u00106\u0012\u0004\b7\u0010-R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/BeginSignIn/CredentialProviderBeginSignInController;", "Lw3/b;", "Ls3/o0;", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", "Lcom/google/android/gms/auth/api/identity/SignInCredential;", "Ls3/p0;", "Landroidx/credentials/exceptions/GetCredentialException;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", ReqResponseLog.KEY_RESPONSE, "Lgl3/c;", "o", "(Lcom/google/android/gms/auth/api/identity/SignInCredential;)Lgl3/c;", ReqResponseLog.KEY_REQUEST, "Ls3/k;", "callback", "Ljava/util/concurrent/Executor;", "executor", "Landroid/os/CancellationSignal;", "cancellationSignal", "", "s", "(Ls3/o0;Ls3/k;Ljava/util/concurrent/Executor;Landroid/os/CancellationSignal;)V", "", "uniqueRequestCode", "resultCode", "Landroid/content/Intent;", "data", "r", "(IILandroid/content/Intent;)V", "m", "(Ls3/o0;)Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", "n", "(Lcom/google/android/gms/auth/api/identity/SignInCredential;)Ls3/p0;", "g", "Landroid/content/Context;", "h", "Ls3/k;", "p", "()Ls3/k;", "t", "(Ls3/k;)V", "getCallback$annotations", "()V", "i", "Ljava/util/concurrent/Executor;", "q", "()Ljava/util/concurrent/Executor;", "u", "(Ljava/util/concurrent/Executor;)V", "getExecutor$annotations", "j", "Landroid/os/CancellationSignal;", "getCancellationSignal$annotations", "androidx/credentials/playservices/controllers/BeginSignIn/CredentialProviderBeginSignInController$resultReceiver$1", "k", "Landroidx/credentials/playservices/controllers/BeginSignIn/CredentialProviderBeginSignInController$resultReceiver$1;", "resultReceiver", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class CredentialProviderBeginSignInController extends AbstractC78784b<C67153o0, BeginSignInRequest, SignInCredential, C67155p0, GetCredentialException> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC67144k<C67155p0, GetCredentialException> callback;

    /* renamed from: i, reason: from kotlin metadata */
    public Executor executor;

    /* renamed from: j, reason: from kotlin metadata */
    public CancellationSignal cancellationSignal;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final CredentialProviderBeginSignInController$resultReceiver$1 resultReceiver;

    /* compiled from: CredentialProviderBeginSignInController.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroid/os/CancellationSignal;", "s", "Lkotlin/Function0;", "", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/CancellationSignal;Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$b */
    public static final class C3814b extends Lambda implements Function2<CancellationSignal, Function0<? extends Unit>, Unit> {

        /* renamed from: d */
        public static final C3814b f21319d = new C3814b();

        public C3814b() {
            super(2);
        }

        /* renamed from: a */
        public final void m16706a(CancellationSignal cancellationSignal, @NotNull Function0<Unit> f14) {
            Intrinsics.checkNotNullParameter(f14, "f");
            AbstractC78784b.Companion aVar = AbstractC78784b.INSTANCE;
            AbstractC78784b.m247424f(cancellationSignal, f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(CancellationSignal cancellationSignal, Function0<? extends Unit> function0) {
            m16706a(cancellationSignal, function0);
            return Unit.f159932a;
        }
    }

    /* compiled from: CredentialProviderBeginSignInController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/credentials/exceptions/GetCredentialException;", "e", "", "g", "(Landroidx/credentials/exceptions/GetCredentialException;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$c */
    public static final class C3815c extends Lambda implements Function1<GetCredentialException, Unit> {
        public C3815c() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final void m16708h(CredentialProviderBeginSignInController this$0, GetCredentialException e14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(e14, "$e");
            this$0.m16700p().mo210489a(e14);
        }

        /* renamed from: g */
        public final void m16709g(@NotNull final GetCredentialException e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            Executor executorM16701q = CredentialProviderBeginSignInController.this.m16701q();
            final CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.this;
            executorM16701q.execute(new Runnable() { // from class: x3.a
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderBeginSignInController.C3815c.m16708h(credentialProviderBeginSignInController, e14);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GetCredentialException getCredentialException) {
            m16709g(getCredentialException);
            return Unit.f159932a;
        }
    }

    /* compiled from: CredentialProviderBeginSignInController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$d */
    public static final class C3816d extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ C67155p0 f21322e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3816d(C67155p0 c67155p0) {
            super(0);
            this.f21322e = c67155p0;
        }

        /* renamed from: g */
        public static final void m16711g(CredentialProviderBeginSignInController this$0, C67155p0 response) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(response, "$response");
            this$0.m16700p().onResult(response);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executorM16701q = CredentialProviderBeginSignInController.this.m16701q();
            final CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.this;
            final C67155p0 c67155p0 = this.f21322e;
            executorM16701q.execute(new Runnable() { // from class: x3.b
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderBeginSignInController.C3816d.m16711g(credentialProviderBeginSignInController, c67155p0);
                }
            });
        }
    }

    /* compiled from: CredentialProviderBeginSignInController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$e */
    public static final class C3817e extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<GetCredentialException> f21324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3817e(Ref.ObjectRef<GetCredentialException> objectRef) {
            super(0);
            this.f21324e = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public static final void m16713g(CredentialProviderBeginSignInController this$0, Ref.ObjectRef exception) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(exception, "$exception");
            this$0.m16700p().mo210489a(exception.f160328d);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executorM16701q = CredentialProviderBeginSignInController.this.m16701q();
            final CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.this;
            final Ref.ObjectRef<GetCredentialException> objectRef = this.f21324e;
            executorM16701q.execute(new Runnable() { // from class: x3.c
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderBeginSignInController.C3817e.m16713g(credentialProviderBeginSignInController, objectRef);
                }
            });
        }
    }

    /* compiled from: CredentialProviderBeginSignInController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$f */
    public static final class C3818f extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ GetCredentialException f21326e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3818f(GetCredentialException getCredentialException) {
            super(0);
            this.f21326e = getCredentialException;
        }

        /* renamed from: g */
        public static final void m16715g(CredentialProviderBeginSignInController this$0, GetCredentialException e14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(e14, "$e");
            this$0.m16700p().mo210489a(e14);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executorM16701q = CredentialProviderBeginSignInController.this.m16701q();
            final CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.this;
            final GetCredentialException getCredentialException = this.f21326e;
            executorM16701q.execute(new Runnable() { // from class: x3.d
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderBeginSignInController.C3818f.m16715g(credentialProviderBeginSignInController, getCredentialException);
                }
            });
        }
    }

    /* compiled from: CredentialProviderBeginSignInController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$g */
    public static final class C3819g extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ GetCredentialUnknownException f21328e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3819g(GetCredentialUnknownException getCredentialUnknownException) {
            super(0);
            this.f21328e = getCredentialUnknownException;
        }

        /* renamed from: g */
        public static final void m16717g(CredentialProviderBeginSignInController this$0, GetCredentialUnknownException e14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(e14, "$e");
            this$0.m16700p().mo210489a(e14);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executorM16701q = CredentialProviderBeginSignInController.this.m16701q();
            final CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.this;
            final GetCredentialUnknownException getCredentialUnknownException = this.f21328e;
            executorM16701q.execute(new Runnable() { // from class: x3.e
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderBeginSignInController.C3819g.m16717g(credentialProviderBeginSignInController, getCredentialUnknownException);
                }
            });
        }
    }

    /* compiled from: CredentialProviderBeginSignInController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$h */
    public static final class C3820h extends Lambda implements Function0<Unit> {
        public C3820h() {
            super(0);
        }

        /* renamed from: g */
        public static final void m16719g(CredentialProviderBeginSignInController this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.m16700p().mo210489a(new GetCredentialUnknownException("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context."));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executorM16701q = CredentialProviderBeginSignInController.this.m16701q();
            final CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.this;
            executorM16701q.execute(new Runnable() { // from class: x3.f
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderBeginSignInController.C3820h.m16719g(credentialProviderBeginSignInController);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1] */
    public CredentialProviderBeginSignInController(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.resultReceiver = new ResultReceiver(handler) { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1

            /* compiled from: CredentialProviderBeginSignInController.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1$a */
            public /* synthetic */ class C3821a extends FunctionReferenceImpl implements Function2<String, String, GetCredentialException> {
                public C3821a(Object obj) {
                    super(2, obj, C78783a.Companion.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0);
                }

                @Override // kotlin.jvm.functions.Function2
                @NotNull
                /* renamed from: r, reason: merged with bridge method [inline-methods] */
                public final GetCredentialException invoke(String str, String str2) {
                    return ((C78783a.Companion) this.receiver).m247422c(str, str2);
                }
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, @NotNull Bundle resultData) {
                Intrinsics.checkNotNullParameter(resultData, "resultData");
                if (this.f21330d.m247427g(resultData, new C3821a(C78783a.INSTANCE), this.f21330d.m16701q(), this.f21330d.m16700p(), this.f21330d.cancellationSignal)) {
                    return;
                }
                this.f21330d.m16702r(resultData.getInt("ACTIVITY_REQUEST_CODE"), resultCode, (Intent) resultData.getParcelable("RESULT_DATA"));
            }
        };
    }

    /* renamed from: o */
    private final C30337c m16697o(SignInCredential response) {
        C30337c.a aVar = new C30337c.a();
        String id4 = response.getId();
        Intrinsics.checkNotNullExpressionValue(id4, "response.id");
        C30337c.a aVarM90658e = aVar.m90658e(id4);
        String googleIdToken = response.getGoogleIdToken();
        Intrinsics.m123812g(googleIdToken);
        C30337c.a aVarM90659f = aVarM90658e.m90659f(googleIdToken);
        if (response.getDisplayName() != null) {
            aVarM90659f.m90655b(response.getDisplayName());
        }
        if (response.getGivenName() != null) {
            aVarM90659f.m90657d(response.getGivenName());
        }
        if (response.getFamilyName() != null) {
            aVarM90659f.m90656c(response.getFamilyName());
        }
        if (response.getPhoneNumber() != null) {
            aVarM90659f.m90660g(response.getPhoneNumber());
        }
        if (response.getProfilePictureUri() != null) {
            aVarM90659f.m90661h(response.getProfilePictureUri());
        }
        return aVarM90659f.m90654a();
    }

    @NotNull
    /* renamed from: m */
    public BeginSignInRequest m16698m(@NotNull C67153o0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C3822a.INSTANCE.m16721a(request, this.context);
    }

    @NotNull
    /* renamed from: n */
    public C67155p0 m16699n(@NotNull SignInCredential response) throws GetCredentialUnknownException {
        AbstractC67138h c67167v0;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getPassword() != null) {
            String id4 = response.getId();
            Intrinsics.checkNotNullExpressionValue(id4, "response.id");
            String password = response.getPassword();
            Intrinsics.m123812g(password);
            c67167v0 = new C67163t0(id4, password);
        } else if (response.getGoogleIdToken() != null) {
            c67167v0 = m16697o(response);
        } else if (response.getPublicKeyCredential() != null) {
            c67167v0 = new C67167v0(C3840a.INSTANCE.m16813N(response));
        } else {
            Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
            c67167v0 = null;
        }
        if (c67167v0 != null) {
            return new C67155p0(c67167v0);
        }
        throw new GetCredentialUnknownException("When attempting to convert get response, null credential found");
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC67144k<C67155p0, GetCredentialException> m16700p() {
        InterfaceC67144k<C67155p0, GetCredentialException> interfaceC67144k = this.callback;
        if (interfaceC67144k != null) {
            return interfaceC67144k;
        }
        Intrinsics.m123828w("callback");
        return null;
    }

    @NotNull
    /* renamed from: q */
    public final Executor m16701q() {
        Executor executor = this.executor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.m123828w("executor");
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [T, androidx.credentials.exceptions.GetCredentialUnknownException] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, androidx.credentials.exceptions.GetCredentialInterruptedException] */
    /* JADX WARN: Type inference failed for: r5v9, types: [T, androidx.credentials.exceptions.GetCredentialCancellationException] */
    /* renamed from: r */
    public final void m16702r(int uniqueRequestCode, int resultCode, Intent data) {
        if (uniqueRequestCode != C78783a.m247417d()) {
            Log.w("BeginSignIn", "Returned request code " + C78783a.m247417d() + " which  does not match what was given " + uniqueRequestCode);
            return;
        }
        if (AbstractC78784b.m247426i(resultCode, C3814b.f21319d, new C3815c(), this.cancellationSignal)) {
            return;
        }
        try {
            SignInCredential signInCredentialFromIntent = Identity.getSignInClient(this.context).getSignInCredentialFromIntent(data);
            Intrinsics.checkNotNullExpressionValue(signInCredentialFromIntent, "getSignInClient(context)…redentialFromIntent(data)");
            AbstractC78784b.m247424f(this.cancellationSignal, new C3816d(m16699n(signInCredentialFromIntent)));
        } catch (GetCredentialException e14) {
            AbstractC78784b.m247424f(this.cancellationSignal, new C3818f(e14));
        } catch (ApiException e15) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = new GetCredentialUnknownException(e15.getMessage());
            if (e15.getStatusCode() == 16) {
                objectRef.f160328d = new GetCredentialCancellationException(e15.getMessage());
            } else if (C78783a.INSTANCE.m247423d().contains(Integer.valueOf(e15.getStatusCode()))) {
                objectRef.f160328d = new GetCredentialInterruptedException(e15.getMessage());
            }
            AbstractC78784b.m247424f(this.cancellationSignal, new C3817e(objectRef));
        } catch (Throwable th4) {
            AbstractC78784b.m247424f(this.cancellationSignal, new C3819g(new GetCredentialUnknownException(th4.getMessage())));
        }
    }

    /* renamed from: s */
    public void m16703s(@NotNull C67153o0 request, @NotNull InterfaceC67144k<C67155p0, GetCredentialException> callback, @NotNull Executor executor, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.cancellationSignal = cancellationSignal;
        m16704t(callback);
        m16705u(executor);
        if (CredentialProviderPlayServicesImpl.INSTANCE.m16674a(cancellationSignal)) {
            return;
        }
        BeginSignInRequest beginSignInRequestM16698m = m16698m(request);
        Intent intent = new Intent(this.context, (Class<?>) HiddenActivity.class);
        intent.putExtra("REQUEST_TYPE", beginSignInRequestM16698m);
        m247418c(this.resultReceiver, intent, "BEGIN_SIGN_IN");
        try {
            this.context.startActivity(intent);
        } catch (Exception unused) {
            AbstractC78784b.m247424f(cancellationSignal, new C3820h());
        }
    }

    /* renamed from: t */
    public final void m16704t(@NotNull InterfaceC67144k<C67155p0, GetCredentialException> interfaceC67144k) {
        Intrinsics.checkNotNullParameter(interfaceC67144k, "<set-?>");
        this.callback = interfaceC67144k;
    }

    /* renamed from: u */
    public final void m16705u(@NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "<set-?>");
        this.executor = executor;
    }
}
