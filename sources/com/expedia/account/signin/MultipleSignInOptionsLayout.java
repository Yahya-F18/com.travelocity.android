package com.expedia.account.signin;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import com.expedia.account.C9510R;
import com.expedia.account.extensions.ViewExtensionsKt;
import com.expedia.account.signin.viewmodel.MultipleSignInOptionsLayoutViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultipleSignInOptionsLayout.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0014R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/account/signin/MultipleSignInOptionsLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "googleSignInButton", "Landroid/widget/ImageButton;", "getGoogleSignInButton", "()Landroid/widget/ImageButton;", "googleSignInButton$delegate", "Lkotlin/Lazy;", "facebookSignInButton", "getFacebookSignInButton", "facebookSignInButton$delegate", "viewModel", "Lcom/expedia/account/signin/viewmodel/MultipleSignInOptionsLayoutViewModel;", "getViewModel", "()Lcom/expedia/account/signin/viewmodel/MultipleSignInOptionsLayoutViewModel;", "viewModel$delegate", "onFinishInflate", "", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MultipleSignInOptionsLayout extends FrameLayout {
    public static final int $stable = 8;

    /* renamed from: facebookSignInButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy facebookSignInButton;

    /* renamed from: googleSignInButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy googleSignInButton;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleSignInOptionsLayout(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.googleSignInButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MultipleSignInOptionsLayout.googleSignInButton_delegate$lambda$0(this.f46595d);
            }
        });
        this.facebookSignInButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MultipleSignInOptionsLayout.facebookSignInButton_delegate$lambda$1(this.f46597d);
            }
        });
        View.inflate(context, C9510R.layout.acct__widget_multiple_signin_options, this);
        this.viewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MultipleSignInOptionsLayout.viewModel_delegate$lambda$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageButton facebookSignInButton_delegate$lambda$1(MultipleSignInOptionsLayout multipleSignInOptionsLayout) {
        return (ImageButton) multipleSignInOptionsLayout.findViewById(C9510R.id.facebook_sign_in_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageButton googleSignInButton_delegate$lambda$0(MultipleSignInOptionsLayout multipleSignInOptionsLayout) {
        return (ImageButton) multipleSignInOptionsLayout.findViewById(C9510R.id.google_sign_in_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultipleSignInOptionsLayoutViewModel viewModel_delegate$lambda$2() {
        return new MultipleSignInOptionsLayoutViewModel();
    }

    @NotNull
    public final ImageButton getFacebookSignInButton() {
        Object value = this.facebookSignInButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageButton) value;
    }

    @NotNull
    public final ImageButton getGoogleSignInButton() {
        Object value = this.googleSignInButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageButton) value;
    }

    @NotNull
    public final MultipleSignInOptionsLayoutViewModel getViewModel() {
        return (MultipleSignInOptionsLayoutViewModel) this.viewModel.getValue();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        ViewExtensionsKt.subscribeOnClick(getFacebookSignInButton(), getViewModel().getFacebookSignInButtonClickObservable());
        ViewExtensionsKt.subscribeOnClick(getGoogleSignInButton(), getViewModel().getGoogleSignInButtonObservable());
    }
}
