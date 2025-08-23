package com.expedia.account.onetap;

import android.content.Context;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J<\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\r2\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\t0\rH\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/account/onetap/OneTapHelperImpl;", "Lcom/expedia/account/onetap/OneTapHelper;", "gmsIdentityHelper", "Lcom/expedia/account/onetap/GMSIdentityHelper;", "oneTapSignInRequestBuilder", "Lcom/expedia/account/onetap/OneTapSignInRequestBuilder;", "<init>", "(Lcom/expedia/account/onetap/GMSIdentityHelper;Lcom/expedia/account/onetap/OneTapSignInRequestBuilder;)V", "triggerOneTapSignIn", "", "context", "Landroid/content/Context;", "successCallback", "Lkotlin/Function1;", "Lcom/google/android/gms/auth/api/identity/BeginSignInResult;", "failureCallback", "Ljava/lang/Exception;", "Lkotlin/Exception;", "signOut", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OneTapHelperImpl implements OneTapHelper {
    public static final int $stable = 0;

    @NotNull
    private final GMSIdentityHelper gmsIdentityHelper;

    @NotNull
    private final OneTapSignInRequestBuilder oneTapSignInRequestBuilder;

    public OneTapHelperImpl(@NotNull GMSIdentityHelper gmsIdentityHelper, @NotNull OneTapSignInRequestBuilder oneTapSignInRequestBuilder) {
        Intrinsics.checkNotNullParameter(gmsIdentityHelper, "gmsIdentityHelper");
        Intrinsics.checkNotNullParameter(oneTapSignInRequestBuilder, "oneTapSignInRequestBuilder");
        this.gmsIdentityHelper = gmsIdentityHelper;
        this.oneTapSignInRequestBuilder = oneTapSignInRequestBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit triggerOneTapSignIn$lambda$0(Function1 function1, BeginSignInResult beginSignInResult) {
        Intrinsics.m123812g(beginSignInResult);
        function1.invoke(beginSignInResult);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void triggerOneTapSignIn$lambda$2(Function1 function1, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
    }

    @Override // com.expedia.account.onetap.OneTapHelper
    public void signOut(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.gmsIdentityHelper.getSignInClient(context).signOut();
    }

    @Override // com.expedia.account.onetap.OneTapHelper
    public void triggerOneTapSignIn(@NotNull Context context, @NotNull final Function1<? super BeginSignInResult, Unit> successCallback, @NotNull final Function1<? super Exception, Unit> failureCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failureCallback, "failureCallback");
        Task<BeginSignInResult> taskBeginSignIn = this.gmsIdentityHelper.getSignInClient(context).beginSignIn(this.oneTapSignInRequestBuilder.build());
        final Function1 function1 = new Function1() { // from class: com.expedia.account.onetap.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OneTapHelperImpl.triggerOneTapSignIn$lambda$0(successCallback, (BeginSignInResult) obj);
            }
        };
        taskBeginSignIn.addOnSuccessListener(new OnSuccessListener() { // from class: com.expedia.account.onetap.c
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.expedia.account.onetap.d
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                OneTapHelperImpl.triggerOneTapSignIn$lambda$2(failureCallback, exc);
            }
        });
    }
}
