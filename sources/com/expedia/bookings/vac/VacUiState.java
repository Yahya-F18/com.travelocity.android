package com.expedia.bookings.vac;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx2.ChatConfigs;
import vx2.ChatOptions;

/* compiled from: VacUiState.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacUiState;", "", "Chat", "Error", "Lcom/expedia/bookings/vac/VacUiState$Chat;", "Lcom/expedia/bookings/vac/VacUiState$Error;", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface VacUiState {

    /* compiled from: VacUiState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacUiState$Chat;", "Lcom/expedia/bookings/vac/VacUiState;", "Lvx2/e;", "config", "Lvx2/j;", UrlParamsAndKeys.optionsParam, "<init>", "(Lvx2/e;Lvx2/j;)V", "component1", "()Lvx2/e;", "component2", "()Lvx2/j;", "copy", "(Lvx2/e;Lvx2/j;)Lcom/expedia/bookings/vac/VacUiState$Chat;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvx2/e;", "getConfig", "Lvx2/j;", "getOptions", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Chat implements VacUiState {
        public static final int $stable = 0;

        @NotNull
        private final ChatConfigs config;

        @NotNull
        private final ChatOptions options;

        public Chat(@NotNull ChatConfigs config, @NotNull ChatOptions options) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(options, "options");
            this.config = config;
            this.options = options;
        }

        public static /* synthetic */ Chat copy$default(Chat chat, ChatConfigs chatConfigs, ChatOptions chatOptions, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                chatConfigs = chat.config;
            }
            if ((i14 & 2) != 0) {
                chatOptions = chat.options;
            }
            return chat.copy(chatConfigs, chatOptions);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ChatConfigs getConfig() {
            return this.config;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ChatOptions getOptions() {
            return this.options;
        }

        @NotNull
        public final Chat copy(@NotNull ChatConfigs config, @NotNull ChatOptions options) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(options, "options");
            return new Chat(config, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chat)) {
                return false;
            }
            Chat chat = (Chat) other;
            return Intrinsics.m123810e(this.config, chat.config) && Intrinsics.m123810e(this.options, chat.options);
        }

        @NotNull
        public final ChatConfigs getConfig() {
            return this.config;
        }

        @NotNull
        public final ChatOptions getOptions() {
            return this.options;
        }

        public int hashCode() {
            return (this.config.hashCode() * 31) + this.options.hashCode();
        }

        @NotNull
        public String toString() {
            return "Chat(config=" + this.config + ", options=" + this.options + ")";
        }
    }

    /* compiled from: VacUiState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacUiState$Error;", "Lcom/expedia/bookings/vac/VacUiState;", "<init>", "()V", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Error implements VacUiState {
        public static final int $stable = 0;

        @NotNull
        public static final Error INSTANCE = new Error();

        private Error() {
        }
    }
}
