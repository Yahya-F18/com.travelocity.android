package dq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59868b;
import sb3.EnumC68178c;

/* compiled from: ProductSelectorUtils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJN\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b\u001d\u0010(¨\u0006)"}, m122960d2 = {"Ldq2/e;", "", "", "iconToken", PillElement.JSON_PROPERTY_LABEL, "Lpc3/b;", "theme", "Lmd0/s73;", "type", "", "useImageInsteadOfIcon", "Lsb3/c;", "border", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lpc3/b;Lmd0/s73;ZLsb3/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lpc3/b;Lmd0/s73;ZLsb3/c;)Ldq2/e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpc3/b;", PhoneLaunchActivity.TAG, "()Lpc3/b;", "Lmd0/s73;", "g", "()Lmd0/s73;", "Z", "h", "()Z", "Lsb3/c;", "()Lsb3/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dq2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductSelectorGridItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC59868b theme;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final s73 type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean useImageInsteadOfIcon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68178c border;

    public ProductSelectorGridItem(@NotNull String iconToken, @NotNull String label, EnumC59868b enumC59868b, @NotNull s73 type, boolean z14, @NotNull EnumC68178c border) {
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(border, "border");
        this.iconToken = iconToken;
        this.label = label;
        this.theme = enumC59868b;
        this.type = type;
        this.useImageInsteadOfIcon = z14;
        this.border = border;
    }

    /* renamed from: b */
    public static /* synthetic */ ProductSelectorGridItem m67303b(ProductSelectorGridItem productSelectorGridItem, String str, String str2, EnumC59868b enumC59868b, s73 s73Var, boolean z14, EnumC68178c enumC68178c, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = productSelectorGridItem.iconToken;
        }
        if ((i14 & 2) != 0) {
            str2 = productSelectorGridItem.label;
        }
        if ((i14 & 4) != 0) {
            enumC59868b = productSelectorGridItem.theme;
        }
        if ((i14 & 8) != 0) {
            s73Var = productSelectorGridItem.type;
        }
        if ((i14 & 16) != 0) {
            z14 = productSelectorGridItem.useImageInsteadOfIcon;
        }
        if ((i14 & 32) != 0) {
            enumC68178c = productSelectorGridItem.border;
        }
        boolean z15 = z14;
        EnumC68178c enumC68178c2 = enumC68178c;
        return productSelectorGridItem.m67304a(str, str2, enumC59868b, s73Var, z15, enumC68178c2);
    }

    @NotNull
    /* renamed from: a */
    public final ProductSelectorGridItem m67304a(@NotNull String iconToken, @NotNull String label, EnumC59868b theme, @NotNull s73 type, boolean useImageInsteadOfIcon, @NotNull EnumC68178c border) {
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(border, "border");
        return new ProductSelectorGridItem(iconToken, label, theme, type, useImageInsteadOfIcon, border);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC68178c getBorder() {
        return this.border;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getIconToken() {
        return this.iconToken;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSelectorGridItem)) {
            return false;
        }
        ProductSelectorGridItem productSelectorGridItem = (ProductSelectorGridItem) other;
        return Intrinsics.m123810e(this.iconToken, productSelectorGridItem.iconToken) && Intrinsics.m123810e(this.label, productSelectorGridItem.label) && this.theme == productSelectorGridItem.theme && this.type == productSelectorGridItem.type && this.useImageInsteadOfIcon == productSelectorGridItem.useImageInsteadOfIcon && this.border == productSelectorGridItem.border;
    }

    /* renamed from: f, reason: from getter */
    public final EnumC59868b getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final s73 getType() {
        return this.type;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getUseImageInsteadOfIcon() {
        return this.useImageInsteadOfIcon;
    }

    public int hashCode() {
        int iHashCode = ((this.iconToken.hashCode() * 31) + this.label.hashCode()) * 31;
        EnumC59868b enumC59868b = this.theme;
        return ((((((iHashCode + (enumC59868b == null ? 0 : enumC59868b.hashCode())) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.useImageInsteadOfIcon)) * 31) + this.border.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductSelectorGridItem(iconToken=" + this.iconToken + ", label=" + this.label + ", theme=" + this.theme + ", type=" + this.type + ", useImageInsteadOfIcon=" + this.useImageInsteadOfIcon + ", border=" + this.border + ")";
    }

    public /* synthetic */ ProductSelectorGridItem(String str, String str2, EnumC59868b enumC59868b, s73 s73Var, boolean z14, EnumC68178c enumC68178c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, enumC59868b, s73Var, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? EnumC68178c.f272728e : enumC68178c);
    }
}
