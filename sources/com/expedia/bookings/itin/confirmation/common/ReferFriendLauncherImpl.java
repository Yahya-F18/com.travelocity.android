package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.utils.navigation.ReferFriendLauncher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferFriendLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ReferFriendLauncherImpl;", "Lcom/expedia/bookings/utils/navigation/ReferFriendLauncher;", "<init>", "()V", "goToReferFriendActivity", "", "context", "Landroid/content/Context;", "packageName", "", "pageLocation", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ReferFriendLauncherImpl implements ReferFriendLauncher {
    public static final int $stable = 0;

    @NotNull
    public static final String RAF_PAGE_LOCATION = "RAF_PAGE_LOCATION";

    @Override // com.expedia.bookings.utils.navigation.ReferFriendLauncher
    public void goToReferFriendActivity(@NotNull Context context, @NotNull String packageName, String pageLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intent intent = new Intent();
        intent.setClassName(context, packageName);
        intent.putExtra("RAF_PAGE_LOCATION", pageLocation);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
