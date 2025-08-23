package com.expedia.account.util;

import android.content.DialogInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleDialogBuilder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J/\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/account/util/SimpleDialogBuilder;", "", "showSimpleDialog", "", "titleResId", "", "messageResId", "buttonLabelResId", "buttonClickListener", "Landroid/content/DialogInterface$OnClickListener;", "showDialogWithItemList", "title", "", "items", "", "itemClickListener", "(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface SimpleDialogBuilder {

    /* compiled from: SimpleDialogBuilder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void showSimpleDialog$default(SimpleDialogBuilder simpleDialogBuilder, int i14, int i15, int i16, DialogInterface.OnClickListener onClickListener, int i17, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSimpleDialog");
            }
            if ((i17 & 8) != 0) {
                onClickListener = null;
            }
            simpleDialogBuilder.showSimpleDialog(i14, i15, i16, onClickListener);
        }
    }

    void showDialogWithItemList(@NotNull CharSequence title, @NotNull CharSequence[] items, DialogInterface.OnClickListener itemClickListener);

    void showSimpleDialog(int titleResId, int messageResId, int buttonLabelResId, DialogInterface.OnClickListener buttonClickListener);
}
