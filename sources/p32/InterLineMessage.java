package p32;

import c32.FlightEGDSImageRemoteData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lp32/s;", "", "", "heading", "Lc32/b;", "imageData", "", "Lke/l;", "displayAnalytics", "<init>", "(Ljava/lang/String;Lc32/b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lc32/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lc32/b;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.s, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InterLineMessage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightEGDSImageRemoteData imageData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> displayAnalytics;

    public InterLineMessage(@NotNull String heading, @NotNull FlightEGDSImageRemoteData imageData, @NotNull List<ClientSideAnalytics> displayAnalytics) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        this.heading = heading;
        this.imageData = imageData;
        this.displayAnalytics = displayAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<ClientSideAnalytics> m185934a() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightEGDSImageRemoteData getImageData() {
        return this.imageData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterLineMessage)) {
            return false;
        }
        InterLineMessage interLineMessage = (InterLineMessage) other;
        return Intrinsics.m123810e(this.heading, interLineMessage.heading) && Intrinsics.m123810e(this.imageData, interLineMessage.imageData) && Intrinsics.m123810e(this.displayAnalytics, interLineMessage.displayAnalytics);
    }

    public int hashCode() {
        return (((this.heading.hashCode() * 31) + this.imageData.hashCode()) * 31) + this.displayAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "InterLineMessage(heading=" + this.heading + ", imageData=" + this.imageData + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
