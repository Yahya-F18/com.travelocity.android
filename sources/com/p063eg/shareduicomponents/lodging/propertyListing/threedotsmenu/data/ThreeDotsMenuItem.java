package com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItem;", "", "item", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/UIPrimaryButton;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItemType;", "analyticsPayload", "", "<init>", "(Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/UIPrimaryButton;Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItemType;Ljava/lang/String;)V", "getItem", "()Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/UIPrimaryButton;", "getEventType", "()Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItemType;", "getAnalyticsPayload", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final /* data */ class ThreeDotsMenuItem {
    public static final int $stable = 8;
    private final String analyticsPayload;

    @NotNull
    private final ThreeDotsMenuItemType eventType;

    @NotNull
    private final UIPrimaryButton item;

    public ThreeDotsMenuItem(@NotNull UIPrimaryButton item, @NotNull ThreeDotsMenuItemType eventType, String str) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.item = item;
        this.eventType = eventType;
        this.analyticsPayload = str;
    }

    public static /* synthetic */ ThreeDotsMenuItem copy$default(ThreeDotsMenuItem threeDotsMenuItem, UIPrimaryButton uIPrimaryButton, ThreeDotsMenuItemType threeDotsMenuItemType, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uIPrimaryButton = threeDotsMenuItem.item;
        }
        if ((i14 & 2) != 0) {
            threeDotsMenuItemType = threeDotsMenuItem.eventType;
        }
        if ((i14 & 4) != 0) {
            str = threeDotsMenuItem.analyticsPayload;
        }
        return threeDotsMenuItem.copy(uIPrimaryButton, threeDotsMenuItemType, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UIPrimaryButton getItem() {
        return this.item;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ThreeDotsMenuItemType getEventType() {
        return this.eventType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAnalyticsPayload() {
        return this.analyticsPayload;
    }

    @NotNull
    public final ThreeDotsMenuItem copy(@NotNull UIPrimaryButton item, @NotNull ThreeDotsMenuItemType eventType, String analyticsPayload) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new ThreeDotsMenuItem(item, eventType, analyticsPayload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThreeDotsMenuItem)) {
            return false;
        }
        ThreeDotsMenuItem threeDotsMenuItem = (ThreeDotsMenuItem) other;
        return Intrinsics.m123810e(this.item, threeDotsMenuItem.item) && this.eventType == threeDotsMenuItem.eventType && Intrinsics.m123810e(this.analyticsPayload, threeDotsMenuItem.analyticsPayload);
    }

    public final String getAnalyticsPayload() {
        return this.analyticsPayload;
    }

    @NotNull
    public final ThreeDotsMenuItemType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final UIPrimaryButton getItem() {
        return this.item;
    }

    public int hashCode() {
        int iHashCode = ((this.item.hashCode() * 31) + this.eventType.hashCode()) * 31;
        String str = this.analyticsPayload;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ThreeDotsMenuItem(item=" + this.item + ", eventType=" + this.eventType + ", analyticsPayload=" + this.analyticsPayload + ")";
    }
}
