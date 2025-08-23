package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import v62.EnumC77319b;

/* compiled from: GlobalNavHeaderWithFocusedSearchEntryItem.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJl\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b5\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u0010\u001fR\u001a\u00109\u001a\u0002088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderWithFocusedSearchEntryItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "logo", "background", "", "id", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "warmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "locationInfoItem", "Ltz2/u;", "telemetryProvider", "logoContentDescription", "Lv62/b;", "enabledExternalFeature", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Ltz2/u;Ljava/lang/String;Lv62/b;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "component5", "()Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "component6", "()Ltz2/u;", "component7", "component8", "()Lv62/b;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Ltz2/u;Ljava/lang/String;Lv62/b;)Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderWithFocusedSearchEntryItem;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getLogo", "getBackground", "Ljava/lang/String;", "getId", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "getWarmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "getLocationInfoItem", "Ltz2/u;", "getTelemetryProvider", "getLogoContentDescription", "Lv62/b;", "getEnabledExternalFeature", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GlobalNavHeaderWithFocusedSearchEntryItem implements StorefrontItem {
    public static final int $stable = 0;
    private final Integer background;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final EnumC77319b enabledExternalFeature;

    @NotNull
    private final String id;
    private final LocationInfoItem locationInfoItem;
    private final Integer logo;
    private final String logoContentDescription;
    private final InterfaceC74589u telemetryProvider;
    private final WarmStartNameItem warmStartNameItem;

    public GlobalNavHeaderWithFocusedSearchEntryItem(Integer num, Integer num2, @NotNull String id4, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, InterfaceC74589u interfaceC74589u, String str, @NotNull EnumC77319b enabledExternalFeature) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(enabledExternalFeature, "enabledExternalFeature");
        this.logo = num;
        this.background = num2;
        this.id = id4;
        this.warmStartNameItem = warmStartNameItem;
        this.locationInfoItem = locationInfoItem;
        this.telemetryProvider = interfaceC74589u;
        this.logoContentDescription = str;
        this.enabledExternalFeature = enabledExternalFeature;
        this.blockViewType = BlockViewType.GLOBAL_NAVIGATION_WITH_FOCUSED_SEARCH_ENTRY;
    }

    public static /* synthetic */ GlobalNavHeaderWithFocusedSearchEntryItem copy$default(GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem, Integer num, Integer num2, String str, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, InterfaceC74589u interfaceC74589u, String str2, EnumC77319b enumC77319b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = globalNavHeaderWithFocusedSearchEntryItem.logo;
        }
        if ((i14 & 2) != 0) {
            num2 = globalNavHeaderWithFocusedSearchEntryItem.background;
        }
        if ((i14 & 4) != 0) {
            str = globalNavHeaderWithFocusedSearchEntryItem.id;
        }
        if ((i14 & 8) != 0) {
            warmStartNameItem = globalNavHeaderWithFocusedSearchEntryItem.warmStartNameItem;
        }
        if ((i14 & 16) != 0) {
            locationInfoItem = globalNavHeaderWithFocusedSearchEntryItem.locationInfoItem;
        }
        if ((i14 & 32) != 0) {
            interfaceC74589u = globalNavHeaderWithFocusedSearchEntryItem.telemetryProvider;
        }
        if ((i14 & 64) != 0) {
            str2 = globalNavHeaderWithFocusedSearchEntryItem.logoContentDescription;
        }
        if ((i14 & 128) != 0) {
            enumC77319b = globalNavHeaderWithFocusedSearchEntryItem.enabledExternalFeature;
        }
        String str3 = str2;
        EnumC77319b enumC77319b2 = enumC77319b;
        LocationInfoItem locationInfoItem2 = locationInfoItem;
        InterfaceC74589u interfaceC74589u2 = interfaceC74589u;
        return globalNavHeaderWithFocusedSearchEntryItem.copy(num, num2, str, warmStartNameItem, locationInfoItem2, interfaceC74589u2, str3, enumC77319b2);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getLogo() {
        return this.logo;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getBackground() {
        return this.background;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final WarmStartNameItem getWarmStartNameItem() {
        return this.warmStartNameItem;
    }

    /* renamed from: component5, reason: from getter */
    public final LocationInfoItem getLocationInfoItem() {
        return this.locationInfoItem;
    }

    /* renamed from: component6, reason: from getter */
    public final InterfaceC74589u getTelemetryProvider() {
        return this.telemetryProvider;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLogoContentDescription() {
        return this.logoContentDescription;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final EnumC77319b getEnabledExternalFeature() {
        return this.enabledExternalFeature;
    }

    @NotNull
    public final GlobalNavHeaderWithFocusedSearchEntryItem copy(Integer logo, Integer background, @NotNull String id4, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, InterfaceC74589u telemetryProvider, String logoContentDescription, @NotNull EnumC77319b enabledExternalFeature) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(enabledExternalFeature, "enabledExternalFeature");
        return new GlobalNavHeaderWithFocusedSearchEntryItem(logo, background, id4, warmStartNameItem, locationInfoItem, telemetryProvider, logoContentDescription, enabledExternalFeature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalNavHeaderWithFocusedSearchEntryItem)) {
            return false;
        }
        GlobalNavHeaderWithFocusedSearchEntryItem globalNavHeaderWithFocusedSearchEntryItem = (GlobalNavHeaderWithFocusedSearchEntryItem) other;
        return Intrinsics.m123810e(this.logo, globalNavHeaderWithFocusedSearchEntryItem.logo) && Intrinsics.m123810e(this.background, globalNavHeaderWithFocusedSearchEntryItem.background) && Intrinsics.m123810e(this.id, globalNavHeaderWithFocusedSearchEntryItem.id) && Intrinsics.m123810e(this.warmStartNameItem, globalNavHeaderWithFocusedSearchEntryItem.warmStartNameItem) && Intrinsics.m123810e(this.locationInfoItem, globalNavHeaderWithFocusedSearchEntryItem.locationInfoItem) && Intrinsics.m123810e(this.telemetryProvider, globalNavHeaderWithFocusedSearchEntryItem.telemetryProvider) && Intrinsics.m123810e(this.logoContentDescription, globalNavHeaderWithFocusedSearchEntryItem.logoContentDescription) && this.enabledExternalFeature == globalNavHeaderWithFocusedSearchEntryItem.enabledExternalFeature;
    }

    public final Integer getBackground() {
        return this.background;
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

    public final Integer getLogo() {
        return this.logo;
    }

    public final String getLogoContentDescription() {
        return this.logoContentDescription;
    }

    public final InterfaceC74589u getTelemetryProvider() {
        return this.telemetryProvider;
    }

    public final WarmStartNameItem getWarmStartNameItem() {
        return this.warmStartNameItem;
    }

    public int hashCode() {
        Integer num = this.logo;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.background;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.id.hashCode()) * 31;
        WarmStartNameItem warmStartNameItem = this.warmStartNameItem;
        int iHashCode3 = (iHashCode2 + (warmStartNameItem == null ? 0 : warmStartNameItem.hashCode())) * 31;
        LocationInfoItem locationInfoItem = this.locationInfoItem;
        int iHashCode4 = (iHashCode3 + (locationInfoItem == null ? 0 : locationInfoItem.hashCode())) * 31;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        int iHashCode5 = (iHashCode4 + (interfaceC74589u == null ? 0 : interfaceC74589u.hashCode())) * 31;
        String str = this.logoContentDescription;
        return ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + this.enabledExternalFeature.hashCode();
    }

    @NotNull
    public String toString() {
        return "GlobalNavHeaderWithFocusedSearchEntryItem(logo=" + this.logo + ", background=" + this.background + ", id=" + this.id + ", warmStartNameItem=" + this.warmStartNameItem + ", locationInfoItem=" + this.locationInfoItem + ", telemetryProvider=" + this.telemetryProvider + ", logoContentDescription=" + this.logoContentDescription + ", enabledExternalFeature=" + this.enabledExternalFeature + ")";
    }

    public /* synthetic */ GlobalNavHeaderWithFocusedSearchEntryItem(Integer num, Integer num2, String str, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, InterfaceC74589u interfaceC74589u, String str2, EnumC77319b enumC77319b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : num2, (i14 & 4) != 0 ? UIListItemIds.GLOBAL_NAV_WITH_FOCUSED_SEARCH_ENTRY : str, warmStartNameItem, locationInfoItem, (i14 & 32) != 0 ? null : interfaceC74589u, (i14 & 64) != 0 ? null : str2, (i14 & 128) != 0 ? EnumC77319b.f314166e : enumC77319b);
    }
}
