package ww0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionViewAllSelected.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lww0/c;", "Lcom/eg/clickstream/schema_v5/Event;", "Lww0/d;", "event", "Lww0/e;", "experience", "Lww0/a;", "additionalContext", "Lww0/f;", "incentive", "<init>", "(Lww0/d;Lww0/e;Lww0/a;Lww0/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lww0/d;", "getEvent", "()Lww0/d;", "setEvent", "(Lww0/d;)V", "e", "Lww0/e;", "getExperience", "()Lww0/e;", "setExperience", "(Lww0/e;)V", PhoneLaunchActivity.TAG, "Lww0/a;", "getAdditionalContext", "()Lww0/a;", "setAdditionalContext", "(Lww0/a;)V", "g", "Lww0/f;", "getIncentive", "()Lww0/f;", "setIncentive", "(Lww0/f;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ww0.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class CollectionViewAllSelected implements Event {

    /* renamed from: i */
    public static final int f334579i = 8;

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
    public AdditionalContext additionalContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("incentive")
    public Incentive incentive;

    public CollectionViewAllSelected(@NotNull Event event, @NotNull Experience experience, AdditionalContext additionalContext, Incentive incentive) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.incentive = incentive;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionViewAllSelected)) {
            return false;
        }
        CollectionViewAllSelected collectionViewAllSelected = (CollectionViewAllSelected) other;
        return Intrinsics.m123810e(this.event, collectionViewAllSelected.event) && Intrinsics.m123810e(this.experience, collectionViewAllSelected.experience) && Intrinsics.m123810e(this.additionalContext, collectionViewAllSelected.additionalContext) && Intrinsics.m123810e(this.incentive, collectionViewAllSelected.incentive);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        int iHashCode2 = (iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode())) * 31;
        Incentive incentive = this.incentive;
        return iHashCode2 + (incentive != null ? incentive.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CollectionViewAllSelected(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", incentive=" + this.incentive + ")";
    }
}
