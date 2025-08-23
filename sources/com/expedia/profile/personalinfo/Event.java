package com.expedia.profile.personalinfo;

import com.expedia.bookings.data.sdui.SDUIAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Event.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/Event;", "", "<init>", "()V", "SDUIEvent", "Native", "Lcom/expedia/profile/personalinfo/Event$Native;", "Lcom/expedia/profile/personalinfo/Event$SDUIEvent;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class Event {
    public static final int $stable = 0;

    /* compiled from: Event.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/Event$Native;", "Lcom/expedia/profile/personalinfo/Event;", "action", "Lcom/expedia/profile/personalinfo/NativeAction;", "<init>", "(Lcom/expedia/profile/personalinfo/NativeAction;)V", "getAction", "()Lcom/expedia/profile/personalinfo/NativeAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Native extends Event {
        public static final int $stable = 8;

        @NotNull
        private final NativeAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Native(@NotNull NativeAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ Native copy$default(Native r04, NativeAction nativeAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                nativeAction = r04.action;
            }
            return r04.copy(nativeAction);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final NativeAction getAction() {
            return this.action;
        }

        @NotNull
        public final Native copy(@NotNull NativeAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Native(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Native) && Intrinsics.m123810e(this.action, ((Native) other).action);
        }

        @NotNull
        public final NativeAction getAction() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "Native(action=" + this.action + ")";
        }
    }

    /* compiled from: Event.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/Event$SDUIEvent;", "Lcom/expedia/profile/personalinfo/Event;", "action", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAction;)V", "getAction", "()Lcom/expedia/bookings/data/sdui/SDUIAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SDUIEvent extends Event {
        public static final int $stable = 8;

        @NotNull
        private final SDUIAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SDUIEvent(@NotNull SDUIAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ SDUIEvent copy$default(SDUIEvent sDUIEvent, SDUIAction sDUIAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAction = sDUIEvent.action;
            }
            return sDUIEvent.copy(sDUIAction);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIAction getAction() {
            return this.action;
        }

        @NotNull
        public final SDUIEvent copy(@NotNull SDUIAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new SDUIEvent(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SDUIEvent) && Intrinsics.m123810e(this.action, ((SDUIEvent) other).action);
        }

        @NotNull
        public final SDUIAction getAction() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "SDUIEvent(action=" + this.action + ")";
        }
    }

    public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Event() {
    }
}
