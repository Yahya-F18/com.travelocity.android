package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGResourceFinder.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/EGResourceFinder;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getDrawableResId", "", "id", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGResourceFinder implements ResourceFinder {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public EGResourceFinder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.ResourceFinder
    public Integer getDrawableResId(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        int iMax = Math.max(this.context.getResources().getIdentifier(id4, CarConstants.KEY_DRAWABLE, this.context.getPackageName()), this.context.getResources().getIdentifier("icon__" + id4, CarConstants.KEY_DRAWABLE, this.context.getPackageName()));
        if (iMax == 0) {
            return null;
        }
        return Integer.valueOf(iMax);
    }
}
