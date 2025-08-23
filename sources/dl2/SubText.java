package dl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0019\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldl2/k2;", "", "", "subTitle", "discountTitle", "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/sn3;", "()Lmd0/sn3;", "g", "(Lmd0/sn3;)V", "d", "Lmd0/tn3;", "()Lmd0/tn3;", "h", "(Lmd0/tn3;)V", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.k2, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SubText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String subTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String discountTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public sn3 theme;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public tn3 weight;

    public SubText() {
        this(null, null, null, null, 15, null);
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

    /* renamed from: d, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    /* renamed from: e */
    public final void m65344e(String str) {
        this.discountTitle = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubText)) {
            return false;
        }
        SubText subText = (SubText) other;
        return Intrinsics.m123810e(this.subTitle, subText.subTitle) && Intrinsics.m123810e(this.discountTitle, subText.discountTitle) && this.theme == subText.theme && this.weight == subText.weight;
    }

    /* renamed from: f */
    public final void m65345f(String str) {
        this.subTitle = str;
    }

    /* renamed from: g */
    public final void m65346g(sn3 sn3Var) {
        this.theme = sn3Var;
    }

    /* renamed from: h */
    public final void m65347h(tn3 tn3Var) {
        this.weight = tn3Var;
    }

    public int hashCode() {
        String str = this.subTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.discountTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        sn3 sn3Var = this.theme;
        int iHashCode3 = (iHashCode2 + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        return iHashCode3 + (tn3Var != null ? tn3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SubText(subTitle=" + this.subTitle + ", discountTitle=" + this.discountTitle + ", theme=" + this.theme + ", weight=" + this.weight + ")";
    }

    public SubText(String str, String str2, sn3 sn3Var, tn3 tn3Var) {
        this.subTitle = str;
        this.discountTitle = str2;
        this.theme = sn3Var;
        this.weight = tn3Var;
    }

    public /* synthetic */ SubText(String str, String str2, sn3 sn3Var, tn3 tn3Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : sn3Var, (i14 & 8) != 0 ? null : tn3Var);
    }
}
