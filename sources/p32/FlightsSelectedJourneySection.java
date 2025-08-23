package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lp32/q;", "", "", "Lp32/a0;", "detailPills", "", "selectedId", "Lp32/b;", "flightsActionButton", "<init>", "(Ljava/util/List;Ljava/lang/String;Lp32/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;Lp32/b;)Lp32/q;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Ljava/lang/String;", "e", "Lp32/b;", "d", "()Lp32/b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSelectedJourneySection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pill> detailPills;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String selectedId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActionButtonData flightsActionButton;

    public FlightsSelectedJourneySection(@NotNull List<Pill> detailPills, String str, ActionButtonData actionButtonData) {
        Intrinsics.checkNotNullParameter(detailPills, "detailPills");
        this.detailPills = detailPills;
        this.selectedId = str;
        this.flightsActionButton = actionButtonData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ FlightsSelectedJourneySection m185926b(FlightsSelectedJourneySection flightsSelectedJourneySection, List list, String str, ActionButtonData actionButtonData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = flightsSelectedJourneySection.detailPills;
        }
        if ((i14 & 2) != 0) {
            str = flightsSelectedJourneySection.selectedId;
        }
        if ((i14 & 4) != 0) {
            actionButtonData = flightsSelectedJourneySection.flightsActionButton;
        }
        return flightsSelectedJourneySection.m185927a(list, str, actionButtonData);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsSelectedJourneySection m185927a(@NotNull List<Pill> detailPills, String selectedId, ActionButtonData flightsActionButton) {
        Intrinsics.checkNotNullParameter(detailPills, "detailPills");
        return new FlightsSelectedJourneySection(detailPills, selectedId, flightsActionButton);
    }

    @NotNull
    /* renamed from: c */
    public final List<Pill> m185928c() {
        return this.detailPills;
    }

    /* renamed from: d, reason: from getter */
    public final ActionButtonData getFlightsActionButton() {
        return this.flightsActionButton;
    }

    /* renamed from: e, reason: from getter */
    public final String getSelectedId() {
        return this.selectedId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSelectedJourneySection)) {
            return false;
        }
        FlightsSelectedJourneySection flightsSelectedJourneySection = (FlightsSelectedJourneySection) other;
        return Intrinsics.m123810e(this.detailPills, flightsSelectedJourneySection.detailPills) && Intrinsics.m123810e(this.selectedId, flightsSelectedJourneySection.selectedId) && Intrinsics.m123810e(this.flightsActionButton, flightsSelectedJourneySection.flightsActionButton);
    }

    public int hashCode() {
        int iHashCode = this.detailPills.hashCode() * 31;
        String str = this.selectedId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ActionButtonData actionButtonData = this.flightsActionButton;
        return iHashCode2 + (actionButtonData != null ? actionButtonData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsSelectedJourneySection(detailPills=" + this.detailPills + ", selectedId=" + this.selectedId + ", flightsActionButton=" + this.flightsActionButton + ")";
    }

    public /* synthetic */ FlightsSelectedJourneySection(List list, String str, ActionButtonData actionButtonData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : actionButtonData);
    }
}
