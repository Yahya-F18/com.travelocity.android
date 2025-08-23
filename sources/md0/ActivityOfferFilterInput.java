package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityOfferFilterInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ@\u0010\n\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lmd0/z2;", "", "Lma/w0;", "", "Lmd0/u4;", "selections", "Lmd0/c5;", "tickets", "<init>", "(Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;)Lmd0/z2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.z2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ActivityOfferFilterInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivitySelectedValueInput>> selections;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivityTicketInput>> tickets;

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityOfferFilterInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ ActivityOfferFilterInput m163172b(ActivityOfferFilterInput activityOfferFilterInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = activityOfferFilterInput.selections;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = activityOfferFilterInput.tickets;
        }
        return activityOfferFilterInput.m163173a(abstractC46506w0, abstractC46506w02);
    }

    @NotNull
    /* renamed from: a */
    public final ActivityOfferFilterInput m163173a(@NotNull AbstractC46506w0<? extends List<ActivitySelectedValueInput>> selections, @NotNull AbstractC46506w0<? extends List<ActivityTicketInput>> tickets) {
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        return new ActivityOfferFilterInput(selections, tickets);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<ActivitySelectedValueInput>> m163174c() {
        return this.selections;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<ActivityTicketInput>> m163175d() {
        return this.tickets;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityOfferFilterInput)) {
            return false;
        }
        ActivityOfferFilterInput activityOfferFilterInput = (ActivityOfferFilterInput) other;
        return Intrinsics.m123810e(this.selections, activityOfferFilterInput.selections) && Intrinsics.m123810e(this.tickets, activityOfferFilterInput.tickets);
    }

    public int hashCode() {
        return (this.selections.hashCode() * 31) + this.tickets.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityOfferFilterInput(selections=" + this.selections + ", tickets=" + this.tickets + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityOfferFilterInput(@NotNull AbstractC46506w0<? extends List<ActivitySelectedValueInput>> selections, @NotNull AbstractC46506w0<? extends List<ActivityTicketInput>> tickets) {
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        this.selections = selections;
        this.tickets = tickets;
    }

    public /* synthetic */ ActivityOfferFilterInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
