package uh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd3.AbstractC54951c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomToolbarButton.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, m122960d2 = {"Luh2/t;", "", "Lnd3/c;", "iconContent", "", "iconContentDescription", "onClickLabel", "<init>", "(Lnd3/c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnd3/c;", "()Lnd3/c;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getOnClickLabel", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uh2.t, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class EGDSToolBarActionIconElement {

    /* renamed from: d */
    public static final int f306470d = AbstractC54951c.f217383a;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC54951c iconContent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String iconContentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String onClickLabel;

    public EGDSToolBarActionIconElement(@NotNull AbstractC54951c iconContent, String str, String str2) {
        Intrinsics.checkNotNullParameter(iconContent, "iconContent");
        this.iconContent = iconContent;
        this.iconContentDescription = str;
        this.onClickLabel = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC54951c getIconContent() {
        return this.iconContent;
    }

    /* renamed from: b, reason: from getter */
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolBarActionIconElement)) {
            return false;
        }
        EGDSToolBarActionIconElement eGDSToolBarActionIconElement = (EGDSToolBarActionIconElement) other;
        return Intrinsics.m123810e(this.iconContent, eGDSToolBarActionIconElement.iconContent) && Intrinsics.m123810e(this.iconContentDescription, eGDSToolBarActionIconElement.iconContentDescription) && Intrinsics.m123810e(this.onClickLabel, eGDSToolBarActionIconElement.onClickLabel);
    }

    public int hashCode() {
        int iHashCode = this.iconContent.hashCode() * 31;
        String str = this.iconContentDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.onClickLabel;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSToolBarActionIconElement(iconContent=" + this.iconContent + ", iconContentDescription=" + this.iconContentDescription + ", onClickLabel=" + this.onClickLabel + ")";
    }

    public /* synthetic */ EGDSToolBarActionIconElement(AbstractC54951c abstractC54951c, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC54951c, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2);
    }
}
