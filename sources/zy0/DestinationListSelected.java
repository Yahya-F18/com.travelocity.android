package zy0;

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

/* compiled from: DestinationListSelected.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0001CBQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006D"}, m122960d2 = {"Lzy0/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lzy0/e;", "event", "Lzy0/f;", "experience", "Lzy0/h;", ReqResponseLog.KEY_REQUEST, "Lzy0/a;", "additionalContext", "", "Lzy0/c;", "destinationList", "Lzy0/i;", "searchRequest", "Lzy0/g;", "module", "<init>", "(Lzy0/e;Lzy0/f;Lzy0/h;Lzy0/a;[Lzy0/c;Lzy0/i;Lzy0/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lzy0/e;", "getEvent", "()Lzy0/e;", "setEvent", "(Lzy0/e;)V", "e", "Lzy0/f;", "getExperience", "()Lzy0/f;", "setExperience", "(Lzy0/f;)V", PhoneLaunchActivity.TAG, "Lzy0/a;", "getAdditionalContext", "()Lzy0/a;", "setAdditionalContext", "(Lzy0/a;)V", "g", "[Lzy0/c;", "getDestinationList", "()[Lzy0/c;", "setDestinationList", "([Lzy0/c;)V", "h", "Lzy0/i;", "getSearchRequest", "()Lzy0/i;", "setSearchRequest", "(Lzy0/i;)V", "i", "Lzy0/g;", "getModule", "()Lzy0/g;", "setModule", "(Lzy0/g;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zy0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class DestinationListSelected implements Event {

    /* renamed from: k */
    public static final int f367679k = 8;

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

    public DestinationListSelected(@NotNull Event event, @NotNull Experience experience, C88918h c88918h, @NotNull AdditionalContext additionalContext, @NotNull DestinationListItem[] destinationList, SearchRequest searchRequest, Module module) {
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
        if (!(other instanceof DestinationListSelected)) {
            return false;
        }
        DestinationListSelected destinationListSelected = (DestinationListSelected) other;
        return Intrinsics.m123810e(this.event, destinationListSelected.event) && Intrinsics.m123810e(this.experience, destinationListSelected.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.additionalContext, destinationListSelected.additionalContext) && Intrinsics.m123810e(this.destinationList, destinationListSelected.destinationList) && Intrinsics.m123810e(this.searchRequest, destinationListSelected.searchRequest) && Intrinsics.m123810e(this.module, destinationListSelected.module);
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
        return "DestinationListSelected(event=" + this.event + ", experience=" + this.experience + ", request=" + ((Object) null) + ", additionalContext=" + this.additionalContext + ", destinationList=" + Arrays.toString(this.destinationList) + ", searchRequest=" + this.searchRequest + ", module=" + this.module + ")";
    }

    public /* synthetic */ DestinationListSelected(Event event, Experience experience, C88918h c88918h, AdditionalContext additionalContext, DestinationListItem[] destinationListItemArr, SearchRequest searchRequest, Module module, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, experience, (i14 & 4) != 0 ? null : c88918h, additionalContext, destinationListItemArr, (i14 & 32) != 0 ? null : searchRequest, (i14 & 64) != 0 ? null : module);
    }
}
