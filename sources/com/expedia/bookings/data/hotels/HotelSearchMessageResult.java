package com.expedia.bookings.data.hotels;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.p92;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSearchMessageResult.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0094\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b-\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b0\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b1\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b2\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b3\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b4\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b5\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b6\u0010\u0015¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelSearchMessageResult;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "title", "subTitle", "Lmd0/p92;", "type", "primaryButtonText", "secondaryButtonText", "markId", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "primaryLink", "primaryAction", "secondaryAction", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lmd0/p92;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lmd0/p92;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lmd0/p92;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/hotels/HotelSearchMessageResult;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getIndex", "Ljava/lang/String;", "getTitle", "getSubTitle", "Lmd0/p92;", "getType", "getPrimaryButtonText", "getSecondaryButtonText", "getMarkId", "getIconId", "getPrimaryLink", "getPrimaryAction", "getSecondaryAction", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelSearchMessageResult {
    private final String iconId;
    private final Integer index;
    private final String markId;
    private final String primaryAction;
    private final String primaryButtonText;
    private final String primaryLink;
    private final String secondaryAction;
    private final String secondaryButtonText;
    private final String subTitle;
    private final String title;
    private final p92 type;

    public HotelSearchMessageResult(Integer num, String str, String str2, p92 p92Var, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.index = num;
        this.title = str;
        this.subTitle = str2;
        this.type = p92Var;
        this.primaryButtonText = str3;
        this.secondaryButtonText = str4;
        this.markId = str5;
        this.iconId = str6;
        this.primaryLink = str7;
        this.primaryAction = str8;
        this.secondaryAction = str9;
    }

    public static /* synthetic */ HotelSearchMessageResult copy$default(HotelSearchMessageResult hotelSearchMessageResult, Integer num, String str, String str2, p92 p92Var, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = hotelSearchMessageResult.index;
        }
        if ((i14 & 2) != 0) {
            str = hotelSearchMessageResult.title;
        }
        if ((i14 & 4) != 0) {
            str2 = hotelSearchMessageResult.subTitle;
        }
        if ((i14 & 8) != 0) {
            p92Var = hotelSearchMessageResult.type;
        }
        if ((i14 & 16) != 0) {
            str3 = hotelSearchMessageResult.primaryButtonText;
        }
        if ((i14 & 32) != 0) {
            str4 = hotelSearchMessageResult.secondaryButtonText;
        }
        if ((i14 & 64) != 0) {
            str5 = hotelSearchMessageResult.markId;
        }
        if ((i14 & 128) != 0) {
            str6 = hotelSearchMessageResult.iconId;
        }
        if ((i14 & 256) != 0) {
            str7 = hotelSearchMessageResult.primaryLink;
        }
        if ((i14 & 512) != 0) {
            str8 = hotelSearchMessageResult.primaryAction;
        }
        if ((i14 & 1024) != 0) {
            str9 = hotelSearchMessageResult.secondaryAction;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str4;
        String str15 = str5;
        String str16 = str3;
        String str17 = str2;
        return hotelSearchMessageResult.copy(num, str, str17, p92Var, str16, str14, str15, str12, str13, str10, str11);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* renamed from: component10, reason: from getter */
    public final String getPrimaryAction() {
        return this.primaryAction;
    }

    /* renamed from: component11, reason: from getter */
    public final String getSecondaryAction() {
        return this.secondaryAction;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final p92 getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* renamed from: component7, reason: from getter */
    public final String getMarkId() {
        return this.markId;
    }

    /* renamed from: component8, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* renamed from: component9, reason: from getter */
    public final String getPrimaryLink() {
        return this.primaryLink;
    }

    @NotNull
    public final HotelSearchMessageResult copy(Integer index, String title, String subTitle, p92 type, String primaryButtonText, String secondaryButtonText, String markId, String iconId, String primaryLink, String primaryAction, String secondaryAction) {
        return new HotelSearchMessageResult(index, title, subTitle, type, primaryButtonText, secondaryButtonText, markId, iconId, primaryLink, primaryAction, secondaryAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelSearchMessageResult)) {
            return false;
        }
        HotelSearchMessageResult hotelSearchMessageResult = (HotelSearchMessageResult) other;
        return Intrinsics.m123810e(this.index, hotelSearchMessageResult.index) && Intrinsics.m123810e(this.title, hotelSearchMessageResult.title) && Intrinsics.m123810e(this.subTitle, hotelSearchMessageResult.subTitle) && this.type == hotelSearchMessageResult.type && Intrinsics.m123810e(this.primaryButtonText, hotelSearchMessageResult.primaryButtonText) && Intrinsics.m123810e(this.secondaryButtonText, hotelSearchMessageResult.secondaryButtonText) && Intrinsics.m123810e(this.markId, hotelSearchMessageResult.markId) && Intrinsics.m123810e(this.iconId, hotelSearchMessageResult.iconId) && Intrinsics.m123810e(this.primaryLink, hotelSearchMessageResult.primaryLink) && Intrinsics.m123810e(this.primaryAction, hotelSearchMessageResult.primaryAction) && Intrinsics.m123810e(this.secondaryAction, hotelSearchMessageResult.secondaryAction);
    }

    public final String getIconId() {
        return this.iconId;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getMarkId() {
        return this.markId;
    }

    public final String getPrimaryAction() {
        return this.primaryAction;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getPrimaryLink() {
        return this.primaryLink;
    }

    public final String getSecondaryAction() {
        return this.secondaryAction;
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final p92 getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.index;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        p92 p92Var = this.type;
        int iHashCode4 = (iHashCode3 + (p92Var == null ? 0 : p92Var.hashCode())) * 31;
        String str3 = this.primaryButtonText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondaryButtonText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.markId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.iconId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.primaryLink;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.primaryAction;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.secondaryAction;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HotelSearchMessageResult(index=" + this.index + ", title=" + this.title + ", subTitle=" + this.subTitle + ", type=" + this.type + ", primaryButtonText=" + this.primaryButtonText + ", secondaryButtonText=" + this.secondaryButtonText + ", markId=" + this.markId + ", iconId=" + this.iconId + ", primaryLink=" + this.primaryLink + ", primaryAction=" + this.primaryAction + ", secondaryAction=" + this.secondaryAction + ")";
    }

    public /* synthetic */ HotelSearchMessageResult(Integer num, String str, String str2, p92 p92Var, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, str2, p92Var, str3, str4, (i14 & 64) != 0 ? null : str5, (i14 & 128) != 0 ? null : str6, (i14 & 256) != 0 ? null : str7, (i14 & 512) != 0 ? null : str8, (i14 & 1024) != 0 ? null : str9);
    }
}
