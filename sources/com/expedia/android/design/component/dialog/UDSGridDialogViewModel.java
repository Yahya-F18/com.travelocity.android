package com.expedia.android.design.component.dialog;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: UDSGridDialogViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR&\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;", "", "", "onDialogCancelled", "()V", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "getButtonStructure", "()Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "buttonStructure", "Lvt3/b;", "getDismissSubject", "()Lvt3/b;", "dismissSubject", "", "getImageUrl", "()Ljava/lang/String;", "imageUrl", "", "Lkotlin/Pair;", "Lcom/expedia/android/design/component/dialog/DialogContent;", "getDialogGridContent", "()Ljava/util/List;", "dialogGridContent", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSGridDialogViewModel {
    @NotNull
    DialogButtonStructure getButtonStructure();

    @NotNull
    List<Pair<DialogContent, DialogContent>> getDialogGridContent();

    @NotNull
    C78332b<Unit> getDismissSubject();

    String getImageUrl();

    void onDialogCancelled();

    /* compiled from: UDSGridDialogViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void onDialogCancelled(@NotNull UDSGridDialogViewModel uDSGridDialogViewModel) {
        }
    }
}
