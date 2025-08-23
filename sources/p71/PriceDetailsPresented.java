package p71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsPresented.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Lp71/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Lp71/b;", "event", "Lp71/d;", "identifiers", "Lp71/c;", "experience", "", "Lp71/g;", "productList", "Lp71/a;", "checkout", "<init>", "(Lp71/b;Lp71/d;Lp71/c;[Lp71/g;Lp71/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lp71/b;", "getEvent", "()Lp71/b;", "setEvent", "(Lp71/b;)V", "e", "Lp71/d;", "getIdentifiers", "()Lp71/d;", "setIdentifiers", "(Lp71/d;)V", PhoneLaunchActivity.TAG, "Lp71/c;", "getExperience", "()Lp71/c;", "setExperience", "(Lp71/c;)V", "g", "[Lp71/g;", "getProductList", "()[Lp71/g;", "setProductList", "([Lp71/g;)V", "h", "Lp71/a;", "getCheckout", "()Lp71/a;", "setCheckout", "(Lp71/a;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p71.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class PriceDetailsPresented implements Event {

    /* renamed from: j */
    public static final int f237084j = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("identifiers")
    @NotNull
    public Identifiers identifiers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    public C59676g[] productList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public PriceDetailsPresented(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C59676g[] c59676gArr, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.productList = c59676gArr;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsPresented)) {
            return false;
        }
        PriceDetailsPresented priceDetailsPresented = (PriceDetailsPresented) other;
        return Intrinsics.m123810e(this.event, priceDetailsPresented.event) && Intrinsics.m123810e(this.identifiers, priceDetailsPresented.identifiers) && Intrinsics.m123810e(this.experience, priceDetailsPresented.experience) && Intrinsics.m123810e(this.productList, priceDetailsPresented.productList) && Intrinsics.m123810e(this.checkout, priceDetailsPresented.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31;
        C59676g[] c59676gArr = this.productList;
        int iHashCode2 = (iHashCode + (c59676gArr == null ? 0 : Arrays.hashCode(c59676gArr))) * 31;
        Checkout checkout = this.checkout;
        return iHashCode2 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDetailsPresented(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", checkout=" + this.checkout + ")";
    }

    public /* synthetic */ PriceDetailsPresented(Event event, Identifiers identifiers, Experience experience, C59676g[] c59676gArr, Checkout checkout, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, identifiers, experience, (i14 & 8) != 0 ? null : c59676gArr, (i14 & 16) != 0 ? null : checkout);
    }
}
