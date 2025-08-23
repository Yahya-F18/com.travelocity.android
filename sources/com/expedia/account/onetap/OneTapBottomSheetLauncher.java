package com.expedia.account.onetap;

import com.google.android.gms.auth.api.identity.BeginSignInResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapBottomSheetLauncher.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/account/onetap/OneTapBottomSheetLauncher;", "", "launch", "Lkotlin/Function1;", "Lcom/google/android/gms/auth/api/identity/BeginSignInResult;", "", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface OneTapBottomSheetLauncher {
    @NotNull
    Function1<BeginSignInResult, Unit> launch();
}
