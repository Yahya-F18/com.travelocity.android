package com.expedia.bookings.launch.profilecompleteness;

import com.p063eg.clickstream.serde.Key;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: ProfileCompletenessPayloadData.kt */
@kotlin.Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessPayloadData;", "", "Lcom/expedia/bookings/launch/profilecompleteness/Metadata;", Key.METADATA, "Lcom/expedia/bookings/launch/profilecompleteness/Events;", Key.EVENTS, "<init>", "(Lcom/expedia/bookings/launch/profilecompleteness/Metadata;Lcom/expedia/bookings/launch/profilecompleteness/Events;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/launch/profilecompleteness/Metadata;Lcom/expedia/bookings/launch/profilecompleteness/Events;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$project_travelocityRelease", "(Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessPayloadData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/launch/profilecompleteness/Metadata;", "component2", "()Lcom/expedia/bookings/launch/profilecompleteness/Events;", "copy", "(Lcom/expedia/bookings/launch/profilecompleteness/Metadata;Lcom/expedia/bookings/launch/profilecompleteness/Events;)Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessPayloadData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/launch/profilecompleteness/Metadata;", "getMetadata", "Lcom/expedia/bookings/launch/profilecompleteness/Events;", "getEvents", "Companion", "$serializer", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class ProfileCompletenessPayloadData {

    @NotNull
    private final Events events;

    @NotNull
    private final Metadata metadata;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProfileCompletenessPayloadData.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessPayloadData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessPayloadData;", "serializer", "()Lnw3/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<ProfileCompletenessPayloadData> serializer() {
            return ProfileCompletenessPayloadData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ProfileCompletenessPayloadData(int i14, Metadata metadata, Events events, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, ProfileCompletenessPayloadData$$serializer.INSTANCE.getDescriptor());
        }
        this.metadata = metadata;
        this.events = events;
    }

    public static /* synthetic */ ProfileCompletenessPayloadData copy$default(ProfileCompletenessPayloadData profileCompletenessPayloadData, Metadata metadata, Events events, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            metadata = profileCompletenessPayloadData.metadata;
        }
        if ((i14 & 2) != 0) {
            events = profileCompletenessPayloadData.events;
        }
        return profileCompletenessPayloadData.copy(metadata, events);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$project_travelocityRelease(ProfileCompletenessPayloadData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, Metadata$$serializer.INSTANCE, self.metadata);
        output.mo196976o(serialDesc, 1, Events$$serializer.INSTANCE, self.events);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Events getEvents() {
        return this.events;
    }

    @NotNull
    public final ProfileCompletenessPayloadData copy(@NotNull Metadata metadata, @NotNull Events events) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(events, "events");
        return new ProfileCompletenessPayloadData(metadata, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileCompletenessPayloadData)) {
            return false;
        }
        ProfileCompletenessPayloadData profileCompletenessPayloadData = (ProfileCompletenessPayloadData) other;
        return Intrinsics.m123810e(this.metadata, profileCompletenessPayloadData.metadata) && Intrinsics.m123810e(this.events, profileCompletenessPayloadData.events);
    }

    @NotNull
    public final Events getEvents() {
        return this.events;
    }

    @NotNull
    public final Metadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return (this.metadata.hashCode() * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileCompletenessPayloadData(metadata=" + this.metadata + ", events=" + this.events + ")";
    }

    public ProfileCompletenessPayloadData(@NotNull Metadata metadata, @NotNull Events events) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(events, "events");
        this.metadata = metadata;
        this.events = events;
    }
}
