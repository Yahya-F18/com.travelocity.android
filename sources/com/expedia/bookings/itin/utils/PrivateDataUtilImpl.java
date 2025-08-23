package com.expedia.bookings.itin.utils;

import android.content.Context;
import com.expedia.bookings.utils.ClearPrivateDataUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrivateDataUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/PrivateDataUtilImpl;", "Lcom/expedia/bookings/itin/utils/PrivateDataUtil;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "clear", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PrivateDataUtilImpl implements PrivateDataUtil {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public PrivateDataUtilImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.itin.utils.PrivateDataUtil
    public void clear() {
        ClearPrivateDataUtil.clear(this.context);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }
}
