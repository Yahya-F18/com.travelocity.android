package androidx.credentials.playservices.controllers.BeginSignIn;

import android.content.Context;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.C3840a;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import gl3.C30335a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p594s3.AbstractC67148m;
import p594s3.C67153o0;
import p594s3.C67159r0;
import p594s3.C67161s0;

/* compiled from: BeginSignInControllerUtility.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/BeginSignIn/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.a */
/* loaded from: classes.dex */
public final class C3822a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: BeginSignInControllerUtility.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/BeginSignIn/a$a;", "", "<init>", "()V", "Ls3/o0;", ReqResponseLog.KEY_REQUEST, "Landroid/content/Context;", "context", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls3/o0;Landroid/content/Context;)Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)J", "curAuthVersion", "", "d", "(J)Z", "Lgl3/a;", "option", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions;", "b", "(Lgl3/a;)Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions;", "AUTH_MIN_VERSION_JSON_PARSING", "J", "AUTH_MIN_VERSION_PREFER_IMME_CRED", "", "TAG", "Ljava/lang/String;", "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.BeginSignIn.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BeginSignInRequest m16721a(@NotNull C67153o0 request, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(context, "context");
            BeginSignInRequest.Builder builder = new BeginSignInRequest.Builder();
            long jM16723c = m16723c(context);
            boolean z14 = false;
            boolean z15 = false;
            for (AbstractC67148m abstractC67148m : request.m210519a()) {
                if (abstractC67148m instanceof C67159r0) {
                    builder.setPasswordRequestOptions(new BeginSignInRequest.PasswordRequestOptions.Builder().setSupported(true).build());
                    z14 = z14 || abstractC67148m.getIsAutoSelectAllowed();
                } else if ((abstractC67148m instanceof C67161s0) && !z15) {
                    if (m16724d(jM16723c)) {
                        builder.setPasskeysSignInRequestOptions(C3840a.INSTANCE.m16820g((C67161s0) abstractC67148m));
                    } else {
                        builder.setPasskeyJsonSignInRequestOptions(C3840a.INSTANCE.m16819f((C67161s0) abstractC67148m));
                    }
                    z15 = true;
                } else if (abstractC67148m instanceof C30335a) {
                    C30335a c30335a = (C30335a) abstractC67148m;
                    builder.setGoogleIdTokenRequestOptions(m16722b(c30335a));
                    if (z14 || c30335a.getF113467o()) {
                    }
                }
            }
            if (jM16723c > 241217000) {
                builder.setPreferImmediatelyAvailableCredentials(request.getPreferImmediatelyAvailableCredentials());
            }
            BeginSignInRequest beginSignInRequestBuild = builder.setAutoSelectEnabled(z14).build();
            Intrinsics.checkNotNullExpressionValue(beginSignInRequestBuild, "requestBuilder.setAutoSe…abled(autoSelect).build()");
            return beginSignInRequestBuild;
        }

        /* renamed from: b */
        public final BeginSignInRequest.GoogleIdTokenRequestOptions m16722b(C30335a option) {
            BeginSignInRequest.GoogleIdTokenRequestOptions.Builder supported = BeginSignInRequest.GoogleIdTokenRequestOptions.builder().setFilterByAuthorizedAccounts(option.getF113463k()).setNonce(option.getF113462j()).setRequestVerifiedPhoneNumber(option.getF113466n()).setServerClientId(option.getF113461i()).setSupported(true);
            Intrinsics.checkNotNullExpressionValue(supported, "builder()\n              …      .setSupported(true)");
            if (option.getF113464l() != null) {
                String f113464l = option.getF113464l();
                Intrinsics.m123812g(f113464l);
                supported.associateLinkedAccounts(f113464l, option.m90633i());
            }
            BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptionsBuild = supported.build();
            Intrinsics.checkNotNullExpressionValue(googleIdTokenRequestOptionsBuild, "idTokenOption.build()");
            return googleIdTokenRequestOptionsBuild;
        }

        /* renamed from: c */
        public final long m16723c(Context context) {
            Intrinsics.checkNotNullExpressionValue(context.getPackageManager(), "context.packageManager");
            return r1.getPackageInfo("com.google.android.gms", 0).versionCode;
        }

        /* renamed from: d */
        public final boolean m16724d(long curAuthVersion) {
            return curAuthVersion < 231815000;
        }

        public Companion() {
        }
    }
}
