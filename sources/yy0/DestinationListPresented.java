package yy0;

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

/* compiled from: DestinationListPresented.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001CBQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006D"}, m122960d2 = {"Lyy0/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lyy0/e;", "event", "Lyy0/f;", "experience", "Lyy0/h;", ReqResponseLog.KEY_REQUEST, "Lyy0/a;", "additionalContext", "", "Lyy0/c;", "destinationList", "Lyy0/i;", "searchRequest", "Lyy0/g;", "module", "<init>", "(Lyy0/e;Lyy0/f;Lyy0/h;Lyy0/a;[Lyy0/c;Lyy0/i;Lyy0/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lyy0/e;", "getEvent", "()Lyy0/e;", "setEvent", "(Lyy0/e;)V", "e", "Lyy0/f;", "getExperience", "()Lyy0/f;", "setExperience", "(Lyy0/f;)V", PhoneLaunchActivity.TAG, "Lyy0/a;", "getAdditionalContext", "()Lyy0/a;", "setAdditionalContext", "(Lyy0/a;)V", "g", "[Lyy0/c;", "getDestinationList", "()[Lyy0/c;", "setDestinationList", "([Lyy0/c;)V", "h", "Lyy0/i;", "getSearchRequest", "()Lyy0/i;", "setSearchRequest", "(Lyy0/i;)V", "i", "Lyy0/g;", "getModule", "()Lyy0/g;", "setModule", "(Lyy0/g;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yy0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class DestinationListPresented implements Event {

    /* renamed from: k */
    public static final int f356368k = 8;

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

    public DestinationListPresented(@NotNull Event event, @NotNull Experience experience, C86352h c86352h, @NotNull AdditionalContext additionalContext, @NotNull DestinationListItem[] destinationList, SearchRequest searchRequest, Module module) {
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
        if (!(other instanceof DestinationListPresented)) {
            return false;
        }
        DestinationListPresented destinationListPresented = (DestinationListPresented) other;
        return Intrinsics.m123810e(this.event, destinationListPresented.event) && Intrinsics.m123810e(this.experience, destinationListPresented.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.additionalContext, destinationListPresented.additionalContext) && Intrinsics.m123810e(this.destinationList, destinationListPresented.destinationList) && Intrinsics.m123810e(this.searchRequest, destinationListPresented.searchRequest) && Intrinsics.m123810e(this.module, destinationListPresented.module);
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
        return "DestinationListPresented(event=" + this.event + ", experience=" + this.experience + ", request=" + ((Object) null) + ", additionalContext=" + this.additionalContext + ", destinationList=" + Arrays.toString(this.destinationList) + ", searchRequest=" + this.searchRequest + ", module=" + this.module + ")";
    }

    public /* synthetic */ DestinationListPresented(Event event, Experience experience, C86352h c86352h, AdditionalContext additionalContext, DestinationListItem[] destinationListItemArr, SearchRequest searchRequest, Module module, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, experience, (i14 & 4) != 0 ? null : c86352h, additionalContext, destinationListItemArr, (i14 & 32) != 0 ? null : searchRequest, (i14 & 64) != 0 ? null : module);
    }
}
