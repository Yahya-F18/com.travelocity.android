package androidx.credentials.playservices;

import android.content.Context;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.ClearCredentialUnknownException;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController;
import androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController;
import androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import gl3.C30336b;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p594s3.AbstractC67126b;
import p594s3.AbstractC67128c;
import p594s3.AbstractC67148m;
import p594s3.C67124a;
import p594s3.C67130d;
import p594s3.C67134f;
import p594s3.C67153o0;
import p594s3.C67155p0;
import p594s3.C67165u0;
import p594s3.InterfaceC67144k;
import p594s3.InterfaceC67150n;

/* compiled from: CredentialProviderPlayServicesImpl.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJE\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015JE\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010!\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u001e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020 0\u000fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R(\u0010%\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006/"}, m122960d2 = {"Landroidx/credentials/playservices/CredentialProviderPlayServicesImpl;", "Ls3/n;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isGooglePlayServicesAvailable", "(Landroid/content/Context;)I", "Ls3/o0;", ReqResponseLog.KEY_REQUEST, "Landroid/os/CancellationSignal;", "cancellationSignal", "Ljava/util/concurrent/Executor;", "executor", "Ls3/k;", "Ls3/p0;", "Landroidx/credentials/exceptions/GetCredentialException;", "callback", "", "onGetCredential", "(Landroid/content/Context;Ls3/o0;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ls3/k;)V", "Ls3/b;", "Ls3/c;", "Landroidx/credentials/exceptions/CreateCredentialException;", "onCreateCredential", "(Landroid/content/Context;Ls3/b;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ls3/k;)V", "", "isAvailableOnDevice", "()Z", "Ls3/a;", "Ljava/lang/Void;", "Landroidx/credentials/exceptions/ClearCredentialException;", "onClearCredential", "(Ls3/a;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ls3/k;)V", "Landroid/content/Context;", "Lcom/google/android/gms/common/GoogleApiAvailability;", "googleApiAvailability", "Lcom/google/android/gms/common/GoogleApiAvailability;", "getGoogleApiAvailability", "()Lcom/google/android/gms/common/GoogleApiAvailability;", "setGoogleApiAvailability", "(Lcom/google/android/gms/common/GoogleApiAvailability;)V", "getGoogleApiAvailability$annotations", "()V", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements InterfaceC67150n {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int MIN_GMS_APK_VERSION = 230815045;

    @NotNull
    private static final String TAG = "PlayServicesImpl";

    @NotNull
    private final Context context;

    @NotNull
    private GoogleApiAvailability googleApiAvailability;

    /* compiled from: CredentialProviderPlayServicesImpl.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/credentials/playservices/CredentialProviderPlayServicesImpl$a;", "", "<init>", "()V", "Landroid/os/CancellationSignal;", "cancellationSignal", "Lkotlin/Function0;", "", "callback", "b", "(Landroid/os/CancellationSignal;Lkotlin/jvm/functions/Function0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/CancellationSignal;)Z", "Ls3/o0;", ReqResponseLog.KEY_REQUEST, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls3/o0;)Z", "", "MIN_GMS_APK_VERSION", "I", "", "TAG", "Ljava/lang/String;", "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m16674a(CancellationSignal cancellationSignal) {
            if (cancellationSignal == null) {
                Log.i(CredentialProviderPlayServicesImpl.TAG, "No cancellationSignal found");
                return false;
            }
            if (!cancellationSignal.isCanceled()) {
                return false;
            }
            Log.i(CredentialProviderPlayServicesImpl.TAG, "the flow has been canceled");
            return true;
        }

        /* renamed from: b */
        public final void m16675b(CancellationSignal cancellationSignal, @NotNull Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (m16674a(cancellationSignal)) {
                return;
            }
            callback.invoke();
        }

        /* renamed from: c */
        public final boolean m16676c(@NotNull C67153o0 request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Iterator<AbstractC67148m> it = request.m210519a().iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C30336b) {
                    return true;
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    /* compiled from: CredentialProviderPlayServicesImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ljava/lang/Void;", "kotlin.jvm.PlatformType", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Void;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$b */
    public static final class C3806b extends Lambda implements Function1<Void, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CancellationSignal f21297d;

        /* renamed from: e */
        public final /* synthetic */ Executor f21298e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC67144k<Void, ClearCredentialException> f21299f;

        /* compiled from: CredentialProviderPlayServicesImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Executor f21300d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC67144k<Void, ClearCredentialException> f21301e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Executor executor, InterfaceC67144k<Void, ClearCredentialException> interfaceC67144k) {
                super(0);
                this.f21300d = executor;
                this.f21301e = interfaceC67144k;
            }

            /* renamed from: g */
            public static final void m16679g(InterfaceC67144k callback) {
                Intrinsics.checkNotNullParameter(callback, "$callback");
                callback.onResult(null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Log.i(CredentialProviderPlayServicesImpl.TAG, "During clear credential, signed out successfully!");
                Executor executor = this.f21300d;
                final InterfaceC67144k<Void, ClearCredentialException> interfaceC67144k = this.f21301e;
                executor.execute(new Runnable() { // from class: v3.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        CredentialProviderPlayServicesImpl.C3806b.a.m16679g(interfaceC67144k);
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3806b(CancellationSignal cancellationSignal, Executor executor, InterfaceC67144k<Void, ClearCredentialException> interfaceC67144k) {
            super(1);
            this.f21297d = cancellationSignal;
            this.f21298e = executor;
            this.f21299f = interfaceC67144k;
        }

        /* renamed from: a */
        public final void m16677a(Void r44) {
            CredentialProviderPlayServicesImpl.INSTANCE.m16675b(this.f21297d, new a(this.f21298e, this.f21299f));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Void r14) {
            m16677a(r14);
            return Unit.f159932a;
        }
    }

    /* compiled from: CredentialProviderPlayServicesImpl.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$c */
    public static final class C3807c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Exception f21302d;

        /* renamed from: e */
        public final /* synthetic */ Executor f21303e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC67144k<Void, ClearCredentialException> f21304f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3807c(Exception exc, Executor executor, InterfaceC67144k<Void, ClearCredentialException> interfaceC67144k) {
            super(0);
            this.f21302d = exc;
            this.f21303e = executor;
            this.f21304f = interfaceC67144k;
        }

        /* renamed from: g */
        public static final void m16681g(InterfaceC67144k callback, Exception e14) {
            Intrinsics.checkNotNullParameter(callback, "$callback");
            Intrinsics.checkNotNullParameter(e14, "$e");
            callback.mo210489a(new ClearCredentialUnknownException(e14.getMessage()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Log.w(CredentialProviderPlayServicesImpl.TAG, "During clear credential sign out failed with " + this.f21302d);
            Executor executor = this.f21303e;
            final InterfaceC67144k<Void, ClearCredentialException> interfaceC67144k = this.f21304f;
            final Exception exc = this.f21302d;
            executor.execute(new Runnable() { // from class: v3.d
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderPlayServicesImpl.C3807c.m16681g(interfaceC67144k, exc);
                }
            });
        }
    }

    public CredentialProviderPlayServicesImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Intrinsics.checkNotNullExpressionValue(googleApiAvailability, "getInstance()");
        this.googleApiAvailability = googleApiAvailability;
    }

    private final int isGooglePlayServicesAvailable(Context context) {
        return this.googleApiAvailability.isGooglePlayServicesAvailable(context, MIN_GMS_APK_VERSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$2(CredentialProviderPlayServicesImpl this$0, CancellationSignal cancellationSignal, Executor executor, InterfaceC67144k callback, Exception e14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(executor, "$executor");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(e14, "e");
        INSTANCE.m16675b(cancellationSignal, new C3807c(e14, executor, callback));
    }

    @NotNull
    public final GoogleApiAvailability getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    @Override // p594s3.InterfaceC67150n
    public boolean isAvailableOnDevice() {
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context);
        boolean z14 = iIsGooglePlayServicesAvailable == 0;
        if (!z14) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new ConnectionResult(iIsGooglePlayServicesAvailable));
        }
        return z14;
    }

    @Override // p594s3.InterfaceC67150n
    public void onClearCredential(@NotNull C67124a request, final CancellationSignal cancellationSignal, @NotNull final Executor executor, @NotNull final InterfaceC67144k<Void, ClearCredentialException> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (INSTANCE.m16674a(cancellationSignal)) {
            return;
        }
        Task<Void> taskSignOut = Identity.getSignInClient(this.context).signOut();
        final C3806b c3806b = new C3806b(cancellationSignal, executor, callback);
        taskSignOut.addOnSuccessListener(new OnSuccessListener() { // from class: v3.a
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0(c3806b, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: v3.b
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$2(this.f313732a, cancellationSignal, executor, callback, exc);
            }
        });
    }

    public void onCreateCredential(@NotNull Context context, @NotNull AbstractC67126b request, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k<AbstractC67128c, CreateCredentialException> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (INSTANCE.m16674a(cancellationSignal)) {
            return;
        }
        if (request instanceof C67130d) {
            CredentialProviderCreatePasswordController.INSTANCE.m16734a(context).m16733r((C67130d) request, callback, executor, cancellationSignal);
        } else {
            if (!(request instanceof C67134f)) {
                throw new UnsupportedOperationException("Create Credential request is unsupported, not password or publickeycredential");
            }
            CredentialProviderCreatePublicKeyCredentialController.INSTANCE.m16757a(context).m16756v((C67134f) request, callback, executor, cancellationSignal);
        }
    }

    @Override // p594s3.InterfaceC67150n
    public /* bridge */ /* synthetic */ void onGetCredential(@NotNull Context context, @NotNull C67165u0 c67165u0, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k interfaceC67144k) {
        super.onGetCredential(context, c67165u0, cancellationSignal, executor, (InterfaceC67144k<C67155p0, GetCredentialException>) interfaceC67144k);
    }

    @Override // p594s3.InterfaceC67150n
    public /* bridge */ /* synthetic */ void onPrepareCredential(@NotNull C67153o0 c67153o0, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k interfaceC67144k) {
        super.onPrepareCredential(c67153o0, cancellationSignal, executor, interfaceC67144k);
    }

    public final void setGoogleApiAvailability(@NotNull GoogleApiAvailability googleApiAvailability) {
        Intrinsics.checkNotNullParameter(googleApiAvailability, "<set-?>");
        this.googleApiAvailability = googleApiAvailability;
    }

    @Override // p594s3.InterfaceC67150n
    public void onGetCredential(@NotNull Context context, @NotNull C67153o0 request, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k<C67155p0, GetCredentialException> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Companion companion = INSTANCE;
        if (companion.m16674a(cancellationSignal)) {
            return;
        }
        if (companion.m16676c(request)) {
            new CredentialProviderGetSignInIntentController(context).m16850s(request, callback, executor, cancellationSignal);
        } else {
            new CredentialProviderBeginSignInController(context).m16703s(request, callback, executor, cancellationSignal);
        }
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }
}
