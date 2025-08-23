package vd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTabsText.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lvd3/f;", "", "", "primaryText", "Ln0/i1;", "secondaryText", "primaryAccessibilityText", "secondaryAccessibilityText", "", "enabled", "<init>", "(Ljava/lang/String;Ln0/i1;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ln0/i1;", "e", "()Ln0/i1;", "d", "Z", "()Z", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vd3.f, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EGDSTabsText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primaryText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> secondaryText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String primaryAccessibilityText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String secondaryAccessibilityText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    public EGDSTabsText(@NotNull String primaryText, @NotNull InterfaceC53449i1<String> secondaryText, String str, String str2, boolean z14) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        this.primaryText = primaryText;
        this.secondaryText = secondaryText;
        this.primaryAccessibilityText = str;
        this.secondaryAccessibilityText = str2;
        this.enabled = z14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: b, reason: from getter */
    public final String getPrimaryAccessibilityText() {
        return this.primaryAccessibilityText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: d, reason: from getter */
    public final String getSecondaryAccessibilityText() {
        return this.secondaryAccessibilityText;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53449i1<String> m243738e() {
        return this.secondaryText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTabsText)) {
            return false;
        }
        EGDSTabsText eGDSTabsText = (EGDSTabsText) other;
        return Intrinsics.m123810e(this.primaryText, eGDSTabsText.primaryText) && Intrinsics.m123810e(this.secondaryText, eGDSTabsText.secondaryText) && Intrinsics.m123810e(this.primaryAccessibilityText, eGDSTabsText.primaryAccessibilityText) && Intrinsics.m123810e(this.secondaryAccessibilityText, eGDSTabsText.secondaryAccessibilityText) && this.enabled == eGDSTabsText.enabled;
    }

    public int hashCode() {
        int iHashCode = ((this.primaryText.hashCode() * 31) + this.secondaryText.hashCode()) * 31;
        String str = this.primaryAccessibilityText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.secondaryAccessibilityText;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "EGDSTabsText(primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", primaryAccessibilityText=" + this.primaryAccessibilityText + ", secondaryAccessibilityText=" + this.secondaryAccessibilityText + ", enabled=" + this.enabled + ")";
    }
}
