package com.expedia.bookings.vac;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx2.ChatOptions;

/* compiled from: VacTripCollaborationUiState.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacTripCollaborationUiState;", "", "Chat", "Error", "Lcom/expedia/bookings/vac/VacTripCollaborationUiState$Chat;", "Lcom/expedia/bookings/vac/VacTripCollaborationUiState$Error;", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface VacTripCollaborationUiState {

    /* compiled from: VacTripCollaborationUiState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacTripCollaborationUiState$Chat;", "Lcom/expedia/bookings/vac/VacTripCollaborationUiState;", "Lvx2/j;", UrlParamsAndKeys.optionsParam, "", "tripId", "<init>", "(Lvx2/j;Ljava/lang/String;)V", "component1", "()Lvx2/j;", "component2", "()Ljava/lang/String;", "copy", "(Lvx2/j;Ljava/lang/String;)Lcom/expedia/bookings/vac/VacTripCollaborationUiState$Chat;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvx2/j;", "getOptions", "Ljava/lang/String;", "getTripId", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Chat implements VacTripCollaborationUiState {
        public static final int $stable = 0;

        @NotNull
        private final ChatOptions options;

        @NotNull
        private final String tripId;

        public Chat(@NotNull ChatOptions options, @NotNull String tripId) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            this.options = options;
            this.tripId = tripId;
        }

        public static /* synthetic */ Chat copy$default(Chat chat, ChatOptions chatOptions, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                chatOptions = chat.options;
            }
            if ((i14 & 2) != 0) {
                str = chat.tripId;
            }
            return chat.copy(chatOptions, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ChatOptions getOptions() {
            return this.options;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTripId() {
            return this.tripId;
        }

        @NotNull
        public final Chat copy(@NotNull ChatOptions options, @NotNull String tripId) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            return new Chat(options, tripId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chat)) {
                return false;
            }
            Chat chat = (Chat) other;
            return Intrinsics.m123810e(this.options, chat.options) && Intrinsics.m123810e(this.tripId, chat.tripId);
        }

        @NotNull
        public final ChatOptions getOptions() {
            return this.options;
        }

        @NotNull
        public final String getTripId() {
            return this.tripId;
        }

        public int hashCode() {
            return (this.options.hashCode() * 31) + this.tripId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Chat(options=" + this.options + ", tripId=" + this.tripId + ")";
        }
    }

    /* compiled from: VacTripCollaborationUiState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacTripCollaborationUiState$Error;", "Lcom/expedia/bookings/vac/VacTripCollaborationUiState;", "<init>", "()V", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Error implements VacTripCollaborationUiState {
        public static final int $stable = 0;

        @NotNull
        public static final Error INSTANCE = new Error();

        private Error() {
        }
    }
}
