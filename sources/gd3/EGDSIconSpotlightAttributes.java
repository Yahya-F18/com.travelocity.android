package gd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59868b;

/* compiled from: EGDSIconSpotlightAttributes.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lgd3/a;", "", "", IconElement.JSON_PROPERTY_ICON, "", IconElement.JSON_PROPERTY_SPOTLIGHT, "", "contentDescription", "Lpc3/b;", "theme", "<init>", "(IZLjava/lang/String;Lpc3/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ljava/lang/String;", "d", "Lpc3/b;", "()Lpc3/b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: gd3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSIconSpotlightAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean spotlight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC59868b theme;

    public EGDSIconSpotlightAttributes(int i14, boolean z14, @NotNull String contentDescription, @NotNull EnumC59868b theme) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.icon = i14;
        this.spotlight = z14;
        this.contentDescription = contentDescription;
        this.theme = theme;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSpotlight() {
        return this.spotlight;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC59868b getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSIconSpotlightAttributes)) {
            return false;
        }
        EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes = (EGDSIconSpotlightAttributes) other;
        return this.icon == eGDSIconSpotlightAttributes.icon && this.spotlight == eGDSIconSpotlightAttributes.spotlight && Intrinsics.m123810e(this.contentDescription, eGDSIconSpotlightAttributes.contentDescription) && this.theme == eGDSIconSpotlightAttributes.theme;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.icon) * 31) + Boolean.hashCode(this.spotlight)) * 31) + this.contentDescription.hashCode()) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSIconSpotlightAttributes(icon=" + this.icon + ", spotlight=" + this.spotlight + ", contentDescription=" + this.contentDescription + ", theme=" + this.theme + ")";
    }

    public /* synthetic */ EGDSIconSpotlightAttributes(int i14, boolean z14, String str, EnumC59868b enumC59868b, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? true : z14, (i15 & 4) != 0 ? "" : str, (i15 & 8) != 0 ? EnumC59868b.f237984f : enumC59868b);
    }
}
