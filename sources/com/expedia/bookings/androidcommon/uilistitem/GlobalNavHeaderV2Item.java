package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v62.EnumC77319b;

/* compiled from: GlobalNavHeaderV2Item.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\\\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0012J\u001a\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b0\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b\u000e\u0010\u001dR\u001a\u00103\u001a\u0002028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV2Item;", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderItem;", "", "logo", "", "id", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "warmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "locationInfoItem", "Lv62/b;", "enabledExternalFeature", "logoContentDescription", "", "isFnFVersion", "<init>", "(ILjava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Lv62/b;Ljava/lang/String;Z)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "component4", "()Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "component5", "()Lv62/b;", "component6", "component7", "()Z", "copy", "(ILjava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Lv62/b;Ljava/lang/String;Z)Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV2Item;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getLogo", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "getWarmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "getLocationInfoItem", "Lv62/b;", "getEnabledExternalFeature", "getLogoContentDescription", "Z", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GlobalNavHeaderV2Item implements GlobalNavHeaderItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final EnumC77319b enabledExternalFeature;

    @NotNull
    private final String id;
    private final boolean isFnFVersion;
    private final LocationInfoItem locationInfoItem;
    private final int logo;
    private final String logoContentDescription;
    private final WarmStartNameItem warmStartNameItem;

    public GlobalNavHeaderV2Item(int i14, @NotNull String id4, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, @NotNull EnumC77319b enabledExternalFeature, String str, boolean z14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(enabledExternalFeature, "enabledExternalFeature");
        this.logo = i14;
        this.id = id4;
        this.warmStartNameItem = warmStartNameItem;
        this.locationInfoItem = locationInfoItem;
        this.enabledExternalFeature = enabledExternalFeature;
        this.logoContentDescription = str;
        this.isFnFVersion = z14;
        this.blockViewType = BlockViewType.CONDENSED_LOB_NAV_HEADER_V2;
    }

    public static /* synthetic */ GlobalNavHeaderV2Item copy$default(GlobalNavHeaderV2Item globalNavHeaderV2Item, int i14, String str, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, EnumC77319b enumC77319b, String str2, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = globalNavHeaderV2Item.logo;
        }
        if ((i15 & 2) != 0) {
            str = globalNavHeaderV2Item.id;
        }
        if ((i15 & 4) != 0) {
            warmStartNameItem = globalNavHeaderV2Item.warmStartNameItem;
        }
        if ((i15 & 8) != 0) {
            locationInfoItem = globalNavHeaderV2Item.locationInfoItem;
        }
        if ((i15 & 16) != 0) {
            enumC77319b = globalNavHeaderV2Item.enabledExternalFeature;
        }
        if ((i15 & 32) != 0) {
            str2 = globalNavHeaderV2Item.logoContentDescription;
        }
        if ((i15 & 64) != 0) {
            z14 = globalNavHeaderV2Item.isFnFVersion;
        }
        String str3 = str2;
        boolean z15 = z14;
        EnumC77319b enumC77319b2 = enumC77319b;
        WarmStartNameItem warmStartNameItem2 = warmStartNameItem;
        return globalNavHeaderV2Item.copy(i14, str, warmStartNameItem2, locationInfoItem, enumC77319b2, str3, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLogo() {
        return this.logo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final WarmStartNameItem getWarmStartNameItem() {
        return this.warmStartNameItem;
    }

    /* renamed from: component4, reason: from getter */
    public final LocationInfoItem getLocationInfoItem() {
        return this.locationInfoItem;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final EnumC77319b getEnabledExternalFeature() {
        return this.enabledExternalFeature;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLogoContentDescription() {
        return this.logoContentDescription;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public final GlobalNavHeaderV2Item copy(int logo, @NotNull String id4, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, @NotNull EnumC77319b enabledExternalFeature, String logoContentDescription, boolean isFnFVersion) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(enabledExternalFeature, "enabledExternalFeature");
        return new GlobalNavHeaderV2Item(logo, id4, warmStartNameItem, locationInfoItem, enabledExternalFeature, logoContentDescription, isFnFVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalNavHeaderV2Item)) {
            return false;
        }
        GlobalNavHeaderV2Item globalNavHeaderV2Item = (GlobalNavHeaderV2Item) other;
        return this.logo == globalNavHeaderV2Item.logo && Intrinsics.m123810e(this.id, globalNavHeaderV2Item.id) && Intrinsics.m123810e(this.warmStartNameItem, globalNavHeaderV2Item.warmStartNameItem) && Intrinsics.m123810e(this.locationInfoItem, globalNavHeaderV2Item.locationInfoItem) && this.enabledExternalFeature == globalNavHeaderV2Item.enabledExternalFeature && Intrinsics.m123810e(this.logoContentDescription, globalNavHeaderV2Item.logoContentDescription) && this.isFnFVersion == globalNavHeaderV2Item.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final EnumC77319b getEnabledExternalFeature() {
        return this.enabledExternalFeature;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final LocationInfoItem getLocationInfoItem() {
        return this.locationInfoItem;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderItem
    public int getLogo() {
        return this.logo;
    }

    public final String getLogoContentDescription() {
        return this.logoContentDescription;
    }

    public final WarmStartNameItem getWarmStartNameItem() {
        return this.warmStartNameItem;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.logo) * 31) + this.id.hashCode()) * 31;
        WarmStartNameItem warmStartNameItem = this.warmStartNameItem;
        int iHashCode2 = (iHashCode + (warmStartNameItem == null ? 0 : warmStartNameItem.hashCode())) * 31;
        LocationInfoItem locationInfoItem = this.locationInfoItem;
        int iHashCode3 = (((iHashCode2 + (locationInfoItem == null ? 0 : locationInfoItem.hashCode())) * 31) + this.enabledExternalFeature.hashCode()) * 31;
        String str = this.logoContentDescription;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isFnFVersion);
    }

    public final boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public String toString() {
        return "GlobalNavHeaderV2Item(logo=" + this.logo + ", id=" + this.id + ", warmStartNameItem=" + this.warmStartNameItem + ", locationInfoItem=" + this.locationInfoItem + ", enabledExternalFeature=" + this.enabledExternalFeature + ", logoContentDescription=" + this.logoContentDescription + ", isFnFVersion=" + this.isFnFVersion + ")";
    }

    public /* synthetic */ GlobalNavHeaderV2Item(int i14, String str, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, EnumC77319b enumC77319b, String str2, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? UIListItemIds.CONDENSED_LOB_NAV_HEADER : str, warmStartNameItem, locationInfoItem, enumC77319b, (i15 & 32) != 0 ? null : str2, (i15 & 64) != 0 ? false : z14);
    }
}
