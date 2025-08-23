package vw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionPresented.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00010B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lvw0/b;", "Lcom/eg/clickstream/schema_v5/Event;", "Lvw0/d;", "event", "Lvw0/e;", "experience", "Lvw0/f;", "incentive", "Lvw0/a;", "additionalContext", "<init>", "(Lvw0/d;Lvw0/e;Lvw0/f;Lvw0/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lvw0/d;", "getEvent", "()Lvw0/d;", "setEvent", "(Lvw0/d;)V", "e", "Lvw0/e;", "getExperience", "()Lvw0/e;", "setExperience", "(Lvw0/e;)V", PhoneLaunchActivity.TAG, "Lvw0/f;", "getIncentive", "()Lvw0/f;", "setIncentive", "(Lvw0/f;)V", "g", "Lvw0/a;", "getAdditionalContext", "()Lvw0/a;", "setAdditionalContext", "(Lvw0/a;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vw0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class CollectionPresented implements Event {

    /* renamed from: i */
    public static final int f321452i = 8;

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
    public AdditionalContext additionalContext;

    public CollectionPresented(@NotNull Event event, @NotNull Experience experience, @NotNull Incentive incentive, AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(incentive, "incentive");
        this.event = event;
        this.experience = experience;
        this.incentive = incentive;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionPresented)) {
            return false;
        }
        CollectionPresented collectionPresented = (CollectionPresented) other;
        return Intrinsics.m123810e(this.event, collectionPresented.event) && Intrinsics.m123810e(this.experience, collectionPresented.experience) && Intrinsics.m123810e(this.incentive, collectionPresented.incentive) && Intrinsics.m123810e(this.additionalContext, collectionPresented.additionalContext);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.incentive.hashCode()) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        return iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode());
    }

    @NotNull
    public String toString() {
        return "CollectionPresented(event=" + this.event + ", experience=" + this.experience + ", incentive=" + this.incentive + ", additionalContext=" + this.additionalContext + ")";
    }
}
