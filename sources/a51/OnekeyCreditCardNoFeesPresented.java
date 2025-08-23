package a51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnekeyCreditCardNoFeesPresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00010B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"La51/e;", "Lcom/eg/clickstream/schema_v5/Event;", "La51/c;", "event", "La51/d;", "experience", "La51/b;", "checkout", "La51/a;", "additionalContext", "<init>", "(La51/c;La51/d;La51/b;La51/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "La51/c;", "getEvent", "()La51/c;", "setEvent", "(La51/c;)V", "e", "La51/d;", "getExperience", "()La51/d;", "setExperience", "(La51/d;)V", PhoneLaunchActivity.TAG, "La51/b;", "getCheckout", "()La51/b;", "setCheckout", "(La51/b;)V", "g", "La51/a;", "getAdditionalContext", "()La51/a;", "setAdditionalContext", "(La51/a;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a51.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class OnekeyCreditCardNoFeesPresented implements Event {

    /* renamed from: i */
    public static final int f1179i = 8;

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
    @NotNull
    public Checkout checkout;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    public OnekeyCreditCardNoFeesPresented(@NotNull Event event, @NotNull Experience experience, @NotNull Checkout checkout, @NotNull AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(checkout, "checkout");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.experience = experience;
        this.checkout = checkout;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnekeyCreditCardNoFeesPresented)) {
            return false;
        }
        OnekeyCreditCardNoFeesPresented onekeyCreditCardNoFeesPresented = (OnekeyCreditCardNoFeesPresented) other;
        return Intrinsics.m123810e(this.event, onekeyCreditCardNoFeesPresented.event) && Intrinsics.m123810e(this.experience, onekeyCreditCardNoFeesPresented.experience) && Intrinsics.m123810e(this.checkout, onekeyCreditCardNoFeesPresented.checkout) && Intrinsics.m123810e(this.additionalContext, onekeyCreditCardNoFeesPresented.additionalContext);
    }

    public int hashCode() {
        return (((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.checkout.hashCode()) * 31) + this.additionalContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnekeyCreditCardNoFeesPresented(event=" + this.event + ", experience=" + this.experience + ", checkout=" + this.checkout + ", additionalContext=" + this.additionalContext + ")";
    }
}
