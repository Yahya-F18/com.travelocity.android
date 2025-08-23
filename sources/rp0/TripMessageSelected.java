package rp0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripMessageSelected.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Lrp0/c;", "Lcom/eg/clickstream/schema_v5/Event;", "Lrp0/a;", "event", "Lrp0/b;", "searchRequest", "<init>", "(Lrp0/a;Lrp0/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrp0/a;", "getEvent", "()Lrp0/a;", "setEvent", "(Lrp0/a;)V", "e", "Lrp0/b;", "getSearchRequest", "()Lrp0/b;", "setSearchRequest", "(Lrp0/b;)V", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rp0.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripMessageSelected implements Event {

    /* renamed from: g */
    public static final int f264491g = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    public TripMessageSelected(@NotNull Event event, SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.searchRequest = searchRequest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripMessageSelected)) {
            return false;
        }
        TripMessageSelected tripMessageSelected = (TripMessageSelected) other;
        return Intrinsics.m123810e(this.event, tripMessageSelected.event) && Intrinsics.m123810e(this.searchRequest, tripMessageSelected.searchRequest);
    }

    public int hashCode() {
        int iHashCode = this.event.hashCode() * 31;
        SearchRequest searchRequest = this.searchRequest;
        return iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripMessageSelected(event=" + this.event + ", searchRequest=" + this.searchRequest + ")";
    }

    public /* synthetic */ TripMessageSelected(Event event, SearchRequest searchRequest, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, (i14 & 2) != 0 ? null : searchRequest);
    }
}
