package com.expedia.cars.data.dropoff;

import com.expedia.cars.utils.CarConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.j63;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffSelection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/DetailsContext;", "", "", CarConstants.CAR_OFFER_TOKEN, "continuationContextualId", "Lmd0/j63;", "rewardPointsSelection", "", "selectedAccessories", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/j63;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/j63;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/j63;Ljava/util/List;)Lcom/expedia/cars/data/dropoff/DetailsContext;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCarOfferToken", "getContinuationContextualId", "Lmd0/j63;", "getRewardPointsSelection", "Ljava/util/List;", "getSelectedAccessories", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DetailsContext {
    public static final int $stable = 8;

    @NotNull
    private final String carOfferToken;
    private final String continuationContextualId;
    private final j63 rewardPointsSelection;
    private final List<String> selectedAccessories;

    public DetailsContext(@NotNull String carOfferToken, String str, j63 j63Var, List<String> list) {
        Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
        this.carOfferToken = carOfferToken;
        this.continuationContextualId = str;
        this.rewardPointsSelection = j63Var;
        this.selectedAccessories = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailsContext copy$default(DetailsContext detailsContext, String str, String str2, j63 j63Var, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = detailsContext.carOfferToken;
        }
        if ((i14 & 2) != 0) {
            str2 = detailsContext.continuationContextualId;
        }
        if ((i14 & 4) != 0) {
            j63Var = detailsContext.rewardPointsSelection;
        }
        if ((i14 & 8) != 0) {
            list = detailsContext.selectedAccessories;
        }
        return detailsContext.copy(str, str2, j63Var, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCarOfferToken() {
        return this.carOfferToken;
    }

    /* renamed from: component2, reason: from getter */
    public final String getContinuationContextualId() {
        return this.continuationContextualId;
    }

    /* renamed from: component3, reason: from getter */
    public final j63 getRewardPointsSelection() {
        return this.rewardPointsSelection;
    }

    public final List<String> component4() {
        return this.selectedAccessories;
    }

    @NotNull
    public final DetailsContext copy(@NotNull String carOfferToken, String continuationContextualId, j63 rewardPointsSelection, List<String> selectedAccessories) {
        Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
        return new DetailsContext(carOfferToken, continuationContextualId, rewardPointsSelection, selectedAccessories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsContext)) {
            return false;
        }
        DetailsContext detailsContext = (DetailsContext) other;
        return Intrinsics.m123810e(this.carOfferToken, detailsContext.carOfferToken) && Intrinsics.m123810e(this.continuationContextualId, detailsContext.continuationContextualId) && this.rewardPointsSelection == detailsContext.rewardPointsSelection && Intrinsics.m123810e(this.selectedAccessories, detailsContext.selectedAccessories);
    }

    @NotNull
    public final String getCarOfferToken() {
        return this.carOfferToken;
    }

    public final String getContinuationContextualId() {
        return this.continuationContextualId;
    }

    public final j63 getRewardPointsSelection() {
        return this.rewardPointsSelection;
    }

    public final List<String> getSelectedAccessories() {
        return this.selectedAccessories;
    }

    public int hashCode() {
        int iHashCode = this.carOfferToken.hashCode() * 31;
        String str = this.continuationContextualId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        j63 j63Var = this.rewardPointsSelection;
        int iHashCode3 = (iHashCode2 + (j63Var == null ? 0 : j63Var.hashCode())) * 31;
        List<String> list = this.selectedAccessories;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetailsContext(carOfferToken=" + this.carOfferToken + ", continuationContextualId=" + this.continuationContextualId + ", rewardPointsSelection=" + this.rewardPointsSelection + ", selectedAccessories=" + this.selectedAccessories + ")";
    }
}
