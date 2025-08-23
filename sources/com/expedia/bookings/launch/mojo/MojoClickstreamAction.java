package com.expedia.bookings.launch.mojo;

import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MojoClickstreamAction.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/launch/mojo/MojoClickstreamAction;", "Lcom/eg/clickstream/schema_v5/Event;", "event", "Lcom/expedia/bookings/launch/mojo/MojoClickstreamEvent;", "<init>", "(Lcom/expedia/bookings/launch/mojo/MojoClickstreamEvent;)V", "getEvent", "()Lcom/expedia/bookings/launch/mojo/MojoClickstreamEvent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MojoClickstreamAction implements Event {
    public static final int $stable = 0;

    @InterfaceC55851c("event")
    @NotNull
    private final MojoClickstreamEvent event;

    public MojoClickstreamAction(@NotNull MojoClickstreamEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
    }

    public static /* synthetic */ MojoClickstreamAction copy$default(MojoClickstreamAction mojoClickstreamAction, MojoClickstreamEvent mojoClickstreamEvent, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            mojoClickstreamEvent = mojoClickstreamAction.event;
        }
        return mojoClickstreamAction.copy(mojoClickstreamEvent);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MojoClickstreamEvent getEvent() {
        return this.event;
    }

    @NotNull
    public final MojoClickstreamAction copy(@NotNull MojoClickstreamEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return new MojoClickstreamAction(event);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MojoClickstreamAction) && Intrinsics.m123810e(this.event, ((MojoClickstreamAction) other).event);
    }

    @NotNull
    public final MojoClickstreamEvent getEvent() {
        return this.event;
    }

    public int hashCode() {
        return this.event.hashCode();
    }

    @NotNull
    public String toString() {
        return "MojoClickstreamAction(event=" + this.event + ")";
    }
}
