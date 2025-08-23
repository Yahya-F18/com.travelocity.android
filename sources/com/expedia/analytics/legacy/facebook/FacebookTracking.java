package com.expedia.analytics.legacy.facebook;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import yh3.C85472o;

/* compiled from: FacebookTracking.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/analytics/legacy/facebook/FacebookTracking;", "Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;", "Lyh3/o;", "facebookLogger", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "<init>", "(Lyh3/o;Lcom/expedia/bookings/features/FeatureSource;)V", "", "isFacebookTrackingEnabled", "()Z", "isGBVMultiplierEnabled", "", "event", "Landroid/os/Bundle;", "parameters", "", "track", "(Ljava/lang/String;Landroid/os/Bundle;)V", "logEvent", "Ljava/math/BigDecimal;", "purchaseAmount", "Ljava/util/Currency;", "currency", "logPurchase", "(Ljava/math/BigDecimal;Ljava/util/Currency;Landroid/os/Bundle;)V", "Lyh3/o;", "Lcom/expedia/bookings/features/FeatureSource;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class FacebookTracking implements IFacebookTracking {

    @NotNull
    private final C85472o facebookLogger;

    @NotNull
    private final FeatureSource featureSource;

    public FacebookTracking(@NotNull C85472o facebookLogger, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(facebookLogger, "facebookLogger");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.facebookLogger = facebookLogger;
        this.featureSource = featureSource;
    }

    @Override // com.expedia.analytics.legacy.facebook.IFacebookTracking
    public boolean isFacebookTrackingEnabled() {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getFacebookAdTracking());
    }

    @Override // com.expedia.analytics.legacy.facebook.IFacebookTracking
    public boolean isGBVMultiplierEnabled() {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getFacebookGbvMultiplier());
    }

    @Override // com.expedia.analytics.legacy.facebook.IFacebookTracking
    public void logEvent(@NotNull String event, @NotNull Bundle parameters) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (isFacebookTrackingEnabled()) {
            this.facebookLogger.m268570d(event, parameters);
        }
    }

    @Override // com.expedia.analytics.legacy.facebook.IFacebookTracking
    public void logPurchase(@NotNull BigDecimal purchaseAmount, @NotNull Currency currency, @NotNull Bundle parameters) {
        Intrinsics.checkNotNullParameter(purchaseAmount, "purchaseAmount");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (isFacebookTrackingEnabled()) {
            this.facebookLogger.m268571e(purchaseAmount, currency, parameters);
        }
    }

    @Override // com.expedia.analytics.legacy.facebook.IFacebookTracking
    public void track(@NotNull String event, @NotNull Bundle parameters) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (isFacebookTrackingEnabled()) {
            Set<String> setKeySet = parameters.keySet();
            if (setKeySet.size() > 10) {
                Log.m40556e(FacebookEvents.TAG, event + " passing too many parameters, max 10, tried " + setKeySet.size());
            }
            Intrinsics.m123812g(setKeySet);
            Set<String> set = setKeySet;
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (parameters.getString((String) obj) == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Log.m40556e(FacebookEvents.TAG, event + " null values in bundle: " + CollectionsKt.m123302E0(arrayList, ", ", null, null, 0, null, null, 62, null));
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : set) {
                if (parameters.getString(str) == null) {
                    parameters.getInt(str);
                }
            }
            if (!arrayList2.isEmpty()) {
                Log.m40556e(FacebookEvents.TAG, event + " values other than string or integer found: " + CollectionsKt.m123302E0(arrayList2, ", ", null, null, 0, null, null, 62, null));
            }
            for (String str2 : parameters.keySet()) {
                Log.m40552d(FacebookEvents.TAG, " " + str2 + "  : " + parameters.getString(str2));
            }
            logEvent(event, parameters);
        }
    }
}
