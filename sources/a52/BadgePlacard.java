package a52;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBadgePlacard.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006!"}, m122960d2 = {"La52/a;", "", "", "heading", GrowthMobileProviderImpl.MESSAGE, "Lge/r7;", "badge", "", "showBorder", "Lkotlin/Pair;", "moreInfoClickedEvent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lge/r7;ZLkotlin/Pair;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/r7;", "()Lge/r7;", "d", "Z", "e", "()Z", "Lkotlin/Pair;", "()Lkotlin/Pair;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a52.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BadgePlacard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge badge;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showBorder;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Pair<String, String> moreInfoClickedEvent;

    public BadgePlacard(String str, @NotNull String message, EgdsStandardBadge egdsStandardBadge, boolean z14, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.heading = str;
        this.message = message;
        this.badge = egdsStandardBadge;
        this.showBorder = z14;
        this.moreInfoClickedEvent = pair;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsStandardBadge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: d */
    public final Pair<String, String> m726d() {
        return this.moreInfoClickedEvent;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowBorder() {
        return this.showBorder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgePlacard)) {
            return false;
        }
        BadgePlacard badgePlacard = (BadgePlacard) other;
        return Intrinsics.m123810e(this.heading, badgePlacard.heading) && Intrinsics.m123810e(this.message, badgePlacard.message) && Intrinsics.m123810e(this.badge, badgePlacard.badge) && this.showBorder == badgePlacard.showBorder && Intrinsics.m123810e(this.moreInfoClickedEvent, badgePlacard.moreInfoClickedEvent);
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31;
        EgdsStandardBadge egdsStandardBadge = this.badge;
        int iHashCode2 = (((iHashCode + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode())) * 31) + Boolean.hashCode(this.showBorder)) * 31;
        Pair<String, String> pair = this.moreInfoClickedEvent;
        return iHashCode2 + (pair != null ? pair.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BadgePlacard(heading=" + this.heading + ", message=" + this.message + ", badge=" + this.badge + ", showBorder=" + this.showBorder + ", moreInfoClickedEvent=" + this.moreInfoClickedEvent + ")";
    }
}
