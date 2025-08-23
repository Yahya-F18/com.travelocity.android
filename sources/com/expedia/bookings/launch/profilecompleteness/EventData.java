package com.expedia.bookings.launch.profilecompleteness;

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
@kotlin.Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001d¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/EventData;", "", "Lcom/expedia/bookings/launch/profilecompleteness/Event;", "event", "Lcom/expedia/bookings/launch/profilecompleteness/Experience;", "experience", "Lcom/expedia/bookings/launch/profilecompleteness/Form;", "form", "<init>", "(Lcom/expedia/bookings/launch/profilecompleteness/Event;Lcom/expedia/bookings/launch/profilecompleteness/Experience;Lcom/expedia/bookings/launch/profilecompleteness/Form;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/launch/profilecompleteness/Event;Lcom/expedia/bookings/launch/profilecompleteness/Experience;Lcom/expedia/bookings/launch/profilecompleteness/Form;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$project_travelocityRelease", "(Lcom/expedia/bookings/launch/profilecompleteness/EventData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/launch/profilecompleteness/Event;", "component2", "()Lcom/expedia/bookings/launch/profilecompleteness/Experience;", "component3", "()Lcom/expedia/bookings/launch/profilecompleteness/Form;", "copy", "(Lcom/expedia/bookings/launch/profilecompleteness/Event;Lcom/expedia/bookings/launch/profilecompleteness/Experience;Lcom/expedia/bookings/launch/profilecompleteness/Form;)Lcom/expedia/bookings/launch/profilecompleteness/EventData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/launch/profilecompleteness/Event;", "getEvent", "Lcom/expedia/bookings/launch/profilecompleteness/Experience;", "getExperience", "Lcom/expedia/bookings/launch/profilecompleteness/Form;", "getForm", "Companion", "$serializer", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class EventData {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Event event;

    @NotNull
    private final Experience experience;

    @NotNull
    private final Form form;

    /* compiled from: ProfileCompletenessPayloadData.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/EventData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/launch/profilecompleteness/EventData;", "serializer", "()Lnw3/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<EventData> serializer() {
            return EventData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EventData(int i14, Event event, Experience experience, Form form, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, EventData$$serializer.INSTANCE.getDescriptor());
        }
        this.event = event;
        this.experience = experience;
        this.form = form;
    }

    public static /* synthetic */ EventData copy$default(EventData eventData, Event event, Experience experience, Form form, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = eventData.event;
        }
        if ((i14 & 2) != 0) {
            experience = eventData.experience;
        }
        if ((i14 & 4) != 0) {
            form = eventData.form;
        }
        return eventData.copy(event, experience, form);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$project_travelocityRelease(EventData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, Event$$serializer.INSTANCE, self.event);
        output.mo196976o(serialDesc, 1, Experience$$serializer.INSTANCE, self.experience);
        output.mo196976o(serialDesc, 2, Form$$serializer.INSTANCE, self.form);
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
    public final Form getForm() {
        return this.form;
    }

    @NotNull
    public final EventData copy(@NotNull Event event, @NotNull Experience experience, @NotNull Form form) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(form, "form");
        return new EventData(event, experience, form);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventData)) {
            return false;
        }
        EventData eventData = (EventData) other;
        return Intrinsics.m123810e(this.event, eventData.event) && Intrinsics.m123810e(this.experience, eventData.experience) && Intrinsics.m123810e(this.form, eventData.form);
    }

    @NotNull
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final Form getForm() {
        return this.form;
    }

    public int hashCode() {
        return (((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.form.hashCode();
    }

    @NotNull
    public String toString() {
        return "EventData(event=" + this.event + ", experience=" + this.experience + ", form=" + this.form + ")";
    }

    public EventData(@NotNull Event event, @NotNull Experience experience, @NotNull Form form) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(form, "form");
        this.event = event;
        this.experience = experience;
        this.form = form;
    }
}
