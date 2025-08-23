package com.expedia.packages.data;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrepareCheckoutData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bHÆ\u0003JG\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/packages/data/PrepareCheckoutData;", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "", "failureReason", "Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "tripId", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "<init>", "(Ljava/lang/String;Lcom/expedia/packages/data/PrepareCheckoutFailureReason;Ljava/lang/String;Ljava/util/Map;)V", "getCheckoutUrl", "()Ljava/lang/String;", "getFailureReason", "()Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "getTripId", "getExtensions", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PrepareCheckoutData {
    public static final int $stable = 8;
    private final String checkoutUrl;
    private final Map<String, Object> extensions;
    private final PrepareCheckoutFailureReason failureReason;
    private final String tripId;

    public PrepareCheckoutData(String str, PrepareCheckoutFailureReason prepareCheckoutFailureReason, String str2, Map<String, ? extends Object> map) {
        this.checkoutUrl = str;
        this.failureReason = prepareCheckoutFailureReason;
        this.tripId = str2;
        this.extensions = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrepareCheckoutData copy$default(PrepareCheckoutData prepareCheckoutData, String str, PrepareCheckoutFailureReason prepareCheckoutFailureReason, String str2, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = prepareCheckoutData.checkoutUrl;
        }
        if ((i14 & 2) != 0) {
            prepareCheckoutFailureReason = prepareCheckoutData.failureReason;
        }
        if ((i14 & 4) != 0) {
            str2 = prepareCheckoutData.tripId;
        }
        if ((i14 & 8) != 0) {
            map = prepareCheckoutData.extensions;
        }
        return prepareCheckoutData.copy(str, prepareCheckoutFailureReason, str2, map);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final PrepareCheckoutFailureReason getFailureReason() {
        return this.failureReason;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public final Map<String, Object> component4() {
        return this.extensions;
    }

    @NotNull
    public final PrepareCheckoutData copy(String checkoutUrl, PrepareCheckoutFailureReason failureReason, String tripId, Map<String, ? extends Object> extensions) {
        return new PrepareCheckoutData(checkoutUrl, failureReason, tripId, extensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareCheckoutData)) {
            return false;
        }
        PrepareCheckoutData prepareCheckoutData = (PrepareCheckoutData) other;
        return Intrinsics.m123810e(this.checkoutUrl, prepareCheckoutData.checkoutUrl) && Intrinsics.m123810e(this.failureReason, prepareCheckoutData.failureReason) && Intrinsics.m123810e(this.tripId, prepareCheckoutData.tripId) && Intrinsics.m123810e(this.extensions, prepareCheckoutData.extensions);
    }

    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    public final Map<String, Object> getExtensions() {
        return this.extensions;
    }

    public final PrepareCheckoutFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        String str = this.checkoutUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PrepareCheckoutFailureReason prepareCheckoutFailureReason = this.failureReason;
        int iHashCode2 = (iHashCode + (prepareCheckoutFailureReason == null ? 0 : prepareCheckoutFailureReason.hashCode())) * 31;
        String str2 = this.tripId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.extensions;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PrepareCheckoutData(checkoutUrl=" + this.checkoutUrl + ", failureReason=" + this.failureReason + ", tripId=" + this.tripId + ", extensions=" + this.extensions + ")";
    }
}
