package com.expedia.p125lx.infosite.reviews.widget.data;

import com.expedia.bookings.data.hotels.DialogButton;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityNewReviewRatingInfo.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0084\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0013R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b/\u0010\u0013R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u00103R$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00100\u001a\u0004\b4\u0010\u001a\"\u0004\b5\u00103R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b6\u0010\u0013R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b7\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b8\u0010\u001a¨\u00069"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/widget/data/ActivityNewReviewRatingInfo;", "", "", "activityId", "formattedScore", "disclaimerContent", "", "Lcom/expedia/bookings/data/hotels/DialogButton;", "reviewDisclaimerButtonList", "verifiedReviewsLabel", "Lke/l;", "infoIconDialogOpenAnalytics", "infoIconCloseDialogAnalytics", "infoIconContDesc", "seeAllReviewsLabel", "reviewsTapAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lke/l;Lke/l;Ljava/lang/String;Ljava/lang/String;Lke/l;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()Lke/l;", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lke/l;Lke/l;Ljava/lang/String;Ljava/lang/String;Lke/l;)Lcom/expedia/lx/infosite/reviews/widget/data/ActivityNewReviewRatingInfo;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActivityId", "getFormattedScore", "getDisclaimerContent", "Ljava/util/List;", "getReviewDisclaimerButtonList", "getVerifiedReviewsLabel", "Lke/l;", "getInfoIconDialogOpenAnalytics", "setInfoIconDialogOpenAnalytics", "(Lke/l;)V", "getInfoIconCloseDialogAnalytics", "setInfoIconCloseDialogAnalytics", "getInfoIconContDesc", "getSeeAllReviewsLabel", "getReviewsTapAnalytics", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ActivityNewReviewRatingInfo {
    public static final int $stable = 8;

    @NotNull
    private final String activityId;

    @NotNull
    private final String disclaimerContent;

    @NotNull
    private final String formattedScore;
    private ClientSideAnalytics infoIconCloseDialogAnalytics;

    @NotNull
    private final String infoIconContDesc;
    private ClientSideAnalytics infoIconDialogOpenAnalytics;
    private final List<DialogButton> reviewDisclaimerButtonList;
    private final ClientSideAnalytics reviewsTapAnalytics;
    private final String seeAllReviewsLabel;

    @NotNull
    private final String verifiedReviewsLabel;

    public ActivityNewReviewRatingInfo(@NotNull String activityId, @NotNull String formattedScore, @NotNull String disclaimerContent, List<DialogButton> list, @NotNull String verifiedReviewsLabel, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, @NotNull String infoIconContDesc, String str, ClientSideAnalytics clientSideAnalytics3) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(formattedScore, "formattedScore");
        Intrinsics.checkNotNullParameter(disclaimerContent, "disclaimerContent");
        Intrinsics.checkNotNullParameter(verifiedReviewsLabel, "verifiedReviewsLabel");
        Intrinsics.checkNotNullParameter(infoIconContDesc, "infoIconContDesc");
        this.activityId = activityId;
        this.formattedScore = formattedScore;
        this.disclaimerContent = disclaimerContent;
        this.reviewDisclaimerButtonList = list;
        this.verifiedReviewsLabel = verifiedReviewsLabel;
        this.infoIconDialogOpenAnalytics = clientSideAnalytics;
        this.infoIconCloseDialogAnalytics = clientSideAnalytics2;
        this.infoIconContDesc = infoIconContDesc;
        this.seeAllReviewsLabel = str;
        this.reviewsTapAnalytics = clientSideAnalytics3;
    }

    public static /* synthetic */ ActivityNewReviewRatingInfo copy$default(ActivityNewReviewRatingInfo activityNewReviewRatingInfo, String str, String str2, String str3, List list, String str4, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, String str5, String str6, ClientSideAnalytics clientSideAnalytics3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = activityNewReviewRatingInfo.activityId;
        }
        if ((i14 & 2) != 0) {
            str2 = activityNewReviewRatingInfo.formattedScore;
        }
        if ((i14 & 4) != 0) {
            str3 = activityNewReviewRatingInfo.disclaimerContent;
        }
        if ((i14 & 8) != 0) {
            list = activityNewReviewRatingInfo.reviewDisclaimerButtonList;
        }
        if ((i14 & 16) != 0) {
            str4 = activityNewReviewRatingInfo.verifiedReviewsLabel;
        }
        if ((i14 & 32) != 0) {
            clientSideAnalytics = activityNewReviewRatingInfo.infoIconDialogOpenAnalytics;
        }
        if ((i14 & 64) != 0) {
            clientSideAnalytics2 = activityNewReviewRatingInfo.infoIconCloseDialogAnalytics;
        }
        if ((i14 & 128) != 0) {
            str5 = activityNewReviewRatingInfo.infoIconContDesc;
        }
        if ((i14 & 256) != 0) {
            str6 = activityNewReviewRatingInfo.seeAllReviewsLabel;
        }
        if ((i14 & 512) != 0) {
            clientSideAnalytics3 = activityNewReviewRatingInfo.reviewsTapAnalytics;
        }
        String str7 = str6;
        ClientSideAnalytics clientSideAnalytics4 = clientSideAnalytics3;
        ClientSideAnalytics clientSideAnalytics5 = clientSideAnalytics2;
        String str8 = str5;
        String str9 = str4;
        ClientSideAnalytics clientSideAnalytics6 = clientSideAnalytics;
        return activityNewReviewRatingInfo.copy(str, str2, str3, list, str9, clientSideAnalytics6, clientSideAnalytics5, str8, str7, clientSideAnalytics4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: component10, reason: from getter */
    public final ClientSideAnalytics getReviewsTapAnalytics() {
        return this.reviewsTapAnalytics;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFormattedScore() {
        return this.formattedScore;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDisclaimerContent() {
        return this.disclaimerContent;
    }

    public final List<DialogButton> component4() {
        return this.reviewDisclaimerButtonList;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getVerifiedReviewsLabel() {
        return this.verifiedReviewsLabel;
    }

    /* renamed from: component6, reason: from getter */
    public final ClientSideAnalytics getInfoIconDialogOpenAnalytics() {
        return this.infoIconDialogOpenAnalytics;
    }

    /* renamed from: component7, reason: from getter */
    public final ClientSideAnalytics getInfoIconCloseDialogAnalytics() {
        return this.infoIconCloseDialogAnalytics;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getInfoIconContDesc() {
        return this.infoIconContDesc;
    }

    /* renamed from: component9, reason: from getter */
    public final String getSeeAllReviewsLabel() {
        return this.seeAllReviewsLabel;
    }

    @NotNull
    public final ActivityNewReviewRatingInfo copy(@NotNull String activityId, @NotNull String formattedScore, @NotNull String disclaimerContent, List<DialogButton> reviewDisclaimerButtonList, @NotNull String verifiedReviewsLabel, ClientSideAnalytics infoIconDialogOpenAnalytics, ClientSideAnalytics infoIconCloseDialogAnalytics, @NotNull String infoIconContDesc, String seeAllReviewsLabel, ClientSideAnalytics reviewsTapAnalytics) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(formattedScore, "formattedScore");
        Intrinsics.checkNotNullParameter(disclaimerContent, "disclaimerContent");
        Intrinsics.checkNotNullParameter(verifiedReviewsLabel, "verifiedReviewsLabel");
        Intrinsics.checkNotNullParameter(infoIconContDesc, "infoIconContDesc");
        return new ActivityNewReviewRatingInfo(activityId, formattedScore, disclaimerContent, reviewDisclaimerButtonList, verifiedReviewsLabel, infoIconDialogOpenAnalytics, infoIconCloseDialogAnalytics, infoIconContDesc, seeAllReviewsLabel, reviewsTapAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityNewReviewRatingInfo)) {
            return false;
        }
        ActivityNewReviewRatingInfo activityNewReviewRatingInfo = (ActivityNewReviewRatingInfo) other;
        return Intrinsics.m123810e(this.activityId, activityNewReviewRatingInfo.activityId) && Intrinsics.m123810e(this.formattedScore, activityNewReviewRatingInfo.formattedScore) && Intrinsics.m123810e(this.disclaimerContent, activityNewReviewRatingInfo.disclaimerContent) && Intrinsics.m123810e(this.reviewDisclaimerButtonList, activityNewReviewRatingInfo.reviewDisclaimerButtonList) && Intrinsics.m123810e(this.verifiedReviewsLabel, activityNewReviewRatingInfo.verifiedReviewsLabel) && Intrinsics.m123810e(this.infoIconDialogOpenAnalytics, activityNewReviewRatingInfo.infoIconDialogOpenAnalytics) && Intrinsics.m123810e(this.infoIconCloseDialogAnalytics, activityNewReviewRatingInfo.infoIconCloseDialogAnalytics) && Intrinsics.m123810e(this.infoIconContDesc, activityNewReviewRatingInfo.infoIconContDesc) && Intrinsics.m123810e(this.seeAllReviewsLabel, activityNewReviewRatingInfo.seeAllReviewsLabel) && Intrinsics.m123810e(this.reviewsTapAnalytics, activityNewReviewRatingInfo.reviewsTapAnalytics);
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    public final String getDisclaimerContent() {
        return this.disclaimerContent;
    }

    @NotNull
    public final String getFormattedScore() {
        return this.formattedScore;
    }

    public final ClientSideAnalytics getInfoIconCloseDialogAnalytics() {
        return this.infoIconCloseDialogAnalytics;
    }

    @NotNull
    public final String getInfoIconContDesc() {
        return this.infoIconContDesc;
    }

    public final ClientSideAnalytics getInfoIconDialogOpenAnalytics() {
        return this.infoIconDialogOpenAnalytics;
    }

    public final List<DialogButton> getReviewDisclaimerButtonList() {
        return this.reviewDisclaimerButtonList;
    }

    public final ClientSideAnalytics getReviewsTapAnalytics() {
        return this.reviewsTapAnalytics;
    }

    public final String getSeeAllReviewsLabel() {
        return this.seeAllReviewsLabel;
    }

    @NotNull
    public final String getVerifiedReviewsLabel() {
        return this.verifiedReviewsLabel;
    }

    public int hashCode() {
        int iHashCode = ((((this.activityId.hashCode() * 31) + this.formattedScore.hashCode()) * 31) + this.disclaimerContent.hashCode()) * 31;
        List<DialogButton> list = this.reviewDisclaimerButtonList;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.verifiedReviewsLabel.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.infoIconDialogOpenAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.infoIconCloseDialogAnalytics;
        int iHashCode4 = (((iHashCode3 + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31) + this.infoIconContDesc.hashCode()) * 31;
        String str = this.seeAllReviewsLabel;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics3 = this.reviewsTapAnalytics;
        return iHashCode5 + (clientSideAnalytics3 != null ? clientSideAnalytics3.hashCode() : 0);
    }

    public final void setInfoIconCloseDialogAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.infoIconCloseDialogAnalytics = clientSideAnalytics;
    }

    public final void setInfoIconDialogOpenAnalytics(ClientSideAnalytics clientSideAnalytics) {
        this.infoIconDialogOpenAnalytics = clientSideAnalytics;
    }

    @NotNull
    public String toString() {
        return "ActivityNewReviewRatingInfo(activityId=" + this.activityId + ", formattedScore=" + this.formattedScore + ", disclaimerContent=" + this.disclaimerContent + ", reviewDisclaimerButtonList=" + this.reviewDisclaimerButtonList + ", verifiedReviewsLabel=" + this.verifiedReviewsLabel + ", infoIconDialogOpenAnalytics=" + this.infoIconDialogOpenAnalytics + ", infoIconCloseDialogAnalytics=" + this.infoIconCloseDialogAnalytics + ", infoIconContDesc=" + this.infoIconContDesc + ", seeAllReviewsLabel=" + this.seeAllReviewsLabel + ", reviewsTapAnalytics=" + this.reviewsTapAnalytics + ")";
    }

    public /* synthetic */ ActivityNewReviewRatingInfo(String str, String str2, String str3, List list, String str4, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, String str5, String str6, ClientSideAnalytics clientSideAnalytics3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? null : list, str4, (i14 & 32) != 0 ? null : clientSideAnalytics, (i14 & 64) != 0 ? null : clientSideAnalytics2, str5, str6, (i14 & 512) != 0 ? null : clientSideAnalytics3);
    }
}
