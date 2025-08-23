package com.expedia.profile.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileDashboardQuery;
import tm.UniversalProfileDashboard;

/* compiled from: ProfileDashboardParser.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/dashboard/ProfileDashboardParserImpl;", "Lcom/expedia/profile/dashboard/ProfileDashboardParser;", "<init>", "()V", "Lrm/d$c;", "data", "", "parse", "(Lrm/d$c;)Ljava/lang/Boolean;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileDashboardParserImpl implements ProfileDashboardParser {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public Boolean parse(@NotNull UniversalProfileDashboardQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        UniversalProfileDashboard universalProfileDashboard = data.getUniversalProfile().getDashboard().getUniversalProfileDashboard();
        return Boolean.valueOf(Intrinsics.m123810e(universalProfileDashboard != null ? universalProfileDashboard.getAccountUpgradeStatus() : null, "UPGRADED"));
    }
}
