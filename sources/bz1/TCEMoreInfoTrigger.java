package bz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lbz1/b0;", "", "", "analytics", "actionAnalytics", "title", "content", "closeText", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getActionAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "getAccessibility", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.b0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCEMoreInfoTrigger {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closeText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    public TCEMoreInfoTrigger(@NotNull String analytics, @NotNull String actionAnalytics, @NotNull String title, @NotNull String content, @NotNull String closeText, @NotNull String accessibility) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(actionAnalytics, "actionAnalytics");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(closeText, "closeText");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.analytics = analytics;
        this.actionAnalytics = actionAnalytics;
        this.title = title;
        this.content = content;
        this.closeText = closeText;
        this.accessibility = accessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCloseText() {
        return this.closeText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCEMoreInfoTrigger)) {
            return false;
        }
        TCEMoreInfoTrigger tCEMoreInfoTrigger = (TCEMoreInfoTrigger) other;
        return Intrinsics.m123810e(this.analytics, tCEMoreInfoTrigger.analytics) && Intrinsics.m123810e(this.actionAnalytics, tCEMoreInfoTrigger.actionAnalytics) && Intrinsics.m123810e(this.title, tCEMoreInfoTrigger.title) && Intrinsics.m123810e(this.content, tCEMoreInfoTrigger.content) && Intrinsics.m123810e(this.closeText, tCEMoreInfoTrigger.closeText) && Intrinsics.m123810e(this.accessibility, tCEMoreInfoTrigger.accessibility);
    }

    public int hashCode() {
        return (((((((((this.analytics.hashCode() * 31) + this.actionAnalytics.hashCode()) * 31) + this.title.hashCode()) * 31) + this.content.hashCode()) * 31) + this.closeText.hashCode()) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "TCEMoreInfoTrigger(analytics=" + this.analytics + ", actionAnalytics=" + this.actionAnalytics + ", title=" + this.title + ", content=" + this.content + ", closeText=" + this.closeText + ", accessibility=" + this.accessibility + ")";
    }
}
