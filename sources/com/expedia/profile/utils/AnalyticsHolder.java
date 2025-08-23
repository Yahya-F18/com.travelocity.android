package com.expedia.profile.utils;

import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsHolder.kt */
@ActivityScope
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0007J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/profile/utils/AnalyticsHolder;", "", "<init>", "()V", "analytics", "", "", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "addAnalytics", "", Element.JSON_PROPERTY_KEY, "value", "getAnalytics", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AnalyticsHolder {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, SDUIAnalytics> analytics = new HashMap();

    public final void addAnalytics(@NotNull String key, @NotNull SDUIAnalytics value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.analytics.put(key, value);
    }

    @NotNull
    public final Collection<SDUIAnalytics> getAnalytics() {
        return this.analytics.values();
    }
}
