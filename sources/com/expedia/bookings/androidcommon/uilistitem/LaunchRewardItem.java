package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchRewardItem.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fB)\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\rB-\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J^\u0010%\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/LaunchRewardItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "backgroundImage", "", "brandIcon", "brandTextIcon", "title", "", "subTitle", "rewardsInfoURL", "id", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(IIILjava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getBackgroundImage", "()I", "getBrandIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBrandTextIcon", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getRewardsInfoURL", "getId", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/LaunchRewardItem;", "equals", "", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LaunchRewardItem implements StorefrontItem {
    public static final int $stable = 0;
    private final int backgroundImage;

    @NotNull
    private final BlockViewType blockViewType;
    private final Integer brandIcon;
    private final Integer brandTextIcon;

    @NotNull
    private final String id;
    private final String rewardsInfoURL;
    private final String subTitle;
    private final String title;

    public LaunchRewardItem(int i14, Integer num, Integer num2, String str, String str2, String str3, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.backgroundImage = i14;
        this.brandIcon = num;
        this.brandTextIcon = num2;
        this.title = str;
        this.subTitle = str2;
        this.rewardsInfoURL = str3;
        this.id = id4;
        this.blockViewType = BlockViewType.LAUNCH_REWARD;
    }

    public static /* synthetic */ LaunchRewardItem copy$default(LaunchRewardItem launchRewardItem, int i14, Integer num, Integer num2, String str, String str2, String str3, String str4, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = launchRewardItem.backgroundImage;
        }
        if ((i15 & 2) != 0) {
            num = launchRewardItem.brandIcon;
        }
        if ((i15 & 4) != 0) {
            num2 = launchRewardItem.brandTextIcon;
        }
        if ((i15 & 8) != 0) {
            str = launchRewardItem.title;
        }
        if ((i15 & 16) != 0) {
            str2 = launchRewardItem.subTitle;
        }
        if ((i15 & 32) != 0) {
            str3 = launchRewardItem.rewardsInfoURL;
        }
        if ((i15 & 64) != 0) {
            str4 = launchRewardItem.id;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        Integer num3 = num2;
        return launchRewardItem.copy(i14, num, num3, str, str7, str5, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBackgroundImage() {
        return this.backgroundImage;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getBrandIcon() {
        return this.brandIcon;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getBrandTextIcon() {
        return this.brandTextIcon;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRewardsInfoURL() {
        return this.rewardsInfoURL;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final LaunchRewardItem copy(int backgroundImage, Integer brandIcon, Integer brandTextIcon, String title, String subTitle, String rewardsInfoURL, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new LaunchRewardItem(backgroundImage, brandIcon, brandTextIcon, title, subTitle, rewardsInfoURL, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchRewardItem)) {
            return false;
        }
        LaunchRewardItem launchRewardItem = (LaunchRewardItem) other;
        return this.backgroundImage == launchRewardItem.backgroundImage && Intrinsics.m123810e(this.brandIcon, launchRewardItem.brandIcon) && Intrinsics.m123810e(this.brandTextIcon, launchRewardItem.brandTextIcon) && Intrinsics.m123810e(this.title, launchRewardItem.title) && Intrinsics.m123810e(this.subTitle, launchRewardItem.subTitle) && Intrinsics.m123810e(this.rewardsInfoURL, launchRewardItem.rewardsInfoURL) && Intrinsics.m123810e(this.id, launchRewardItem.id);
    }

    public final int getBackgroundImage() {
        return this.backgroundImage;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final Integer getBrandIcon() {
        return this.brandIcon;
    }

    public final Integer getBrandTextIcon() {
        return this.brandTextIcon;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final String getRewardsInfoURL() {
        return this.rewardsInfoURL;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.backgroundImage) * 31;
        Integer num = this.brandIcon;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.brandTextIcon;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rewardsInfoURL;
        return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "LaunchRewardItem(backgroundImage=" + this.backgroundImage + ", brandIcon=" + this.brandIcon + ", brandTextIcon=" + this.brandTextIcon + ", title=" + this.title + ", subTitle=" + this.subTitle + ", rewardsInfoURL=" + this.rewardsInfoURL + ", id=" + this.id + ")";
    }

    public /* synthetic */ LaunchRewardItem(int i14, Integer num, Integer num2, String str, String str2, String str3, String str4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : num, (i15 & 4) != 0 ? null : num2, (i15 & 8) != 0 ? null : str, (i15 & 16) != 0 ? null : str2, (i15 & 32) != 0 ? null : str3, (i15 & 64) != 0 ? UIListItemIds.REWARD_CARD : str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LaunchRewardItem(int i14, int i15, int i16, @NotNull String rewardsInfoURL) {
        this(i14, Integer.valueOf(i15), Integer.valueOf(i16), null, null, rewardsInfoURL, null, 64, null);
        Intrinsics.checkNotNullParameter(rewardsInfoURL, "rewardsInfoURL");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LaunchRewardItem(String str, String str2, int i14, @NotNull String rewardsInfoURL) {
        this(i14, null, null, str, str2, rewardsInfoURL, null, 64, null);
        Intrinsics.checkNotNullParameter(rewardsInfoURL, "rewardsInfoURL");
    }
}
