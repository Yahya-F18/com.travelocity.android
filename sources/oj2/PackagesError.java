package oj2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageErrorContainer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u0017\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Loj2/i;", "", "Loj2/k;", "errorType", "", "errorHeader", "", "errorText", "Loj2/j;", "button", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Loj2/k;Ljava/lang/String;Ljava/util/List;Loj2/j;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loj2/k;", "d", "()Loj2/k;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Loj2/j;", "()Loj2/j;", "e", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj2.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackagesError {

    /* renamed from: f */
    public static final int f229931f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC57818k errorType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String errorHeader;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> errorText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PackagesErrorButton button;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Icon icon;

    public PackagesError(@NotNull InterfaceC57818k errorType, String str, @NotNull List<String> errorText, PackagesErrorButton packagesErrorButton, Icon icon) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        this.errorType = errorType;
        this.errorHeader = str;
        this.errorText = errorText;
        this.button = packagesErrorButton;
        this.icon = icon;
    }

    /* renamed from: a, reason: from getter */
    public final PackagesErrorButton getButton() {
        return this.button;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorHeader() {
        return this.errorHeader;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m180887c() {
        return this.errorText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InterfaceC57818k getErrorType() {
        return this.errorType;
    }

    /* renamed from: e, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesError)) {
            return false;
        }
        PackagesError packagesError = (PackagesError) other;
        return Intrinsics.m123810e(this.errorType, packagesError.errorType) && Intrinsics.m123810e(this.errorHeader, packagesError.errorHeader) && Intrinsics.m123810e(this.errorText, packagesError.errorText) && Intrinsics.m123810e(this.button, packagesError.button) && Intrinsics.m123810e(this.icon, packagesError.icon);
    }

    public int hashCode() {
        int iHashCode = this.errorType.hashCode() * 31;
        String str = this.errorHeader;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.errorText.hashCode()) * 31;
        PackagesErrorButton packagesErrorButton = this.button;
        int iHashCode3 = (iHashCode2 + (packagesErrorButton == null ? 0 : packagesErrorButton.hashCode())) * 31;
        Icon icon = this.icon;
        return iHashCode3 + (icon != null ? icon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackagesError(errorType=" + this.errorType + ", errorHeader=" + this.errorHeader + ", errorText=" + this.errorText + ", button=" + this.button + ", icon=" + this.icon + ")";
    }
}
