package k71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceChangeMessagePresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lk71/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Lk71/b;", "event", "Lk71/c;", "experience", "Lk71/e;", "priceChange", "Lk71/a;", "checkout", "<init>", "(Lk71/b;Lk71/c;Lk71/e;Lk71/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lk71/b;", "getEvent", "()Lk71/b;", "setEvent", "(Lk71/b;)V", "e", "Lk71/c;", "getExperience", "()Lk71/c;", "setExperience", "(Lk71/c;)V", PhoneLaunchActivity.TAG, "Lk71/e;", "getPriceChange", "()Lk71/e;", "setPriceChange", "(Lk71/e;)V", "g", "Lk71/a;", "getCheckout", "()Lk71/a;", "setCheckout", "(Lk71/a;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k71.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class PriceChangeMessagePresented implements Event {

    /* renamed from: i */
    public static final int f150124i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("price_change")
    public PriceChange priceChange;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public PriceChangeMessagePresented(@NotNull Event event, @NotNull Experience experience, PriceChange priceChange, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.priceChange = priceChange;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceChangeMessagePresented)) {
            return false;
        }
        PriceChangeMessagePresented priceChangeMessagePresented = (PriceChangeMessagePresented) other;
        return Intrinsics.m123810e(this.event, priceChangeMessagePresented.event) && Intrinsics.m123810e(this.experience, priceChangeMessagePresented.experience) && Intrinsics.m123810e(this.priceChange, priceChangeMessagePresented.priceChange) && Intrinsics.m123810e(this.checkout, priceChangeMessagePresented.checkout);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        PriceChange priceChange = this.priceChange;
        int iHashCode2 = (iHashCode + (priceChange == null ? 0 : priceChange.hashCode())) * 31;
        Checkout checkout = this.checkout;
        return iHashCode2 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceChangeMessagePresented(event=" + this.event + ", experience=" + this.experience + ", priceChange=" + this.priceChange + ", checkout=" + this.checkout + ")";
    }
}
