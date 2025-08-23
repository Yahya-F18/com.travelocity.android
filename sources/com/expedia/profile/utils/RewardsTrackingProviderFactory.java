package com.expedia.profile.utils;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.UserDataProvider;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: RewardsTrackingProviderFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;", "", "Ltz2/v;", "tracking", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "privacyTrackingAllowedProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Ltz2/v;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Ltz2/w;", "createRewardsProvider", "()Ltz2/w;", "Ltz2/v;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Companion", "RewardsTrackingProvider", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class RewardsTrackingProviderFactory {
    private static final int FUNNEL_LOCATION = 90;

    @NotNull
    private static final String LINE_OF_BUSINESS = "U";

    @NotNull
    private static final String REWARDS_PAGE_IDENTIFIER = "page.User.Rewards";

    @NotNull
    private final PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC74590v tracking;

    @NotNull
    private final UserState userStateManager;
    public static final int $stable = 8;

    /* compiled from: RewardsTrackingProviderFactory.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/utils/RewardsTrackingProviderFactory$RewardsTrackingProvider;", "Ltz2/w;", "Ltz2/v;", "tracking", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "privacyTrackingAllowedProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Ltz2/v;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "", "setParams", "(Ljava/util/Map;)Ljava/util/Map;", "getTracking", "()Ltz2/v;", "Ltz2/v;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingAllowedProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RewardsTrackingProvider implements InterfaceC74591w {

        @NotNull
        private final PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider;

        @NotNull
        private final TnLEvaluator tnLEvaluator;

        @NotNull
        private final InterfaceC74590v tracking;

        @NotNull
        private final UserState userStateManager;

        public RewardsTrackingProvider(@NotNull InterfaceC74590v tracking, @NotNull UserState userStateManager, @NotNull PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, @NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(tracking, "tracking");
            Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
            Intrinsics.checkNotNullParameter(privacyTrackingAllowedProvider, "privacyTrackingAllowedProvider");
            Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
            this.tracking = tracking;
            this.userStateManager = userStateManager;
            this.privacyTrackingAllowedProvider = privacyTrackingAllowedProvider;
            this.tnLEvaluator = tnLEvaluator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> setParams(Map<String, String> map) {
            Map<String, String> mapM123589B = C41077t.m123589B(map);
            UISPrimeData.PageIdentity pageIdentity = new UISPrimeData.PageIdentity(90, "U", RewardsTrackingProviderFactory.REWARDS_PAGE_IDENTIFIER);
            mapM123589B.put(RewardsTrackingProviderFactoryKt.USER, new C19427e().m53917x(new UserDataProvider(this.userStateManager, this.privacyTrackingAllowedProvider, this.tnLEvaluator).getUserData()));
            mapM123589B.put(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, new C19427e().m53917x(pageIdentity));
            mapM123589B.put(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES);
            return mapM123589B;
        }

        @Override // tz2.InterfaceC74591w
        @NotNull
        public InterfaceC74590v getTracking() {
            return new InterfaceC74590v() { // from class: com.expedia.profile.utils.RewardsTrackingProviderFactory$RewardsTrackingProvider$getTracking$1
                @Override // tz2.InterfaceC74590v
                public void track(Event event, String serverPayload) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.this$0.tracking.track(event, serverPayload);
                }

                @Override // tz2.InterfaceC74590v
                @Deprecated
                public void trackEvent(com.p063eg.clickstream.schema_v5.Event event, String str, String str2) {
                    InterfaceC74590v.a.m234669c(this, event, str, str2);
                }

                @Override // tz2.InterfaceC74590v
                public void trackEvent(String eventName, String linkName, String eventType, Map<String, String> properties) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(properties, "properties");
                    this.this$0.tracking.trackEvent(eventName, linkName, eventType, this.this$0.setParams(properties));
                }
            };
        }
    }

    public RewardsTrackingProviderFactory(@NotNull InterfaceC74590v tracking, @NotNull UserState userStateManager, @NotNull PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(privacyTrackingAllowedProvider, "privacyTrackingAllowedProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tracking = tracking;
        this.userStateManager = userStateManager;
        this.privacyTrackingAllowedProvider = privacyTrackingAllowedProvider;
        this.tnLEvaluator = tnLEvaluator;
    }

    @NotNull
    public final InterfaceC74591w createRewardsProvider() {
        return new RewardsTrackingProvider(this.tracking, this.userStateManager, this.privacyTrackingAllowedProvider, this.tnLEvaluator);
    }
}
