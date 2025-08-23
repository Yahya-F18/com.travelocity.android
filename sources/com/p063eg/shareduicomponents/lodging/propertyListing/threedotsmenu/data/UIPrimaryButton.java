package com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/UIPrimaryButton;", "", "primary", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "disabled", "", IconElement.JSON_PROPERTY_ICON, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/bex/graphqlmodels/egds/fragment/Icon;)V", "getPrimary", "()Ljava/lang/String;", "getAccessibility", "getDisabled", "()Z", "getIcon", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final /* data */ class UIPrimaryButton {
    public static final int $stable = 8;

    @NotNull
    private final String accessibility;
    private final boolean disabled;

    @NotNull
    private final Icon icon;

    @NotNull
    private final String primary;

    public UIPrimaryButton(@NotNull String primary, @NotNull String accessibility, boolean z14, @NotNull Icon icon) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.primary = primary;
        this.accessibility = accessibility;
        this.disabled = z14;
        this.icon = icon;
    }

    public static /* synthetic */ UIPrimaryButton copy$default(UIPrimaryButton uIPrimaryButton, String str, String str2, boolean z14, Icon icon, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = uIPrimaryButton.primary;
        }
        if ((i14 & 2) != 0) {
            str2 = uIPrimaryButton.accessibility;
        }
        if ((i14 & 4) != 0) {
            z14 = uIPrimaryButton.disabled;
        }
        if ((i14 & 8) != 0) {
            icon = uIPrimaryButton.icon;
        }
        return uIPrimaryButton.copy(str, str2, z14, icon);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final UIPrimaryButton copy(@NotNull String primary, @NotNull String accessibility, boolean disabled, @NotNull Icon icon) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new UIPrimaryButton(primary, accessibility, disabled, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIPrimaryButton)) {
            return false;
        }
        UIPrimaryButton uIPrimaryButton = (UIPrimaryButton) other;
        return Intrinsics.m123810e(this.primary, uIPrimaryButton.primary) && Intrinsics.m123810e(this.accessibility, uIPrimaryButton.accessibility) && this.disabled == uIPrimaryButton.disabled && Intrinsics.m123810e(this.icon, uIPrimaryButton.icon);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        return (((((this.primary.hashCode() * 31) + this.accessibility.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31) + this.icon.hashCode();
    }

    @NotNull
    public String toString() {
        return "UIPrimaryButton(primary=" + this.primary + ", accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", icon=" + this.icon + ")";
    }
}
