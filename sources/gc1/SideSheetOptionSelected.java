package gc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: SideSheetOptionSelected.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0001@B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006A"}, m122960d2 = {"Lgc1/i;", "Lcom/eg/clickstream/schema_v5/Event;", "Lgc1/b;", "event", "Lgc1/f;", "identifiers", "Lgc1/c;", "experience", "Lgc1/e;", "form", "Lgc1/h;", "searchRequest", "Lgc1/a;", "checkout", "<init>", "(Lgc1/b;Lgc1/f;Lgc1/c;Lgc1/e;Lgc1/h;Lgc1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lgc1/b;", "getEvent", "()Lgc1/b;", "setEvent", "(Lgc1/b;)V", "e", "Lgc1/f;", "getIdentifiers", "()Lgc1/f;", "setIdentifiers", "(Lgc1/f;)V", PhoneLaunchActivity.TAG, "Lgc1/c;", "getExperience", "()Lgc1/c;", "setExperience", "(Lgc1/c;)V", "g", "Lgc1/e;", "getForm", "()Lgc1/e;", "setForm", "(Lgc1/e;)V", "h", "Lgc1/h;", "getSearchRequest", "()Lgc1/h;", "setSearchRequest", "(Lgc1/h;)V", "i", "Lgc1/a;", "getCheckout", "()Lgc1/a;", "setCheckout", "(Lgc1/a;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc1.i, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SideSheetOptionSelected implements Event {

    /* renamed from: k */
    public static final int f109459k = 8;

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
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public SideSheetOptionSelected(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull Form form, SearchRequest searchRequest, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(form, "form");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.form = form;
        this.searchRequest = searchRequest;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SideSheetOptionSelected)) {
            return false;
        }
        SideSheetOptionSelected sideSheetOptionSelected = (SideSheetOptionSelected) other;
        return Intrinsics.m123810e(this.event, sideSheetOptionSelected.event) && Intrinsics.m123810e(this.identifiers, sideSheetOptionSelected.identifiers) && Intrinsics.m123810e(this.experience, sideSheetOptionSelected.experience) && Intrinsics.m123810e(this.form, sideSheetOptionSelected.form) && Intrinsics.m123810e(this.searchRequest, sideSheetOptionSelected.searchRequest) && Intrinsics.m123810e(this.checkout, sideSheetOptionSelected.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31) + this.form.hashCode()) * 31;
        SearchRequest searchRequest = this.searchRequest;
        int iHashCode2 = (iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode())) * 31;
        Checkout checkout = this.checkout;
        return iHashCode2 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SideSheetOptionSelected(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", form=" + this.form + ", searchRequest=" + this.searchRequest + ", checkout=" + this.checkout + ")";
    }
}
