package fu2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEventRecommendationData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\u001d\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006&"}, m122960d2 = {"Lfu2/b0;", "", "", "imageUrl", PillElement.JSON_PROPERTY_LABEL, "", "secondaries", "Lke/l;", "impressionAnalytics", "actionAnalytics", "accessibilityString", "Lfu2/a;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lke/l;Lke/l;Ljava/lang/String;Lfu2/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "g", "()Ljava/util/List;", "Lke/l;", "e", "()Lke/l;", "Lfu2/a;", "()Lfu2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fu2.b0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsEventRecommendationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String imageUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics actionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibilityString;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    public TripsEventRecommendationData(String str, @NotNull String label, List<String> list, @NotNull ClientSideAnalytics impressionAnalytics, @NotNull ClientSideAnalytics actionAnalytics, String str2, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(actionAnalytics, "actionAnalytics");
        Intrinsics.checkNotNullParameter(action, "action");
        this.imageUrl = str;
        this.label = label;
        this.secondaries = list;
        this.impressionAnalytics = impressionAnalytics;
        this.actionAnalytics = actionAnalytics;
        this.accessibilityString = str2;
        this.action = action;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityString() {
        return this.accessibilityString;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getActionAnalytics() {
        return this.actionAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEventRecommendationData)) {
            return false;
        }
        TripsEventRecommendationData tripsEventRecommendationData = (TripsEventRecommendationData) other;
        return Intrinsics.m123810e(this.imageUrl, tripsEventRecommendationData.imageUrl) && Intrinsics.m123810e(this.label, tripsEventRecommendationData.label) && Intrinsics.m123810e(this.secondaries, tripsEventRecommendationData.secondaries) && Intrinsics.m123810e(this.impressionAnalytics, tripsEventRecommendationData.impressionAnalytics) && Intrinsics.m123810e(this.actionAnalytics, tripsEventRecommendationData.actionAnalytics) && Intrinsics.m123810e(this.accessibilityString, tripsEventRecommendationData.accessibilityString) && Intrinsics.m123810e(this.action, tripsEventRecommendationData.action);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: g */
    public final List<String> m83448g() {
        return this.secondaries;
    }

    public int hashCode() {
        String str = this.imageUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.label.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.actionAnalytics.hashCode()) * 31;
        String str2 = this.accessibilityString;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsEventRecommendationData(imageUrl=" + this.imageUrl + ", label=" + this.label + ", secondaries=" + this.secondaries + ", impressionAnalytics=" + this.impressionAnalytics + ", actionAnalytics=" + this.actionAnalytics + ", accessibilityString=" + this.accessibilityString + ", action=" + this.action + ")";
    }
}
