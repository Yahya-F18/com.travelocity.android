package com.expedia.bookings.tnl;

import com.expedia.bookings.androidcommon.abacus.AbacusAndFeatureConfigDownloader;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.util.ForceBucketPreferencesHelper;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.ForceBucketAndAbovDeepLink;
import com.expedia.bookings.deeplink.ForceBucketDeepLink;
import com.expedia.bookings.shaketoreport.FeatureEnabledController;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.gson.JsonIOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceBucketingDeeplinkHandler.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0017\u0010\u0019\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0011H\u0002J!\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/tnl/ForceBucketingDeeplinkHandler;", "", "experimentOverridesCacher", "Lcom/expedia/bookings/tnl/ExperimentOverridesCacher;", "tnLSdkAdapter", "Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "forceBucketPreferencesHelper", "Lcom/expedia/bookings/androidcommon/util/ForceBucketPreferencesHelper;", "abacusAndFeatureConfigDownloader", "Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;", "db", "Lcom/expedia/bookings/androidcommon/data/Db;", "featureEnabledController", "Lcom/expedia/bookings/shaketoreport/FeatureEnabledController;", "<init>", "(Lcom/expedia/bookings/tnl/ExperimentOverridesCacher;Lcom/expedia/bookings/tnl/TnLSdkAdapter;Lcom/expedia/bookings/androidcommon/util/ForceBucketPreferencesHelper;Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;Lcom/expedia/bookings/androidcommon/data/Db;Lcom/expedia/bookings/shaketoreport/FeatureEnabledController;)V", "handle", "", "deepLink", "Lcom/expedia/bookings/deeplink/ForceBucketDeepLink;", "Lcom/expedia/bookings/deeplink/ForceBucketAndAbovDeepLink;", "setOverride", Element.JSON_PROPERTY_KEY, "", "value", "removeOverride", "(Ljava/lang/Integer;)V", "clearOverrides", "isMagicOverride", "", "(Ljava/lang/Integer;Ljava/lang/Integer;)Z", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ForceBucketingDeeplinkHandler {

    @NotNull
    private final AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloader;

    @NotNull
    private final C10185Db db;

    @NotNull
    private final ExperimentOverridesCacher experimentOverridesCacher;

    @NotNull
    private final FeatureEnabledController featureEnabledController;

    @NotNull
    private final ForceBucketPreferencesHelper forceBucketPreferencesHelper;

    @NotNull
    private final TnLSdkAdapter tnLSdkAdapter;

    public ForceBucketingDeeplinkHandler(@NotNull ExperimentOverridesCacher experimentOverridesCacher, @NotNull TnLSdkAdapter tnLSdkAdapter, @NotNull ForceBucketPreferencesHelper forceBucketPreferencesHelper, @NotNull AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloader, @NotNull C10185Db db4, @NotNull FeatureEnabledController featureEnabledController) {
        Intrinsics.checkNotNullParameter(experimentOverridesCacher, "experimentOverridesCacher");
        Intrinsics.checkNotNullParameter(tnLSdkAdapter, "tnLSdkAdapter");
        Intrinsics.checkNotNullParameter(forceBucketPreferencesHelper, "forceBucketPreferencesHelper");
        Intrinsics.checkNotNullParameter(abacusAndFeatureConfigDownloader, "abacusAndFeatureConfigDownloader");
        Intrinsics.checkNotNullParameter(db4, "db");
        Intrinsics.checkNotNullParameter(featureEnabledController, "featureEnabledController");
        this.experimentOverridesCacher = experimentOverridesCacher;
        this.tnLSdkAdapter = tnLSdkAdapter;
        this.forceBucketPreferencesHelper = forceBucketPreferencesHelper;
        this.abacusAndFeatureConfigDownloader = abacusAndFeatureConfigDownloader;
        this.db = db4;
        this.featureEnabledController = featureEnabledController;
    }

    private final void clearOverrides() throws NoSuchFieldException, JsonIOException, SecurityException {
        this.forceBucketPreferencesHelper.setUserForceBucketed(false);
        this.abacusAndFeatureConfigDownloader.downloadTestBucketingWithLongTimeoutToResetDebugSettings();
        this.experimentOverridesCacher.clearAllOverrides();
        this.tnLSdkAdapter.updateOverrides();
    }

    private final boolean isMagicOverride(Integer key, Integer value) {
        return CollectionsKt.m123339k0(C41081x.m123634j(-4, -3, -2), key) && value != null && value.intValue() == -1;
    }

    private final void removeOverride(Integer key) throws NoSuchFieldException, JsonIOException, SecurityException {
        this.experimentOverridesCacher.removeOverride(String.valueOf(key));
        this.tnLSdkAdapter.updateOverrides();
    }

    private final void setOverride(int key, int value) throws NoSuchFieldException, JsonIOException, SecurityException {
        if (key == ((int) TnLMVTValue.SHAKE_TO_REPORT.getExperimentId()) && value == 1) {
            this.featureEnabledController.enableShakeToReportFromDeeplink();
        }
        this.forceBucketPreferencesHelper.setUserForceBucketed(true);
        this.forceBucketPreferencesHelper.saveForceBucketedTestKeyValue(key, value);
        this.db.getAbacusResponse().forceUpdateABTest(key, value);
        this.experimentOverridesCacher.setOverride(String.valueOf(key), String.valueOf(value));
        this.tnLSdkAdapter.updateOverrides();
    }

    public final void handle(@NotNull ForceBucketDeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        String key = deepLink.getKey();
        Integer intOrNull = key != null ? StringsKt.toIntOrNull(key) : null;
        String value = deepLink.getValue();
        Integer intOrNull2 = value != null ? StringsKt.toIntOrNull(value) : null;
        if (intOrNull != null && intOrNull.intValue() == 0) {
            clearOverrides();
            return;
        }
        if (intOrNull != null) {
            if (isMagicOverride(intOrNull, intOrNull2) && intOrNull2 != null) {
                setOverride(intOrNull.intValue(), intOrNull2.intValue());
                return;
            }
            if (intOrNull2 != null && intOrNull2.intValue() == -1) {
                removeOverride(intOrNull);
            } else if (intOrNull2 != null) {
                setOverride(intOrNull.intValue(), intOrNull2.intValue());
            }
        }
    }

    public final void handle(@NotNull ForceBucketAndAbovDeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        String forceBucket = deepLink.getForceBucket();
        List listSplit$default = forceBucket != null ? StringsKt.split$default(forceBucket, new String[]{":"}, false, 0, 6, null) : null;
        if (listSplit$default != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((String) it.next(), new String[]{"|"}, false, 0, 6, null);
                Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default2.get(0));
                Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default2.get(1));
                if (intOrNull != null && intOrNull.intValue() == 0) {
                    clearOverrides();
                } else if (intOrNull != null && intOrNull2 != null && intOrNull2.intValue() == -1) {
                    removeOverride(intOrNull);
                } else if (intOrNull != null && intOrNull2 != null) {
                    setOverride(intOrNull.intValue(), intOrNull2.intValue());
                }
            }
        }
    }
}
