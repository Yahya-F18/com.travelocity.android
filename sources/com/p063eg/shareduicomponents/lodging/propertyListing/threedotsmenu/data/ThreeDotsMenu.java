package com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenu;", "", IconElement.JSON_PROPERTY_ICON, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "", "openAnalytics", "closeAnalytics", "items", "", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItem;", "<init>", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getIcon", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "getAccessibilityLabel", "()Ljava/lang/String;", "getOpenAnalytics", "getCloseAnalytics", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final /* data */ class ThreeDotsMenu {
    public static final int $stable = 8;
    private final String accessibilityLabel;
    private final String closeAnalytics;

    @NotNull
    private final Icon icon;

    @NotNull
    private final List<ThreeDotsMenuItem> items;
    private final String openAnalytics;

    public ThreeDotsMenu(@NotNull Icon icon, String str, String str2, String str3, @NotNull List<ThreeDotsMenuItem> items) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(items, "items");
        this.icon = icon;
        this.accessibilityLabel = str;
        this.openAnalytics = str2;
        this.closeAnalytics = str3;
        this.items = items;
    }

    public static /* synthetic */ ThreeDotsMenu copy$default(ThreeDotsMenu threeDotsMenu, Icon icon, String str, String str2, String str3, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            icon = threeDotsMenu.icon;
        }
        if ((i14 & 2) != 0) {
            str = threeDotsMenu.accessibilityLabel;
        }
        if ((i14 & 4) != 0) {
            str2 = threeDotsMenu.openAnalytics;
        }
        if ((i14 & 8) != 0) {
            str3 = threeDotsMenu.closeAnalytics;
        }
        if ((i14 & 16) != 0) {
            list = threeDotsMenu.items;
        }
        List list2 = list;
        String str4 = str2;
        return threeDotsMenu.copy(icon, str, str4, str3, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOpenAnalytics() {
        return this.openAnalytics;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    public final List<ThreeDotsMenuItem> component5() {
        return this.items;
    }

    @NotNull
    public final ThreeDotsMenu copy(@NotNull Icon icon, String accessibilityLabel, String openAnalytics, String closeAnalytics, @NotNull List<ThreeDotsMenuItem> items) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(items, "items");
        return new ThreeDotsMenu(icon, accessibilityLabel, openAnalytics, closeAnalytics, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThreeDotsMenu)) {
            return false;
        }
        ThreeDotsMenu threeDotsMenu = (ThreeDotsMenu) other;
        return Intrinsics.m123810e(this.icon, threeDotsMenu.icon) && Intrinsics.m123810e(this.accessibilityLabel, threeDotsMenu.accessibilityLabel) && Intrinsics.m123810e(this.openAnalytics, threeDotsMenu.openAnalytics) && Intrinsics.m123810e(this.closeAnalytics, threeDotsMenu.closeAnalytics) && Intrinsics.m123810e(this.items, threeDotsMenu.items);
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final String getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final List<ThreeDotsMenuItem> getItems() {
        return this.items;
    }

    public final String getOpenAnalytics() {
        return this.openAnalytics;
    }

    public int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        String str = this.accessibilityLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.openAnalytics;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closeAnalytics;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThreeDotsMenu(icon=" + this.icon + ", accessibilityLabel=" + this.accessibilityLabel + ", openAnalytics=" + this.openAnalytics + ", closeAnalytics=" + this.closeAnalytics + ", items=" + this.items + ")";
    }
}
