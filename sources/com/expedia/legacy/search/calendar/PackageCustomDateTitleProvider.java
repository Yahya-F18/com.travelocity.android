package com.expedia.legacy.search.calendar;

import android.content.Context;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageCustomDateTitleProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/legacy/search/calendar/PackageCustomDateTitleProvider;", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "<init>", "()V", "shouldUseCustomDateTitle", "", "date", "", "(Ljava/lang/Long;)Z", "customDateTitle", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/Long;)Ljava/lang/CharSequence;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageCustomDateTitleProvider implements CustomDateTitleProvider {
    public static final int $stable = 0;

    @Override // com.expedia.android.design.component.datepicker.CustomDateTitleProvider
    @NotNull
    public CharSequence customDateTitle(@NotNull Context context, Long date) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // com.expedia.android.design.component.datepicker.CustomDateTitleProvider
    public boolean shouldUseCustomDateTitle(Long date) {
        return false;
    }
}
