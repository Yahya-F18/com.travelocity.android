package com.expedia.android.design.component.datepicker;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorExtensions.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a?\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\f¨\u0006\r"}, m122960d2 = {"getDateDisplayText", "", "S", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "context", "Landroid/content/Context;", "customDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "date", "", "placeHolder", "", "(Lcom/expedia/android/design/component/datepicker/DateSelector;Landroid/content/Context;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/CharSequence;", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DateSelectorExtensionsKt {
    @NotNull
    public static final <S> CharSequence getDateDisplayText(@NotNull DateSelector<S> dateSelector, @NotNull Context context, CustomDateTitleProvider customDateTitleProvider, Long l14, @NotNull String placeHolder) {
        Intrinsics.checkNotNullParameter(dateSelector, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        return (customDateTitleProvider == null || !customDateTitleProvider.shouldUseCustomDateTitle(l14)) ? DateStrings.INSTANCE.getHeaderDateDisplayText(context, l14, placeHolder) : customDateTitleProvider.customDateTitle(context, l14);
    }
}
