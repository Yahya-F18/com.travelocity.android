package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v62.EnumC77319b;

/* compiled from: GlobalNavHeaderV1Item.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010JR\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b-\u0010\u0010R\u001a\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV1Item;", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderItem;", "", "id", "", "logo", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "warmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "locationInfoItem", "Lv62/b;", "enabledExternalFeature", "brandLogoContentDescription", "<init>", "(Ljava/lang/String;ILcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Lv62/b;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "component4", "()Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "component5", "()Lv62/b;", "component6", "copy", "(Ljava/lang/String;ILcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;Lv62/b;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV1Item;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "I", "getLogo", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "getWarmStartNameItem", "Lcom/expedia/bookings/androidcommon/uilistitem/LocationInfoItem;", "getLocationInfoItem", "Lv62/b;", "getEnabledExternalFeature", "getBrandLogoContentDescription", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GlobalNavHeaderV1Item implements GlobalNavHeaderItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;
    private final String brandLogoContentDescription;

    @NotNull
    private final EnumC77319b enabledExternalFeature;

    @NotNull
    private final String id;
    private final LocationInfoItem locationInfoItem;
    private final int logo;
    private final WarmStartNameItem warmStartNameItem;

    public GlobalNavHeaderV1Item(@NotNull String id4, int i14, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, @NotNull EnumC77319b enabledExternalFeature, String str) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(enabledExternalFeature, "enabledExternalFeature");
        this.id = id4;
        this.logo = i14;
        this.warmStartNameItem = warmStartNameItem;
        this.locationInfoItem = locationInfoItem;
        this.enabledExternalFeature = enabledExternalFeature;
        this.brandLogoContentDescription = str;
        this.blockViewType = BlockViewType.GLOBAL_NAV_HEADER;
    }

    public static /* synthetic */ GlobalNavHeaderV1Item copy$default(GlobalNavHeaderV1Item globalNavHeaderV1Item, String str, int i14, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, EnumC77319b enumC77319b, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = globalNavHeaderV1Item.id;
        }
        if ((i15 & 2) != 0) {
            i14 = globalNavHeaderV1Item.logo;
        }
        if ((i15 & 4) != 0) {
            warmStartNameItem = globalNavHeaderV1Item.warmStartNameItem;
        }
        if ((i15 & 8) != 0) {
            locationInfoItem = globalNavHeaderV1Item.locationInfoItem;
        }
        if ((i15 & 16) != 0) {
            enumC77319b = globalNavHeaderV1Item.enabledExternalFeature;
        }
        if ((i15 & 32) != 0) {
            str2 = globalNavHeaderV1Item.brandLogoContentDescription;
        }
        EnumC77319b enumC77319b2 = enumC77319b;
        String str3 = str2;
        return globalNavHeaderV1Item.copy(str, i14, warmStartNameItem, locationInfoItem, enumC77319b2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getLogo() {
        return this.logo;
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
    public final String getBrandLogoContentDescription() {
        return this.brandLogoContentDescription;
    }

    @NotNull
    public final GlobalNavHeaderV1Item copy(@NotNull String id4, int logo, WarmStartNameItem warmStartNameItem, LocationInfoItem locationInfoItem, @NotNull EnumC77319b enabledExternalFeature, String brandLogoContentDescription) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(enabledExternalFeature, "enabledExternalFeature");
        return new GlobalNavHeaderV1Item(id4, logo, warmStartNameItem, locationInfoItem, enabledExternalFeature, brandLogoContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalNavHeaderV1Item)) {
            return false;
        }
        GlobalNavHeaderV1Item globalNavHeaderV1Item = (GlobalNavHeaderV1Item) other;
        return Intrinsics.m123810e(this.id, globalNavHeaderV1Item.id) && this.logo == globalNavHeaderV1Item.logo && Intrinsics.m123810e(this.warmStartNameItem, globalNavHeaderV1Item.warmStartNameItem) && Intrinsics.m123810e(this.locationInfoItem, globalNavHeaderV1Item.locationInfoItem) && this.enabledExternalFeature == globalNavHeaderV1Item.enabledExternalFeature && Intrinsics.m123810e(this.brandLogoContentDescription, globalNavHeaderV1Item.brandLogoContentDescription);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final String getBrandLogoContentDescription() {
        return this.brandLogoContentDescription;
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

    public final WarmStartNameItem getWarmStartNameItem() {
        return this.warmStartNameItem;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Integer.hashCode(this.logo)) * 31;
        WarmStartNameItem warmStartNameItem = this.warmStartNameItem;
        int iHashCode2 = (iHashCode + (warmStartNameItem == null ? 0 : warmStartNameItem.hashCode())) * 31;
        LocationInfoItem locationInfoItem = this.locationInfoItem;
        int iHashCode3 = (((iHashCode2 + (locationInfoItem == null ? 0 : locationInfoItem.hashCode())) * 31) + this.enabledExternalFeature.hashCode()) * 31;
        String str = this.brandLogoContentDescription;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GlobalNavHeaderV1Item(id=" + this.id + ", logo=" + this.logo + ", warmStartNameItem=" + this.warmStartNameItem + ", locationInfoItem=" + this.locationInfoItem + ", enabledExternalFeature=" + this.enabledExternalFeature + ", brandLogoContentDescription=" + this.brandLogoContentDescription + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ GlobalNavHeaderV1Item(java.lang.String r2, int r3, com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem r4, com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem r5, v62.EnumC77319b r6, java.lang.String r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L7
            java.lang.String r2 = "no_intent_product_selector"
        L7:
            r9 = r8 & 4
            r0 = 0
            if (r9 == 0) goto Ld
            r4 = r0
        Ld:
            r9 = r8 & 8
            if (r9 == 0) goto L12
            r5 = r0
        L12:
            r9 = r8 & 16
            if (r9 == 0) goto L18
            v62.b r6 = v62.EnumC77319b.f314166e
        L18:
            r8 = r8 & 32
            if (r8 == 0) goto L24
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2b
        L24:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2b:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV1Item.<init>(java.lang.String, int, com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem, com.expedia.bookings.androidcommon.uilistitem.LocationInfoItem, v62.b, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
