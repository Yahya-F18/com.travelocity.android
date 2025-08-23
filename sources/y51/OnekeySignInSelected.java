package y51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnekeySignInSelected.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001*B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006+"}, m122960d2 = {"Ly51/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Ly51/b;", "event", "Ly51/c;", "experience", "Ly51/f;", ReqResponseLog.KEY_REQUEST, "Ly51/a;", "checkout", "<init>", "(Ly51/b;Ly51/c;Ly51/f;Ly51/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ly51/b;", "getEvent", "()Ly51/b;", "setEvent", "(Ly51/b;)V", "e", "Ly51/c;", "getExperience", "()Ly51/c;", "setExperience", "(Ly51/c;)V", PhoneLaunchActivity.TAG, "Ly51/a;", "getCheckout", "()Ly51/a;", "setCheckout", "(Ly51/a;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y51.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class OnekeySignInSelected implements Event {

    /* renamed from: h */
    public static final int f349488h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public OnekeySignInSelected(@NotNull Event event, @NotNull Experience experience, C84861f c84861f, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnekeySignInSelected)) {
            return false;
        }
        OnekeySignInSelected onekeySignInSelected = (OnekeySignInSelected) other;
        return Intrinsics.m123810e(this.event, onekeySignInSelected.event) && Intrinsics.m123810e(this.experience, onekeySignInSelected.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.checkout, onekeySignInSelected.checkout);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 961;
        Checkout checkout = this.checkout;
        return iHashCode + (checkout == null ? 0 : checkout.hashCode());
    }

    @NotNull
    public String toString() {
        return "OnekeySignInSelected(event=" + this.event + ", experience=" + this.experience + ", request=" + ((Object) null) + ", checkout=" + this.checkout + ")";
    }

    public /* synthetic */ OnekeySignInSelected(Event event, Experience experience, C84861f c84861f, Checkout checkout, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, experience, (i14 & 4) != 0 ? null : c84861f, (i14 & 8) != 0 ? null : checkout);
    }
}
