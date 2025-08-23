package ci1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.Offers;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b2\u0010\u001bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b.\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b#\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b5\u0010?\u001a\u0004\b3\u0010@¨\u0006A"}, m122960d2 = {"Lci1/p;", "", "Lge/m1;", "bookButton", "Lwk/cb$d;", "createTripAction", "Lwk/cb$e;", "description", "", "offerId", "Lwk/cb$k;", "features", "heading", "", "Lci1/v;", "selections", "Lci1/q;", "priceDetails", "Lci1/c;", "addToTrip", "Lci1/u;", "removeTrip", "Lci1/m;", "modifyTrip", "<init>", "(Lge/m1;Lwk/cb$d;Lwk/cb$e;Ljava/lang/String;Lwk/cb$k;Ljava/lang/String;Ljava/util/List;Lci1/q;Lci1/c;Lci1/u;Lci1/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/m1;", "b", "()Lge/m1;", "Lwk/cb$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwk/cb$d;", "Lwk/cb$e;", "d", "()Lwk/cb$e;", "Ljava/lang/String;", "h", "e", "Lwk/cb$k;", "()Lwk/cb$k;", PhoneLaunchActivity.TAG, "g", "Ljava/util/List;", "k", "()Ljava/util/List;", "Lci1/q;", "i", "()Lci1/q;", "Lci1/c;", "()Lci1/c;", "j", "Lci1/u;", "()Lci1/u;", "Lci1/m;", "()Lci1/m;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class Offers {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsButton bookButton;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Offers.CreateTripAction createTripAction;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Offers.Description description;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String offerId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Offers.Features features;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Selection> selections;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceDetails priceDetails;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AddToTrip addToTrip;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final RemoveTrip removeTrip;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ModifyTrip modifyTrip;

    public Offers(@NotNull EgdsButton bookButton, @NotNull Offers.CreateTripAction createTripAction, Offers.Description description, @NotNull String offerId, Offers.Features features, @NotNull String heading, @NotNull List<Selection> selections, @NotNull PriceDetails priceDetails, AddToTrip addToTrip, RemoveTrip removeTrip, ModifyTrip modifyTrip) {
        Intrinsics.checkNotNullParameter(bookButton, "bookButton");
        Intrinsics.checkNotNullParameter(createTripAction, "createTripAction");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        this.bookButton = bookButton;
        this.createTripAction = createTripAction;
        this.description = description;
        this.offerId = offerId;
        this.features = features;
        this.heading = heading;
        this.selections = selections;
        this.priceDetails = priceDetails;
        this.addToTrip = addToTrip;
        this.removeTrip = removeTrip;
        this.modifyTrip = modifyTrip;
    }

    /* renamed from: a, reason: from getter */
    public final AddToTrip getAddToTrip() {
        return this.addToTrip;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EgdsButton getBookButton() {
        return this.bookButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Offers.CreateTripAction getCreateTripAction() {
        return this.createTripAction;
    }

    /* renamed from: d, reason: from getter */
    public final Offers.Description getDescription() {
        return this.description;
    }

    /* renamed from: e, reason: from getter */
    public final Offers.Features getFeatures() {
        return this.features;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offers)) {
            return false;
        }
        Offers offers = (Offers) other;
        return Intrinsics.m123810e(this.bookButton, offers.bookButton) && Intrinsics.m123810e(this.createTripAction, offers.createTripAction) && Intrinsics.m123810e(this.description, offers.description) && Intrinsics.m123810e(this.offerId, offers.offerId) && Intrinsics.m123810e(this.features, offers.features) && Intrinsics.m123810e(this.heading, offers.heading) && Intrinsics.m123810e(this.selections, offers.selections) && Intrinsics.m123810e(this.priceDetails, offers.priceDetails) && Intrinsics.m123810e(this.addToTrip, offers.addToTrip) && Intrinsics.m123810e(this.removeTrip, offers.removeTrip) && Intrinsics.m123810e(this.modifyTrip, offers.modifyTrip);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: g, reason: from getter */
    public final ModifyTrip getModifyTrip() {
        return this.modifyTrip;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    public int hashCode() {
        int iHashCode = ((this.bookButton.hashCode() * 31) + this.createTripAction.hashCode()) * 31;
        Offers.Description description = this.description;
        int iHashCode2 = (((iHashCode + (description == null ? 0 : description.hashCode())) * 31) + this.offerId.hashCode()) * 31;
        Offers.Features features = this.features;
        int iHashCode3 = (((((((iHashCode2 + (features == null ? 0 : features.hashCode())) * 31) + this.heading.hashCode()) * 31) + this.selections.hashCode()) * 31) + this.priceDetails.hashCode()) * 31;
        AddToTrip addToTrip = this.addToTrip;
        int iHashCode4 = (iHashCode3 + (addToTrip == null ? 0 : addToTrip.hashCode())) * 31;
        RemoveTrip removeTrip = this.removeTrip;
        int iHashCode5 = (iHashCode4 + (removeTrip == null ? 0 : removeTrip.hashCode())) * 31;
        ModifyTrip modifyTrip = this.modifyTrip;
        return iHashCode5 + (modifyTrip != null ? modifyTrip.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final PriceDetails getPriceDetails() {
        return this.priceDetails;
    }

    /* renamed from: j, reason: from getter */
    public final RemoveTrip getRemoveTrip() {
        return this.removeTrip;
    }

    @NotNull
    /* renamed from: k */
    public final List<Selection> m33685k() {
        return this.selections;
    }

    @NotNull
    public String toString() {
        return "Offers(bookButton=" + this.bookButton + ", createTripAction=" + this.createTripAction + ", description=" + this.description + ", offerId=" + this.offerId + ", features=" + this.features + ", heading=" + this.heading + ", selections=" + this.selections + ", priceDetails=" + this.priceDetails + ", addToTrip=" + this.addToTrip + ", removeTrip=" + this.removeTrip + ", modifyTrip=" + this.modifyTrip + ")";
    }
}
