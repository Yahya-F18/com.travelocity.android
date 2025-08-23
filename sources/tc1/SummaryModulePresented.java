package tc1;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: SummaryModulePresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00010B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Ltc1/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Ltc1/c;", "event", "Ltc1/d;", "experience", "Ltc1/a;", ClickstreamConstants.BOOKING_CATEGORY, "Ltc1/b;", "checkout", "<init>", "(Ltc1/c;Ltc1/d;Ltc1/a;Ltc1/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltc1/c;", "getEvent", "()Ltc1/c;", "setEvent", "(Ltc1/c;)V", "e", "Ltc1/d;", "getExperience", "()Ltc1/d;", "setExperience", "(Ltc1/d;)V", PhoneLaunchActivity.TAG, "Ltc1/a;", "getBooking", "()Ltc1/a;", "setBooking", "(Ltc1/a;)V", "g", "Ltc1/b;", "getCheckout", "()Ltc1/b;", "setCheckout", "(Ltc1/b;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tc1.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SummaryModulePresented implements Event {

    /* renamed from: i */
    public static final int f289027i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ClickstreamConstants.BOOKING_CATEGORY)
    @NotNull
    public Booking booking;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public SummaryModulePresented(@NotNull Event event, @NotNull Experience experience, @NotNull Booking booking, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(booking, "booking");
        this.event = event;
        this.experience = experience;
        this.booking = booking;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryModulePresented)) {
            return false;
        }
        SummaryModulePresented summaryModulePresented = (SummaryModulePresented) other;
        return Intrinsics.m123810e(this.event, summaryModulePresented.event) && Intrinsics.m123810e(this.experience, summaryModulePresented.experience) && Intrinsics.m123810e(this.booking, summaryModulePresented.booking) && Intrinsics.m123810e(this.checkout, summaryModulePresented.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.booking.hashCode()) * 31;
        Checkout checkout = this.checkout;
        return iHashCode + (checkout == null ? 0 : checkout.hashCode());
    }

    @NotNull
    public String toString() {
        return "SummaryModulePresented(event=" + this.event + ", experience=" + this.experience + ", booking=" + this.booking + ", checkout=" + this.checkout + ")";
    }
}
