package com.expedia.account.util;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ol3.C57927b;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidSimpleDialogBuilder.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J/\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/account/util/AndroidSimpleDialogBuilder;", "Lcom/expedia/account/util/SimpleDialogBuilder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "showSimpleDialog", "", "titleResId", "", "messageResId", "buttonLabelResId", "buttonClickListener", "Landroid/content/DialogInterface$OnClickListener;", "showDialogWithItemList", "title", "", "items", "", "itemClickListener", "(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AndroidSimpleDialogBuilder implements SimpleDialogBuilder {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public AndroidSimpleDialogBuilder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.account.util.SimpleDialogBuilder
    public void showDialogWithItemList(@NotNull CharSequence title, @NotNull CharSequence[] items, DialogInterface.OnClickListener itemClickListener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        Context context = this.context;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        new C57927b(this.context).setTitle(title).setItems(items, itemClickListener).create().show();
    }

    @Override // com.expedia.account.util.SimpleDialogBuilder
    public void showSimpleDialog(int titleResId, int messageResId, int buttonLabelResId, DialogInterface.OnClickListener buttonClickListener) {
        Context context = this.context;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        new C57927b(this.context).setTitle(titleResId).setMessage(messageResId).setPositiveButton(buttonLabelResId, buttonClickListener).create().show();
    }
}
