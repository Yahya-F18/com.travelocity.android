package com.expedia.communications.navigation;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterScreen.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/communications/navigation/CommunicationCenterScreen;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "Home", "ConversationDetail", "DeeplinkConversationDetail", "Lcom/expedia/communications/navigation/CommunicationCenterScreen$ConversationDetail;", "Lcom/expedia/communications/navigation/CommunicationCenterScreen$DeeplinkConversationDetail;", "Lcom/expedia/communications/navigation/CommunicationCenterScreen$Home;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CommunicationCenterScreen {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: CommunicationCenterScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/navigation/CommunicationCenterScreen$ConversationDetail;", "Lcom/expedia/communications/navigation/CommunicationCenterScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ConversationDetail extends CommunicationCenterScreen {
        public static final int $stable = 0;

        @NotNull
        public static final ConversationDetail INSTANCE = new ConversationDetail();

        private ConversationDetail() {
            super(CommunicationCenterScreenKt.CONVERSATION_DESTINATION, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ConversationDetail);
        }

        public int hashCode() {
            return 1999195611;
        }

        @NotNull
        public String toString() {
            return "ConversationDetail";
        }
    }

    /* compiled from: CommunicationCenterScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/navigation/CommunicationCenterScreen$DeeplinkConversationDetail;", "Lcom/expedia/communications/navigation/CommunicationCenterScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DeeplinkConversationDetail extends CommunicationCenterScreen {
        public static final int $stable = 0;

        @NotNull
        public static final DeeplinkConversationDetail INSTANCE = new DeeplinkConversationDetail();

        private DeeplinkConversationDetail() {
            super(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeeplinkConversationDetail);
        }

        public int hashCode() {
            return 221944929;
        }

        @NotNull
        public String toString() {
            return "DeeplinkConversationDetail";
        }
    }

    /* compiled from: CommunicationCenterScreen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/communications/navigation/CommunicationCenterScreen$Home;", "Lcom/expedia/communications/navigation/CommunicationCenterScreen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Home extends CommunicationCenterScreen {
        public static final int $stable = 0;

        @NotNull
        public static final Home INSTANCE = new Home();

        private Home() {
            super(CommunicationCenterScreenKt.MAIN_DESTINATION, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Home);
        }

        public int hashCode() {
            return 483758150;
        }

        @NotNull
        public String toString() {
            return "Home";
        }
    }

    public /* synthetic */ CommunicationCenterScreen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    private CommunicationCenterScreen(String str) {
        this.route = str;
    }
}
