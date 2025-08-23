package com.expedia.communications.navigation;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: InboxScreen.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \f2\u00020\u0001:\u0005\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/communications/navigation/InboxScreen;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "HomeScreen", "NotificationsHomeScreen", "ConversationsHomeScreen", "UnknownScreen", "Companion", "Lcom/expedia/communications/navigation/InboxScreen$ConversationsHomeScreen;", "Lcom/expedia/communications/navigation/InboxScreen$HomeScreen;", "Lcom/expedia/communications/navigation/InboxScreen$NotificationsHomeScreen;", "Lcom/expedia/communications/navigation/InboxScreen$UnknownScreen;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class InboxScreen {
    public static final int $stable = 0;

    @NotNull
    private static final String CONVERSATIONS_HOME_DESTINATION = "main-conversations";

    @NotNull
    private static final String ERROR_SCREEN_DESTINATION = "navigation-error";

    @NotNull
    private static final String HOME_DESTINATION = "main";

    @NotNull
    private static final String NOTIFICATIONS_HOME_DESTINATION = "main-notifications";

    @NotNull
    private final String route;

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/navigation/InboxScreen$ConversationsHomeScreen;", "Lcom/expedia/communications/navigation/InboxScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ConversationsHomeScreen extends InboxScreen {
        public static final int $stable = 0;

        @NotNull
        public static final ConversationsHomeScreen INSTANCE = new ConversationsHomeScreen();

        private ConversationsHomeScreen() {
            super(InboxScreen.CONVERSATIONS_HOME_DESTINATION, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ConversationsHomeScreen);
        }

        public int hashCode() {
            return -1606279857;
        }

        @NotNull
        public String toString() {
            return "ConversationsHomeScreen";
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/navigation/InboxScreen$HomeScreen;", "Lcom/expedia/communications/navigation/InboxScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HomeScreen extends InboxScreen {
        public static final int $stable = 0;

        @NotNull
        public static final HomeScreen INSTANCE = new HomeScreen();

        private HomeScreen() {
            super("main", null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof HomeScreen);
        }

        public int hashCode() {
            return 1739618039;
        }

        @NotNull
        public String toString() {
            return "HomeScreen";
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/navigation/InboxScreen$NotificationsHomeScreen;", "Lcom/expedia/communications/navigation/InboxScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NotificationsHomeScreen extends InboxScreen {
        public static final int $stable = 0;

        @NotNull
        public static final NotificationsHomeScreen INSTANCE = new NotificationsHomeScreen();

        private NotificationsHomeScreen() {
            super(InboxScreen.NOTIFICATIONS_HOME_DESTINATION, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotificationsHomeScreen);
        }

        public int hashCode() {
            return 850206695;
        }

        @NotNull
        public String toString() {
            return "NotificationsHomeScreen";
        }
    }

    /* compiled from: InboxScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/navigation/InboxScreen$UnknownScreen;", "Lcom/expedia/communications/navigation/InboxScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UnknownScreen extends InboxScreen {
        public static final int $stable = 0;

        @NotNull
        public static final UnknownScreen INSTANCE = new UnknownScreen();

        private UnknownScreen() {
            super(InboxScreen.ERROR_SCREEN_DESTINATION, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UnknownScreen);
        }

        public int hashCode() {
            return 1422916874;
        }

        @NotNull
        public String toString() {
            return "UnknownScreen";
        }
    }

    public /* synthetic */ InboxScreen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    private InboxScreen(String str) {
        this.route = str;
    }
}
