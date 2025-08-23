package ob1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationSelected.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00018B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, m122960d2 = {"Lob1/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lob1/b;", "event", "Lob1/c;", "experience", "Lob1/e;", "searchRequest", "Lob1/a;", "destination", "Lob1/f;", "typeahead", "<init>", "(Lob1/b;Lob1/c;Lob1/e;Lob1/a;Lob1/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lob1/b;", "getEvent", "()Lob1/b;", "setEvent", "(Lob1/b;)V", "e", "Lob1/c;", "getExperience", "()Lob1/c;", "setExperience", "(Lob1/c;)V", PhoneLaunchActivity.TAG, "Lob1/e;", "getSearchRequest", "()Lob1/e;", "setSearchRequest", "(Lob1/e;)V", "g", "Lob1/a;", "getDestination", "()Lob1/a;", "setDestination", "(Lob1/a;)V", "h", "Lob1/f;", "getTypeahead", "()Lob1/f;", "setTypeahead", "(Lob1/f;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ob1.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SearchLocationSelected implements Event {

    /* renamed from: j */
    public static final int f227226j = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination")
    public Destination destination;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("typeahead")
    public Typeahead typeahead;

    public SearchLocationSelected(@NotNull Event event, @NotNull Experience experience, SearchRequest searchRequest, Destination destination, Typeahead typeahead) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.searchRequest = searchRequest;
        this.destination = destination;
        this.typeahead = typeahead;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationSelected)) {
            return false;
        }
        SearchLocationSelected searchLocationSelected = (SearchLocationSelected) other;
        return Intrinsics.m123810e(this.event, searchLocationSelected.event) && Intrinsics.m123810e(this.experience, searchLocationSelected.experience) && Intrinsics.m123810e(this.searchRequest, searchLocationSelected.searchRequest) && Intrinsics.m123810e(this.destination, searchLocationSelected.destination) && Intrinsics.m123810e(this.typeahead, searchLocationSelected.typeahead);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        SearchRequest searchRequest = this.searchRequest;
        int iHashCode2 = (iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode())) * 31;
        Destination destination = this.destination;
        int iHashCode3 = (iHashCode2 + (destination == null ? 0 : destination.hashCode())) * 31;
        Typeahead typeahead = this.typeahead;
        return iHashCode3 + (typeahead != null ? typeahead.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationSelected(event=" + this.event + ", experience=" + this.experience + ", searchRequest=" + this.searchRequest + ", destination=" + this.destination + ", typeahead=" + this.typeahead + ")";
    }
}
