package com.expedia.account.onetap;

import android.content.IntentSender;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.C3731a;
import com.expedia.account.constants.AccountLibConstants;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapBottomSheetLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/account/onetap/OneTapBottomSheetLauncherImpl;", "Lcom/expedia/account/onetap/OneTapBottomSheetLauncher;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "launch", "Lkotlin/Function1;", "Lcom/google/android/gms/auth/api/identity/BeginSignInResult;", "", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OneTapBottomSheetLauncherImpl implements OneTapBottomSheetLauncher {
    public static final int $stable = 8;

    @NotNull
    private final AppCompatActivity activity;

    public OneTapBottomSheetLauncherImpl(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launch$lambda$0(OneTapBottomSheetLauncherImpl oneTapBottomSheetLauncherImpl, BeginSignInResult it) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(it, "it");
        C3731a.m16214l(oneTapBottomSheetLauncherImpl.activity, it.getPendingIntent().getIntentSender(), AccountLibConstants.GOOGLE_ONE_TAP_SIGN_IN_REQUEST_CODE, null, 0, 0, 0, null);
        return Unit.f159932a;
    }

    @NotNull
    public final AppCompatActivity getActivity() {
        return this.activity;
    }

    @Override // com.expedia.account.onetap.OneTapBottomSheetLauncher
    @NotNull
    public Function1<BeginSignInResult, Unit> launch() {
        return new Function1() { // from class: com.expedia.account.onetap.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OneTapBottomSheetLauncherImpl.launch$lambda$0(this.f46578d, (BeginSignInResult) obj);
            }
        };
    }
}
