package no1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;

/* compiled from: AffirmWrapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lno1/k;", "", "Lx1/d;", "primaryText", "", "linkText", "", "showPrequal", "<init>", "(Lx1/d;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "b", "()Lx1/d;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: no1.k, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AffirmPromotionalMessagingProcessedData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final C81400d primaryText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String linkText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showPrequal;

    public AffirmPromotionalMessagingProcessedData(C81400d c81400d, String str, boolean z14) {
        this.primaryText = c81400d;
        this.linkText = str;
        this.showPrequal = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    /* renamed from: b, reason: from getter */
    public final C81400d getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowPrequal() {
        return this.showPrequal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffirmPromotionalMessagingProcessedData)) {
            return false;
        }
        AffirmPromotionalMessagingProcessedData affirmPromotionalMessagingProcessedData = (AffirmPromotionalMessagingProcessedData) other;
        return Intrinsics.m123810e(this.primaryText, affirmPromotionalMessagingProcessedData.primaryText) && Intrinsics.m123810e(this.linkText, affirmPromotionalMessagingProcessedData.linkText) && this.showPrequal == affirmPromotionalMessagingProcessedData.showPrequal;
    }

    public int hashCode() {
        C81400d c81400d = this.primaryText;
        int iHashCode = (c81400d == null ? 0 : c81400d.hashCode()) * 31;
        String str = this.linkText;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.showPrequal);
    }

    @NotNull
    public String toString() {
        C81400d c81400d = this.primaryText;
        return "AffirmPromotionalMessagingProcessedData(primaryText=" + ((Object) c81400d) + ", linkText=" + this.linkText + ", showPrequal=" + this.showPrequal + ")";
    }
}
