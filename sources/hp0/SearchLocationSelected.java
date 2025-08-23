package hp0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationSelected.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00010B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lhp0/c;", "Lcom/eg/clickstream/schema_v5/Event;", "Lhp0/b;", "event", "Lhp0/d;", "searchRequest", "Lhp0/a;", "destination", "Lhp0/e;", "typeahead", "<init>", "(Lhp0/b;Lhp0/d;Lhp0/a;Lhp0/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhp0/b;", "getEvent", "()Lhp0/b;", "setEvent", "(Lhp0/b;)V", "e", "Lhp0/d;", "getSearchRequest", "()Lhp0/d;", "setSearchRequest", "(Lhp0/d;)V", PhoneLaunchActivity.TAG, "Lhp0/a;", "getDestination", "()Lhp0/a;", "setDestination", "(Lhp0/a;)V", "g", "Lhp0/e;", "getTypeahead", "()Lhp0/e;", "setTypeahead", "(Lhp0/e;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp0.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SearchLocationSelected implements Event {

    /* renamed from: i */
    public static final int f122922i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination")
    public Destination destination;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("typeahead")
    public Typeahead typeahead;

    public SearchLocationSelected(@NotNull Event event, SearchRequest searchRequest, Destination destination, Typeahead typeahead) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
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
        return Intrinsics.m123810e(this.event, searchLocationSelected.event) && Intrinsics.m123810e(this.searchRequest, searchLocationSelected.searchRequest) && Intrinsics.m123810e(this.destination, searchLocationSelected.destination) && Intrinsics.m123810e(this.typeahead, searchLocationSelected.typeahead);
    }

    public int hashCode() {
        int iHashCode = this.event.hashCode() * 31;
        SearchRequest searchRequest = this.searchRequest;
        int iHashCode2 = (iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode())) * 31;
        Destination destination = this.destination;
        int iHashCode3 = (iHashCode2 + (destination == null ? 0 : destination.hashCode())) * 31;
        Typeahead typeahead = this.typeahead;
        return iHashCode3 + (typeahead != null ? typeahead.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationSelected(event=" + this.event + ", searchRequest=" + this.searchRequest + ", destination=" + this.destination + ", typeahead=" + this.typeahead + ")";
    }
}
