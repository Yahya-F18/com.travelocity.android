package dz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorMessageLinkSelected.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00019B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Ldz0/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Ldz0/e;", "event", "Ldz0/f;", "experience", "", "Ldz0/c;", "errorList", "Ldz0/a;", "additionalContext", "Ldz0/b;", "checkout", "<init>", "(Ldz0/e;Ldz0/f;[Ldz0/c;Ldz0/a;Ldz0/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldz0/e;", "getEvent", "()Ldz0/e;", "setEvent", "(Ldz0/e;)V", "e", "Ldz0/f;", "getExperience", "()Ldz0/f;", "setExperience", "(Ldz0/f;)V", PhoneLaunchActivity.TAG, "[Ldz0/c;", "getErrorList", "()[Ldz0/c;", "setErrorList", "([Ldz0/c;)V", "g", "Ldz0/a;", "getAdditionalContext", "()Ldz0/a;", "setAdditionalContext", "(Ldz0/a;)V", "h", "Ldz0/b;", "getCheckout", "()Ldz0/b;", "setCheckout", "(Ldz0/b;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dz0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ErrorMessageLinkSelected implements Event {

    /* renamed from: j */
    public static final int f83005j = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("error_list")
    @NotNull
    public ErrorListItem[] errorList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public ErrorMessageLinkSelected(@NotNull Event event, @NotNull Experience experience, @NotNull ErrorListItem[] errorList, AdditionalContext additionalContext, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(errorList, "errorList");
        this.event = event;
        this.experience = experience;
        this.errorList = errorList;
        this.additionalContext = additionalContext;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorMessageLinkSelected)) {
            return false;
        }
        ErrorMessageLinkSelected errorMessageLinkSelected = (ErrorMessageLinkSelected) other;
        return Intrinsics.m123810e(this.event, errorMessageLinkSelected.event) && Intrinsics.m123810e(this.experience, errorMessageLinkSelected.experience) && Intrinsics.m123810e(this.errorList, errorMessageLinkSelected.errorList) && Intrinsics.m123810e(this.additionalContext, errorMessageLinkSelected.additionalContext) && Intrinsics.m123810e(this.checkout, errorMessageLinkSelected.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.errorList)) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        int iHashCode2 = (iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode())) * 31;
        Checkout checkout = this.checkout;
        return iHashCode2 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorMessageLinkSelected(event=" + this.event + ", experience=" + this.experience + ", errorList=" + Arrays.toString(this.errorList) + ", additionalContext=" + this.additionalContext + ", checkout=" + this.checkout + ")";
    }
}
