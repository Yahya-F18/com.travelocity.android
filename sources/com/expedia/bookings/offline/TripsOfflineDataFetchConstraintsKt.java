package com.expedia.bookings.offline;

import androidx.work.C4898e;
import androidx.work.EnumC4958w;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsOfflineDataFetchConstraints.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0017\u0010\u0001\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/work/e;", "backgroundRefreshConstraints", "Landroidx/work/e;", "getBackgroundRefreshConstraints", "()Landroidx/work/e;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsOfflineDataFetchConstraintsKt {

    @NotNull
    private static final C4898e backgroundRefreshConstraints = new C4898e.a().m23378b(EnumC4958w.CONNECTED).m23379c(true).m23380d(true).m23377a();

    @NotNull
    public static final C4898e getBackgroundRefreshConstraints() {
        return backgroundRefreshConstraints;
    }
}
