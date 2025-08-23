package com.expedia.android.design.component.dialog.helper;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.android.design.component.dialog.UDSGridDialogViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDialogHelper.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH&J*\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/helper/UDSDialogHelper;", "", "buildDialog", "", "mainContainer", "Landroid/widget/LinearLayout;", "inflater", "Landroid/view/LayoutInflater;", "customView", "Landroid/view/View;", "viewModel", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "buildGridDialog", "Lcom/expedia/android/design/component/dialog/UDSGridDialogViewModel;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSDialogHelper {
    void buildDialog(@NotNull LinearLayout mainContainer, @NotNull LayoutInflater inflater, View customView, @NotNull UDSDialogViewModel viewModel);

    void buildGridDialog(@NotNull LinearLayout mainContainer, @NotNull LayoutInflater inflater, View customView, @NotNull UDSGridDialogViewModel viewModel);
}
