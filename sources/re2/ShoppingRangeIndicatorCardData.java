package re2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rf3.Milestone;
import rf3.Segment;
import sy.ShoppingRangeIndicatorCardDisclaimerFragment;

/* compiled from: ShoppingRangeIndicatorCardData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b!\u0010\u0011R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001f\u0010\u0011¨\u0006%"}, m122960d2 = {"Lre2/a;", "", "", "Lrf3/m;", "rangeIndicatorSegments", "Lrf3/i;", "rangeIndicatorMilestones", "", "disclaimerMessage", "Lsy/gx$b;", "disclaimerClickAnalytics", "disclaimerModalHeader", "disclaimerModalParagraphs", "disclaimerModalBottomButtonLabel", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lsy/gx$b;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "g", "()Ljava/util/List;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lsy/gx$b;", "()Lsy/gx$b;", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ShoppingRangeIndicatorCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Segment> rangeIndicatorSegments;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Milestone> rangeIndicatorMilestones;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String disclaimerMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ShoppingRangeIndicatorCardDisclaimerFragment.ClientSideAnalytics disclaimerClickAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String disclaimerModalHeader;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> disclaimerModalParagraphs;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String disclaimerModalBottomButtonLabel;

    public ShoppingRangeIndicatorCardData(@NotNull List<Segment> rangeIndicatorSegments, @NotNull List<Milestone> rangeIndicatorMilestones, String str, ShoppingRangeIndicatorCardDisclaimerFragment.ClientSideAnalytics clientSideAnalytics, String str2, List<String> list, String str3) {
        Intrinsics.checkNotNullParameter(rangeIndicatorSegments, "rangeIndicatorSegments");
        Intrinsics.checkNotNullParameter(rangeIndicatorMilestones, "rangeIndicatorMilestones");
        this.rangeIndicatorSegments = rangeIndicatorSegments;
        this.rangeIndicatorMilestones = rangeIndicatorMilestones;
        this.disclaimerMessage = str;
        this.disclaimerClickAnalytics = clientSideAnalytics;
        this.disclaimerModalHeader = str2;
        this.disclaimerModalParagraphs = list;
        this.disclaimerModalBottomButtonLabel = str3;
    }

    /* renamed from: a, reason: from getter */
    public final ShoppingRangeIndicatorCardDisclaimerFragment.ClientSideAnalytics getDisclaimerClickAnalytics() {
        return this.disclaimerClickAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getDisclaimerMessage() {
        return this.disclaimerMessage;
    }

    /* renamed from: c, reason: from getter */
    public final String getDisclaimerModalBottomButtonLabel() {
        return this.disclaimerModalBottomButtonLabel;
    }

    /* renamed from: d, reason: from getter */
    public final String getDisclaimerModalHeader() {
        return this.disclaimerModalHeader;
    }

    /* renamed from: e */
    public final List<String> m204324e() {
        return this.disclaimerModalParagraphs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingRangeIndicatorCardData)) {
            return false;
        }
        ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData = (ShoppingRangeIndicatorCardData) other;
        return Intrinsics.m123810e(this.rangeIndicatorSegments, shoppingRangeIndicatorCardData.rangeIndicatorSegments) && Intrinsics.m123810e(this.rangeIndicatorMilestones, shoppingRangeIndicatorCardData.rangeIndicatorMilestones) && Intrinsics.m123810e(this.disclaimerMessage, shoppingRangeIndicatorCardData.disclaimerMessage) && Intrinsics.m123810e(this.disclaimerClickAnalytics, shoppingRangeIndicatorCardData.disclaimerClickAnalytics) && Intrinsics.m123810e(this.disclaimerModalHeader, shoppingRangeIndicatorCardData.disclaimerModalHeader) && Intrinsics.m123810e(this.disclaimerModalParagraphs, shoppingRangeIndicatorCardData.disclaimerModalParagraphs) && Intrinsics.m123810e(this.disclaimerModalBottomButtonLabel, shoppingRangeIndicatorCardData.disclaimerModalBottomButtonLabel);
    }

    @NotNull
    /* renamed from: f */
    public final List<Milestone> m204325f() {
        return this.rangeIndicatorMilestones;
    }

    @NotNull
    /* renamed from: g */
    public final List<Segment> m204326g() {
        return this.rangeIndicatorSegments;
    }

    public int hashCode() {
        int iHashCode = ((this.rangeIndicatorSegments.hashCode() * 31) + this.rangeIndicatorMilestones.hashCode()) * 31;
        String str = this.disclaimerMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ShoppingRangeIndicatorCardDisclaimerFragment.ClientSideAnalytics clientSideAnalytics = this.disclaimerClickAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        String str2 = this.disclaimerModalHeader;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.disclaimerModalParagraphs;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.disclaimerModalBottomButtonLabel;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingRangeIndicatorCardData(rangeIndicatorSegments=" + this.rangeIndicatorSegments + ", rangeIndicatorMilestones=" + this.rangeIndicatorMilestones + ", disclaimerMessage=" + this.disclaimerMessage + ", disclaimerClickAnalytics=" + this.disclaimerClickAnalytics + ", disclaimerModalHeader=" + this.disclaimerModalHeader + ", disclaimerModalParagraphs=" + this.disclaimerModalParagraphs + ", disclaimerModalBottomButtonLabel=" + this.disclaimerModalBottomButtonLabel + ")";
    }
}
