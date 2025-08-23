package com.p063eg.clickstream.schema_v5.native_app_background_v2_11_0;

import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: NativeAppBackground.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0002)*B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006+"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/NativeAppBackground;", "Lcom/eg/clickstream/schema_v5/Event;", "event", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Experience;", "notification", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;", "<init>", "(Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Event;Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Identifiers;Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Experience;Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;)V", "getEvent", "()Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Event;", "setEvent", "(Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Event;)V", "getIdentifiers", "()Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Identifiers;", "setIdentifiers", "(Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Identifiers;)V", "getExperience", "()Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Experience;", "setExperience", "(Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Experience;)V", "getNotification", "()Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;", "setNotification", "(Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class NativeAppBackground implements Event {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("event")
    @NotNull
    private Event event;

    @InterfaceC55851c("experience")
    @NotNull
    private Experience experience;

    @InterfaceC55851c("identifiers")
    @NotNull
    private Identifiers identifiers;

    @InterfaceC55851c("notification")
    private Notification notification;

    /* compiled from: NativeAppBackground.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/NativeAppBackground$Builder;", "", "event", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Experience;", "<init>", "(Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Event;Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Identifiers;Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Experience;)V", "notification", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Notification;", "build", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/NativeAppBackground;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private Event event;

        @NotNull
        private Experience experience;

        @NotNull
        private Identifiers identifiers;
        private Notification notification;

        public Builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.identifiers = identifiers;
            this.experience = experience;
        }

        @NotNull
        public final NativeAppBackground build() {
            return new NativeAppBackground(this.event, this.identifiers, this.experience, this.notification);
        }

        @NotNull
        public final Builder event(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            return this;
        }

        @NotNull
        public final Builder experience(@NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.experience = experience;
            return this;
        }

        @NotNull
        public final Builder identifiers(@NotNull Identifiers identifiers) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            this.identifiers = identifiers;
            return this;
        }

        @NotNull
        public final Builder notification(Notification notification) {
            this.notification = notification;
            return this;
        }
    }

    /* compiled from: NativeAppBackground.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/NativeAppBackground$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/NativeAppBackground$Builder;", "event", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Event;", "identifiers", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Identifiers;", "experience", "Lcom/eg/clickstream/schema_v5/native_app_background_v2_11_0/Experience;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new Builder(event, identifiers, experience);
        }

        private Companion() {
        }
    }

    public NativeAppBackground(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, Notification notification) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.notification = notification;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience) {
        return INSTANCE.builder(event, identifiers, experience);
    }

    public static /* synthetic */ NativeAppBackground copy$default(NativeAppBackground nativeAppBackground, Event event, Identifiers identifiers, Experience experience, Notification notification, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = nativeAppBackground.event;
        }
        if ((i14 & 2) != 0) {
            identifiers = nativeAppBackground.identifiers;
        }
        if ((i14 & 4) != 0) {
            experience = nativeAppBackground.experience;
        }
        if ((i14 & 8) != 0) {
            notification = nativeAppBackground.notification;
        }
        return nativeAppBackground.copy(event, identifiers, experience, notification);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    /* renamed from: component4, reason: from getter */
    public final Notification getNotification() {
        return this.notification;
    }

    @NotNull
    public final NativeAppBackground copy(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, Notification notification) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        return new NativeAppBackground(event, identifiers, experience, notification);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeAppBackground)) {
            return false;
        }
        NativeAppBackground nativeAppBackground = (NativeAppBackground) other;
        return Intrinsics.m123810e(this.event, nativeAppBackground.event) && Intrinsics.m123810e(this.identifiers, nativeAppBackground.identifiers) && Intrinsics.m123810e(this.experience, nativeAppBackground.experience) && Intrinsics.m123810e(this.notification, nativeAppBackground.notification);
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
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    public final Notification getNotification() {
        return this.notification;
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31;
        Notification notification = this.notification;
        return iHashCode + (notification == null ? 0 : notification.hashCode());
    }

    public final void setEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<set-?>");
        this.event = event;
    }

    public final void setExperience(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<set-?>");
        this.experience = experience;
    }

    public final void setIdentifiers(@NotNull Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(identifiers, "<set-?>");
        this.identifiers = identifiers;
    }

    public final void setNotification(Notification notification) {
        this.notification = notification;
    }

    @NotNull
    public String toString() {
        return "NativeAppBackground(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", notification=" + this.notification + ")";
    }

    public /* synthetic */ NativeAppBackground(Event event, Identifiers identifiers, Experience experience, Notification notification, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(event, identifiers, experience, (i14 & 8) != 0 ? null : notification);
    }
}
