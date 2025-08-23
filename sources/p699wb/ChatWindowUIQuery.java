package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.AuthenticationConfigInput;
import md0.ContextInput;
import md0.ConversationContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p618te.VacChatConfigFragment;
import p618te.VacConversationIntroFragment;
import p618te.VacFeedbackFormAsReportProblemFragment;
import p618te.VacMenuButtonListItem;
import p618te.VacToggleMenuListItem;
import p618te.VacToolbarFragment;
import p706wj.C79513f;
import p734xb.C82015f0;
import p734xb.C82214p0;
import qa.InterfaceC62145g;
import re.VacAnalyticsFragment;
import re.VacChatFooterFragment;
import re.VacChatHeaderFragment;

/* compiled from: ChatWindowUIQuery.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000f45+)6378/9:;<=0B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b!\u0010\u0010J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b)\u0010.R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b/\u0010.R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102¨\u0006>"}, m122960d2 = {"Lwb/f;", "Lma/y0;", "Lwb/f$f;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/km;", "authenticationConfig", "Lmd0/x40;", "conversationContext", "", "fetchHeader", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Z)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "()Z", "e", PhoneLaunchActivity.TAG, "o", "k", "j", "i", "n", "l", "h", "m", "g", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.f, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ChatWindowUIQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f324677f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AuthenticationConfigInput> authenticationConfig;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ConversationContextInput> conversationContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean fetchHeader;

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/f$a;", "", "", "__typename", "Lre/pf0;", "vacAnalyticsFragment", "<init>", "(Ljava/lang/String;Lre/pf0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pf0;", "()Lre/pf0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VacAnalyticsFragment vacAnalyticsFragment;

        public Analytic(@NotNull String __typename, VacAnalyticsFragment vacAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.vacAnalyticsFragment = vacAnalyticsFragment;
        }

        /* renamed from: a, reason: from getter */
        public final VacAnalyticsFragment getVacAnalyticsFragment() {
            return this.vacAnalyticsFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.vacAnalyticsFragment, analytic.vacAnalyticsFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VacAnalyticsFragment vacAnalyticsFragment = this.vacAnalyticsFragment;
            return iHashCode + (vacAnalyticsFragment == null ? 0 : vacAnalyticsFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", vacAnalyticsFragment=" + this.vacAnalyticsFragment + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b \u0010$R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\u0011R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b'\u0010\u0011¨\u0006("}, m122960d2 = {"Lwb/f$b;", "", "", "Lwb/f$a;", "analytics", "Lwb/f$k;", "header", "Lwb/f$e;", "conversationIntro", "Lwb/f$j;", "footer", "", "skipToMostRecentMessageAccessibilityLabel", "__typename", "<init>", "(Ljava/util/List;Lwb/f$k;Lwb/f$e;Lwb/f$j;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lwb/f$k;", "d", "()Lwb/f$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/f$e;", "()Lwb/f$e;", "Lwb/f$j;", "()Lwb/f$j;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$b, reason: from toString */
    public static final /* data */ class Chat {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Analytic> analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Header header;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ConversationIntro conversationIntro;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Footer footer;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String skipToMostRecentMessageAccessibilityLabel;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Chat(List<Analytic> list, Header header, ConversationIntro conversationIntro, @NotNull Footer footer, @NotNull String skipToMostRecentMessageAccessibilityLabel, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(footer, "footer");
            Intrinsics.checkNotNullParameter(skipToMostRecentMessageAccessibilityLabel, "skipToMostRecentMessageAccessibilityLabel");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.analytics = list;
            this.header = header;
            this.conversationIntro = conversationIntro;
            this.footer = footer;
            this.skipToMostRecentMessageAccessibilityLabel = skipToMostRecentMessageAccessibilityLabel;
            this.__typename = __typename;
        }

        /* renamed from: a */
        public final List<Analytic> m248345a() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final ConversationIntro getConversationIntro() {
            return this.conversationIntro;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Footer getFooter() {
            return this.footer;
        }

        /* renamed from: d, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getSkipToMostRecentMessageAccessibilityLabel() {
            return this.skipToMostRecentMessageAccessibilityLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chat)) {
                return false;
            }
            Chat chat = (Chat) other;
            return Intrinsics.m123810e(this.analytics, chat.analytics) && Intrinsics.m123810e(this.header, chat.header) && Intrinsics.m123810e(this.conversationIntro, chat.conversationIntro) && Intrinsics.m123810e(this.footer, chat.footer) && Intrinsics.m123810e(this.skipToMostRecentMessageAccessibilityLabel, chat.skipToMostRecentMessageAccessibilityLabel) && Intrinsics.m123810e(this.__typename, chat.__typename);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            List<Analytic> list = this.analytics;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Header header = this.header;
            int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
            ConversationIntro conversationIntro = this.conversationIntro;
            return ((((((iHashCode2 + (conversationIntro != null ? conversationIntro.hashCode() : 0)) * 31) + this.footer.hashCode()) * 31) + this.skipToMostRecentMessageAccessibilityLabel.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Chat(analytics=" + this.analytics + ", header=" + this.header + ", conversationIntro=" + this.conversationIntro + ", footer=" + this.footer + ", skipToMostRecentMessageAccessibilityLabel=" + this.skipToMostRecentMessageAccessibilityLabel + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/f$c;", "", "", "__typename", "Lte/y1;", "vacChatConfigFragment", "<init>", "(Ljava/lang/String;Lte/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/y1;", "()Lte/y1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$c, reason: from toString */
    public static final /* data */ class ChatConfig {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacChatConfigFragment vacChatConfigFragment;

        public ChatConfig(@NotNull String __typename, @NotNull VacChatConfigFragment vacChatConfigFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacChatConfigFragment, "vacChatConfigFragment");
            this.__typename = __typename;
            this.vacChatConfigFragment = vacChatConfigFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacChatConfigFragment getVacChatConfigFragment() {
            return this.vacChatConfigFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatConfig)) {
                return false;
            }
            ChatConfig chatConfig = (ChatConfig) other;
            return Intrinsics.m123810e(this.__typename, chatConfig.__typename) && Intrinsics.m123810e(this.vacChatConfigFragment, chatConfig.vacChatConfigFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacChatConfigFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChatConfig(__typename=" + this.__typename + ", vacChatConfigFragment=" + this.vacChatConfigFragment + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/f$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248353a() {
            return "query ChatWindowUIQuery($context: ContextInput!, $authenticationConfig: AuthenticationConfigInput, $conversationContext: ConversationContextInput, $fetchHeader: Boolean!) { virtualAgentControl(context: $context, authenticationConfig: $authenticationConfig, conversationContext: $conversationContext) { chat { analytics { __typename ...VacAnalyticsFragment } header @include(if: $fetchHeader) { __typename ...VacChatHeaderFragment ...VacToolbarFragment } conversationIntro { __typename ...VacConversationIntroFragment } footer { __typename ...VacChatFooterFragment } skipToMostRecentMessageAccessibilityLabel __typename } feedback { __typename ...VacFeedbackFormAsReportProblemFragment } chatConfig { __typename ...VacChatConfigFragment } settingsMenu { __typename ... on VirtualAgentControlMenuBottomSheetView { element { __typename ...VacMenuButtonListItem ...VacToggleMenuListItem } } ... on VirtualAgentControlMenuPopoverView { element { __typename ...VacMenuButtonListItem ...VacToggleMenuListItem } } } } }  fragment VacAnalyticsFragment on VirtualAgentControlAnalyticEvent { __typename ... on VirtualAgentControlInteractionAnalyticEvent { eventName eventVersion payload subType } ... on VirtualAgentControlPageViewAnalyticEvent { eventName eventVersion payload } ... on VirtualAgentControlImpressionAnalyticEvent { eventName eventVersion payload } ... on VirtualAgentControlOutcomeAnalyticEvent { eventName eventVersion payload } }  fragment AvatarGroupFragment on AvatarGroup { items { image { url description __typename } text icon { id __typename } __typename } __typename }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment IconEgdsButtonFragment on EGDSButton { __typename ...egdsButtonFragment icon { description id title __typename } }  fragment VirtualAgentControlButtonFragment on VirtualAgentControlEGDSButton { __typename button { __typename ...egdsButtonFragment } analytics { __typename ...VacAnalyticsFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment VirtualAgentControlTertiaryButtonFragment on VirtualAgentControlTertiaryButton { __typename button { __typename ...uiTertiaryButtonFragment } analytics { __typename ...VacAnalyticsFragment } }  fragment VacChatHeaderFragment on VirtualAgentControlChatHeader { avatar { __typename ...AvatarGroupFragment } minimize { __typename ...IconEgdsButtonFragment } close { __typename ...VirtualAgentControlButtonFragment } text visuallyHiddenHeaderAccessibilityLabel triggerSettingsMenu { __typename ...uiTertiaryButtonFragment } settingsMenuTrigger { __typename ...VirtualAgentControlTertiaryButtonFragment } __typename }  fragment VacToolbarFragment on VirtualAgentControlToolbar { closeButton { __typename ...IconEgdsButtonFragment } }  fragment VacConversationIntroFragment on VirtualAgentControlConversationIntro { bottomBorder { primary } primary secondary }  fragment VacChatFooterFragment on VirtualAgentControlChatFooter { send { __typename ...IconEgdsButtonFragment } input { __typename ... on EGDSTypeaheadInputField { label placeholder readOnly __typename } ... on EGDSTextInputField { label placeholder readOnly __typename } } attach { __typename ...IconEgdsButtonFragment } attachment { __typename ...VirtualAgentControlButtonFragment } microphone { __typename ...IconEgdsButtonFragment } disabledInputPlaceholder __typename }  fragment VacFeedbackFormAsReportProblemFragment on VirtualAgentControlFeedback { openForm { __typename ... on UITertiaryButton { __typename disabled primary } } form { __typename ... on ReportProblemForm { dismissForm { __typename ... on UITertiaryButton { disabled icon { description id token } } } primary secondary options { __typename ... on EGDSBasicCheckBox { label { __typename ... on EGDSPlainText { text } } enabled required state } } comments { __typename label placeholder disabled maxRows minRows readOnly required } submitForm { __typename ... on UIPrimaryButton { disabled primary } } analytics { __typename ... on VirtualAgentControlInteractionAnalyticEvent { eventName eventVersion payload } } } } }  fragment VacChatConfigFragment on VirtualAgentControlChatConfig { chatCapabilities { enableCoachmark enableHistory enableTagging showAvatar showParticipantEventMarker participantTypesForEventMarkers notificationConfig { enableSound audioUrl } presenceConfig { heartbeatIntervalInMillis mode } } channelOrigin { partnerGuid } }  fragment VacMenuItemAction on VirtualAgentControlActionEvent { eventType payload }  fragment icon on Icon { id description size token theme title spotLight }  fragment VacMenuButtonListItem on VirtualAgentControlButtonMenuListItem { accessibilityLabel action { __typename ...VacMenuItemAction } icon { __typename ...icon } id label analytics { __typename ...VacAnalyticsFragment } }  fragment egdsToast on EGDSToast { text }  fragment VacToggleMenuListItem on VirtualAgentControlToggleMenuListItem { checked checkedAccessibilityLabel checkedAction { __typename ...VacMenuItemAction } checkedDescription checkedIcon { __typename ...icon } checkedLabel checkedToast { __typename ...egdsToast } id uncheckedAccessibilityLabel uncheckedAction { __typename ...VacMenuItemAction } uncheckedDescription uncheckedIcon { __typename ...icon } uncheckedLabel uncheckedToast { __typename ...egdsToast } checkedAnalytics { __typename ...VacAnalyticsFragment } uncheckedAnalytics { __typename ...VacAnalyticsFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/f$e;", "", "", "__typename", "Lte/e2;", "vacConversationIntroFragment", "<init>", "(Ljava/lang/String;Lte/e2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/e2;", "()Lte/e2;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$e, reason: from toString */
    public static final /* data */ class ConversationIntro {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacConversationIntroFragment vacConversationIntroFragment;

        public ConversationIntro(@NotNull String __typename, @NotNull VacConversationIntroFragment vacConversationIntroFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacConversationIntroFragment, "vacConversationIntroFragment");
            this.__typename = __typename;
            this.vacConversationIntroFragment = vacConversationIntroFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacConversationIntroFragment getVacConversationIntroFragment() {
            return this.vacConversationIntroFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConversationIntro)) {
                return false;
            }
            ConversationIntro conversationIntro = (ConversationIntro) other;
            return Intrinsics.m123810e(this.__typename, conversationIntro.__typename) && Intrinsics.m123810e(this.vacConversationIntroFragment, conversationIntro.vacConversationIntroFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacConversationIntroFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConversationIntro(__typename=" + this.__typename + ", vacConversationIntroFragment=" + this.vacConversationIntroFragment + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/f$f;", "Lma/y0$a;", "Lwb/f$o;", "virtualAgentControl", "<init>", "(Lwb/f$o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/f$o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/f$o;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$f, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VirtualAgentControl virtualAgentControl;

        public Data(VirtualAgentControl virtualAgentControl) {
            this.virtualAgentControl = virtualAgentControl;
        }

        /* renamed from: a, reason: from getter */
        public final VirtualAgentControl getVirtualAgentControl() {
            return this.virtualAgentControl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.virtualAgentControl, ((Data) other).virtualAgentControl);
        }

        public int hashCode() {
            VirtualAgentControl virtualAgentControl = this.virtualAgentControl;
            if (virtualAgentControl == null) {
                return 0;
            }
            return virtualAgentControl.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(virtualAgentControl=" + this.virtualAgentControl + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/f$g;", "", "", "__typename", "Lte/s3;", "vacMenuButtonListItem", "Lte/n4;", "vacToggleMenuListItem", "<init>", "(Ljava/lang/String;Lte/s3;Lte/n4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lte/s3;", "()Lte/s3;", "Lte/n4;", "()Lte/n4;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$g, reason: from toString */
    public static final /* data */ class Element1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VacMenuButtonListItem vacMenuButtonListItem;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final VacToggleMenuListItem vacToggleMenuListItem;

        public Element1(@NotNull String __typename, VacMenuButtonListItem vacMenuButtonListItem, VacToggleMenuListItem vacToggleMenuListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.vacMenuButtonListItem = vacMenuButtonListItem;
            this.vacToggleMenuListItem = vacToggleMenuListItem;
        }

        /* renamed from: a, reason: from getter */
        public final VacMenuButtonListItem getVacMenuButtonListItem() {
            return this.vacMenuButtonListItem;
        }

        /* renamed from: b, reason: from getter */
        public final VacToggleMenuListItem getVacToggleMenuListItem() {
            return this.vacToggleMenuListItem;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element1)) {
                return false;
            }
            Element1 element1 = (Element1) other;
            return Intrinsics.m123810e(this.__typename, element1.__typename) && Intrinsics.m123810e(this.vacMenuButtonListItem, element1.vacMenuButtonListItem) && Intrinsics.m123810e(this.vacToggleMenuListItem, element1.vacToggleMenuListItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VacMenuButtonListItem vacMenuButtonListItem = this.vacMenuButtonListItem;
            int iHashCode2 = (iHashCode + (vacMenuButtonListItem == null ? 0 : vacMenuButtonListItem.hashCode())) * 31;
            VacToggleMenuListItem vacToggleMenuListItem = this.vacToggleMenuListItem;
            return iHashCode2 + (vacToggleMenuListItem != null ? vacToggleMenuListItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element1(__typename=" + this.__typename + ", vacMenuButtonListItem=" + this.vacMenuButtonListItem + ", vacToggleMenuListItem=" + this.vacToggleMenuListItem + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/f$h;", "", "", "__typename", "Lte/s3;", "vacMenuButtonListItem", "Lte/n4;", "vacToggleMenuListItem", "<init>", "(Ljava/lang/String;Lte/s3;Lte/n4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lte/s3;", "()Lte/s3;", "Lte/n4;", "()Lte/n4;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$h, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VacMenuButtonListItem vacMenuButtonListItem;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final VacToggleMenuListItem vacToggleMenuListItem;

        public Element(@NotNull String __typename, VacMenuButtonListItem vacMenuButtonListItem, VacToggleMenuListItem vacToggleMenuListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.vacMenuButtonListItem = vacMenuButtonListItem;
            this.vacToggleMenuListItem = vacToggleMenuListItem;
        }

        /* renamed from: a, reason: from getter */
        public final VacMenuButtonListItem getVacMenuButtonListItem() {
            return this.vacMenuButtonListItem;
        }

        /* renamed from: b, reason: from getter */
        public final VacToggleMenuListItem getVacToggleMenuListItem() {
            return this.vacToggleMenuListItem;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.vacMenuButtonListItem, element.vacMenuButtonListItem) && Intrinsics.m123810e(this.vacToggleMenuListItem, element.vacToggleMenuListItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VacMenuButtonListItem vacMenuButtonListItem = this.vacMenuButtonListItem;
            int iHashCode2 = (iHashCode + (vacMenuButtonListItem == null ? 0 : vacMenuButtonListItem.hashCode())) * 31;
            VacToggleMenuListItem vacToggleMenuListItem = this.vacToggleMenuListItem;
            return iHashCode2 + (vacToggleMenuListItem != null ? vacToggleMenuListItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", vacMenuButtonListItem=" + this.vacMenuButtonListItem + ", vacToggleMenuListItem=" + this.vacToggleMenuListItem + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/f$i;", "", "", "__typename", "Lte/y2;", "vacFeedbackFormAsReportProblemFragment", "<init>", "(Ljava/lang/String;Lte/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/y2;", "()Lte/y2;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$i, reason: from toString */
    public static final /* data */ class Feedback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacFeedbackFormAsReportProblemFragment vacFeedbackFormAsReportProblemFragment;

        public Feedback(@NotNull String __typename, @NotNull VacFeedbackFormAsReportProblemFragment vacFeedbackFormAsReportProblemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacFeedbackFormAsReportProblemFragment, "vacFeedbackFormAsReportProblemFragment");
            this.__typename = __typename;
            this.vacFeedbackFormAsReportProblemFragment = vacFeedbackFormAsReportProblemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacFeedbackFormAsReportProblemFragment getVacFeedbackFormAsReportProblemFragment() {
            return this.vacFeedbackFormAsReportProblemFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Feedback)) {
                return false;
            }
            Feedback feedback = (Feedback) other;
            return Intrinsics.m123810e(this.__typename, feedback.__typename) && Intrinsics.m123810e(this.vacFeedbackFormAsReportProblemFragment, feedback.vacFeedbackFormAsReportProblemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacFeedbackFormAsReportProblemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Feedback(__typename=" + this.__typename + ", vacFeedbackFormAsReportProblemFragment=" + this.vacFeedbackFormAsReportProblemFragment + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/f$j;", "", "", "__typename", "Lre/vf0;", "vacChatFooterFragment", "<init>", "(Ljava/lang/String;Lre/vf0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/vf0;", "()Lre/vf0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$j, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacChatFooterFragment vacChatFooterFragment;

        public Footer(@NotNull String __typename, @NotNull VacChatFooterFragment vacChatFooterFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacChatFooterFragment, "vacChatFooterFragment");
            this.__typename = __typename;
            this.vacChatFooterFragment = vacChatFooterFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacChatFooterFragment getVacChatFooterFragment() {
            return this.vacChatFooterFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.vacChatFooterFragment, footer.vacChatFooterFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacChatFooterFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", vacChatFooterFragment=" + this.vacChatFooterFragment + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/f$k;", "", "", "__typename", "Lre/eg0;", "vacChatHeaderFragment", "Lte/x4;", "vacToolbarFragment", "<init>", "(Ljava/lang/String;Lre/eg0;Lte/x4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/eg0;", "()Lre/eg0;", "Lte/x4;", "()Lte/x4;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$k, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VacChatHeaderFragment vacChatHeaderFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final VacToolbarFragment vacToolbarFragment;

        public Header(@NotNull String __typename, VacChatHeaderFragment vacChatHeaderFragment, VacToolbarFragment vacToolbarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.vacChatHeaderFragment = vacChatHeaderFragment;
            this.vacToolbarFragment = vacToolbarFragment;
        }

        /* renamed from: a, reason: from getter */
        public final VacChatHeaderFragment getVacChatHeaderFragment() {
            return this.vacChatHeaderFragment;
        }

        /* renamed from: b, reason: from getter */
        public final VacToolbarFragment getVacToolbarFragment() {
            return this.vacToolbarFragment;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.vacChatHeaderFragment, header.vacChatHeaderFragment) && Intrinsics.m123810e(this.vacToolbarFragment, header.vacToolbarFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VacChatHeaderFragment vacChatHeaderFragment = this.vacChatHeaderFragment;
            int iHashCode2 = (iHashCode + (vacChatHeaderFragment == null ? 0 : vacChatHeaderFragment.hashCode())) * 31;
            VacToolbarFragment vacToolbarFragment = this.vacToolbarFragment;
            return iHashCode2 + (vacToolbarFragment != null ? vacToolbarFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", vacChatHeaderFragment=" + this.vacChatHeaderFragment + ", vacToolbarFragment=" + this.vacToolbarFragment + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwb/f$l;", "", "", "Lwb/f$h;", ModuleResponse.JSON_PROPERTY_ELEMENT, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$l, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlMenuBottomSheetView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Element> element;

        public OnVirtualAgentControlMenuBottomSheetView(@NotNull List<Element> element) {
            Intrinsics.checkNotNullParameter(element, "element");
            this.element = element;
        }

        @NotNull
        /* renamed from: a */
        public final List<Element> m248370a() {
            return this.element;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnVirtualAgentControlMenuBottomSheetView) && Intrinsics.m123810e(this.element, ((OnVirtualAgentControlMenuBottomSheetView) other).element);
        }

        public int hashCode() {
            return this.element.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlMenuBottomSheetView(element=" + this.element + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwb/f$m;", "", "", "Lwb/f$g;", ModuleResponse.JSON_PROPERTY_ELEMENT, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$m, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlMenuPopoverView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Element1> element;

        public OnVirtualAgentControlMenuPopoverView(@NotNull List<Element1> element) {
            Intrinsics.checkNotNullParameter(element, "element");
            this.element = element;
        }

        @NotNull
        /* renamed from: a */
        public final List<Element1> m248371a() {
            return this.element;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnVirtualAgentControlMenuPopoverView) && Intrinsics.m123810e(this.element, ((OnVirtualAgentControlMenuPopoverView) other).element);
        }

        public int hashCode() {
            return this.element.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlMenuPopoverView(element=" + this.element + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/f$n;", "", "", "__typename", "Lwb/f$l;", "onVirtualAgentControlMenuBottomSheetView", "Lwb/f$m;", "onVirtualAgentControlMenuPopoverView", "<init>", "(Ljava/lang/String;Lwb/f$l;Lwb/f$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/f$l;", "()Lwb/f$l;", "Lwb/f$m;", "()Lwb/f$m;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$n, reason: from toString */
    public static final /* data */ class SettingsMenu {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnVirtualAgentControlMenuBottomSheetView onVirtualAgentControlMenuBottomSheetView;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnVirtualAgentControlMenuPopoverView onVirtualAgentControlMenuPopoverView;

        public SettingsMenu(@NotNull String __typename, OnVirtualAgentControlMenuBottomSheetView onVirtualAgentControlMenuBottomSheetView, OnVirtualAgentControlMenuPopoverView onVirtualAgentControlMenuPopoverView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onVirtualAgentControlMenuBottomSheetView = onVirtualAgentControlMenuBottomSheetView;
            this.onVirtualAgentControlMenuPopoverView = onVirtualAgentControlMenuPopoverView;
        }

        /* renamed from: a, reason: from getter */
        public final OnVirtualAgentControlMenuBottomSheetView getOnVirtualAgentControlMenuBottomSheetView() {
            return this.onVirtualAgentControlMenuBottomSheetView;
        }

        /* renamed from: b, reason: from getter */
        public final OnVirtualAgentControlMenuPopoverView getOnVirtualAgentControlMenuPopoverView() {
            return this.onVirtualAgentControlMenuPopoverView;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SettingsMenu)) {
                return false;
            }
            SettingsMenu settingsMenu = (SettingsMenu) other;
            return Intrinsics.m123810e(this.__typename, settingsMenu.__typename) && Intrinsics.m123810e(this.onVirtualAgentControlMenuBottomSheetView, settingsMenu.onVirtualAgentControlMenuBottomSheetView) && Intrinsics.m123810e(this.onVirtualAgentControlMenuPopoverView, settingsMenu.onVirtualAgentControlMenuPopoverView);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnVirtualAgentControlMenuBottomSheetView onVirtualAgentControlMenuBottomSheetView = this.onVirtualAgentControlMenuBottomSheetView;
            int iHashCode2 = (iHashCode + (onVirtualAgentControlMenuBottomSheetView == null ? 0 : onVirtualAgentControlMenuBottomSheetView.hashCode())) * 31;
            OnVirtualAgentControlMenuPopoverView onVirtualAgentControlMenuPopoverView = this.onVirtualAgentControlMenuPopoverView;
            return iHashCode2 + (onVirtualAgentControlMenuPopoverView != null ? onVirtualAgentControlMenuPopoverView.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SettingsMenu(__typename=" + this.__typename + ", onVirtualAgentControlMenuBottomSheetView=" + this.onVirtualAgentControlMenuBottomSheetView + ", onVirtualAgentControlMenuPopoverView=" + this.onVirtualAgentControlMenuPopoverView + ")";
        }
    }

    /* compiled from: ChatWindowUIQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lwb/f$o;", "", "Lwb/f$b;", "chat", "Lwb/f$i;", "feedback", "Lwb/f$c;", "chatConfig", "Lwb/f$n;", "settingsMenu", "<init>", "(Lwb/f$b;Lwb/f$i;Lwb/f$c;Lwb/f$n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/f$b;", "()Lwb/f$b;", "b", "Lwb/f$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwb/f$i;", "Lwb/f$c;", "()Lwb/f$c;", "d", "Lwb/f$n;", "()Lwb/f$n;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f$o, reason: from toString */
    public static final /* data */ class VirtualAgentControl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Chat chat;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Feedback feedback;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChatConfig chatConfig;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SettingsMenu settingsMenu;

        public VirtualAgentControl(@NotNull Chat chat, Feedback feedback, @NotNull ChatConfig chatConfig, SettingsMenu settingsMenu) {
            Intrinsics.checkNotNullParameter(chat, "chat");
            Intrinsics.checkNotNullParameter(chatConfig, "chatConfig");
            this.chat = chat;
            this.feedback = feedback;
            this.chatConfig = chatConfig;
            this.settingsMenu = settingsMenu;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Chat getChat() {
            return this.chat;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ChatConfig getChatConfig() {
            return this.chatConfig;
        }

        /* renamed from: c, reason: from getter */
        public final Feedback getFeedback() {
            return this.feedback;
        }

        /* renamed from: d, reason: from getter */
        public final SettingsMenu getSettingsMenu() {
            return this.settingsMenu;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VirtualAgentControl)) {
                return false;
            }
            VirtualAgentControl virtualAgentControl = (VirtualAgentControl) other;
            return Intrinsics.m123810e(this.chat, virtualAgentControl.chat) && Intrinsics.m123810e(this.feedback, virtualAgentControl.feedback) && Intrinsics.m123810e(this.chatConfig, virtualAgentControl.chatConfig) && Intrinsics.m123810e(this.settingsMenu, virtualAgentControl.settingsMenu);
        }

        public int hashCode() {
            int iHashCode = this.chat.hashCode() * 31;
            Feedback feedback = this.feedback;
            int iHashCode2 = (((iHashCode + (feedback == null ? 0 : feedback.hashCode())) * 31) + this.chatConfig.hashCode()) * 31;
            SettingsMenu settingsMenu = this.settingsMenu;
            return iHashCode2 + (settingsMenu != null ? settingsMenu.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VirtualAgentControl(chat=" + this.chat + ", feedback=" + this.feedback + ", chatConfig=" + this.chatConfig + ", settingsMenu=" + this.settingsMenu + ")";
        }
    }

    public ChatWindowUIQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<AuthenticationConfigInput> authenticationConfig, @NotNull AbstractC46506w0<ConversationContextInput> conversationContext, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationConfig, "authenticationConfig");
        Intrinsics.checkNotNullParameter(conversationContext, "conversationContext");
        this.context = context;
        this.authenticationConfig = authenticationConfig;
        this.conversationContext = conversationContext;
        this.fetchHeader = z14;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AuthenticationConfigInput> m248339a() {
        return this.authenticationConfig;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82015f0.f339064a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ConversationContextInput> m248341c() {
        return this.conversationContext;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getFetchHeader() {
        return this.fetchHeader;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248353a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatWindowUIQuery)) {
            return false;
        }
        ChatWindowUIQuery chatWindowUIQuery = (ChatWindowUIQuery) other;
        return Intrinsics.m123810e(this.context, chatWindowUIQuery.context) && Intrinsics.m123810e(this.authenticationConfig, chatWindowUIQuery.authenticationConfig) && Intrinsics.m123810e(this.conversationContext, chatWindowUIQuery.conversationContext) && this.fetchHeader == chatWindowUIQuery.fetchHeader;
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.authenticationConfig.hashCode()) * 31) + this.conversationContext.hashCode()) * 31) + Boolean.hashCode(this.fetchHeader);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c64c90b1827d8433ca9729fef4fbf7b18eb4fdeeadcabe012a2b56b44f5604c9";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ChatWindowUIQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79513f.f327887a.m250689a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82214p0.f339613a.m259976a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ChatWindowUIQuery(context=" + this.context + ", authenticationConfig=" + this.authenticationConfig + ", conversationContext=" + this.conversationContext + ", fetchHeader=" + this.fetchHeader + ")";
    }

    public /* synthetic */ ChatWindowUIQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, z14);
    }
}
