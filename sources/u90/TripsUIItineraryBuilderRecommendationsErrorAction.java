package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItineraryBuilderRecommendationsErrorAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lu90/d3;", "Lma/m0;", "", "__typename", "Lu90/c1;", "tripsUIItineraryAIRecommendationsActionSwitch", "Lu90/z1;", "tripsUIItineraryBuilderPreferencesSelectionAction", "<init>", "(Ljava/lang/String;Lu90/c1;Lu90/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lu90/c1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lu90/c1;", PhoneLaunchActivity.TAG, "Lu90/z1;", "b", "()Lu90/z1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.d3, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItineraryBuilderRecommendationsErrorAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIItineraryAIRecommendationsActionSwitch tripsUIItineraryAIRecommendationsActionSwitch;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIItineraryBuilderPreferencesSelectionAction tripsUIItineraryBuilderPreferencesSelectionAction;

    public TripsUIItineraryBuilderRecommendationsErrorAction(@NotNull String __typename, TripsUIItineraryAIRecommendationsActionSwitch tripsUIItineraryAIRecommendationsActionSwitch, TripsUIItineraryBuilderPreferencesSelectionAction tripsUIItineraryBuilderPreferencesSelectionAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIItineraryAIRecommendationsActionSwitch = tripsUIItineraryAIRecommendationsActionSwitch;
        this.tripsUIItineraryBuilderPreferencesSelectionAction = tripsUIItineraryBuilderPreferencesSelectionAction;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIItineraryAIRecommendationsActionSwitch getTripsUIItineraryAIRecommendationsActionSwitch() {
        return this.tripsUIItineraryAIRecommendationsActionSwitch;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIItineraryBuilderPreferencesSelectionAction getTripsUIItineraryBuilderPreferencesSelectionAction() {
        return this.tripsUIItineraryBuilderPreferencesSelectionAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItineraryBuilderRecommendationsErrorAction)) {
            return false;
        }
        TripsUIItineraryBuilderRecommendationsErrorAction tripsUIItineraryBuilderRecommendationsErrorAction = (TripsUIItineraryBuilderRecommendationsErrorAction) other;
        return Intrinsics.m123810e(this.__typename, tripsUIItineraryBuilderRecommendationsErrorAction.__typename) && Intrinsics.m123810e(this.tripsUIItineraryAIRecommendationsActionSwitch, tripsUIItineraryBuilderRecommendationsErrorAction.tripsUIItineraryAIRecommendationsActionSwitch) && Intrinsics.m123810e(this.tripsUIItineraryBuilderPreferencesSelectionAction, tripsUIItineraryBuilderRecommendationsErrorAction.tripsUIItineraryBuilderPreferencesSelectionAction);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIItineraryAIRecommendationsActionSwitch tripsUIItineraryAIRecommendationsActionSwitch = this.tripsUIItineraryAIRecommendationsActionSwitch;
        int iHashCode2 = (iHashCode + (tripsUIItineraryAIRecommendationsActionSwitch == null ? 0 : tripsUIItineraryAIRecommendationsActionSwitch.hashCode())) * 31;
        TripsUIItineraryBuilderPreferencesSelectionAction tripsUIItineraryBuilderPreferencesSelectionAction = this.tripsUIItineraryBuilderPreferencesSelectionAction;
        return iHashCode2 + (tripsUIItineraryBuilderPreferencesSelectionAction != null ? tripsUIItineraryBuilderPreferencesSelectionAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryBuilderRecommendationsErrorAction(__typename=" + this.__typename + ", tripsUIItineraryAIRecommendationsActionSwitch=" + this.tripsUIItineraryAIRecommendationsActionSwitch + ", tripsUIItineraryBuilderPreferencesSelectionAction=" + this.tripsUIItineraryBuilderPreferencesSelectionAction + ")";
    }
}
