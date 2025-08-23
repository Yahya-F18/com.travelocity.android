package com.p063eg.clickstream;

import com.p063eg.clickstream.api.Event;
import com.p063eg.clickstream.api.EventPayload;
import com.p063eg.clickstream.api.Experience;
import com.p063eg.clickstream.api.TimeStamp;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DelegatedTrackableFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m122960d2 = {"Lcom/eg/clickstream/NonCompliantPayload;", "Lcom/eg/clickstream/api/EventPayload;", "Ljava/io/Serializable;", "event", "Lcom/eg/clickstream/api/Event;", "experience", "Lcom/eg/clickstream/api/Experience;", "timeStamps", "Lcom/eg/clickstream/api/TimeStamp;", "(Lcom/eg/clickstream/api/Event;Lcom/eg/clickstream/api/Experience;Lcom/eg/clickstream/api/TimeStamp;)V", "getEvent", "()Lcom/eg/clickstream/api/Event;", "getExperience", "()Lcom/eg/clickstream/api/Experience;", "getTimeStamps", "()Lcom/eg/clickstream/api/TimeStamp;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class NonCompliantPayload implements EventPayload, Serializable {

    @NotNull
    private final Event event;

    @NotNull
    private final Experience experience;

    @NotNull
    private final TimeStamp timeStamps;

    public NonCompliantPayload(@NotNull Event event, @NotNull Experience experience, @NotNull TimeStamp timeStamps) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        this.event = event;
        this.experience = experience;
        this.timeStamps = timeStamps;
    }

    public static /* synthetic */ NonCompliantPayload copy$default(NonCompliantPayload nonCompliantPayload, Event event, Experience experience, TimeStamp timeStamp, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = nonCompliantPayload.event;
        }
        if ((i14 & 2) != 0) {
            experience = nonCompliantPayload.experience;
        }
        if ((i14 & 4) != 0) {
            timeStamp = nonCompliantPayload.timeStamps;
        }
        return nonCompliantPayload.copy(event, experience, timeStamp);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final TimeStamp getTimeStamps() {
        return this.timeStamps;
    }

    @NotNull
    public final NonCompliantPayload copy(@NotNull Event event, @NotNull Experience experience, @NotNull TimeStamp timeStamps) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        return new NonCompliantPayload(event, experience, timeStamps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NonCompliantPayload)) {
            return false;
        }
        NonCompliantPayload nonCompliantPayload = (NonCompliantPayload) other;
        return Intrinsics.m123810e(this.event, nonCompliantPayload.event) && Intrinsics.m123810e(this.experience, nonCompliantPayload.experience) && Intrinsics.m123810e(this.timeStamps, nonCompliantPayload.timeStamps);
    }

    @Override // com.p063eg.clickstream.api.EventPayload
    @NotNull
    public Event getEvent() {
        return this.event;
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final TimeStamp getTimeStamps() {
        return this.timeStamps;
    }

    public int hashCode() {
        return (((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.timeStamps.hashCode();
    }

    @NotNull
    public String toString() {
        return "NonCompliantPayload(event=" + this.event + ", experience=" + this.experience + ", timeStamps=" + this.timeStamps + ")";
    }
}
