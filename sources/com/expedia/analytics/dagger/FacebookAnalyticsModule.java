package com.expedia.analytics.dagger;

import android.content.Context;
import com.expedia.analytics.legacy.facebook.FacebookTracking;
import com.expedia.analytics.legacy.facebook.IFacebookTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yh3.C85472o;

/* compiled from: FacebookAnalyticsModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/analytics/dagger/FacebookAnalyticsModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lyh3/o;", "provideAppEventsLogger", "(Landroid/content/Context;)Lyh3/o;", "Lcom/expedia/analytics/legacy/facebook/FacebookTracking;", "impl", "Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;", "provideFacebookTracking", "(Lcom/expedia/analytics/legacy/facebook/FacebookTracking;)Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FacebookAnalyticsModule {
    @NotNull
    public final C85472o provideAppEventsLogger(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C85472o.INSTANCE.m268578g(context);
    }

    @NotNull
    public final IFacebookTracking provideFacebookTracking(@NotNull FacebookTracking impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
