package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneIdentityPreAnnouncementBannerItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010&\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "id", "", "title", "body", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "bannerLinkText", "bannerLinkUri", IconElement.JSON_PROPERTY_ICON, "isAlternativeTheme", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getBody", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getBannerLinkText", "getBannerLinkUri", "getIcon", "()Z", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OneIdentityPreAnnouncementBannerItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final SDUIAnalytics analytics;
    private final String bannerLinkText;
    private final String bannerLinkUri;

    @NotNull
    private final BlockViewType blockViewType;
    private final String body;
    private final String icon;

    @NotNull
    private final String id;
    private final boolean isAlternativeTheme;
    private final String title;

    public OneIdentityPreAnnouncementBannerItem() {
        this(null, null, null, null, null, null, null, false, SuggestionResultType.REGION, null);
    }

    public static /* synthetic */ OneIdentityPreAnnouncementBannerItem copy$default(OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem, String str, String str2, String str3, SDUIAnalytics sDUIAnalytics, String str4, String str5, String str6, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = oneIdentityPreAnnouncementBannerItem.id;
        }
        if ((i14 & 2) != 0) {
            str2 = oneIdentityPreAnnouncementBannerItem.title;
        }
        if ((i14 & 4) != 0) {
            str3 = oneIdentityPreAnnouncementBannerItem.body;
        }
        if ((i14 & 8) != 0) {
            sDUIAnalytics = oneIdentityPreAnnouncementBannerItem.analytics;
        }
        if ((i14 & 16) != 0) {
            str4 = oneIdentityPreAnnouncementBannerItem.bannerLinkText;
        }
        if ((i14 & 32) != 0) {
            str5 = oneIdentityPreAnnouncementBannerItem.bannerLinkUri;
        }
        if ((i14 & 64) != 0) {
            str6 = oneIdentityPreAnnouncementBannerItem.icon;
        }
        if ((i14 & 128) != 0) {
            z14 = oneIdentityPreAnnouncementBannerItem.isAlternativeTheme;
        }
        String str7 = str6;
        boolean z15 = z14;
        String str8 = str4;
        String str9 = str5;
        return oneIdentityPreAnnouncementBannerItem.copy(str, str2, str3, sDUIAnalytics, str8, str9, str7, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBannerLinkText() {
        return this.bannerLinkText;
    }

    /* renamed from: component6, reason: from getter */
    public final String getBannerLinkUri() {
        return this.bannerLinkUri;
    }

    /* renamed from: component7, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsAlternativeTheme() {
        return this.isAlternativeTheme;
    }

    @NotNull
    public final OneIdentityPreAnnouncementBannerItem copy(@NotNull String id4, String title, String body, @NotNull SDUIAnalytics analytics, String bannerLinkText, String bannerLinkUri, String icon, boolean isAlternativeTheme) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new OneIdentityPreAnnouncementBannerItem(id4, title, body, analytics, bannerLinkText, bannerLinkUri, icon, isAlternativeTheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneIdentityPreAnnouncementBannerItem)) {
            return false;
        }
        OneIdentityPreAnnouncementBannerItem oneIdentityPreAnnouncementBannerItem = (OneIdentityPreAnnouncementBannerItem) other;
        return Intrinsics.m123810e(this.id, oneIdentityPreAnnouncementBannerItem.id) && Intrinsics.m123810e(this.title, oneIdentityPreAnnouncementBannerItem.title) && Intrinsics.m123810e(this.body, oneIdentityPreAnnouncementBannerItem.body) && Intrinsics.m123810e(this.analytics, oneIdentityPreAnnouncementBannerItem.analytics) && Intrinsics.m123810e(this.bannerLinkText, oneIdentityPreAnnouncementBannerItem.bannerLinkText) && Intrinsics.m123810e(this.bannerLinkUri, oneIdentityPreAnnouncementBannerItem.bannerLinkUri) && Intrinsics.m123810e(this.icon, oneIdentityPreAnnouncementBannerItem.icon) && this.isAlternativeTheme == oneIdentityPreAnnouncementBannerItem.isAlternativeTheme;
    }

    @NotNull
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public final String getBannerLinkText() {
        return this.bannerLinkText;
    }

    public final String getBannerLinkUri() {
        return this.bannerLinkUri;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getIcon() {
        return this.icon;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.body;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.analytics.hashCode()) * 31;
        String str3 = this.bannerLinkText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bannerLinkUri;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.icon;
        return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.isAlternativeTheme);
    }

    public final boolean isAlternativeTheme() {
        return this.isAlternativeTheme;
    }

    @NotNull
    public String toString() {
        return "OneIdentityPreAnnouncementBannerItem(id=" + this.id + ", title=" + this.title + ", body=" + this.body + ", analytics=" + this.analytics + ", bannerLinkText=" + this.bannerLinkText + ", bannerLinkUri=" + this.bannerLinkUri + ", icon=" + this.icon + ", isAlternativeTheme=" + this.isAlternativeTheme + ")";
    }

    public OneIdentityPreAnnouncementBannerItem(@NotNull String id4, String str, String str2, @NotNull SDUIAnalytics analytics, String str3, String str4, String str5, boolean z14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.id = id4;
        this.title = str;
        this.body = str2;
        this.analytics = analytics;
        this.bannerLinkText = str3;
        this.bannerLinkUri = str4;
        this.icon = str5;
        this.isAlternativeTheme = z14;
        this.blockViewType = BlockViewType.ONE_IDENTITY_ANNOUNCEMENT;
    }

    public /* synthetic */ OneIdentityPreAnnouncementBannerItem(String str, String str2, String str3, SDUIAnalytics sDUIAnalytics, String str4, String str5, String str6, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.ONE_IDENTITY_HP_BANNER : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null) : sDUIAnalytics, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5, (i14 & 64) == 0 ? str6 : null, (i14 & 128) != 0 ? false : z14);
    }
}
