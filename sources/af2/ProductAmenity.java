package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Laf2/y;", "", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lqr1/d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqr1/d;", "()Lqr1/d;", "b", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ProductAmenity {

    /* renamed from: c */
    public static final int f4002c = C62959d.f251130g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C62959d icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String text;

    public ProductAmenity(@NotNull C62959d icon, String str) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        this.text = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductAmenity)) {
            return false;
        }
        ProductAmenity productAmenity = (ProductAmenity) other;
        return Intrinsics.m123810e(this.icon, productAmenity.icon) && Intrinsics.m123810e(this.text, productAmenity.text);
    }

    public int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        String str = this.text;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProductAmenity(icon=" + this.icon + ", text=" + this.text + ")";
    }
}
