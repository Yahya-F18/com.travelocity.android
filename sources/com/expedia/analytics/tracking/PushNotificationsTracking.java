package com.expedia.analytics.tracking;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushNotificationsTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/tracking/PushNotificationsTracking;", "", "trackClick", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "trackImpression", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PushNotificationsTracking {

    @NotNull
    public static final String ACCEPT = "App.Push.Permission.SystemPrompt.Allow.Click";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DISPLAY = "App.Push.Permission.SystemPrompt.Impression";

    @NotNull
    public static final String REJECT = "App.Push.Permission.SystemPrompt.NoThanks.Click";

    @NotNull
    public static final String SOFT_ACCEPT = "App.Push.Permission.SoftPrompt.Allow.Click";

    @NotNull
    public static final String SOFT_DECLINE = "App.Push.Permission.SoftPrompt.NotNow.Click";

    @NotNull
    public static final String SOFT_DISMISS = "App.Push.Permission.SoftPrompt.Dismiss.Click";

    @NotNull
    public static final String SOFT_DISPLAY = "App.Push.Permission.SoftPrompt.Impression";

    /* compiled from: PushNotificationsTracking.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/analytics/tracking/PushNotificationsTracking$Companion;", "", "<init>", "()V", "DISPLAY", "", "ACCEPT", "REJECT", "SOFT_DISMISS", "SOFT_DISPLAY", "SOFT_DECLINE", "SOFT_ACCEPT", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ACCEPT = "App.Push.Permission.SystemPrompt.Allow.Click";

        @NotNull
        public static final String DISPLAY = "App.Push.Permission.SystemPrompt.Impression";

        @NotNull
        public static final String REJECT = "App.Push.Permission.SystemPrompt.NoThanks.Click";

        @NotNull
        public static final String SOFT_ACCEPT = "App.Push.Permission.SoftPrompt.Allow.Click";

        @NotNull
        public static final String SOFT_DECLINE = "App.Push.Permission.SoftPrompt.NotNow.Click";

        @NotNull
        public static final String SOFT_DISMISS = "App.Push.Permission.SoftPrompt.Dismiss.Click";

        @NotNull
        public static final String SOFT_DISPLAY = "App.Push.Permission.SoftPrompt.Impression";

        private Companion() {
        }
    }

    void trackClick(@NotNull String referrerId);

    void trackImpression(@NotNull String referrerId);
}
