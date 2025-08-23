package com.expedia.bookings.launch;

import android.content.Context;
import androidx.core.app.C3743m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationBuilderProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/launch/NotificationBuilderProvider;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "Landroidx/core/app/m$e;", "provide", "(Landroid/content/Context;Ljava/lang/String;)Landroidx/core/app/m$e;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationBuilderProvider {
    public static final int $stable = 0;

    @NotNull
    public final C3743m.e provide(@NotNull Context context, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new C3743m.e(context, id4);
    }
}
