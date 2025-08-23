package com.expedia.profile.common;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tw1.InterfaceC74302a;
import tw1.InterfaceC74303b;

/* compiled from: SignInComponentActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "Ltw1/b;", "<init>", "()V", "Ltw1/a;", "action", "", "handle", "(Ltw1/a;)V", "Lkotlin/Function0;", "backCallback", "Lkotlin/jvm/functions/Function0;", "getBackCallback", "()Lkotlin/jvm/functions/Function0;", "setBackCallback", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", "signInFlowLaunch", "Lkotlin/jvm/functions/Function1;", "getSignInFlowLaunch", "()Lkotlin/jvm/functions/Function1;", "setSignInFlowLaunch", "(Lkotlin/jvm/functions/Function1;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SignInComponentActionHandlerImpl implements InterfaceC74303b {
    public static final int $stable = 8;

    @NotNull
    private Function0<Unit> backCallback = new Function0() { // from class: com.expedia.profile.common.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Unit.f159932a;
        }
    };

    @NotNull
    private Function1<? super String, Unit> signInFlowLaunch = new Function1() { // from class: com.expedia.profile.common.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SignInComponentActionHandlerImpl.signInFlowLaunch$lambda$1((String) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit signInFlowLaunch$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @NotNull
    public final Function0<Unit> getBackCallback() {
        return this.backCallback;
    }

    @NotNull
    public final Function1<String, Unit> getSignInFlowLaunch() {
        return this.signInFlowLaunch;
    }

    @Override // tw1.InterfaceC74303b
    public void handle(@NotNull InterfaceC74302a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.m123810e(action, InterfaceC74302a.a.f300210a)) {
            this.backCallback.invoke();
        } else {
            if (!(action instanceof InterfaceC74302a.Redirect)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC74302a.Redirect redirect = (InterfaceC74302a.Redirect) action;
            if (StringsKt.m130339n0(redirect.getUrl())) {
                return;
            }
            this.signInFlowLaunch.invoke(redirect.getUrl());
        }
    }

    public final void setBackCallback(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.backCallback = function0;
    }

    public final void setSignInFlowLaunch(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.signInFlowLaunch = function1;
    }
}
