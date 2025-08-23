package com.expedia.account.signin.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: MultipleSignInOptionsLayoutViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR%\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, m122960d2 = {"Lcom/expedia/account/signin/viewmodel/MultipleSignInOptionsLayoutViewModel;", "", "<init>", "()V", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "facebookSignInButtonClickObservable", "Lvt3/b;", "getFacebookSignInButtonClickObservable", "()Lvt3/b;", "googleSignInButtonObservable", "getGoogleSignInButtonObservable", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MultipleSignInOptionsLayoutViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> facebookSignInButtonClickObservable;

    @NotNull
    private final C78332b<Unit> googleSignInButtonObservable;

    public MultipleSignInOptionsLayoutViewModel() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.facebookSignInButtonClickObservable = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.googleSignInButtonObservable = c78332bM246056c2;
    }

    @NotNull
    public final C78332b<Unit> getFacebookSignInButtonClickObservable() {
        return this.facebookSignInButtonClickObservable;
    }

    @NotNull
    public final C78332b<Unit> getGoogleSignInButtonObservable() {
        return this.googleSignInButtonObservable;
    }
}
