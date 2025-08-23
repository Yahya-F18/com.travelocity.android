package com.expedia.analytics.dagger;

import android.content.Context;
import com.expedia.analytics.legacy.branch.BranchAnalyticsDataProvider;
import com.expedia.analytics.legacy.branch.BranchEventProvider;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.legacy.branch.BranchProxy;
import com.expedia.analytics.legacy.branch.BranchTrackingProvider;
import com.expedia.analytics.legacy.branch.BranchTrackingProviderImpl;
import com.expedia.analytics.legacy.branch.data.BranchLoggingHelper;
import com.expedia.analytics.legacy.branch.data.BranchLoggingHelperImpl;
import com.expedia.analytics.legacy.branch.data.BranchProxyImpl;
import com.expedia.bookings.androidcommon.utils.BranchNameSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.p085di.AppKey;
import com.expedia.bookings.platformfeatures.p085di.AppKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.C35122c;
import io.branch.referral.util.LinkProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* compiled from: BranchAnalyticsModule.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/analytics/dagger/BranchAnalyticsModule;", "", "<init>", "()V", "Lcom/expedia/analytics/legacy/branch/BranchEventProvider;", "provider", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "providesBranchEventSource", "(Lcom/expedia/analytics/legacy/branch/BranchEventProvider;)Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "Lcom/expedia/analytics/legacy/branch/data/BranchProxyImpl;", "branchProxy", "Lcom/expedia/analytics/legacy/branch/BranchProxy;", "providesBranchProxy", "(Lcom/expedia/analytics/legacy/branch/data/BranchProxyImpl;)Lcom/expedia/analytics/legacy/branch/BranchProxy;", "Lio/branch/indexing/BranchUniversalObject;", "provideBranchUniversalObject", "()Lio/branch/indexing/BranchUniversalObject;", "Landroid/content/Context;", "context", "", Element.JSON_PROPERTY_KEY, "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "duaidProvider", "Lio/branch/referral/c;", "providesBranch", "(Landroid/content/Context;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)Lio/branch/referral/c;", "Lcom/expedia/analytics/legacy/branch/BranchTrackingProviderImpl;", "impl", "Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "providesBranchTrackingProvider", "(Lcom/expedia/analytics/legacy/branch/BranchTrackingProviderImpl;)Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "Lcom/expedia/analytics/legacy/branch/BranchAnalyticsDataProvider;", "Lcom/expedia/bookings/androidcommon/utils/BranchNameSource;", "providesBranchNameSource", "(Lcom/expedia/analytics/legacy/branch/BranchAnalyticsDataProvider;)Lcom/expedia/bookings/androidcommon/utils/BranchNameSource;", "Lio/branch/referral/util/LinkProperties;", "provideLinkProperties", "()Lio/branch/referral/util/LinkProperties;", "Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelperImpl;", "Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;", "provideBranchLogging", "(Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelperImpl;)Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BranchAnalyticsModule {
    @NotNull
    public final BranchLoggingHelper provideBranchLogging(@NotNull BranchLoggingHelperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BranchUniversalObject provideBranchUniversalObject() {
        return new BranchUniversalObject();
    }

    @NotNull
    public final LinkProperties provideLinkProperties() {
        return new LinkProperties();
    }

    @NotNull
    public final C35122c providesBranch(@NotNull Context context, @AppKey(AppKeys.BRANCH) @NotNull String key, @NotNull DeviceUserAgentIdProvider duaidProvider) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        C35122c c35122cM104876L = C35122c.m104876L(context, key);
        c35122cM104876L.m104904C0("guid", duaidProvider.getGuid());
        Intrinsics.checkNotNullExpressionValue(c35122cM104876L, "apply(...)");
        return c35122cM104876L;
    }

    @NotNull
    public final BranchEventSource providesBranchEventSource(@NotNull BranchEventProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }

    @NotNull
    public final BranchNameSource providesBranchNameSource(@NotNull BranchAnalyticsDataProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final BranchProxy providesBranchProxy(@NotNull BranchProxyImpl branchProxy) {
        Intrinsics.checkNotNullParameter(branchProxy, "branchProxy");
        return branchProxy;
    }

    @NotNull
    public final BranchTrackingProvider providesBranchTrackingProvider(@NotNull BranchTrackingProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
