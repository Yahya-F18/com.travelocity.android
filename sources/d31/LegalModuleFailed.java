package d31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegalModuleFailed.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Ld31/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Ld31/c;", "event", "Ld31/e;", "identifiers", "Ld31/d;", "experience", "", "Ld31/b;", "errorList", "Ld31/a;", "checkout", "<init>", "(Ld31/c;Ld31/e;Ld31/d;[Ld31/b;Ld31/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ld31/c;", "getEvent", "()Ld31/c;", "setEvent", "(Ld31/c;)V", "e", "Ld31/e;", "getIdentifiers", "()Ld31/e;", "setIdentifiers", "(Ld31/e;)V", PhoneLaunchActivity.TAG, "Ld31/d;", "getExperience", "()Ld31/d;", "setExperience", "(Ld31/d;)V", "g", "[Ld31/b;", "getErrorList", "()[Ld31/b;", "setErrorList", "([Ld31/b;)V", "h", "Ld31/a;", "getCheckout", "()Ld31/a;", "setCheckout", "(Ld31/a;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d31.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class LegalModuleFailed implements Event {

    /* renamed from: j */
    public static final int f73170j = 8;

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
    @InterfaceC55851c("error_list")
    @NotNull
    public ErrorListItem[] errorList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public LegalModuleFailed(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull ErrorListItem[] errorList, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(errorList, "errorList");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.errorList = errorList;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalModuleFailed)) {
            return false;
        }
        LegalModuleFailed legalModuleFailed = (LegalModuleFailed) other;
        return Intrinsics.m123810e(this.event, legalModuleFailed.event) && Intrinsics.m123810e(this.identifiers, legalModuleFailed.identifiers) && Intrinsics.m123810e(this.experience, legalModuleFailed.experience) && Intrinsics.m123810e(this.errorList, legalModuleFailed.errorList) && Intrinsics.m123810e(this.checkout, legalModuleFailed.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.errorList)) * 31;
        Checkout checkout = this.checkout;
        return iHashCode + (checkout == null ? 0 : checkout.hashCode());
    }

    @NotNull
    public String toString() {
        return "LegalModuleFailed(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", errorList=" + Arrays.toString(this.errorList) + ", checkout=" + this.checkout + ")";
    }
}
