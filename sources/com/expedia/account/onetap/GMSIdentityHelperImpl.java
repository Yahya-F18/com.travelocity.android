package com.expedia.account.onetap;

import android.content.Context;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SignInClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GMSIdentityHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/account/onetap/GMSIdentityHelperImpl;", "Lcom/expedia/account/onetap/GMSIdentityHelper;", "<init>", "()V", "getSignInClient", "Lcom/google/android/gms/auth/api/identity/SignInClient;", "context", "Landroid/content/Context;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GMSIdentityHelperImpl implements GMSIdentityHelper {
    public static final int $stable = 0;

    @Override // com.expedia.account.onetap.GMSIdentityHelper
    @NotNull
    public SignInClient getSignInClient(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SignInClient signInClient = Identity.getSignInClient(context);
        Intrinsics.checkNotNullExpressionValue(signInClient, "getSignInClient(...)");
        return signInClient;
    }
}
