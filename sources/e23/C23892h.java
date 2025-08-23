package e23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.safetynet.SafetyNetApi;
import com.google.android.gms.safetynet.SafetyNetClient;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecaptchaService.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Le23/h;", "Le23/d;", "Lcom/google/android/gms/safetynet/SafetyNetClient;", "safetyNetClient", "<init>", "(Lcom/google/android/gms/safetynet/SafetyNetClient;)V", "", "siteKey", "Lkotlin/Function1;", "Lcom/eg/universal_login/ui/recaptcha/RecaptchaToken;", "", "onSuccess", "Le23/a;", "onFailure", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/google/android/gms/safetynet/SafetyNetClient;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e23.h */
/* loaded from: classes3.dex */
public final class C23892h implements InterfaceC23888d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SafetyNetClient safetyNetClient;

    /* compiled from: RecaptchaService.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/google/android/gms/safetynet/SafetyNetApi$RecaptchaTokenResponse;", "kotlin.jvm.PlatformType", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/safetynet/SafetyNetApi$RecaptchaTokenResponse;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: e23.h$a */
    public static final class a extends Lambda implements Function1<SafetyNetApi.RecaptchaTokenResponse, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC23885a, Unit> f83780d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f83781e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AbstractC23885a, Unit> function1, Function1<? super String, Unit> function12) {
            super(1);
            this.f83780d = function1;
            this.f83781e = function12;
        }

        /* renamed from: a */
        public final void m70248a(SafetyNetApi.RecaptchaTokenResponse recaptchaTokenResponse) {
            Unit unit;
            String tokenResult = recaptchaTokenResponse.getTokenResult();
            if (tokenResult != null) {
                this.f83781e.invoke(tokenResult);
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.f83780d.invoke(new ERROR("Token does not exist!", null, 2, null));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SafetyNetApi.RecaptchaTokenResponse recaptchaTokenResponse) {
            m70248a(recaptchaTokenResponse);
            return Unit.f159932a;
        }
    }

    public C23892h(@NotNull SafetyNetClient safetyNetClient) {
        Intrinsics.checkNotNullParameter(safetyNetClient, "safetyNetClient");
        this.safetyNetClient = safetyNetClient;
    }

    /* renamed from: e */
    public static final void m70245e(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* renamed from: f */
    public static final void m70246f(Function1 onFailure) {
        Intrinsics.checkNotNullParameter(onFailure, "$onFailure");
        onFailure.invoke(new ERROR("Cancelled", null, 2, null));
    }

    /* renamed from: g */
    public static final void m70247g(Function1 onFailure, Exception e14) {
        Intrinsics.checkNotNullParameter(onFailure, "$onFailure");
        Intrinsics.checkNotNullParameter(e14, "e");
        if (!(e14 instanceof ApiException)) {
            onFailure.invoke(new ERROR(e14.getMessage(), null, 2, null));
            return;
        }
        ApiException apiException = (ApiException) e14;
        if (7 == apiException.getStatusCode()) {
            onFailure.invoke(new NETWORKERROR(e14.getMessage(), Integer.valueOf(apiException.getStatusCode())));
        } else {
            onFailure.invoke(new ERROR(e14.getMessage(), Integer.valueOf(apiException.getStatusCode())));
        }
    }

    @Override // e23.InterfaceC23888d
    /* renamed from: a */
    public void mo70240a(@NotNull String siteKey, @NotNull Function1<? super String, Unit> onSuccess, @NotNull final Function1<? super AbstractC23885a, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(siteKey, "siteKey");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        try {
            Task<SafetyNetApi.RecaptchaTokenResponse> taskVerifyWithRecaptcha = this.safetyNetClient.verifyWithRecaptcha(siteKey);
            final a aVar = new a(onFailure, onSuccess);
            taskVerifyWithRecaptcha.addOnSuccessListener(new OnSuccessListener() { // from class: e23.e
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    C23892h.m70245e(aVar, obj);
                }
            }).addOnCanceledListener(new OnCanceledListener() { // from class: e23.f
                @Override // com.google.android.gms.tasks.OnCanceledListener
                public final void onCanceled() {
                    C23892h.m70246f(onFailure);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: e23.g
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    C23892h.m70247g(onFailure, exc);
                }
            });
        } catch (Exception e14) {
            onFailure.invoke(new ERROR(e14.getMessage(), null, 2, null));
        }
    }
}
