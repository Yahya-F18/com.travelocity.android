package o71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsFailed.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Lo71/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Lo71/c;", "event", "Lo71/e;", "identifiers", "Lo71/d;", "experience", "", "Lo71/b;", "errorList", "Lo71/a;", "checkout", "<init>", "(Lo71/c;Lo71/e;Lo71/d;[Lo71/b;Lo71/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lo71/c;", "getEvent", "()Lo71/c;", "setEvent", "(Lo71/c;)V", "e", "Lo71/e;", "getIdentifiers", "()Lo71/e;", "setIdentifiers", "(Lo71/e;)V", PhoneLaunchActivity.TAG, "Lo71/d;", "getExperience", "()Lo71/d;", "setExperience", "(Lo71/d;)V", "g", "[Lo71/b;", "getErrorList", "()[Lo71/b;", "setErrorList", "([Lo71/b;)V", "h", "Lo71/a;", "getCheckout", "()Lo71/a;", "setCheckout", "(Lo71/a;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o71.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class PriceDetailsFailed implements Event {

    /* renamed from: j */
    public static final int f226083j = 8;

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
    public C57036b[] errorList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public PriceDetailsFailed(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C57036b[] c57036bArr, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.errorList = c57036bArr;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsFailed)) {
            return false;
        }
        PriceDetailsFailed priceDetailsFailed = (PriceDetailsFailed) other;
        return Intrinsics.m123810e(this.event, priceDetailsFailed.event) && Intrinsics.m123810e(this.identifiers, priceDetailsFailed.identifiers) && Intrinsics.m123810e(this.experience, priceDetailsFailed.experience) && Intrinsics.m123810e(this.errorList, priceDetailsFailed.errorList) && Intrinsics.m123810e(this.checkout, priceDetailsFailed.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31;
        C57036b[] c57036bArr = this.errorList;
        int iHashCode2 = (iHashCode + (c57036bArr == null ? 0 : Arrays.hashCode(c57036bArr))) * 31;
        Checkout checkout = this.checkout;
        return iHashCode2 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDetailsFailed(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", errorList=" + Arrays.toString(this.errorList) + ", checkout=" + this.checkout + ")";
    }

    public /* synthetic */ PriceDetailsFailed(Event event, Identifiers identifiers, Experience experience, C57036b[] c57036bArr, Checkout checkout, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, identifiers, experience, (i14 & 8) != 0 ? null : c57036bArr, (i14 & 16) != 0 ? null : checkout);
    }
}
