package xk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0017\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lxk2/j;", "", "", "subTitle", "discountTitle", "Lmd0/sn3;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/sn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", "(Ljava/lang/String;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/sn3;", "()Lmd0/sn3;", PhoneLaunchActivity.TAG, "(Lmd0/sn3;)V", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SubText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String subTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String discountTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public sn3 theme;

    public SubText() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getDiscountTitle() {
        return this.discountTitle;
    }

    /* renamed from: b, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: c, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    /* renamed from: d */
    public final void m262422d(String str) {
        this.discountTitle = str;
    }

    /* renamed from: e */
    public final void m262423e(String str) {
        this.subTitle = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubText)) {
            return false;
        }
        SubText subText = (SubText) other;
        return Intrinsics.m123810e(this.subTitle, subText.subTitle) && Intrinsics.m123810e(this.discountTitle, subText.discountTitle) && this.theme == subText.theme;
    }

    /* renamed from: f */
    public final void m262424f(sn3 sn3Var) {
        this.theme = sn3Var;
    }

    public int hashCode() {
        String str = this.subTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.discountTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        sn3 sn3Var = this.theme;
        return iHashCode2 + (sn3Var != null ? sn3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SubText(subTitle=" + this.subTitle + ", discountTitle=" + this.discountTitle + ", theme=" + this.theme + ")";
    }

    public SubText(String str, String str2, sn3 sn3Var) {
        this.subTitle = str;
        this.discountTitle = str2;
        this.theme = sn3Var;
    }

    public /* synthetic */ SubText(String str, String str2, sn3 sn3Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : sn3Var);
    }
}
