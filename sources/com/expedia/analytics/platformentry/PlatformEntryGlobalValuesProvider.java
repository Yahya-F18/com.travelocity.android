package com.expedia.analytics.platformentry;

import android.content.SharedPreferences;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformEntryGlobalValuesProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/PlatformEntryGlobalValuesProvider;", "", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "getPreferences", "()Landroid/content/SharedPreferences;", Element.JSON_PROPERTY_KEY, "", "isFirstAppOpen", "", "()Z", "isColdStart", "setAppOpened", "", "isBringToFocusEvent", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PlatformEntryGlobalValuesProvider {
    private boolean isColdStart;

    @NotNull
    private final String key;

    @NotNull
    private final SharedPreferences preferences;

    public PlatformEntryGlobalValuesProvider(@NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.preferences = preferences;
        this.key = "isFirstAppOpen";
        this.isColdStart = true;
    }

    @NotNull
    public final SharedPreferences getPreferences() {
        return this.preferences;
    }

    public final boolean isBringToFocusEvent() {
        return !this.isColdStart;
    }

    public final boolean isFirstAppOpen() {
        return this.preferences.getBoolean(this.key, true);
    }

    public final void setAppOpened() {
        if (isFirstAppOpen()) {
            this.preferences.edit().putBoolean(this.key, false).apply();
        }
        this.isColdStart = false;
    }
}
