package yi1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsHeading;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityItineraryStopLocationContentFragment;

/* compiled from: LXStaticDetailsDataModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lyi1/r;", "", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lge/g4;", "heading", "Lwk/h3$c;", "list", "Lwk/h3$d;", "textV2", "<init>", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Lge/g4;Lwk/h3$c;Lwk/h3$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "b", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lge/g4;", "()Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/h3$c;", "()Lwk/h3$c;", "d", "Lwk/h3$d;", "()Lwk/h3$d;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi1.r, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class StopLocation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsHeading heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActivityItineraryStopLocationContentFragment.List list;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityItineraryStopLocationContentFragment.TextV2 textV2;

    public StopLocation(Icon icon, EgdsHeading egdsHeading, ActivityItineraryStopLocationContentFragment.List list, ActivityItineraryStopLocationContentFragment.TextV2 textV2) {
        this.icon = icon;
        this.heading = egdsHeading;
        this.list = list;
        this.textV2 = textV2;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    /* renamed from: b, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: c, reason: from getter */
    public final ActivityItineraryStopLocationContentFragment.List getList() {
        return this.list;
    }

    /* renamed from: d, reason: from getter */
    public final ActivityItineraryStopLocationContentFragment.TextV2 getTextV2() {
        return this.textV2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopLocation)) {
            return false;
        }
        StopLocation stopLocation = (StopLocation) other;
        return Intrinsics.m123810e(this.icon, stopLocation.icon) && Intrinsics.m123810e(this.heading, stopLocation.heading) && Intrinsics.m123810e(this.list, stopLocation.list) && Intrinsics.m123810e(this.textV2, stopLocation.textV2);
    }

    public int hashCode() {
        Icon icon = this.icon;
        int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
        EgdsHeading egdsHeading = this.heading;
        int iHashCode2 = (iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
        ActivityItineraryStopLocationContentFragment.List list = this.list;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ActivityItineraryStopLocationContentFragment.TextV2 textV2 = this.textV2;
        return iHashCode3 + (textV2 != null ? textV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StopLocation(icon=" + this.icon + ", heading=" + this.heading + ", list=" + this.list + ", textV2=" + this.textV2 + ")";
    }
}
