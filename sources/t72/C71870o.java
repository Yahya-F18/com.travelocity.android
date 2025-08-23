package t72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.safetynet.SafetyNetApi;
import com.google.android.gms.safetynet.SafetyNetClient;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.p063eg.shareduicomponents.identity.atos.ERROR;
import com.p063eg.shareduicomponents.identity.atos.NETWORKERROR;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: RecaptchaService.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lt72/o;", "", "Lcom/google/android/gms/safetynet/SafetyNetClient;", "safetyNetClient", "<init>", "(Lcom/google/android/gms/safetynet/SafetyNetClient;)V", "", "siteKey", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/google/android/gms/safetynet/SafetyNetClient;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t72.o */
/* loaded from: classes19.dex */
public final class C71870o {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SafetyNetClient safetyNetClient;

    /* compiled from: RecaptchaService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.o$a */
    public static final class a implements OnSuccessListener {

        /* renamed from: a */
        public final /* synthetic */ Function1 f288136a;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f288136a = function;
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public final /* synthetic */ void onSuccess(Object obj) {
            this.f288136a.invoke(obj);
        }
    }

    /* compiled from: RecaptchaService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: t72.o$b */
    public static final class b implements Function1<SafetyNetApi.RecaptchaTokenResponse, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84098n<String> f288138e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC84098n<? super String> interfaceC84098n) {
            this.f288138e = interfaceC84098n;
        }

        /* renamed from: a */
        public final void m224290a(SafetyNetApi.RecaptchaTokenResponse recaptchaTokenResponse) {
            String tokenResult = recaptchaTokenResponse.getTokenResult();
            if (tokenResult != null) {
                this.f288138e.resumeWith(Result.m122974b(tokenResult));
                return;
            }
            InterfaceC84098n<String> interfaceC84098n = this.f288138e;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR("Token does not exist!", null, 2, null))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SafetyNetApi.RecaptchaTokenResponse recaptchaTokenResponse) {
            m224290a(recaptchaTokenResponse);
            return Unit.f159932a;
        }
    }

    /* compiled from: RecaptchaService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.o$c */
    public static final class c implements OnCanceledListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<String> f288139a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC84098n<? super String> interfaceC84098n) {
            this.f288139a = interfaceC84098n;
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public final void onCanceled() {
            InterfaceC84098n<String> interfaceC84098n = this.f288139a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR("Cancelled", null, 2, null))));
        }
    }

    /* compiled from: RecaptchaService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.o$d */
    public static final class d implements OnFailureListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<String> f288140a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC84098n<? super String> interfaceC84098n) {
            this.f288140a = interfaceC84098n;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public final void onFailure(Exception e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            if (!(e14 instanceof ApiException)) {
                InterfaceC84098n<String> interfaceC84098n = this.f288140a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR(e14.getMessage(), null, 2, null))));
                return;
            }
            ApiException apiException = (ApiException) e14;
            if (7 == apiException.getStatusCode()) {
                InterfaceC84098n<String> interfaceC84098n2 = this.f288140a;
                Result.Companion companion2 = Result.INSTANCE;
                interfaceC84098n2.resumeWith(Result.m122974b(ResultKt.m122983a(new NETWORKERROR(e14.getMessage(), Integer.valueOf(apiException.getStatusCode())))));
            } else {
                InterfaceC84098n<String> interfaceC84098n3 = this.f288140a;
                Result.Companion companion3 = Result.INSTANCE;
                interfaceC84098n3.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR(e14.getMessage(), Integer.valueOf(apiException.getStatusCode())))));
            }
        }
    }

    public C71870o(@NotNull SafetyNetClient safetyNetClient) {
        Intrinsics.checkNotNullParameter(safetyNetClient, "safetyNetClient");
        this.safetyNetClient = safetyNetClient;
    }

    /* renamed from: b */
    public final Object m224289b(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        try {
            this.safetyNetClient.verifyWithRecaptcha(str).addOnSuccessListener(new a(new b(c84106p))).addOnCanceledListener(new c(c84106p)).addOnFailureListener(new d(c84106p));
        } catch (Exception e14) {
            Result.Companion companion = Result.INSTANCE;
            c84106p.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR(e14.getMessage(), null, 2, null))));
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }
}
