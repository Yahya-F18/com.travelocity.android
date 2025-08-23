package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u008c\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Reward;", "", "totalPoints", "", "totalPointsText", "basePoints", "basePointsText", "bonusPoints", "", "Lcom/expedia/bookings/itin/tripstore/data/PointsDetails;", "completeLogoUrl", "viewStatementURL", "programName", "scalableLogoUrl", "totalOneKeyCash", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "getTotalPoints", "()Ljava/lang/String;", "getTotalPointsText", "getBasePoints", "getBasePointsText", "getBonusPoints", "()Ljava/util/List;", "getCompleteLogoUrl", "getViewStatementURL", "getProgramName", "getScalableLogoUrl", "getTotalOneKeyCash", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)Lcom/expedia/bookings/itin/tripstore/data/Reward;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Reward {
    private final String basePoints;
    private final String basePointsText;
    private final List<PointsDetails> bonusPoints;
    private final String completeLogoUrl;
    private final String programName;
    private final String scalableLogoUrl;
    private final Float totalOneKeyCash;
    private final String totalPoints;
    private final String totalPointsText;
    private final String viewStatementURL;

    public Reward(String str, String str2, String str3, String str4, List<PointsDetails> list, String str5, String str6, String str7, String str8, Float f14) {
        this.totalPoints = str;
        this.totalPointsText = str2;
        this.basePoints = str3;
        this.basePointsText = str4;
        this.bonusPoints = list;
        this.completeLogoUrl = str5;
        this.viewStatementURL = str6;
        this.programName = str7;
        this.scalableLogoUrl = str8;
        this.totalOneKeyCash = f14;
    }

    public static /* synthetic */ Reward copy$default(Reward reward, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, Float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = reward.totalPoints;
        }
        if ((i14 & 2) != 0) {
            str2 = reward.totalPointsText;
        }
        if ((i14 & 4) != 0) {
            str3 = reward.basePoints;
        }
        if ((i14 & 8) != 0) {
            str4 = reward.basePointsText;
        }
        if ((i14 & 16) != 0) {
            list = reward.bonusPoints;
        }
        if ((i14 & 32) != 0) {
            str5 = reward.completeLogoUrl;
        }
        if ((i14 & 64) != 0) {
            str6 = reward.viewStatementURL;
        }
        if ((i14 & 128) != 0) {
            str7 = reward.programName;
        }
        if ((i14 & 256) != 0) {
            str8 = reward.scalableLogoUrl;
        }
        if ((i14 & 512) != 0) {
            f14 = reward.totalOneKeyCash;
        }
        String str9 = str8;
        Float f15 = f14;
        String str10 = str6;
        String str11 = str7;
        List list2 = list;
        String str12 = str5;
        return reward.copy(str, str2, str3, str4, list2, str12, str10, str11, str9, f15);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTotalPoints() {
        return this.totalPoints;
    }

    /* renamed from: component10, reason: from getter */
    public final Float getTotalOneKeyCash() {
        return this.totalOneKeyCash;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTotalPointsText() {
        return this.totalPointsText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBasePoints() {
        return this.basePoints;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBasePointsText() {
        return this.basePointsText;
    }

    public final List<PointsDetails> component5() {
        return this.bonusPoints;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCompleteLogoUrl() {
        return this.completeLogoUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final String getViewStatementURL() {
        return this.viewStatementURL;
    }

    /* renamed from: component8, reason: from getter */
    public final String getProgramName() {
        return this.programName;
    }

    /* renamed from: component9, reason: from getter */
    public final String getScalableLogoUrl() {
        return this.scalableLogoUrl;
    }

    @NotNull
    public final Reward copy(String totalPoints, String totalPointsText, String basePoints, String basePointsText, List<PointsDetails> bonusPoints, String completeLogoUrl, String viewStatementURL, String programName, String scalableLogoUrl, Float totalOneKeyCash) {
        return new Reward(totalPoints, totalPointsText, basePoints, basePointsText, bonusPoints, completeLogoUrl, viewStatementURL, programName, scalableLogoUrl, totalOneKeyCash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reward)) {
            return false;
        }
        Reward reward = (Reward) other;
        return Intrinsics.m123810e(this.totalPoints, reward.totalPoints) && Intrinsics.m123810e(this.totalPointsText, reward.totalPointsText) && Intrinsics.m123810e(this.basePoints, reward.basePoints) && Intrinsics.m123810e(this.basePointsText, reward.basePointsText) && Intrinsics.m123810e(this.bonusPoints, reward.bonusPoints) && Intrinsics.m123810e(this.completeLogoUrl, reward.completeLogoUrl) && Intrinsics.m123810e(this.viewStatementURL, reward.viewStatementURL) && Intrinsics.m123810e(this.programName, reward.programName) && Intrinsics.m123810e(this.scalableLogoUrl, reward.scalableLogoUrl) && Intrinsics.m123810e(this.totalOneKeyCash, reward.totalOneKeyCash);
    }

    public final String getBasePoints() {
        return this.basePoints;
    }

    public final String getBasePointsText() {
        return this.basePointsText;
    }

    public final List<PointsDetails> getBonusPoints() {
        return this.bonusPoints;
    }

    public final String getCompleteLogoUrl() {
        return this.completeLogoUrl;
    }

    public final String getProgramName() {
        return this.programName;
    }

    public final String getScalableLogoUrl() {
        return this.scalableLogoUrl;
    }

    public final Float getTotalOneKeyCash() {
        return this.totalOneKeyCash;
    }

    public final String getTotalPoints() {
        return this.totalPoints;
    }

    public final String getTotalPointsText() {
        return this.totalPointsText;
    }

    public final String getViewStatementURL() {
        return this.viewStatementURL;
    }

    public int hashCode() {
        String str = this.totalPoints;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.totalPointsText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.basePoints;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.basePointsText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<PointsDetails> list = this.bonusPoints;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.completeLogoUrl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.viewStatementURL;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.programName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.scalableLogoUrl;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f14 = this.totalOneKeyCash;
        return iHashCode9 + (f14 != null ? f14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Reward(totalPoints=" + this.totalPoints + ", totalPointsText=" + this.totalPointsText + ", basePoints=" + this.basePoints + ", basePointsText=" + this.basePointsText + ", bonusPoints=" + this.bonusPoints + ", completeLogoUrl=" + this.completeLogoUrl + ", viewStatementURL=" + this.viewStatementURL + ", programName=" + this.programName + ", scalableLogoUrl=" + this.scalableLogoUrl + ", totalOneKeyCash=" + this.totalOneKeyCash + ")";
    }
}
