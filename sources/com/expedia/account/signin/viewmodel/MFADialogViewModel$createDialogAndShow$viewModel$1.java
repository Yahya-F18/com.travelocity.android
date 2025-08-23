package com.expedia.account.signin.viewmodel;

import com.expedia.android.design.component.dialog.ContentType;
import com.expedia.android.design.component.dialog.DialogButton;
import com.expedia.android.design.component.dialog.DialogButtonOrientation;
import com.expedia.android.design.component.dialog.DialogButtonStructure;
import com.expedia.android.design.component.dialog.DialogButtonStyle;
import com.expedia.android.design.component.dialog.DialogContent;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.bookings.androidcommon.C10001R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import vt3.C78332b;

/* compiled from: MFADialogViewModel.kt */
@Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/account/signin/viewmodel/MFADialogViewModel$createDialogAndShow$viewModel$1", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "", "Lcom/expedia/android/design/component/dialog/DialogContent;", "dialogContent", "Ljava/util/List;", "getDialogContent", "()Ljava/util/List;", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "buttonStructure", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "getButtonStructure", "()Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "Lvt3/b;", "", "dismissSubject", "Lvt3/b;", "getDismissSubject", "()Lvt3/b;", "", "imageUrl", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MFADialogViewModel$createDialogAndShow$viewModel$1 implements UDSDialogViewModel {
    private final DialogButtonStructure buttonStructure;
    private final List<DialogContent> dialogContent;
    private final C78332b<Unit> dismissSubject;
    private final String imageUrl;

    public MFADialogViewModel$createDialogAndShow$viewModel$1(String str, MFADialogViewModel mFADialogViewModel, final Function0<Unit> function0) {
        this.dialogContent = C41062e.m123518e(new DialogContent(ContentType.PLAIN, str, false, 4, null));
        this.buttonStructure = new DialogButtonStructure(DialogButtonOrientation.VERTICAL, C41062e.m123518e(new DialogButton(DialogButtonStyle.PRIMARY, mFADialogViewModel.stringSource.fetch(C10001R.string.button_text_ok), null, new Function0() { // from class: com.expedia.account.signin.viewmodel.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MFADialogViewModel$createDialogAndShow$viewModel$1.buttonStructure$lambda$0(this.f46637d, function0);
            }
        }, 4, null)));
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dismissSubject = c78332bM246056c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buttonStructure$lambda$0(MFADialogViewModel$createDialogAndShow$viewModel$1 mFADialogViewModel$createDialogAndShow$viewModel$1, Function0 function0) {
        C78332b<Unit> dismissSubject = mFADialogViewModel$createDialogAndShow$viewModel$1.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        function0.invoke();
        return unit;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public DialogButtonStructure getButtonStructure() {
        return this.buttonStructure;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public List<DialogContent> getDialogContent() {
        return this.dialogContent;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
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
