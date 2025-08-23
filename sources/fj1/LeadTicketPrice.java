package fj1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPriceLockup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDisclaimerDialogObject;

/* compiled from: ActivitySearchResult.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lfj1/l;", "", "Lge/r6;", "priceLockup", "Lwk/v0;", "disclaimer", "<init>", "(Lge/r6;Lwk/v0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/r6;", "b", "()Lge/r6;", "Lwk/v0;", "()Lwk/v0;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.l, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LeadTicketPrice {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsPriceLockup priceLockup;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivityDisclaimerDialogObject disclaimer;

    public LeadTicketPrice(EgdsPriceLockup egdsPriceLockup, ActivityDisclaimerDialogObject activityDisclaimerDialogObject) {
        this.priceLockup = egdsPriceLockup;
        this.disclaimer = activityDisclaimerDialogObject;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityDisclaimerDialogObject getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsPriceLockup getPriceLockup() {
        return this.priceLockup;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeadTicketPrice)) {
            return false;
        }
        LeadTicketPrice leadTicketPrice = (LeadTicketPrice) other;
        return Intrinsics.m123810e(this.priceLockup, leadTicketPrice.priceLockup) && Intrinsics.m123810e(this.disclaimer, leadTicketPrice.disclaimer);
    }

    public int hashCode() {
        EgdsPriceLockup egdsPriceLockup = this.priceLockup;
        int iHashCode = (egdsPriceLockup == null ? 0 : egdsPriceLockup.hashCode()) * 31;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject = this.disclaimer;
        return iHashCode + (activityDisclaimerDialogObject != null ? activityDisclaimerDialogObject.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LeadTicketPrice(priceLockup=" + this.priceLockup + ", disclaimer=" + this.disclaimer + ")";
    }
}
