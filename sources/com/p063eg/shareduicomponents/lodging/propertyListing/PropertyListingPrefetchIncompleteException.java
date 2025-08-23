package com.p063eg.shareduicomponents.lodging.propertyListing;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyListingPrefetchIncompleteException.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0011\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B;\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0012\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListingPrefetchIncompleteException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "appName", Constants.APP_VERSION_COOKIE, CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, Key.METADATA, "", "caused", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "g", "h", "Ljava/lang/Throwable;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Throwable;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final class PropertyListingPrefetchIncompleteException extends Exception {

    /* renamed from: d, reason: from kotlin metadata */
    public final String appName;

    /* renamed from: e, reason: from kotlin metadata */
    public final String appVersion;

    /* renamed from: f, reason: from kotlin metadata */
    public final String duaid;

    /* renamed from: g, reason: from kotlin metadata */
    public final String metadata;

    /* renamed from: h, reason: from kotlin metadata */
    public final Throwable caused;

    public PropertyListingPrefetchIncompleteException(String str, String str2, String str3, String str4, Throwable th4) {
        super("Prefetch issue: only three results were loaded instead of expected amount.");
        this.appName = str;
        this.appVersion = str2;
        this.duaid = str3;
        this.metadata = str4;
        this.caused = th4;
    }

    /* renamed from: a, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: b, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: c, reason: from getter */
    public final Throwable getCaused() {
        return this.caused;
    }

    /* renamed from: d, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    /* renamed from: e, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        String str = this.appName;
        String str2 = this.appVersion;
        String str3 = this.duaid;
        Throwable th4 = this.caused;
        return "PropertyListingPrefetchIncompleteException(appName=" + str + ", appVersion=" + str2 + ", duaid=" + str3 + ", caused=" + (th4 != null ? th4.getMessage() : null) + ", metadata=" + this.metadata + ")";
    }
}
