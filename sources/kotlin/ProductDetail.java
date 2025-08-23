package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldh1/z;", "Ljava/io/Serializable;", "Lge/n7;", "egdsSpannableText", "Lge/p6;", "egdsPlainText", "<init>", "(Lge/n7;Lge/p6;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lge/n7;", "b", "()Lge/n7;", "e", "Lge/p6;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/p6;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.z, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ProductDetail implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsSpannableText egdsSpannableText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsPlainText egdsPlainText;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductDetail() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final EgdsPlainText getEgdsPlainText() {
        return this.egdsPlainText;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsSpannableText getEgdsSpannableText() {
        return this.egdsSpannableText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetail)) {
            return false;
        }
        ProductDetail productDetail = (ProductDetail) other;
        return Intrinsics.m123810e(this.egdsSpannableText, productDetail.egdsSpannableText) && Intrinsics.m123810e(this.egdsPlainText, productDetail.egdsPlainText);
    }

    public int hashCode() {
        EgdsSpannableText egdsSpannableText = this.egdsSpannableText;
        int iHashCode = (egdsSpannableText == null ? 0 : egdsSpannableText.hashCode()) * 31;
        EgdsPlainText egdsPlainText = this.egdsPlainText;
        return iHashCode + (egdsPlainText != null ? egdsPlainText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductDetail(egdsSpannableText=" + this.egdsSpannableText + ", egdsPlainText=" + this.egdsPlainText + ")";
    }

    public ProductDetail(EgdsSpannableText egdsSpannableText, EgdsPlainText egdsPlainText) {
        this.egdsSpannableText = egdsSpannableText;
        this.egdsPlainText = egdsPlainText;
    }

    public /* synthetic */ ProductDetail(EgdsSpannableText egdsSpannableText, EgdsPlainText egdsPlainText, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSpannableText, (i14 & 2) != 0 ? null : egdsPlainText);
    }
}
