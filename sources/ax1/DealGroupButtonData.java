package ax1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealGroupButtonData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001e\u0010\fR\u001a\u0010$\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0015\u0010#¨\u0006%"}, m122960d2 = {"Lax1/b;", "Lax1/s;", "", "buttonLabel", "Lmd0/ge3;", "dealSearchCriteria", "", "Lke/l;", "onClickAnalytics", "<init>", "(Ljava/lang/String;Lmd0/ge3;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/ge3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/ge3;", "Ljava/util/List;", "d", "()Ljava/util/List;", "getId", "id", "Lax1/m;", "e", "Lax1/m;", "()Lax1/m;", "itemType", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealGroupButtonData implements InterfaceC5670s {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ShoppingSearchCriteriaInput dealSearchCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> onClickAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC5664m itemType;

    public DealGroupButtonData(@NotNull String buttonLabel, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, @NotNull List<ClientSideAnalytics> onClickAnalytics) {
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        Intrinsics.checkNotNullParameter(onClickAnalytics, "onClickAnalytics");
        this.buttonLabel = buttonLabel;
        this.dealSearchCriteria = shoppingSearchCriteriaInput;
        this.onClickAnalytics = onClickAnalytics;
        this.id = "see_all_deals";
        this.itemType = EnumC5664m.f30171h;
    }

    @Override // ax1.InterfaceC5666o
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC5664m getItemType() {
        return this.itemType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public String getButtonLabel() {
        return this.buttonLabel;
    }

    /* renamed from: c, reason: from getter */
    public final ShoppingSearchCriteriaInput getDealSearchCriteria() {
        return this.dealSearchCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final List<ClientSideAnalytics> m25855d() {
        return this.onClickAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealGroupButtonData)) {
            return false;
        }
        DealGroupButtonData dealGroupButtonData = (DealGroupButtonData) other;
        return Intrinsics.m123810e(this.buttonLabel, dealGroupButtonData.buttonLabel) && Intrinsics.m123810e(this.dealSearchCriteria, dealGroupButtonData.dealSearchCriteria) && Intrinsics.m123810e(this.onClickAnalytics, dealGroupButtonData.onClickAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.buttonLabel.hashCode() * 31;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.dealSearchCriteria;
        return ((iHashCode + (shoppingSearchCriteriaInput == null ? 0 : shoppingSearchCriteriaInput.hashCode())) * 31) + this.onClickAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealGroupButtonData(buttonLabel=" + this.buttonLabel + ", dealSearchCriteria=" + this.dealSearchCriteria + ", onClickAnalytics=" + this.onClickAnalytics + ")";
    }
}
