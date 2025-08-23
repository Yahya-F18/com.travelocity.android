package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ldh1/x;", "", "Lge/p6;", "egdsPlainText", "Lge/c9;", "egdsStylizedText", "<init>", "(Lge/p6;Lge/c9;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/p6;", "()Lge/p6;", "b", "Lge/c9;", "()Lge/c9;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.x, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PriceSectionMessageItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsPlainText egdsPlainText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText egdsStylizedText;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceSectionMessageItem() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final EgdsPlainText getEgdsPlainText() {
        return this.egdsPlainText;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStylizedText getEgdsStylizedText() {
        return this.egdsStylizedText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSectionMessageItem)) {
            return false;
        }
        PriceSectionMessageItem priceSectionMessageItem = (PriceSectionMessageItem) other;
        return Intrinsics.m123810e(this.egdsPlainText, priceSectionMessageItem.egdsPlainText) && Intrinsics.m123810e(this.egdsStylizedText, priceSectionMessageItem.egdsStylizedText);
    }

    public int hashCode() {
        EgdsPlainText egdsPlainText = this.egdsPlainText;
        int iHashCode = (egdsPlainText == null ? 0 : egdsPlainText.hashCode()) * 31;
        EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
        return iHashCode + (egdsStylizedText != null ? egdsStylizedText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSectionMessageItem(egdsPlainText=" + this.egdsPlainText + ", egdsStylizedText=" + this.egdsStylizedText + ")";
    }

    public PriceSectionMessageItem(EgdsPlainText egdsPlainText, EgdsStylizedText egdsStylizedText) {
        this.egdsPlainText = egdsPlainText;
        this.egdsStylizedText = egdsStylizedText;
    }

    public /* synthetic */ PriceSectionMessageItem(EgdsPlainText egdsPlainText, EgdsStylizedText egdsStylizedText, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsPlainText, (i14 & 2) != 0 ? null : egdsStylizedText);
    }
}
