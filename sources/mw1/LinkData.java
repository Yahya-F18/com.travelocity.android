package mw1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileInteractionAnalyticEvent;

/* compiled from: HelpFeedback.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmw1/x;", "", "", "linkText", "phoneNumber", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "iconData", "Ltm/o9;", "callAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Ltm/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Ltm/o9;", "()Ltm/o9;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mw1.x, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LinkData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String phoneNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Icon iconData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final UniversalProfileInteractionAnalyticEvent callAnalytics;

    public LinkData(@NotNull String linkText, @NotNull String phoneNumber, @NotNull Icon iconData, UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(iconData, "iconData");
        this.linkText = linkText;
        this.phoneNumber = phoneNumber;
        this.iconData = iconData;
        this.callAnalytics = universalProfileInteractionAnalyticEvent;
    }

    /* renamed from: a, reason: from getter */
    public final UniversalProfileInteractionAnalyticEvent getCallAnalytics() {
        return this.callAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Icon getIconData() {
        return this.iconData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkData)) {
            return false;
        }
        LinkData linkData = (LinkData) other;
        return Intrinsics.m123810e(this.linkText, linkData.linkText) && Intrinsics.m123810e(this.phoneNumber, linkData.phoneNumber) && Intrinsics.m123810e(this.iconData, linkData.iconData) && Intrinsics.m123810e(this.callAnalytics, linkData.callAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((((this.linkText.hashCode() * 31) + this.phoneNumber.hashCode()) * 31) + this.iconData.hashCode()) * 31;
        UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = this.callAnalytics;
        return iHashCode + (universalProfileInteractionAnalyticEvent == null ? 0 : universalProfileInteractionAnalyticEvent.hashCode());
    }

    @NotNull
    public String toString() {
        return "LinkData(linkText=" + this.linkText + ", phoneNumber=" + this.phoneNumber + ", iconData=" + this.iconData + ", callAnalytics=" + this.callAnalytics + ")";
    }
}
