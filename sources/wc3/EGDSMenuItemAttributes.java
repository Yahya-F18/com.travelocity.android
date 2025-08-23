package wc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSMenuItemAttributes.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lwc3/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "isHeading", "Lwc3/b;", "graphic", "bottomDivider", "<init>", "(Ljava/lang/String;ZLwc3/b;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Z", "d", "()Z", "Lwc3/b;", "()Lwc3/b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSMenuItemAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC79166b graphic;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean bottomDivider;

    public EGDSMenuItemAttributes(@NotNull String label, boolean z14, AbstractC79166b abstractC79166b, boolean z15) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.isHeading = z14;
        this.graphic = abstractC79166b;
        this.bottomDivider = z15;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getBottomDivider() {
        return this.bottomDivider;
    }

    /* renamed from: b, reason: from getter */
    public final AbstractC79166b getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsHeading() {
        return this.isHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSMenuItemAttributes)) {
            return false;
        }
        EGDSMenuItemAttributes eGDSMenuItemAttributes = (EGDSMenuItemAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSMenuItemAttributes.label) && this.isHeading == eGDSMenuItemAttributes.isHeading && Intrinsics.m123810e(this.graphic, eGDSMenuItemAttributes.graphic) && this.bottomDivider == eGDSMenuItemAttributes.bottomDivider;
    }

    public int hashCode() {
        int iHashCode = ((this.label.hashCode() * 31) + Boolean.hashCode(this.isHeading)) * 31;
        AbstractC79166b abstractC79166b = this.graphic;
        return ((iHashCode + (abstractC79166b == null ? 0 : abstractC79166b.hashCode())) * 31) + Boolean.hashCode(this.bottomDivider);
    }

    @NotNull
    public String toString() {
        return "EGDSMenuItemAttributes(label=" + this.label + ", isHeading=" + this.isHeading + ", graphic=" + this.graphic + ", bottomDivider=" + this.bottomDivider + ")";
    }

    public /* synthetic */ EGDSMenuItemAttributes(String str, boolean z14, AbstractC79166b abstractC79166b, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : abstractC79166b, (i14 & 8) != 0 ? false : z15);
    }
}
