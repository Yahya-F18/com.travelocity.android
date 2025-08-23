package com.expedia.util;

import android.content.Context;
import android.text.format.DateFormat;
import com.expedia.bookings.utils.DateFormatSource;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateFormatProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/util/DateFormatProvider;", "Lcom/expedia/bookings/utils/DateFormatSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getDeviceTimeFormat", "", "is24HourFormat", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DateFormatProvider implements DateFormatSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public DateFormatProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.utils.DateFormatSource
    @NotNull
    public String getDeviceTimeFormat() {
        return LocaleBasedDateFormatUtils.getDeviceTimeFormat(this.context);
    }

    @Override // com.expedia.bookings.utils.DateFormatSource
    public boolean is24HourFormat() {
        return DateFormat.is24HourFormat(this.context);
    }
}
