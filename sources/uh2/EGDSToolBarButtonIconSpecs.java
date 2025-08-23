package uh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomToolbarButton.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Luh2/v;", "", "", "iconSize", "iconSpacing", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uh2.v, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class EGDSToolBarButtonIconSpecs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int iconSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int iconSpacing;

    public EGDSToolBarButtonIconSpecs(int i14, int i15) {
        this.iconSize = i14;
        this.iconSpacing = i15;
    }

    /* renamed from: a, reason: from getter */
    public final int getIconSize() {
        return this.iconSize;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconSpacing() {
        return this.iconSpacing;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolBarButtonIconSpecs)) {
            return false;
        }
        EGDSToolBarButtonIconSpecs eGDSToolBarButtonIconSpecs = (EGDSToolBarButtonIconSpecs) other;
        return this.iconSize == eGDSToolBarButtonIconSpecs.iconSize && this.iconSpacing == eGDSToolBarButtonIconSpecs.iconSpacing;
    }

    public int hashCode() {
        return (Integer.hashCode(this.iconSize) * 31) + Integer.hashCode(this.iconSpacing);
    }

    @NotNull
    public String toString() {
        return "EGDSToolBarButtonIconSpecs(iconSize=" + this.iconSize + ", iconSpacing=" + this.iconSpacing + ")";
    }

    public /* synthetic */ EGDSToolBarButtonIconSpecs(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i16 & 2) != 0 ? 0 : i15);
    }
}
