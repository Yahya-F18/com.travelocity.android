package nd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolBarButton.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lnd3/b;", "", "", "iconRes", "", "iconContentDescription", "onClickLabel", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getOnClickLabel", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSToolBarActionIcon {

    /* renamed from: d */
    public static final int f217379d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer iconRes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String iconContentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String onClickLabel;

    public EGDSToolBarActionIcon() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getIconRes() {
        return this.iconRes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolBarActionIcon)) {
            return false;
        }
        EGDSToolBarActionIcon eGDSToolBarActionIcon = (EGDSToolBarActionIcon) other;
        return Intrinsics.m123810e(this.iconRes, eGDSToolBarActionIcon.iconRes) && Intrinsics.m123810e(this.iconContentDescription, eGDSToolBarActionIcon.iconContentDescription) && Intrinsics.m123810e(this.onClickLabel, eGDSToolBarActionIcon.onClickLabel);
    }

    public int hashCode() {
        Integer num = this.iconRes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.iconContentDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.onClickLabel;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSToolBarActionIcon(iconRes=" + this.iconRes + ", iconContentDescription=" + this.iconContentDescription + ", onClickLabel=" + this.onClickLabel + ")";
    }

    public EGDSToolBarActionIcon(Integer num, String str, String str2) {
        this.iconRes = num;
        this.iconContentDescription = str;
        this.onClickLabel = str2;
    }

    public /* synthetic */ EGDSToolBarActionIcon(Integer num, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2);
    }
}
