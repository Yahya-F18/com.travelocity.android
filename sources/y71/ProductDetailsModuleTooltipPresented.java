package y71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailsModuleTooltipPresented.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00018B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, m122960d2 = {"Ly71/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Ly71/c;", "event", "Ly71/e;", "identifiers", "Ly71/d;", "experience", "Ly71/a;", "additionalContext", "Ly71/b;", "checkout", "<init>", "(Ly71/c;Ly71/e;Ly71/d;Ly71/a;Ly71/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ly71/c;", "getEvent", "()Ly71/c;", "setEvent", "(Ly71/c;)V", "e", "Ly71/e;", "getIdentifiers", "()Ly71/e;", "setIdentifiers", "(Ly71/e;)V", PhoneLaunchActivity.TAG, "Ly71/d;", "getExperience", "()Ly71/d;", "setExperience", "(Ly71/d;)V", "g", "Ly71/a;", "getAdditionalContext", "()Ly71/a;", "setAdditionalContext", "(Ly71/a;)V", "h", "Ly71/b;", "getCheckout", "()Ly71/b;", "setCheckout", "(Ly71/b;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y71.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductDetailsModuleTooltipPresented implements Event {

    /* renamed from: j */
    public static final int f349749j = 8;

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
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public ProductDetailsModuleTooltipPresented(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailsModuleTooltipPresented)) {
            return false;
        }
        ProductDetailsModuleTooltipPresented productDetailsModuleTooltipPresented = (ProductDetailsModuleTooltipPresented) other;
        return Intrinsics.m123810e(this.event, productDetailsModuleTooltipPresented.event) && Intrinsics.m123810e(this.identifiers, productDetailsModuleTooltipPresented.identifiers) && Intrinsics.m123810e(this.experience, productDetailsModuleTooltipPresented.experience) && Intrinsics.m123810e(this.additionalContext, productDetailsModuleTooltipPresented.additionalContext) && Intrinsics.m123810e(this.checkout, productDetailsModuleTooltipPresented.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31) + this.additionalContext.hashCode()) * 31;
        Checkout checkout = this.checkout;
        return iHashCode + (checkout == null ? 0 : checkout.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProductDetailsModuleTooltipPresented(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", checkout=" + this.checkout + ")";
    }
}
