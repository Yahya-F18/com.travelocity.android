package tl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC52003zu;
import md0.j63;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetailContext.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)¨\u0006*"}, m122960d2 = {"Ltl/x;", "Lma/m0;", "", CarConstants.CAR_OFFER_TOKEN, "continuationContextualId", "optionToken", "principalToken", "", "selectedAccessories", "Lmd0/zu;", "optionAction", "Lmd0/j63;", "rewardPointsSelection", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/zu;Lmd0/j63;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "g", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "Lmd0/zu;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/zu;", "j", "Lmd0/j63;", "()Lmd0/j63;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.x, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarDetailContext implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String carOfferToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String continuationContextualId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String optionToken;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String principalToken;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<String> selectedAccessories;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EnumC52003zu optionAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final j63 rewardPointsSelection;

    public CarDetailContext(@NotNull String carOfferToken, String str, String str2, String str3, List<String> list, EnumC52003zu enumC52003zu, j63 j63Var) {
        Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
        this.carOfferToken = carOfferToken;
        this.continuationContextualId = str;
        this.optionToken = str2;
        this.principalToken = str3;
        this.selectedAccessories = list;
        this.optionAction = enumC52003zu;
        this.rewardPointsSelection = j63Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCarOfferToken() {
        return this.carOfferToken;
    }

    /* renamed from: b, reason: from getter */
    public final String getContinuationContextualId() {
        return this.continuationContextualId;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC52003zu getOptionAction() {
        return this.optionAction;
    }

    /* renamed from: d, reason: from getter */
    public final String getOptionToken() {
        return this.optionToken;
    }

    /* renamed from: e, reason: from getter */
    public final String getPrincipalToken() {
        return this.principalToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDetailContext)) {
            return false;
        }
        CarDetailContext carDetailContext = (CarDetailContext) other;
        return Intrinsics.m123810e(this.carOfferToken, carDetailContext.carOfferToken) && Intrinsics.m123810e(this.continuationContextualId, carDetailContext.continuationContextualId) && Intrinsics.m123810e(this.optionToken, carDetailContext.optionToken) && Intrinsics.m123810e(this.principalToken, carDetailContext.principalToken) && Intrinsics.m123810e(this.selectedAccessories, carDetailContext.selectedAccessories) && this.optionAction == carDetailContext.optionAction && this.rewardPointsSelection == carDetailContext.rewardPointsSelection;
    }

    /* renamed from: f, reason: from getter */
    public final j63 getRewardPointsSelection() {
        return this.rewardPointsSelection;
    }

    /* renamed from: g */
    public final List<String> m230661g() {
        return this.selectedAccessories;
    }

    public int hashCode() {
        int iHashCode = this.carOfferToken.hashCode() * 31;
        String str = this.continuationContextualId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.optionToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.principalToken;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.selectedAccessories;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        EnumC52003zu enumC52003zu = this.optionAction;
        int iHashCode6 = (iHashCode5 + (enumC52003zu == null ? 0 : enumC52003zu.hashCode())) * 31;
        j63 j63Var = this.rewardPointsSelection;
        return iHashCode6 + (j63Var != null ? j63Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarDetailContext(carOfferToken=" + this.carOfferToken + ", continuationContextualId=" + this.continuationContextualId + ", optionToken=" + this.optionToken + ", principalToken=" + this.principalToken + ", selectedAccessories=" + this.selectedAccessories + ", optionAction=" + this.optionAction + ", rewardPointsSelection=" + this.rewardPointsSelection + ")";
    }
}
