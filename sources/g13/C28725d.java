package g13;

import android.content.Context;
import android.content.Intent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import d13.C21114h;
import d13.C21121k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.C71320v;

/* compiled from: GoogleWrapperImp.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJM\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010 ¨\u0006\""}, m122960d2 = {"Lg13/d;", "Lg13/c;", "<init>", "()V", "Landroid/content/Context;", "context", "", "googleClientId", "Landroid/content/Intent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "data", "Lkotlin/Function1;", "", "onSuccess", "Lt03/v;", "onError", "Lkotlin/Function0;", "onCancelled", "b", "(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "signOut", "Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;", "e", "(Ljava/lang/String;)Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;", "gso", "Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "d", "(Landroid/content/Context;Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;)Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "googleSignInClient", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: g13.d */
/* loaded from: classes3.dex */
public final class C28725d implements InterfaceC28724c {

    /* renamed from: a, reason: from kotlin metadata */
    public GoogleSignInClient googleSignInClient;

    @Override // g13.InterfaceC28724c
    @NotNull
    /* renamed from: a */
    public Intent mo85625a(@NotNull Context context, @NotNull String googleClientId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(googleClientId, "googleClientId");
        Intent signInIntent = m85628d(context, m85629e(googleClientId)).getSignInIntent();
        Intrinsics.checkNotNullExpressionValue(signInIntent, "getSignInIntent(...)");
        return signInIntent;
    }

    @Override // g13.InterfaceC28724c
    /* renamed from: b */
    public void mo85626b(@NotNull Intent data, @NotNull Function1<? super GoogleSignInAccount, Unit> onSuccess, @NotNull Function1<? super C71320v, Unit> onError, @NotNull Function0<Unit> onCancelled) throws Throwable {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onCancelled, "onCancelled");
        try {
            GoogleSignInAccount result = GoogleSignIn.getSignedInAccountFromIntent(data).getResult(ApiException.class);
            Intrinsics.m123812g(result);
            onSuccess.invoke(result);
        } catch (ApiException e14) {
            int statusCode = e14.getStatusCode();
            if (statusCode == 12500) {
                onError.invoke(new C21114h(e14));
            } else if (statusCode != 12501) {
                onError.invoke(new C21121k0(e14));
            } else {
                onCancelled.invoke();
            }
        }
    }

    @Override // g13.InterfaceC28724c
    /* renamed from: c */
    public GoogleSignInAccount mo85627c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GoogleSignIn.getLastSignedInAccount(context);
    }

    /* renamed from: d */
    public final GoogleSignInClient m85628d(Context context, GoogleSignInOptions gso) {
        GoogleSignInClient googleSignInClient = this.googleSignInClient;
        if (googleSignInClient != null) {
            if (googleSignInClient != null) {
                return googleSignInClient;
            }
            Intrinsics.m123828w("googleSignInClient");
            return null;
        }
        GoogleSignInClient client = GoogleSignIn.getClient(context, gso);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        this.googleSignInClient = client;
        if (client != null) {
            return client;
        }
        Intrinsics.m123828w("googleSignInClient");
        return null;
    }

    /* renamed from: e */
    public final GoogleSignInOptions m85629e(String googleClientId) {
        GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(googleClientId).requestEmail().build();
        Intrinsics.checkNotNullExpressionValue(googleSignInOptionsBuild, "build(...)");
        return googleSignInOptionsBuild;
    }

    @Override // g13.InterfaceC28724c
    public void signOut() {
        GoogleSignInClient googleSignInClient = this.googleSignInClient;
        if (googleSignInClient != null) {
            if (googleSignInClient == null) {
                Intrinsics.m123828w("googleSignInClient");
                googleSignInClient = null;
            }
            googleSignInClient.signOut();
        }
    }
}
