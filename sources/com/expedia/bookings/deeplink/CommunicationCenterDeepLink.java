package com.expedia.bookings.deeplink;

import com.expedia.bookings.deeplink.CommunicationCenterDeepLink;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CommunicationCenterDeepLink.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00042341B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ>\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001f¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;", "tabSelected", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "itineraryNumber", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;", "navigationType", "<init>", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;", "copy", "(Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;)Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;", "getTabSelected", "Ljava/lang/String;", "getConversationId", "getItineraryNumber", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;", "getNavigationType", "Companion", "Tab", "NavigationType", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class CommunicationCenterDeepLink implements DeepLink {
    private final String conversationId;
    private final String itineraryNumber;

    @NotNull
    private final NavigationType navigationType;
    private final Tab tabSelected;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {Tab.INSTANCE.serializer(), null, null, NavigationType.INSTANCE.serializer()};

    /* compiled from: CommunicationCenterDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<CommunicationCenterDeepLink> serializer() {
            return CommunicationCenterDeepLink$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CommunicationCenterDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.DEFAULT, "CREATE_CONVERSATION", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final class NavigationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ NavigationType[] $VALUES;

        @NotNull
        private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final NavigationType DEFAULT = new NavigationType(OneKeyLoyaltyFragment.DEFAULT, 0);
        public static final NavigationType CREATE_CONVERSATION = new NavigationType("CREATE_CONVERSATION", 1);

        /* compiled from: CommunicationCenterDeepLink.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$NavigationType;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
                return (InterfaceC56343d) NavigationType.$cachedSerializer$delegate.getValue();
            }

            @NotNull
            public final InterfaceC56343d<NavigationType> serializer() {
                return get$cachedSerializer();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private static final /* synthetic */ NavigationType[] $values() {
            return new NavigationType[]{DEFAULT, CREATE_CONVERSATION};
        }

        static {
            NavigationType[] navigationTypeArr$values = $values();
            $VALUES = navigationTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(navigationTypeArr$values);
            INSTANCE = new Companion(null);
            $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.deeplink.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CommunicationCenterDeepLink.NavigationType._init_$_anonymous_();
                }
            });
        }

        private NavigationType(String str, int i14) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
            return C66234j0.m207739b("com.expedia.bookings.deeplink.CommunicationCenterDeepLink.NavigationType", values());
        }

        @NotNull
        public static EnumEntries<NavigationType> getEntries() {
            return $ENTRIES;
        }

        public static NavigationType valueOf(String str) {
            return (NavigationType) Enum.valueOf(NavigationType.class, str);
        }

        public static NavigationType[] values() {
            return (NavigationType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CommunicationCenterDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;", "", "path", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "Notifications", "Messages", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final class Tab {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Tab[] $VALUES;

        @NotNull
        private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        @NotNull
        private final String path;
        public static final Tab Notifications = new Tab("Notifications", 0, "notifications");
        public static final Tab Messages = new Tab("Messages", 1, "chats");

        /* compiled from: CommunicationCenterDeepLink.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink$Tab;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
                return (InterfaceC56343d) Tab.$cachedSerializer$delegate.getValue();
            }

            @NotNull
            public final InterfaceC56343d<Tab> serializer() {
                return get$cachedSerializer();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private static final /* synthetic */ Tab[] $values() {
            return new Tab[]{Notifications, Messages};
        }

        static {
            Tab[] tabArr$values = $values();
            $VALUES = tabArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(tabArr$values);
            INSTANCE = new Companion(null);
            $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.deeplink.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CommunicationCenterDeepLink.Tab._init_$_anonymous_();
                }
            });
        }

        private Tab(String str, int i14, String str2) {
            this.path = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
            return C66234j0.m207739b("com.expedia.bookings.deeplink.CommunicationCenterDeepLink.Tab", values());
        }

        @NotNull
        public static EnumEntries<Tab> getEntries() {
            return $ENTRIES;
        }

        public static Tab valueOf(String str) {
            return (Tab) Enum.valueOf(Tab.class, str);
        }

        public static Tab[] values() {
            return (Tab[]) $VALUES.clone();
        }

        @NotNull
        public final String getPath() {
            return this.path;
        }
    }

    public CommunicationCenterDeepLink() {
        this((Tab) null, (String) null, (String) null, (NavigationType) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ CommunicationCenterDeepLink copy$default(CommunicationCenterDeepLink communicationCenterDeepLink, Tab tab, String str, String str2, NavigationType navigationType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tab = communicationCenterDeepLink.tabSelected;
        }
        if ((i14 & 2) != 0) {
            str = communicationCenterDeepLink.conversationId;
        }
        if ((i14 & 4) != 0) {
            str2 = communicationCenterDeepLink.itineraryNumber;
        }
        if ((i14 & 8) != 0) {
            navigationType = communicationCenterDeepLink.navigationType;
        }
        return communicationCenterDeepLink.copy(tab, str, str2, navigationType);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(CommunicationCenterDeepLink self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (output.mo196960F(serialDesc, 0) || self.tabSelected != null) {
            output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.tabSelected);
        }
        if (output.mo196960F(serialDesc, 1) || self.conversationId != null) {
            output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.conversationId);
        }
        if (output.mo196960F(serialDesc, 2) || self.itineraryNumber != null) {
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.itineraryNumber);
        }
        if (!output.mo196960F(serialDesc, 3) && self.navigationType == NavigationType.DEFAULT) {
            return;
        }
        output.mo196976o(serialDesc, 3, interfaceC56343dArr[3], self.navigationType);
    }

    /* renamed from: component1, reason: from getter */
    public final Tab getTabSelected() {
        return this.tabSelected;
    }

    /* renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final NavigationType getNavigationType() {
        return this.navigationType;
    }

    @NotNull
    public final CommunicationCenterDeepLink copy(Tab tabSelected, String conversationId, String itineraryNumber, @NotNull NavigationType navigationType) {
        Intrinsics.checkNotNullParameter(navigationType, "navigationType");
        return new CommunicationCenterDeepLink(tabSelected, conversationId, itineraryNumber, navigationType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterDeepLink)) {
            return false;
        }
        CommunicationCenterDeepLink communicationCenterDeepLink = (CommunicationCenterDeepLink) other;
        return this.tabSelected == communicationCenterDeepLink.tabSelected && Intrinsics.m123810e(this.conversationId, communicationCenterDeepLink.conversationId) && Intrinsics.m123810e(this.itineraryNumber, communicationCenterDeepLink.itineraryNumber) && this.navigationType == communicationCenterDeepLink.navigationType;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    @NotNull
    public final NavigationType getNavigationType() {
        return this.navigationType;
    }

    public final Tab getTabSelected() {
        return this.tabSelected;
    }

    public int hashCode() {
        Tab tab = this.tabSelected;
        int iHashCode = (tab == null ? 0 : tab.hashCode()) * 31;
        String str = this.conversationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.itineraryNumber;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.navigationType.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterDeepLink(tabSelected=" + this.tabSelected + ", conversationId=" + this.conversationId + ", itineraryNumber=" + this.itineraryNumber + ", navigationType=" + this.navigationType + ")";
    }

    public /* synthetic */ CommunicationCenterDeepLink(int i14, Tab tab, String str, String str2, NavigationType navigationType, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.tabSelected = null;
        } else {
            this.tabSelected = tab;
        }
        if ((i14 & 2) == 0) {
            this.conversationId = null;
        } else {
            this.conversationId = str;
        }
        if ((i14 & 4) == 0) {
            this.itineraryNumber = null;
        } else {
            this.itineraryNumber = str2;
        }
        if ((i14 & 8) == 0) {
            this.navigationType = NavigationType.DEFAULT;
        } else {
            this.navigationType = navigationType;
        }
    }

    public CommunicationCenterDeepLink(Tab tab, String str, String str2, @NotNull NavigationType navigationType) {
        Intrinsics.checkNotNullParameter(navigationType, "navigationType");
        this.tabSelected = tab;
        this.conversationId = str;
        this.itineraryNumber = str2;
        this.navigationType = navigationType;
    }

    public /* synthetic */ CommunicationCenterDeepLink(Tab tab, String str, String str2, NavigationType navigationType, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : tab, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? NavigationType.DEFAULT : navigationType);
    }
}
