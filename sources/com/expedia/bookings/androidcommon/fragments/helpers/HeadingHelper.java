package com.expedia.bookings.androidcommon.fragments.helpers;

import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46023c1;

/* compiled from: HeadingHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/fragments/helpers/HeadingHelper;", "", "<init>", "()V", "setHeadingAndAccessibility", "", "title", "", "textView", "Landroid/widget/TextView;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HeadingHelper {
    public static final int $stable = 0;

    @NotNull
    public static final HeadingHelper INSTANCE = new HeadingHelper();

    private HeadingHelper() {
    }

    public final void setHeadingAndAccessibility(String title, @NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (title == null) {
            textView.setVisibility(8);
        } else {
            C46023c1.m145023o0(textView, true);
            textView.setText(title);
        }
    }
}
