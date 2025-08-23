package az0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationPresented.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001CBQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006D"}, m122960d2 = {"Laz0/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Laz0/e;", "event", "Laz0/f;", "experience", "Laz0/j;", ReqResponseLog.KEY_REQUEST, "Laz0/a;", "additionalContext", "", "Laz0/c;", "destinationList", "Laz0/k;", "searchRequest", "Laz0/i;", "module", "<init>", "(Laz0/e;Laz0/f;Laz0/j;Laz0/a;[Laz0/c;Laz0/k;Laz0/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Laz0/e;", "getEvent", "()Laz0/e;", "setEvent", "(Laz0/e;)V", "e", "Laz0/f;", "getExperience", "()Laz0/f;", "setExperience", "(Laz0/f;)V", PhoneLaunchActivity.TAG, "Laz0/a;", "getAdditionalContext", "()Laz0/a;", "setAdditionalContext", "(Laz0/a;)V", "g", "[Laz0/c;", "getDestinationList", "()[Laz0/c;", "setDestinationList", "([Laz0/c;)V", "h", "Laz0/k;", "getSearchRequest", "()Laz0/k;", "setSearchRequest", "(Laz0/k;)V", "i", "Laz0/i;", "getModule", "()Laz0/i;", "setModule", "(Laz0/i;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: az0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class DestinationPresented implements Event {

    /* renamed from: k */
    public static final int f30444k = 8;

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
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination_list")
    @NotNull
    public DestinationListItem[] destinationList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("module")
    public Module module;

    public DestinationPresented(@NotNull Event event, @NotNull Experience experience, C5735j c5735j, @NotNull AdditionalContext additionalContext, @NotNull DestinationListItem[] destinationList, SearchRequest searchRequest, Module module) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        Intrinsics.checkNotNullParameter(destinationList, "destinationList");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.destinationList = destinationList;
        this.searchRequest = searchRequest;
        this.module = module;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationPresented)) {
            return false;
        }
        DestinationPresented destinationPresented = (DestinationPresented) other;
        return Intrinsics.m123810e(this.event, destinationPresented.event) && Intrinsics.m123810e(this.experience, destinationPresented.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.additionalContext, destinationPresented.additionalContext) && Intrinsics.m123810e(this.destinationList, destinationPresented.destinationList) && Intrinsics.m123810e(this.searchRequest, destinationPresented.searchRequest) && Intrinsics.m123810e(this.module, destinationPresented.module);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.experience.hashCode()) * 961) + this.additionalContext.hashCode()) * 31) + Arrays.hashCode(this.destinationList)) * 31;
        SearchRequest searchRequest = this.searchRequest;
        int iHashCode2 = (iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode())) * 31;
        Module module = this.module;
        return iHashCode2 + (module != null ? module.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DestinationPresented(event=" + this.event + ", experience=" + this.experience + ", request=" + ((Object) null) + ", additionalContext=" + this.additionalContext + ", destinationList=" + Arrays.toString(this.destinationList) + ", searchRequest=" + this.searchRequest + ", module=" + this.module + ")";
    }

    public /* synthetic */ DestinationPresented(Event event, Experience experience, C5735j c5735j, AdditionalContext additionalContext, DestinationListItem[] destinationListItemArr, SearchRequest searchRequest, Module module, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, experience, (i14 & 4) != 0 ? null : c5735j, additionalContext, destinationListItemArr, (i14 & 32) != 0 ? null : searchRequest, (i14 & 64) != 0 ? null : module);
    }
}
