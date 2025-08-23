package z22;

import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatDetailsUtils.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u0017\u0010\"¨\u0006#"}, m122960d2 = {"Lz22/g0;", "", "", "title", GrowthMobileProviderImpl.MESSAGE, "Las/d1;", "iconFragment", "Las/x0;", "retryButton", "", "Lke/l;", "displayAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Las/d1;Las/x0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/d1;", "()Las/d1;", "d", "Las/x0;", "()Las/x0;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.g0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatDetailsError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsIconFragment iconFragment;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsExperienceActionButtonFragment retryButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<ClientSideAnalytics> displayAnalytics;

    public SeatDetailsError(@NotNull String title, @NotNull String message, @NotNull FlightsIconFragment iconFragment, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, List<ClientSideAnalytics> list) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
        this.title = title;
        this.message = message;
        this.iconFragment = iconFragment;
        this.retryButton = flightsExperienceActionButtonFragment;
        this.displayAnalytics = list;
    }

    /* renamed from: a */
    public final List<ClientSideAnalytics> m272033a() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsIconFragment getIconFragment() {
        return this.iconFragment;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsExperienceActionButtonFragment getRetryButton() {
        return this.retryButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatDetailsError)) {
            return false;
        }
        SeatDetailsError seatDetailsError = (SeatDetailsError) other;
        return Intrinsics.m123810e(this.title, seatDetailsError.title) && Intrinsics.m123810e(this.message, seatDetailsError.message) && Intrinsics.m123810e(this.iconFragment, seatDetailsError.iconFragment) && Intrinsics.m123810e(this.retryButton, seatDetailsError.retryButton) && Intrinsics.m123810e(this.displayAnalytics, seatDetailsError.displayAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.iconFragment.hashCode()) * 31;
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = this.retryButton;
        int iHashCode2 = (iHashCode + (flightsExperienceActionButtonFragment == null ? 0 : flightsExperienceActionButtonFragment.hashCode())) * 31;
        List<ClientSideAnalytics> list = this.displayAnalytics;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeatDetailsError(title=" + this.title + ", message=" + this.message + ", iconFragment=" + this.iconFragment + ", retryButton=" + this.retryButton + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
