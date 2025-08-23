package fc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: SideSheetOptionInputted.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00018B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, m122960d2 = {"Lfc1/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Lfc1/b;", "event", "Lfc1/e;", "identifiers", "Lfc1/c;", "experience", "Lfc1/d;", "form", "Lfc1/a;", "checkout", "<init>", "(Lfc1/b;Lfc1/e;Lfc1/c;Lfc1/d;Lfc1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfc1/b;", "getEvent", "()Lfc1/b;", "setEvent", "(Lfc1/b;)V", "e", "Lfc1/e;", "getIdentifiers", "()Lfc1/e;", "setIdentifiers", "(Lfc1/e;)V", PhoneLaunchActivity.TAG, "Lfc1/c;", "getExperience", "()Lfc1/c;", "setExperience", "(Lfc1/c;)V", "g", "Lfc1/d;", "getForm", "()Lfc1/d;", "setForm", "(Lfc1/d;)V", "h", "Lfc1/a;", "getCheckout", "()Lfc1/a;", "setCheckout", "(Lfc1/a;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc1.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SideSheetOptionInputted implements Event {

    /* renamed from: j */
    public static final int f98890j = 8;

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
    @InterfaceC55851c("form")
    @NotNull
    public Form form;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public SideSheetOptionInputted(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull Form form, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(form, "form");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.form = form;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SideSheetOptionInputted)) {
            return false;
        }
        SideSheetOptionInputted sideSheetOptionInputted = (SideSheetOptionInputted) other;
        return Intrinsics.m123810e(this.event, sideSheetOptionInputted.event) && Intrinsics.m123810e(this.identifiers, sideSheetOptionInputted.identifiers) && Intrinsics.m123810e(this.experience, sideSheetOptionInputted.experience) && Intrinsics.m123810e(this.form, sideSheetOptionInputted.form) && Intrinsics.m123810e(this.checkout, sideSheetOptionInputted.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31) + this.form.hashCode()) * 31;
        Checkout checkout = this.checkout;
        return iHashCode + (checkout == null ? 0 : checkout.hashCode());
    }

    @NotNull
    public String toString() {
        return "SideSheetOptionInputted(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", form=" + this.form + ", checkout=" + this.checkout + ")";
    }
}
