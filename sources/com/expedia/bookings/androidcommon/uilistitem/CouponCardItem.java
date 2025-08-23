package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rr1.AbstractC65899b;

/* compiled from: CouponCardItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011Jt\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b0\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b1\u0010\u0018R\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b2\u0010\u0011R\u001a\u00104\u001a\u0002038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "body", "linkText", "primaryLinkText", "secondaryLinkText", "Lrr1/b;", "graphic", "Lcom/expedia/bookings/androidcommon/action/AppAction;", "action", "primaryLinkAction", "secondaryLinkAction", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrr1/b;Lcom/expedia/bookings/androidcommon/action/AppAction;Lcom/expedia/bookings/androidcommon/action/AppAction;Lcom/expedia/bookings/androidcommon/action/AppAction;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lrr1/b;", "component6", "()Lcom/expedia/bookings/androidcommon/action/AppAction;", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrr1/b;Lcom/expedia/bookings/androidcommon/action/AppAction;Lcom/expedia/bookings/androidcommon/action/AppAction;Lcom/expedia/bookings/androidcommon/action/AppAction;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBody", "getLinkText", "getPrimaryLinkText", "getSecondaryLinkText", "Lrr1/b;", "getGraphic", "Lcom/expedia/bookings/androidcommon/action/AppAction;", "getAction", "getPrimaryLinkAction", "getSecondaryLinkAction", "getId", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CouponCardItem implements StorefrontItem {
    public static final int $stable = 0;
    private final AppAction action;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String body;

    @NotNull
    private final AbstractC65899b graphic;

    @NotNull
    private final String id;

    @NotNull
    private final String linkText;
    private final AppAction primaryLinkAction;
    private final String primaryLinkText;
    private final AppAction secondaryLinkAction;
    private final String secondaryLinkText;

    public CouponCardItem(@NotNull String body, @NotNull String linkText, String str, String str2, @NotNull AbstractC65899b graphic, AppAction appAction, AppAction appAction2, AppAction appAction3, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.body = body;
        this.linkText = linkText;
        this.primaryLinkText = str;
        this.secondaryLinkText = str2;
        this.graphic = graphic;
        this.action = appAction;
        this.primaryLinkAction = appAction2;
        this.secondaryLinkAction = appAction3;
        this.id = id4;
        this.blockViewType = BlockViewType.COUPON_CREDITS_CARD;
    }

    public static /* synthetic */ CouponCardItem copy$default(CouponCardItem couponCardItem, String str, String str2, String str3, String str4, AbstractC65899b abstractC65899b, AppAction appAction, AppAction appAction2, AppAction appAction3, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = couponCardItem.body;
        }
        if ((i14 & 2) != 0) {
            str2 = couponCardItem.linkText;
        }
        if ((i14 & 4) != 0) {
            str3 = couponCardItem.primaryLinkText;
        }
        if ((i14 & 8) != 0) {
            str4 = couponCardItem.secondaryLinkText;
        }
        if ((i14 & 16) != 0) {
            abstractC65899b = couponCardItem.graphic;
        }
        if ((i14 & 32) != 0) {
            appAction = couponCardItem.action;
        }
        if ((i14 & 64) != 0) {
            appAction2 = couponCardItem.primaryLinkAction;
        }
        if ((i14 & 128) != 0) {
            appAction3 = couponCardItem.secondaryLinkAction;
        }
        if ((i14 & 256) != 0) {
            str5 = couponCardItem.id;
        }
        AppAction appAction4 = appAction3;
        String str6 = str5;
        AppAction appAction5 = appAction;
        AppAction appAction6 = appAction2;
        AbstractC65899b abstractC65899b2 = abstractC65899b;
        String str7 = str3;
        return couponCardItem.copy(str, str2, str7, str4, abstractC65899b2, appAction5, appAction6, appAction4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPrimaryLinkText() {
        return this.primaryLinkText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSecondaryLinkText() {
        return this.secondaryLinkText;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final AbstractC65899b getGraphic() {
        return this.graphic;
    }

    /* renamed from: component6, reason: from getter */
    public final AppAction getAction() {
        return this.action;
    }

    /* renamed from: component7, reason: from getter */
    public final AppAction getPrimaryLinkAction() {
        return this.primaryLinkAction;
    }

    /* renamed from: component8, reason: from getter */
    public final AppAction getSecondaryLinkAction() {
        return this.secondaryLinkAction;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final CouponCardItem copy(@NotNull String body, @NotNull String linkText, String primaryLinkText, String secondaryLinkText, @NotNull AbstractC65899b graphic, AppAction action, AppAction primaryLinkAction, AppAction secondaryLinkAction, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new CouponCardItem(body, linkText, primaryLinkText, secondaryLinkText, graphic, action, primaryLinkAction, secondaryLinkAction, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponCardItem)) {
            return false;
        }
        CouponCardItem couponCardItem = (CouponCardItem) other;
        return Intrinsics.m123810e(this.body, couponCardItem.body) && Intrinsics.m123810e(this.linkText, couponCardItem.linkText) && Intrinsics.m123810e(this.primaryLinkText, couponCardItem.primaryLinkText) && Intrinsics.m123810e(this.secondaryLinkText, couponCardItem.secondaryLinkText) && Intrinsics.m123810e(this.graphic, couponCardItem.graphic) && Intrinsics.m123810e(this.action, couponCardItem.action) && Intrinsics.m123810e(this.primaryLinkAction, couponCardItem.primaryLinkAction) && Intrinsics.m123810e(this.secondaryLinkAction, couponCardItem.secondaryLinkAction) && Intrinsics.m123810e(this.id, couponCardItem.id);
    }

    public final AppAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final AbstractC65899b getGraphic() {
        return this.graphic;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final String getLinkText() {
        return this.linkText;
    }

    public final AppAction getPrimaryLinkAction() {
        return this.primaryLinkAction;
    }

    public final String getPrimaryLinkText() {
        return this.primaryLinkText;
    }

    public final AppAction getSecondaryLinkAction() {
        return this.secondaryLinkAction;
    }

    public final String getSecondaryLinkText() {
        return this.secondaryLinkText;
    }

    public int hashCode() {
        int iHashCode = ((this.body.hashCode() * 31) + this.linkText.hashCode()) * 31;
        String str = this.primaryLinkText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.secondaryLinkText;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.graphic.hashCode()) * 31;
        AppAction appAction = this.action;
        int iHashCode4 = (iHashCode3 + (appAction == null ? 0 : appAction.hashCode())) * 31;
        AppAction appAction2 = this.primaryLinkAction;
        int iHashCode5 = (iHashCode4 + (appAction2 == null ? 0 : appAction2.hashCode())) * 31;
        AppAction appAction3 = this.secondaryLinkAction;
        return ((iHashCode5 + (appAction3 != null ? appAction3.hashCode() : 0)) * 31) + this.id.hashCode();
    }

    @NotNull
    public String toString() {
        return "CouponCardItem(body=" + this.body + ", linkText=" + this.linkText + ", primaryLinkText=" + this.primaryLinkText + ", secondaryLinkText=" + this.secondaryLinkText + ", graphic=" + this.graphic + ", action=" + this.action + ", primaryLinkAction=" + this.primaryLinkAction + ", secondaryLinkAction=" + this.secondaryLinkAction + ", id=" + this.id + ")";
    }

    public /* synthetic */ CouponCardItem(String str, String str2, String str3, String str4, AbstractC65899b abstractC65899b, AppAction appAction, AppAction appAction2, AppAction appAction3, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, abstractC65899b, (i14 & 32) != 0 ? null : appAction, (i14 & 64) != 0 ? null : appAction2, (i14 & 128) != 0 ? null : appAction3, (i14 & 256) != 0 ? UIListItemIds.COUPON_CREDITS_CARD : str5);
    }
}
