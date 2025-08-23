package com.expedia.bookings.androidcommon.aiagent.chatgpt;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToChatGptActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint;", "", "<init>", "()V", "HomeEntryPoint", "DiscoverTabEntryPoint", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint$DiscoverTabEntryPoint;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint$HomeEntryPoint;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class ChatGptEntryPoint {
    public static final int $stable = 0;

    /* compiled from: NavigateToChatGptActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint$DiscoverTabEntryPoint;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DiscoverTabEntryPoint extends ChatGptEntryPoint {
        public static final int $stable = 0;

        @NotNull
        public static final DiscoverTabEntryPoint INSTANCE = new DiscoverTabEntryPoint();

        private DiscoverTabEntryPoint() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DiscoverTabEntryPoint);
        }

        public int hashCode() {
            return -1607914976;
        }

        @NotNull
        public String toString() {
            return "DiscoverTabEntryPoint";
        }
    }

    /* compiled from: NavigateToChatGptActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint$HomeEntryPoint;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HomeEntryPoint extends ChatGptEntryPoint {
        public static final int $stable = 0;

        @NotNull
        public static final HomeEntryPoint INSTANCE = new HomeEntryPoint();

        private HomeEntryPoint() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof HomeEntryPoint);
        }

        public int hashCode() {
            return -932132505;
        }

        @NotNull
        public String toString() {
            return "HomeEntryPoint";
        }
    }

    public /* synthetic */ ChatGptEntryPoint(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ChatGptEntryPoint() {
    }
}
