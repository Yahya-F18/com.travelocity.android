package com.expedia.bookings.androidcommon.loading;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoadingOverlayWidget.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0014¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/loading/LoadingOverlayWidget;", "Lcom/expedia/bookings/androidcommon/loading/BaseLoadingOverlayWidget;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onFinishInflate", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LoadingOverlayWidget extends BaseLoadingOverlayWidget {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingOverlayWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int statusBarHeight = C10637Ui.getStatusBarHeight(getContext());
        getOverlayTitleContainer().getLayoutParams().height += statusBarHeight;
        getOverlayTitleContainer().setPadding(0, statusBarHeight, 0, 0);
    }
}
