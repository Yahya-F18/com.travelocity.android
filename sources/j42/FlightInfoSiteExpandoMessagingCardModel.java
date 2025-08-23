package j42;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsTextSection;

/* compiled from: FlightInfoSiteExpandoMessagingCardModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lj42/a;", "", "", "heading", "", "Llq/tf$b;", GrowthMobileProviderImpl.MESSAGE, "expandedIcon", "collapsedIcon", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j42.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightInfoSiteExpandoMessagingCardModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsTextSection.Message> message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expandedIcon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedIcon;

    public FlightInfoSiteExpandoMessagingCardModel(@NotNull String heading, @NotNull List<FlightsTextSection.Message> message, @NotNull String expandedIcon, @NotNull String collapsedIcon) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(expandedIcon, "expandedIcon");
        Intrinsics.checkNotNullParameter(collapsedIcon, "collapsedIcon");
        this.heading = heading;
        this.message = message;
        this.expandedIcon = expandedIcon;
        this.collapsedIcon = collapsedIcon;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCollapsedIcon() {
        return this.collapsedIcon;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getExpandedIcon() {
        return this.expandedIcon;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: d */
    public final List<FlightsTextSection.Message> m108151d() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightInfoSiteExpandoMessagingCardModel)) {
            return false;
        }
        FlightInfoSiteExpandoMessagingCardModel flightInfoSiteExpandoMessagingCardModel = (FlightInfoSiteExpandoMessagingCardModel) other;
        return Intrinsics.m123810e(this.heading, flightInfoSiteExpandoMessagingCardModel.heading) && Intrinsics.m123810e(this.message, flightInfoSiteExpandoMessagingCardModel.message) && Intrinsics.m123810e(this.expandedIcon, flightInfoSiteExpandoMessagingCardModel.expandedIcon) && Intrinsics.m123810e(this.collapsedIcon, flightInfoSiteExpandoMessagingCardModel.collapsedIcon);
    }

    public int hashCode() {
        return (((((this.heading.hashCode() * 31) + this.message.hashCode()) * 31) + this.expandedIcon.hashCode()) * 31) + this.collapsedIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightInfoSiteExpandoMessagingCardModel(heading=" + this.heading + ", message=" + this.message + ", expandedIcon=" + this.expandedIcon + ", collapsedIcon=" + this.collapsedIcon + ")";
    }
}
