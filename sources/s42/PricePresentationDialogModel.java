package s42;

import b52.DisclaimersCollection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightDetailPriceSummary;
import p415lq.FlightsAnalytics;
import p587rx.PricePresentation;

/* compiled from: PricePresentationDialogModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b\u0019\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b \u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b\u001c\u0010)¨\u0006*"}, m122960d2 = {"Ls42/a;", "", "", "title", "Lrx/sc;", "pricePresentation", "Ldq/i$j;", "signInMessagingCard", "Lb52/a;", "disclaimersCollection", "Lke/l;", "displayAnalytics", "Llq/q2;", "dismissAnalytics", "<init>", "(Ljava/lang/String;Lrx/sc;Ldq/i$j;Lb52/a;Lke/l;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lrx/sc;", "d", "()Lrx/sc;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ldq/i$j;", "e", "()Ldq/i$j;", "Lb52/a;", "()Lb52/a;", "Lke/l;", "()Lke/l;", "Llq/q2;", "()Llq/q2;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s42.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PricePresentationDialogModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PricePresentation pricePresentation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightDetailPriceSummary.SignInMessagingCard signInMessagingCard;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DisclaimersCollection disclaimersCollection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics displayAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAnalytics dismissAnalytics;

    public PricePresentationDialogModel(@NotNull String title, @NotNull PricePresentation pricePresentation, FlightDetailPriceSummary.SignInMessagingCard jVar, @NotNull DisclaimersCollection disclaimersCollection, ClientSideAnalytics clientSideAnalytics, @NotNull FlightsAnalytics dismissAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
        Intrinsics.checkNotNullParameter(disclaimersCollection, "disclaimersCollection");
        Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
        this.title = title;
        this.pricePresentation = pricePresentation;
        this.signInMessagingCard = jVar;
        this.disclaimersCollection = disclaimersCollection;
        this.displayAnalytics = clientSideAnalytics;
        this.dismissAnalytics = dismissAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DisclaimersCollection getDisclaimersCollection() {
        return this.disclaimersCollection;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PricePresentation getPricePresentation() {
        return this.pricePresentation;
    }

    /* renamed from: e, reason: from getter */
    public final FlightDetailPriceSummary.SignInMessagingCard getSignInMessagingCard() {
        return this.signInMessagingCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationDialogModel)) {
            return false;
        }
        PricePresentationDialogModel pricePresentationDialogModel = (PricePresentationDialogModel) other;
        return Intrinsics.m123810e(this.title, pricePresentationDialogModel.title) && Intrinsics.m123810e(this.pricePresentation, pricePresentationDialogModel.pricePresentation) && Intrinsics.m123810e(this.signInMessagingCard, pricePresentationDialogModel.signInMessagingCard) && Intrinsics.m123810e(this.disclaimersCollection, pricePresentationDialogModel.disclaimersCollection) && Intrinsics.m123810e(this.displayAnalytics, pricePresentationDialogModel.displayAnalytics) && Intrinsics.m123810e(this.dismissAnalytics, pricePresentationDialogModel.dismissAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.pricePresentation.hashCode()) * 31;
        FlightDetailPriceSummary.SignInMessagingCard jVar = this.signInMessagingCard;
        int iHashCode2 = (((iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31) + this.disclaimersCollection.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.displayAnalytics;
        return ((iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0)) * 31) + this.dismissAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricePresentationDialogModel(title=" + this.title + ", pricePresentation=" + this.pricePresentation + ", signInMessagingCard=" + this.signInMessagingCard + ", disclaimersCollection=" + this.disclaimersCollection + ", displayAnalytics=" + this.displayAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
    }
}
