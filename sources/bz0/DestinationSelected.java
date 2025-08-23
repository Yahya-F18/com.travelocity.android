package bz0;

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

/* compiled from: DestinationSelected.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001CBQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006D"}, m122960d2 = {"Lbz0/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lbz0/e;", "event", "Lbz0/f;", "experience", "Lbz0/j;", ReqResponseLog.KEY_REQUEST, "Lbz0/a;", "additionalContext", "", "Lbz0/c;", "destinationList", "Lbz0/k;", "searchRequest", "Lbz0/i;", "module", "<init>", "(Lbz0/e;Lbz0/f;Lbz0/j;Lbz0/a;[Lbz0/c;Lbz0/k;Lbz0/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbz0/e;", "getEvent", "()Lbz0/e;", "setEvent", "(Lbz0/e;)V", "e", "Lbz0/f;", "getExperience", "()Lbz0/f;", "setExperience", "(Lbz0/f;)V", PhoneLaunchActivity.TAG, "Lbz0/a;", "getAdditionalContext", "()Lbz0/a;", "setAdditionalContext", "(Lbz0/a;)V", "g", "[Lbz0/c;", "getDestinationList", "()[Lbz0/c;", "setDestinationList", "([Lbz0/c;)V", "h", "Lbz0/k;", "getSearchRequest", "()Lbz0/k;", "setSearchRequest", "(Lbz0/k;)V", "i", "Lbz0/i;", "getModule", "()Lbz0/i;", "setModule", "(Lbz0/i;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class DestinationSelected implements Event {

    /* renamed from: k */
    public static final int f37604k = 8;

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

    public DestinationSelected(@NotNull Event event, @NotNull Experience experience, C7242j c7242j, @NotNull AdditionalContext additionalContext, @NotNull DestinationListItem[] destinationList, SearchRequest searchRequest, Module module) {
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
        if (!(other instanceof DestinationSelected)) {
            return false;
        }
        DestinationSelected destinationSelected = (DestinationSelected) other;
        return Intrinsics.m123810e(this.event, destinationSelected.event) && Intrinsics.m123810e(this.experience, destinationSelected.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.additionalContext, destinationSelected.additionalContext) && Intrinsics.m123810e(this.destinationList, destinationSelected.destinationList) && Intrinsics.m123810e(this.searchRequest, destinationSelected.searchRequest) && Intrinsics.m123810e(this.module, destinationSelected.module);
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
        return "DestinationSelected(event=" + this.event + ", experience=" + this.experience + ", request=" + ((Object) null) + ", additionalContext=" + this.additionalContext + ", destinationList=" + Arrays.toString(this.destinationList) + ", searchRequest=" + this.searchRequest + ", module=" + this.module + ")";
    }

    public /* synthetic */ DestinationSelected(Event event, Experience experience, C7242j c7242j, AdditionalContext additionalContext, DestinationListItem[] destinationListItemArr, SearchRequest searchRequest, Module module, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, experience, (i14 & 4) != 0 ? null : c7242j, additionalContext, destinationListItemArr, (i14 & 32) != 0 ? null : searchRequest, (i14 & 64) != 0 ? null : module);
    }
}
