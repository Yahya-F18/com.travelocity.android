package ax1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsOfferCardData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u001c\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lax1/v;", "Lax1/d;", "Lge/c9;", "dealsUnavailableLabel", "<init>", "(Lge/c9;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/c9;", "b", "()Lge/c9;", "Ljava/lang/String;", "getId", "id", "Lax1/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lax1/m;", "()Lax1/m;", "itemType", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.v, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsUnavailableCardData implements InterfaceC5655d {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsStylizedText dealsUnavailableLabel;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC5664m itemType;

    public DealsUnavailableCardData(@NotNull EgdsStylizedText dealsUnavailableLabel) {
        Intrinsics.checkNotNullParameter(dealsUnavailableLabel, "dealsUnavailableLabel");
        this.dealsUnavailableLabel = dealsUnavailableLabel;
        this.id = "deal_unavailable_card";
        this.itemType = EnumC5664m.f30168e;
    }

    @Override // ax1.InterfaceC5666o
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC5664m getItemType() {
        return this.itemType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EgdsStylizedText getDealsUnavailableLabel() {
        return this.dealsUnavailableLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealsUnavailableCardData) && Intrinsics.m123810e(this.dealsUnavailableLabel, ((DealsUnavailableCardData) other).dealsUnavailableLabel);
    }

    public int hashCode() {
        return this.dealsUnavailableLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsUnavailableCardData(dealsUnavailableLabel=" + this.dealsUnavailableLabel + ")";
    }
}
