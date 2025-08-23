package com.expedia.android.design.component.datepicker;

import android.content.Context;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomDateTitleProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "Ljava/io/Serializable;", "shouldUseCustomDateTitle", "", "date", "", "(Ljava/lang/Long;)Z", "customDateTitle", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/Long;)Ljava/lang/CharSequence;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CustomDateTitleProvider extends Serializable {
    @NotNull
    CharSequence customDateTitle(@NotNull Context context, Long date);

    boolean shouldUseCustomDateTitle(Long date);
}
