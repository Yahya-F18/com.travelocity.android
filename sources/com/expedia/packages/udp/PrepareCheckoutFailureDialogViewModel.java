package com.expedia.packages.udp;

import com.expedia.android.design.component.dialog.ContentType;
import com.expedia.android.design.component.dialog.DialogButton;
import com.expedia.android.design.component.dialog.DialogButtonOrientation;
import com.expedia.android.design.component.dialog.DialogButtonStructure;
import com.expedia.android.design.component.dialog.DialogButtonStyle;
import com.expedia.android.design.component.dialog.DialogContent;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.packages.data.ClickAnalytics;
import com.expedia.packages.data.PrepareCheckoutFailureReason;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: PrepareCheckoutFailureDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000eR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/packages/udp/PrepareCheckoutFailureDialogViewModel;", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "data", "Lvt3/b;", "Lkotlin/Pair;", "", "Lcom/expedia/packages/data/ClickAnalytics;", "retryCheckoutButtonClick", "<init>", "(Lcom/expedia/packages/data/PrepareCheckoutFailureReason;Lvt3/b;)V", "Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "getData", "()Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "Lvt3/b;", "", "Lcom/expedia/android/design/component/dialog/DialogContent;", "dialogContent", "Ljava/util/List;", "getDialogContent", "()Ljava/util/List;", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "buttonStructure", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "getButtonStructure", "()Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "", "dismissSubject", "getDismissSubject", "()Lvt3/b;", "", "imageUrl", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PrepareCheckoutFailureDialogViewModel implements UDSDialogViewModel {
    public static final int $stable = 8;

    @NotNull
    private final DialogButtonStructure buttonStructure;

    @NotNull
    private final PrepareCheckoutFailureReason data;

    @NotNull
    private final List<DialogContent> dialogContent;

    @NotNull
    private final C78332b<Unit> dismissSubject;
    private final String imageUrl;

    @NotNull
    private final C78332b<Pair<Boolean, ClickAnalytics>> retryCheckoutButtonClick;

    public PrepareCheckoutFailureDialogViewModel(@NotNull PrepareCheckoutFailureReason data, @NotNull C78332b<Pair<Boolean, ClickAnalytics>> retryCheckoutButtonClick) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(retryCheckoutButtonClick, "retryCheckoutButtonClick");
        this.data = data;
        this.retryCheckoutButtonClick = retryCheckoutButtonClick;
        this.dialogContent = C41063f.m123530q(new DialogContent(ContentType.TITLE, data.getHeading(), false, 4, null), new DialogContent(ContentType.PLAIN, data.getMessage(), false, 4, null));
        this.buttonStructure = new DialogButtonStructure(DialogButtonOrientation.HORIZONTAL, C41063f.m123530q(new DialogButton(DialogButtonStyle.TERTIARY, data.getRetryButton().getDisplayText(), null, new Function0() { // from class: com.expedia.packages.udp.k2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrepareCheckoutFailureDialogViewModel.buttonStructure$lambda$0(this.f53957d);
            }
        }, 4, null), new DialogButton(DialogButtonStyle.PRIMARY, data.getHomeButton().getDisplayText(), null, new Function0() { // from class: com.expedia.packages.udp.l2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrepareCheckoutFailureDialogViewModel.buttonStructure$lambda$1(this.f53961d);
            }
        }, 4, null)));
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dismissSubject = c78332bM246056c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buttonStructure$lambda$0(PrepareCheckoutFailureDialogViewModel prepareCheckoutFailureDialogViewModel) {
        prepareCheckoutFailureDialogViewModel.retryCheckoutButtonClick.onNext(new Pair<>(Boolean.TRUE, prepareCheckoutFailureDialogViewModel.data.getRetryButton().getClickAnalytics()));
        C78332b<Unit> dismissSubject = prepareCheckoutFailureDialogViewModel.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buttonStructure$lambda$1(PrepareCheckoutFailureDialogViewModel prepareCheckoutFailureDialogViewModel) {
        prepareCheckoutFailureDialogViewModel.retryCheckoutButtonClick.onNext(new Pair<>(Boolean.FALSE, prepareCheckoutFailureDialogViewModel.data.getHomeButton().getClickAnalytics()));
        C78332b<Unit> dismissSubject = prepareCheckoutFailureDialogViewModel.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public DialogButtonStructure getButtonStructure() {
        return this.buttonStructure;
    }

    @NotNull
    public final PrepareCheckoutFailureReason getData() {
        return this.data;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public List<DialogContent> getDialogContent() {
        return this.dialogContent;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public C78332b<Unit> getDismissSubject() {
        return this.dismissSubject;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public void onDialogCancelled() {
        UDSDialogViewModel.DefaultImpls.onDialogCancelled(this);
    }
}
