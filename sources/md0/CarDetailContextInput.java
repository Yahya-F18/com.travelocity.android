package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetailContextInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r0\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001eR%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r0\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b$\u0010\u001e¨\u0006%"}, m122960d2 = {"Lmd0/ov;", "", "", CarConstants.CAR_OFFER_TOKEN, "Lma/w0;", "continuationContextualId", "Lmd0/zu;", "optionAction", "optionToken", "originalDeeplink", "principalToken", "Lmd0/j63;", "rewardPointsSelection", "", "selectedAccessories", "<init>", "(Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ov, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CarDetailContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String carOfferToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> continuationContextualId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC52003zu> optionAction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> optionToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> originalDeeplink;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> principalToken;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<j63> rewardPointsSelection;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> selectedAccessories;

    /* JADX WARN: Multi-variable type inference failed */
    public CarDetailContextInput(@NotNull String carOfferToken, @NotNull AbstractC46506w0<String> continuationContextualId, @NotNull AbstractC46506w0<? extends EnumC52003zu> optionAction, @NotNull AbstractC46506w0<String> optionToken, @NotNull AbstractC46506w0<String> originalDeeplink, @NotNull AbstractC46506w0<String> principalToken, @NotNull AbstractC46506w0<? extends j63> rewardPointsSelection, @NotNull AbstractC46506w0<? extends List<String>> selectedAccessories) {
        Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
        Intrinsics.checkNotNullParameter(continuationContextualId, "continuationContextualId");
        Intrinsics.checkNotNullParameter(optionAction, "optionAction");
        Intrinsics.checkNotNullParameter(optionToken, "optionToken");
        Intrinsics.checkNotNullParameter(originalDeeplink, "originalDeeplink");
        Intrinsics.checkNotNullParameter(principalToken, "principalToken");
        Intrinsics.checkNotNullParameter(rewardPointsSelection, "rewardPointsSelection");
        Intrinsics.checkNotNullParameter(selectedAccessories, "selectedAccessories");
        this.carOfferToken = carOfferToken;
        this.continuationContextualId = continuationContextualId;
        this.optionAction = optionAction;
        this.optionToken = optionToken;
        this.originalDeeplink = originalDeeplink;
        this.principalToken = principalToken;
        this.rewardPointsSelection = rewardPointsSelection;
        this.selectedAccessories = selectedAccessories;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCarOfferToken() {
        return this.carOfferToken;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m155239b() {
        return this.continuationContextualId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<EnumC52003zu> m155240c() {
        return this.optionAction;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m155241d() {
        return this.optionToken;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m155242e() {
        return this.originalDeeplink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDetailContextInput)) {
            return false;
        }
        CarDetailContextInput carDetailContextInput = (CarDetailContextInput) other;
        return Intrinsics.m123810e(this.carOfferToken, carDetailContextInput.carOfferToken) && Intrinsics.m123810e(this.continuationContextualId, carDetailContextInput.continuationContextualId) && Intrinsics.m123810e(this.optionAction, carDetailContextInput.optionAction) && Intrinsics.m123810e(this.optionToken, carDetailContextInput.optionToken) && Intrinsics.m123810e(this.originalDeeplink, carDetailContextInput.originalDeeplink) && Intrinsics.m123810e(this.principalToken, carDetailContextInput.principalToken) && Intrinsics.m123810e(this.rewardPointsSelection, carDetailContextInput.rewardPointsSelection) && Intrinsics.m123810e(this.selectedAccessories, carDetailContextInput.selectedAccessories);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m155243f() {
        return this.principalToken;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<j63> m155244g() {
        return this.rewardPointsSelection;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<List<String>> m155245h() {
        return this.selectedAccessories;
    }

    public int hashCode() {
        return (((((((((((((this.carOfferToken.hashCode() * 31) + this.continuationContextualId.hashCode()) * 31) + this.optionAction.hashCode()) * 31) + this.optionToken.hashCode()) * 31) + this.originalDeeplink.hashCode()) * 31) + this.principalToken.hashCode()) * 31) + this.rewardPointsSelection.hashCode()) * 31) + this.selectedAccessories.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarDetailContextInput(carOfferToken=" + this.carOfferToken + ", continuationContextualId=" + this.continuationContextualId + ", optionAction=" + this.optionAction + ", optionToken=" + this.optionToken + ", originalDeeplink=" + this.originalDeeplink + ", principalToken=" + this.principalToken + ", rewardPointsSelection=" + this.rewardPointsSelection + ", selectedAccessories=" + this.selectedAccessories + ")";
    }

    public /* synthetic */ CarDetailContextInput(String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}
