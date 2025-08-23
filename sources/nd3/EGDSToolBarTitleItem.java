package nd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolBarAttributes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lnd3/w;", "", "", "titleText", "subTitleText", "", "ratingValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/Float;", "()Ljava/lang/Float;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.w, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSToolBarTitleItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String titleText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subTitleText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Float ratingValue;

    public EGDSToolBarTitleItem(@NotNull String titleText, String str, Float f14) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.titleText = titleText;
        this.subTitleText = str;
        this.ratingValue = f14;
    }

    /* renamed from: a, reason: from getter */
    public final Float getRatingValue() {
        return this.ratingValue;
    }

    /* renamed from: b, reason: from getter */
    public final String getSubTitleText() {
        return this.subTitleText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolBarTitleItem)) {
            return false;
        }
        EGDSToolBarTitleItem eGDSToolBarTitleItem = (EGDSToolBarTitleItem) other;
        return Intrinsics.m123810e(this.titleText, eGDSToolBarTitleItem.titleText) && Intrinsics.m123810e(this.subTitleText, eGDSToolBarTitleItem.subTitleText) && Intrinsics.m123810e(this.ratingValue, eGDSToolBarTitleItem.ratingValue);
    }

    public int hashCode() {
        int iHashCode = this.titleText.hashCode() * 31;
        String str = this.subTitleText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f14 = this.ratingValue;
        return iHashCode2 + (f14 != null ? f14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSToolBarTitleItem(titleText=" + this.titleText + ", subTitleText=" + this.subTitleText + ", ratingValue=" + this.ratingValue + ")";
    }

    public /* synthetic */ EGDSToolBarTitleItem(String str, String str2, Float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : f14);
    }
}
