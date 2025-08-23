package com.expedia.bookings.androidcommon.utils;

import android.view.View;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessibilityDelegateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AccessibilityDelegateProvider;", "", "<init>", "()V", "editTextDelegate", "Landroid/view/View$AccessibilityDelegate;", "editText", "Landroid/widget/EditText;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityDelegateProvider {
    public static final int $stable = 0;

    @NotNull
    public static final AccessibilityDelegateProvider INSTANCE = new AccessibilityDelegateProvider();

    private AccessibilityDelegateProvider() {
    }

    @NotNull
    public final View.AccessibilityDelegate editTextDelegate(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        return new EditTextAccessibilityDelegate(editText);
    }
}
