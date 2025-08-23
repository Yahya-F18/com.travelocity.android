package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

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
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.fido.Fido;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import io.ably.lib.transport.Defaults;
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
import org.json.JSONException;
import p594s3.AbstractC67128c;
import p594s3.C67134f;
import p594s3.C67136g;
import p594s3.InterfaceC67144k;
import p609t3.C71399b0;
import p609t3.C71405f;
import p691w3.AbstractC78784b;
import p691w3.C78783a;

/* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
@Metadata(m122959d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\u0006*\u00012\b\u0000\u0018\u0000 52 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001:\u00016B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f8\u0002@\u0002X\u0083.¢\u0006\f\n\u0004\b(\u0010)\u0012\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0083.¢\u0006\f\n\u0004\b,\u0010-\u0012\u0004\b.\u0010+R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b/\u00100\u0012\u0004\b1\u0010+R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00103¨\u00067"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/CredentialProviderCreatePublicKeyCredentialController;", "Lw3/b;", "Ls3/f;", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;", "Ls3/c;", "Landroidx/credentials/exceptions/CreateCredentialException;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", ReqResponseLog.KEY_REQUEST, "Ls3/k;", "callback", "Ljava/util/concurrent/Executor;", "executor", "Landroid/os/CancellationSignal;", "cancellationSignal", "", Defaults.ABLY_VERSION_PARAM, "(Ls3/f;Ls3/k;Ljava/util/concurrent/Executor;Landroid/os/CancellationSignal;)V", "", "uniqueRequestCode", "resultCode", "Landroid/content/Intent;", "data", "t", "(IILandroid/content/Intent;)V", "r", "(Ls3/f;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", ReqResponseLog.KEY_RESPONSE, "s", "(Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;)Ls3/c;", "Lorg/json/JSONException;", "exception", "Landroidx/credentials/exceptions/publickeycredential/CreatePublicKeyCredentialDomException;", "k", "(Lorg/json/JSONException;)Landroidx/credentials/exceptions/publickeycredential/CreatePublicKeyCredentialDomException;", "g", "Landroid/content/Context;", "h", "Ls3/k;", "getCallback$annotations", "()V", "i", "Ljava/util/concurrent/Executor;", "getExecutor$annotations", "j", "Landroid/os/CancellationSignal;", "getCancellationSignal$annotations", "androidx/credentials/playservices/controllers/CreatePublicKeyCredential/CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1", "Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1;", "resultReceiver", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class CredentialProviderCreatePublicKeyCredentialController extends AbstractC78784b<C67134f, PublicKeyCredentialCreationOptions, PublicKeyCredential, AbstractC67128c, CreateCredentialException> {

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
    public final ResultReceiverC3839x1c337a18 resultReceiver;

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/CredentialProviderCreatePublicKeyCredentialController$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/CredentialProviderCreatePublicKeyCredentialController;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/CredentialProviderCreatePublicKeyCredentialController;", "", "TAG", "Ljava/lang/String;", "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final CredentialProviderCreatePublicKeyCredentialController m16757a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new CredentialProviderCreatePublicKeyCredentialController(context);
        }

        public Companion() {
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroid/os/CancellationSignal;", "s", "Lkotlin/Function0;", "", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/CancellationSignal;Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$b */
    public static final class C3830b extends Lambda implements Function2<CancellationSignal, Function0<? extends Unit>, Unit> {

        /* renamed from: d */
        public static final C3830b f21350d = new C3830b();

        public C3830b() {
            super(2);
        }

        /* renamed from: a */
        public final void m16758a(CancellationSignal cancellationSignal, @NotNull Function0<Unit> f14) {
            Intrinsics.checkNotNullParameter(f14, "f");
            AbstractC78784b.Companion aVar = AbstractC78784b.INSTANCE;
            AbstractC78784b.m247424f(cancellationSignal, f14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(CancellationSignal cancellationSignal, Function0<? extends Unit> function0) {
            m16758a(cancellationSignal, function0);
            return Unit.f159932a;
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/credentials/exceptions/CreateCredentialException;", "e", "", "g", "(Landroidx/credentials/exceptions/CreateCredentialException;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$c */
    public static final class C3831c extends Lambda implements Function1<CreateCredentialException, Unit> {
        public C3831c() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final void m16760h(CredentialProviderCreatePublicKeyCredentialController this$0, CreateCredentialException e14) {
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
        public final void m16761g(@NotNull final CreateCredentialException e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            executor.execute(new Runnable() { // from class: z3.b
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3831c.m16760h(credentialProviderCreatePublicKeyCredentialController, e14);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CreateCredentialException createCredentialException) {
            m16761g(createCredentialException);
            return Unit.f159932a;
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$d */
    public static final class C3832d extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ CreateCredentialException f21353e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3832d(CreateCredentialException createCredentialException) {
            super(0);
            this.f21353e = createCredentialException;
        }

        /* renamed from: g */
        public static final void m16763g(CredentialProviderCreatePublicKeyCredentialController this$0, CreateCredentialException createCredentialException) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.mo210489a(createCredentialException);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            final CreateCredentialException createCredentialException = this.f21353e;
            executor.execute(new Runnable() { // from class: z3.c
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3832d.m16763g(credentialProviderCreatePublicKeyCredentialController, createCredentialException);
                }
            });
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$e */
    public static final class C3833e extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ AbstractC67128c f21355e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3833e(AbstractC67128c abstractC67128c) {
            super(0);
            this.f21355e = abstractC67128c;
        }

        /* renamed from: g */
        public static final void m16765g(CredentialProviderCreatePublicKeyCredentialController this$0, AbstractC67128c response) {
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
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            final AbstractC67128c abstractC67128c = this.f21355e;
            executor.execute(new Runnable() { // from class: z3.d
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3833e.m16765g(credentialProviderCreatePublicKeyCredentialController, abstractC67128c);
                }
            });
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$f */
    public static final class C3834f extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ JSONException f21357e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3834f(JSONException jSONException) {
            super(0);
            this.f21357e = jSONException;
        }

        /* renamed from: g */
        public static final void m16767g(CredentialProviderCreatePublicKeyCredentialController this$0, JSONException e14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(e14, "$e");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.mo210489a(new CreatePublicKeyCredentialDomException(new C71405f(), e14.getMessage()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            final JSONException jSONException = this.f21357e;
            executor.execute(new Runnable() { // from class: z3.e
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3834f.m16767g(credentialProviderCreatePublicKeyCredentialController, jSONException);
                }
            });
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$g */
    public static final class C3835g extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ Throwable f21359e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3835g(Throwable th4) {
            super(0);
            this.f21359e = th4;
        }

        /* renamed from: g */
        public static final void m16769g(CredentialProviderCreatePublicKeyCredentialController this$0, Throwable t14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(t14, "$t");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.mo210489a(new CreatePublicKeyCredentialDomException(new C71399b0(), t14.getMessage()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            final Throwable th4 = this.f21359e;
            executor.execute(new Runnable() { // from class: z3.f
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3835g.m16769g(credentialProviderCreatePublicKeyCredentialController, th4);
                }
            });
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$h */
    public static final class C3836h extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ JSONException f21361e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3836h(JSONException jSONException) {
            super(0);
            this.f21361e = jSONException;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public static final void m16771g(CredentialProviderCreatePublicKeyCredentialController this$0, JSONException e14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(e14, "$e");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.mo210489a(this$0.m16752k(e14));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            final JSONException jSONException = this.f21361e;
            executor.execute(new Runnable() { // from class: z3.g
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3836h.m16771g(credentialProviderCreatePublicKeyCredentialController, jSONException);
                }
            });
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$i */
    public static final class C3837i extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ Throwable f21363e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3837i(Throwable th4) {
            super(0);
            this.f21363e = th4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public static final void m16773g(CredentialProviderCreatePublicKeyCredentialController this$0, Throwable t14) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(t14, "$t");
            InterfaceC67144k interfaceC67144k = this$0.callback;
            if (interfaceC67144k == null) {
                Intrinsics.m123828w("callback");
                interfaceC67144k = null;
            }
            interfaceC67144k.mo210489a(new CreateCredentialUnknownException(t14.getMessage()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            final Throwable th4 = this.f21363e;
            executor.execute(new Runnable() { // from class: z3.h
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3837i.m16773g(credentialProviderCreatePublicKeyCredentialController, th4);
                }
            });
        }
    }

    /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$j */
    public static final class C3838j extends Lambda implements Function0<Unit> {
        public C3838j() {
            super(0);
        }

        /* renamed from: g */
        public static final void m16775g(CredentialProviderCreatePublicKeyCredentialController this$0) {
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
            Executor executor = CredentialProviderCreatePublicKeyCredentialController.this.executor;
            if (executor == null) {
                Intrinsics.m123828w("executor");
                executor = null;
            }
            final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = CredentialProviderCreatePublicKeyCredentialController.this;
            executor.execute(new Runnable() { // from class: z3.i
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.C3838j.m16775g(credentialProviderCreatePublicKeyCredentialController);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1] */
    public CredentialProviderCreatePublicKeyCredentialController(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.resultReceiver = new ResultReceiver(handler) { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1

            /* compiled from: CredentialProviderCreatePublicKeyCredentialController.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1$a */
            public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<String, String, CreateCredentialException> {
                public a(Object obj) {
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
                CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.f21365d;
                a aVar = new a(C78783a.INSTANCE);
                Executor executor2 = this.f21365d.executor;
                if (executor2 == null) {
                    Intrinsics.m123828w("executor");
                    executor = null;
                } else {
                    executor = executor2;
                }
                InterfaceC67144k interfaceC67144k2 = this.f21365d.callback;
                if (interfaceC67144k2 == null) {
                    Intrinsics.m123828w("callback");
                    interfaceC67144k = null;
                } else {
                    interfaceC67144k = interfaceC67144k2;
                }
                if (credentialProviderCreatePublicKeyCredentialController.m247427g(resultData, aVar, executor, interfaceC67144k, this.f21365d.cancellationSignal)) {
                    return;
                }
                this.f21365d.m16755t(resultData.getInt("ACTIVITY_REQUEST_CODE"), resultCode, (Intent) resultData.getParcelable("RESULT_DATA"));
            }
        };
    }

    /* renamed from: u */
    public static final void m16751u(CredentialProviderCreatePublicKeyCredentialController this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC67144k<AbstractC67128c, CreateCredentialException> interfaceC67144k = this$0.callback;
        if (interfaceC67144k == null) {
            Intrinsics.m123828w("callback");
            interfaceC67144k = null;
        }
        interfaceC67144k.mo210489a(new CreatePublicKeyCredentialDomException(new C71399b0(), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
    }

    /* renamed from: k */
    public final CreatePublicKeyCredentialDomException m16752k(JSONException exception) {
        String message = exception.getMessage();
        return (message == null || message.length() <= 0) ? new CreatePublicKeyCredentialDomException(new C71405f(), "Unknown error") : new CreatePublicKeyCredentialDomException(new C71405f(), message);
    }

    @NotNull
    /* renamed from: r */
    public PublicKeyCredentialCreationOptions m16753r(@NotNull C67134f request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C3840a.INSTANCE.m16817d(request, this.context);
    }

    @NotNull
    /* renamed from: s */
    public AbstractC67128c m16754s(@NotNull PublicKeyCredential response) throws CreateCredentialUnknownException {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String json = response.toJson();
            Intrinsics.checkNotNullExpressionValue(json, "response.toJson()");
            return new C67136g(json);
        } catch (Throwable th4) {
            throw new CreateCredentialUnknownException("The PublicKeyCredential response json had an unexpected exception when parsing: " + th4.getMessage());
        }
    }

    /* renamed from: t */
    public final void m16755t(int uniqueRequestCode, int resultCode, Intent data) {
        if (uniqueRequestCode != C78783a.m247417d()) {
            Log.w("CreatePublicKey", "Returned request code " + C78783a.m247417d() + " does not match what was given " + uniqueRequestCode);
            return;
        }
        if (AbstractC78784b.m247425h(resultCode, C3830b.f21350d, new C3831c(), this.cancellationSignal)) {
            return;
        }
        Executor executor = null;
        byte[] byteArrayExtra = data != null ? data.getByteArrayExtra(Fido.FIDO2_KEY_CREDENTIAL_EXTRA) : null;
        if (byteArrayExtra == null) {
            if (CredentialProviderPlayServicesImpl.INSTANCE.m16674a(this.cancellationSignal)) {
                return;
            }
            Executor executor2 = this.executor;
            if (executor2 == null) {
                Intrinsics.m123828w("executor");
            } else {
                executor = executor2;
            }
            executor.execute(new Runnable() { // from class: z3.a
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePublicKeyCredentialController.m16751u(this.f357793d);
                }
            });
            return;
        }
        PublicKeyCredential publicKeyCredentialDeserializeFromBytes = PublicKeyCredential.deserializeFromBytes(byteArrayExtra);
        Intrinsics.checkNotNullExpressionValue(publicKeyCredentialDeserializeFromBytes, "deserializeFromBytes(bytes)");
        CreateCredentialException createCredentialExceptionM16812M = C3840a.INSTANCE.m16812M(publicKeyCredentialDeserializeFromBytes);
        if (createCredentialExceptionM16812M != null) {
            AbstractC78784b.m247424f(this.cancellationSignal, new C3832d(createCredentialExceptionM16812M));
            return;
        }
        try {
            AbstractC78784b.m247424f(this.cancellationSignal, new C3833e(m16754s(publicKeyCredentialDeserializeFromBytes)));
        } catch (JSONException e14) {
            AbstractC78784b.m247424f(this.cancellationSignal, new C3834f(e14));
        } catch (Throwable th4) {
            AbstractC78784b.m247424f(this.cancellationSignal, new C3835g(th4));
        }
    }

    /* renamed from: v */
    public void m16756v(@NotNull C67134f request, @NotNull InterfaceC67144k<AbstractC67128c, CreateCredentialException> callback, @NotNull Executor executor, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.cancellationSignal = cancellationSignal;
        this.callback = callback;
        this.executor = executor;
        try {
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsM16753r = m16753r(request);
            if (CredentialProviderPlayServicesImpl.INSTANCE.m16674a(cancellationSignal)) {
                return;
            }
            Intent intent = new Intent(this.context, (Class<?>) HiddenActivity.class);
            intent.putExtra("REQUEST_TYPE", publicKeyCredentialCreationOptionsM16753r);
            m247418c(this.resultReceiver, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
            try {
                this.context.startActivity(intent);
            } catch (Exception unused) {
                AbstractC78784b.m247424f(cancellationSignal, new C3838j());
            }
        } catch (JSONException e14) {
            AbstractC78784b.m247424f(cancellationSignal, new C3836h(e14));
        } catch (Throwable th4) {
            AbstractC78784b.m247424f(cancellationSignal, new C3837i(th4));
        }
    }
}
