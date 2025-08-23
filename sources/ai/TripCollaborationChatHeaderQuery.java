package ai;

import bi.C6561d0;
import bi.C6579m0;
import ci.C8222c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.TripCollaborationChatHeaderRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: TripCollaborationChatHeaderQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000b+,-./012%3'B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u00064"}, m122960d2 = {"Lai/c;", "Lma/y0;", "Lai/c$c;", "Lmd0/u40;", "context", "Lmd0/oq3;", "chatHeaderRequest", "<init>", "(Lmd0/u40;Lmd0/oq3;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/oq3;", "()Lmd0/oq3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "j", "g", PhoneLaunchActivity.TAG, "d", "i", "e", "h", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ai.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class TripCollaborationChatHeaderQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f5019d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripCollaborationChatHeaderRequestInput chatHeaderRequest;

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lai/c$a;", "", "", "id", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$a, reason: from toString */
    public static final /* data */ class BackIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public BackIcon(@NotNull String id4, @NotNull String token) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.id = id4;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackIcon)) {
                return false;
            }
            BackIcon backIcon = (BackIcon) other;
            return Intrinsics.m123810e(this.id, backIcon.id) && Intrinsics.m123810e(this.token, backIcon.token);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackIcon(id=" + this.id + ", token=" + this.token + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lai/c$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m3200a() {
            return "query tripCollaborationChatHeader($context: ContextInput!, $chatHeaderRequest: TripCollaborationChatHeaderRequestInput!) { tripCollaborationChatHeader(context: $context, tripCollaborationChatHeaderRequest: $chatHeaderRequest) { tripCollaborationChatHeader { primary secondary inviteLink { value relativePath } inviteMessage inviteImage { url } inviteAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId } } inviteAccessibility inviteIcon { id token } backIcon { id token } moreOptionsIcon { id token } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lai/c$c;", "Lma/y0$a;", "Lai/c$k;", "tripCollaborationChatHeader", "<init>", "(Lai/c$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lai/c$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lai/c$k;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripCollaborationChatHeader tripCollaborationChatHeader;

        public Data(TripCollaborationChatHeader tripCollaborationChatHeader) {
            this.tripCollaborationChatHeader = tripCollaborationChatHeader;
        }

        /* renamed from: a, reason: from getter */
        public final TripCollaborationChatHeader getTripCollaborationChatHeader() {
            return this.tripCollaborationChatHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripCollaborationChatHeader, ((Data) other).tripCollaborationChatHeader);
        }

        public int hashCode() {
            TripCollaborationChatHeader tripCollaborationChatHeader = this.tripCollaborationChatHeader;
            if (tripCollaborationChatHeader == null) {
                return 0;
            }
            return tripCollaborationChatHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripCollaborationChatHeader=" + this.tripCollaborationChatHeader + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lai/c$d;", "", "", "__typename", "Lai/c$i;", "onClientSideAnalytics", "<init>", "(Ljava/lang/String;Lai/c$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lai/c$i;", "()Lai/c$i;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$d, reason: from toString */
    public static final /* data */ class InviteAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnClientSideAnalytics onClientSideAnalytics;

        public InviteAnalytics(@NotNull String __typename, @NotNull OnClientSideAnalytics onClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onClientSideAnalytics, "onClientSideAnalytics");
            this.__typename = __typename;
            this.onClientSideAnalytics = onClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnClientSideAnalytics getOnClientSideAnalytics() {
            return this.onClientSideAnalytics;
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
            if (!(other instanceof InviteAnalytics)) {
                return false;
            }
            InviteAnalytics inviteAnalytics = (InviteAnalytics) other;
            return Intrinsics.m123810e(this.__typename, inviteAnalytics.__typename) && Intrinsics.m123810e(this.onClientSideAnalytics, inviteAnalytics.onClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "InviteAnalytics(__typename=" + this.__typename + ", onClientSideAnalytics=" + this.onClientSideAnalytics + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lai/c$e;", "", "", "id", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$e, reason: from toString */
    public static final /* data */ class InviteIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public InviteIcon(@NotNull String id4, @NotNull String token) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.id = id4;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InviteIcon)) {
                return false;
            }
            InviteIcon inviteIcon = (InviteIcon) other;
            return Intrinsics.m123810e(this.id, inviteIcon.id) && Intrinsics.m123810e(this.token, inviteIcon.token);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "InviteIcon(id=" + this.id + ", token=" + this.token + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lai/c$f;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$f, reason: from toString */
    public static final /* data */ class InviteImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public InviteImage(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InviteImage) && Intrinsics.m123810e(this.url, ((InviteImage) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "InviteImage(url=" + this.url + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lai/c$g;", "", "", "value", "relativePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$g, reason: from toString */
    public static final /* data */ class InviteLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativePath;

        public InviteLink(@NotNull String value, @NotNull String relativePath) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            this.value = value;
            this.relativePath = relativePath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRelativePath() {
            return this.relativePath;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InviteLink)) {
                return false;
            }
            InviteLink inviteLink = (InviteLink) other;
            return Intrinsics.m123810e(this.value, inviteLink.value) && Intrinsics.m123810e(this.relativePath, inviteLink.relativePath);
        }

        public int hashCode() {
            return (this.value.hashCode() * 31) + this.relativePath.hashCode();
        }

        @NotNull
        public String toString() {
            return "InviteLink(value=" + this.value + ", relativePath=" + this.relativePath + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lai/c$h;", "", "", "id", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$h, reason: from toString */
    public static final /* data */ class MoreOptionsIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public MoreOptionsIcon(@NotNull String id4, @NotNull String token) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.id = id4;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoreOptionsIcon)) {
                return false;
            }
            MoreOptionsIcon moreOptionsIcon = (MoreOptionsIcon) other;
            return Intrinsics.m123810e(this.id, moreOptionsIcon.id) && Intrinsics.m123810e(this.token, moreOptionsIcon.token);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "MoreOptionsIcon(id=" + this.id + ", token=" + this.token + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lai/c$i;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$i, reason: from toString */
    public static final /* data */ class OnClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public OnClientSideAnalytics(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClientSideAnalytics)) {
                return false;
            }
            OnClientSideAnalytics onClientSideAnalytics = (OnClientSideAnalytics) other;
            return Intrinsics.m123810e(this.linkName, onClientSideAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, onClientSideAnalytics.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnClientSideAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b$\u00100R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b\"\u0010\u0017R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b(\u00103R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\b\u001f\u00105R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b#\u00106\u001a\u0004\b1\u00107¨\u00068"}, m122960d2 = {"Lai/c$j;", "", "", "primary", "secondary", "Lai/c$g;", "inviteLink", "", "inviteMessage", "Lai/c$f;", "inviteImage", "Lai/c$d;", "inviteAnalytics", "inviteAccessibility", "Lai/c$e;", "inviteIcon", "Lai/c$a;", "backIcon", "Lai/c$h;", "moreOptionsIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lai/c$g;Ljava/util/List;Lai/c$f;Lai/c$d;Ljava/lang/String;Lai/c$e;Lai/c$a;Lai/c$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "b", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lai/c$g;", PhoneLaunchActivity.TAG, "()Lai/c$g;", "d", "Ljava/util/List;", "g", "()Ljava/util/List;", "e", "Lai/c$f;", "()Lai/c$f;", "Lai/c$d;", "()Lai/c$d;", "h", "Lai/c$e;", "()Lai/c$e;", "Lai/c$a;", "()Lai/c$a;", "Lai/c$h;", "()Lai/c$h;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$j, reason: from toString */
    public static final /* data */ class TripCollaborationChatHeader1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String secondary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InviteLink inviteLink;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> inviteMessage;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final InviteImage inviteImage;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final InviteAnalytics inviteAnalytics;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String inviteAccessibility;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final InviteIcon inviteIcon;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final BackIcon backIcon;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final MoreOptionsIcon moreOptionsIcon;

        public TripCollaborationChatHeader1(@NotNull String primary, String str, @NotNull InviteLink inviteLink, @NotNull List<String> inviteMessage, InviteImage inviteImage, @NotNull InviteAnalytics inviteAnalytics, @NotNull String inviteAccessibility, @NotNull InviteIcon inviteIcon, @NotNull BackIcon backIcon, @NotNull MoreOptionsIcon moreOptionsIcon) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(inviteLink, "inviteLink");
            Intrinsics.checkNotNullParameter(inviteMessage, "inviteMessage");
            Intrinsics.checkNotNullParameter(inviteAnalytics, "inviteAnalytics");
            Intrinsics.checkNotNullParameter(inviteAccessibility, "inviteAccessibility");
            Intrinsics.checkNotNullParameter(inviteIcon, "inviteIcon");
            Intrinsics.checkNotNullParameter(backIcon, "backIcon");
            Intrinsics.checkNotNullParameter(moreOptionsIcon, "moreOptionsIcon");
            this.primary = primary;
            this.secondary = str;
            this.inviteLink = inviteLink;
            this.inviteMessage = inviteMessage;
            this.inviteImage = inviteImage;
            this.inviteAnalytics = inviteAnalytics;
            this.inviteAccessibility = inviteAccessibility;
            this.inviteIcon = inviteIcon;
            this.backIcon = backIcon;
            this.moreOptionsIcon = moreOptionsIcon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BackIcon getBackIcon() {
            return this.backIcon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getInviteAccessibility() {
            return this.inviteAccessibility;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final InviteAnalytics getInviteAnalytics() {
            return this.inviteAnalytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final InviteIcon getInviteIcon() {
            return this.inviteIcon;
        }

        /* renamed from: e, reason: from getter */
        public final InviteImage getInviteImage() {
            return this.inviteImage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripCollaborationChatHeader1)) {
                return false;
            }
            TripCollaborationChatHeader1 tripCollaborationChatHeader1 = (TripCollaborationChatHeader1) other;
            return Intrinsics.m123810e(this.primary, tripCollaborationChatHeader1.primary) && Intrinsics.m123810e(this.secondary, tripCollaborationChatHeader1.secondary) && Intrinsics.m123810e(this.inviteLink, tripCollaborationChatHeader1.inviteLink) && Intrinsics.m123810e(this.inviteMessage, tripCollaborationChatHeader1.inviteMessage) && Intrinsics.m123810e(this.inviteImage, tripCollaborationChatHeader1.inviteImage) && Intrinsics.m123810e(this.inviteAnalytics, tripCollaborationChatHeader1.inviteAnalytics) && Intrinsics.m123810e(this.inviteAccessibility, tripCollaborationChatHeader1.inviteAccessibility) && Intrinsics.m123810e(this.inviteIcon, tripCollaborationChatHeader1.inviteIcon) && Intrinsics.m123810e(this.backIcon, tripCollaborationChatHeader1.backIcon) && Intrinsics.m123810e(this.moreOptionsIcon, tripCollaborationChatHeader1.moreOptionsIcon);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final InviteLink getInviteLink() {
            return this.inviteLink;
        }

        @NotNull
        /* renamed from: g */
        public final List<String> m3219g() {
            return this.inviteMessage;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final MoreOptionsIcon getMoreOptionsIcon() {
            return this.moreOptionsIcon;
        }

        public int hashCode() {
            int iHashCode = this.primary.hashCode() * 31;
            String str = this.secondary;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.inviteLink.hashCode()) * 31) + this.inviteMessage.hashCode()) * 31;
            InviteImage inviteImage = this.inviteImage;
            return ((((((((((iHashCode2 + (inviteImage != null ? inviteImage.hashCode() : 0)) * 31) + this.inviteAnalytics.hashCode()) * 31) + this.inviteAccessibility.hashCode()) * 31) + this.inviteIcon.hashCode()) * 31) + this.backIcon.hashCode()) * 31) + this.moreOptionsIcon.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        /* renamed from: j, reason: from getter */
        public final String getSecondary() {
            return this.secondary;
        }

        @NotNull
        public String toString() {
            return "TripCollaborationChatHeader1(primary=" + this.primary + ", secondary=" + this.secondary + ", inviteLink=" + this.inviteLink + ", inviteMessage=" + this.inviteMessage + ", inviteImage=" + this.inviteImage + ", inviteAnalytics=" + this.inviteAnalytics + ", inviteAccessibility=" + this.inviteAccessibility + ", inviteIcon=" + this.inviteIcon + ", backIcon=" + this.backIcon + ", moreOptionsIcon=" + this.moreOptionsIcon + ")";
        }
    }

    /* compiled from: TripCollaborationChatHeaderQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lai/c$k;", "", "Lai/c$j;", "tripCollaborationChatHeader", "<init>", "(Lai/c$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lai/c$j;", "()Lai/c$j;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.c$k, reason: from toString */
    public static final /* data */ class TripCollaborationChatHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripCollaborationChatHeader1 tripCollaborationChatHeader;

        public TripCollaborationChatHeader(@NotNull TripCollaborationChatHeader1 tripCollaborationChatHeader) {
            Intrinsics.checkNotNullParameter(tripCollaborationChatHeader, "tripCollaborationChatHeader");
            this.tripCollaborationChatHeader = tripCollaborationChatHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripCollaborationChatHeader1 getTripCollaborationChatHeader() {
            return this.tripCollaborationChatHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripCollaborationChatHeader) && Intrinsics.m123810e(this.tripCollaborationChatHeader, ((TripCollaborationChatHeader) other).tripCollaborationChatHeader);
        }

        public int hashCode() {
            return this.tripCollaborationChatHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripCollaborationChatHeader(tripCollaborationChatHeader=" + this.tripCollaborationChatHeader + ")";
        }
    }

    public TripCollaborationChatHeaderQuery(@NotNull ContextInput context, @NotNull TripCollaborationChatHeaderRequestInput chatHeaderRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatHeaderRequest, "chatHeaderRequest");
        this.context = context;
        this.chatHeaderRequest = chatHeaderRequest;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TripCollaborationChatHeaderRequestInput getChatHeaderRequest() {
        return this.chatHeaderRequest;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C6561d0.f34579a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m3200a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCollaborationChatHeaderQuery)) {
            return false;
        }
        TripCollaborationChatHeaderQuery tripCollaborationChatHeaderQuery = (TripCollaborationChatHeaderQuery) other;
        return Intrinsics.m123810e(this.context, tripCollaborationChatHeaderQuery.context) && Intrinsics.m123810e(this.chatHeaderRequest, tripCollaborationChatHeaderQuery.chatHeaderRequest);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.chatHeaderRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c7e93f743cb5768726ea1a6e09605a198f5687d2c0529f4b56455ca79e17eb40";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "tripCollaborationChatHeader";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C8222c.f42139a.m33625a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C6579m0.f34633a.m28616a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TripCollaborationChatHeaderQuery(context=" + this.context + ", chatHeaderRequest=" + this.chatHeaderRequest + ")";
    }
}
