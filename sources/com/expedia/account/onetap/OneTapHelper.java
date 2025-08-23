package com.expedia.account.onetap;

import android.content.Context;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapHelper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u00030\u0007H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/account/onetap/OneTapHelper;", "", "triggerOneTapSignIn", "", "context", "Landroid/content/Context;", "successCallback", "Lkotlin/Function1;", "Lcom/google/android/gms/auth/api/identity/BeginSignInResult;", "failureCallback", "Ljava/lang/Exception;", "Lkotlin/Exception;", "signOut", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface OneTapHelper {
    void signOut(@NotNull Context context);

    void triggerOneTapSignIn(@NotNull Context context, @NotNull Function1<? super BeginSignInResult, Unit> successCallback, @NotNull Function1<? super Exception, Unit> failureCallback);
}
