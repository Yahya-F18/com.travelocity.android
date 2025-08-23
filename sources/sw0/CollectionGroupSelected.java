package sw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionGroupSelected.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00018B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, m122960d2 = {"Lsw0/b;", "Lcom/eg/clickstream/schema_v5/Event;", "Lsw0/e;", "event", "Lsw0/f;", "experience", "Lsw0/g;", "incentive", "Lsw0/a;", "additionalContext", "Lsw0/d;", "destination", "<init>", "(Lsw0/e;Lsw0/f;Lsw0/g;Lsw0/a;Lsw0/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsw0/e;", "getEvent", "()Lsw0/e;", "setEvent", "(Lsw0/e;)V", "e", "Lsw0/f;", "getExperience", "()Lsw0/f;", "setExperience", "(Lsw0/f;)V", PhoneLaunchActivity.TAG, "Lsw0/g;", "getIncentive", "()Lsw0/g;", "setIncentive", "(Lsw0/g;)V", "g", "Lsw0/a;", "getAdditionalContext", "()Lsw0/a;", "setAdditionalContext", "(Lsw0/a;)V", "h", "Lsw0/d;", "getDestination", "()Lsw0/d;", "setDestination", "(Lsw0/d;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class CollectionGroupSelected implements Event {

    /* renamed from: j */
    public static final int f280395j = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("incentive")
    @NotNull
    public Incentive incentive;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination")
    @NotNull
    public Destination destination;

    public CollectionGroupSelected(@NotNull Event event, @NotNull Experience experience, @NotNull Incentive incentive, @NotNull AdditionalContext additionalContext, @NotNull Destination destination) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(incentive, "incentive");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.event = event;
        this.experience = experience;
        this.incentive = incentive;
        this.additionalContext = additionalContext;
        this.destination = destination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionGroupSelected)) {
            return false;
        }
        CollectionGroupSelected collectionGroupSelected = (CollectionGroupSelected) other;
        return Intrinsics.m123810e(this.event, collectionGroupSelected.event) && Intrinsics.m123810e(this.experience, collectionGroupSelected.experience) && Intrinsics.m123810e(this.incentive, collectionGroupSelected.incentive) && Intrinsics.m123810e(this.additionalContext, collectionGroupSelected.additionalContext) && Intrinsics.m123810e(this.destination, collectionGroupSelected.destination);
    }

    public int hashCode() {
        return (((((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.incentive.hashCode()) * 31) + this.additionalContext.hashCode()) * 31) + this.destination.hashCode();
    }

    @NotNull
    public String toString() {
        return "CollectionGroupSelected(event=" + this.event + ", experience=" + this.experience + ", incentive=" + this.incentive + ", additionalContext=" + this.additionalContext + ", destination=" + this.destination + ")";
    }
}
