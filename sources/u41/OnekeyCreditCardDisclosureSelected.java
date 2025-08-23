package u41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnekeyCreditCardDisclosureSelected.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001(B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, m122960d2 = {"Lu41/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lu41/b;", "event", "Lu41/c;", "experience", "Lu41/a;", "additionalContext", "<init>", "(Lu41/b;Lu41/c;Lu41/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lu41/b;", "getEvent", "()Lu41/b;", "setEvent", "(Lu41/b;)V", "e", "Lu41/c;", "getExperience", "()Lu41/c;", "setExperience", "(Lu41/c;)V", PhoneLaunchActivity.TAG, "Lu41/a;", "getAdditionalContext", "()Lu41/a;", "setAdditionalContext", "(Lu41/a;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u41.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class OnekeyCreditCardDisclosureSelected implements Event {

    /* renamed from: h */
    public static final int f302313h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    public OnekeyCreditCardDisclosureSelected(@NotNull Event event, @NotNull Experience experience, AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnekeyCreditCardDisclosureSelected)) {
            return false;
        }
        OnekeyCreditCardDisclosureSelected onekeyCreditCardDisclosureSelected = (OnekeyCreditCardDisclosureSelected) other;
        return Intrinsics.m123810e(this.event, onekeyCreditCardDisclosureSelected.event) && Intrinsics.m123810e(this.experience, onekeyCreditCardDisclosureSelected.experience) && Intrinsics.m123810e(this.additionalContext, onekeyCreditCardDisclosureSelected.additionalContext);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        return iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode());
    }

    @NotNull
    public String toString() {
        return "OnekeyCreditCardDisclosureSelected(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ")";
    }
}
