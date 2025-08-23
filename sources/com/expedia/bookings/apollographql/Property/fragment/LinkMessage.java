package com.expedia.bookings.apollographql.Property.fragment;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkMessage.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage;", "Lma/m0;", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "value", "Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Link;", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Link;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Link;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Link;)Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibilityLabel", "getValue", "Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Link;", "getLink", HttpConstants.Headers.LINK, "ClientSideAnalytics", "Uri", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LinkMessage implements InterfaceC46486m0 {
    private final String accessibilityLabel;

    @NotNull
    private final Link link;

    @NotNull
    private final String value;

    /* compiled from: LinkMessage.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$ClientSideAnalytics;", "", "__typename", "", "clientSideAnalytics", "Lcom/expedia/bookings/apollographql/fragment/ClientSideAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ClientSideAnalytics;)V", "get__typename", "()Ljava/lang/String;", "getClientSideAnalytics", "()Lcom/expedia/bookings/apollographql/fragment/ClientSideAnalytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ClientSideAnalytics {

        @NotNull
        private final String __typename;

        @NotNull
        private final com.expedia.bookings.apollographql.fragment.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalytics(@NotNull String __typename, @NotNull com.expedia.bookings.apollographql.fragment.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        public static /* synthetic */ ClientSideAnalytics copy$default(ClientSideAnalytics clientSideAnalytics, String str, com.expedia.bookings.apollographql.fragment.ClientSideAnalytics clientSideAnalytics2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = clientSideAnalytics.__typename;
            }
            if ((i14 & 2) != 0) {
                clientSideAnalytics2 = clientSideAnalytics.clientSideAnalytics;
            }
            return clientSideAnalytics.copy(str, clientSideAnalytics2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final com.expedia.bookings.apollographql.fragment.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        public final ClientSideAnalytics copy(@NotNull String __typename, @NotNull com.expedia.bookings.apollographql.fragment.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            return new ClientSideAnalytics(__typename, clientSideAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideAnalytics)) {
                return false;
            }
            ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalytics.clientSideAnalytics);
        }

        @NotNull
        public final com.expedia.bookings.apollographql.fragment.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: LinkMessage.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Link;", "", "clientSideAnalytics", "Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$ClientSideAnalytics;", "uri", "Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Uri;", "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$ClientSideAnalytics;Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Uri;)V", "getClientSideAnalytics", "()Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$ClientSideAnalytics;", "getUri", "()Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Uri;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Link {
        private final ClientSideAnalytics clientSideAnalytics;

        @NotNull
        private final Uri uri;

        public Link(ClientSideAnalytics clientSideAnalytics, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.clientSideAnalytics = clientSideAnalytics;
            this.uri = uri;
        }

        public static /* synthetic */ Link copy$default(Link link, ClientSideAnalytics clientSideAnalytics, Uri uri, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                clientSideAnalytics = link.clientSideAnalytics;
            }
            if ((i14 & 2) != 0) {
                uri = link.uri;
            }
            return link.copy(clientSideAnalytics, uri);
        }

        /* renamed from: component1, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        @NotNull
        public final Link copy(ClientSideAnalytics clientSideAnalytics, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new Link(clientSideAnalytics, uri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.clientSideAnalytics, link.clientSideAnalytics) && Intrinsics.m123810e(this.uri, link.uri);
        }

        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        public final Uri getUri() {
            return this.uri;
        }

        public int hashCode() {
            ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
            return ((clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(clientSideAnalytics=" + this.clientSideAnalytics + ", uri=" + this.uri + ")";
        }
    }

    /* compiled from: LinkMessage.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/LinkMessage$Uri;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Uri {

        @NotNull
        private final String value;

        public Uri(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ Uri copy$default(Uri uri, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = uri.value;
            }
            return uri.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Uri copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Uri(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Uri) && Intrinsics.m123810e(this.value, ((Uri) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Uri(value=" + this.value + ")";
        }
    }

    public LinkMessage(String str, @NotNull String value, @NotNull Link link) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(link, "link");
        this.accessibilityLabel = str;
        this.value = value;
        this.link = link;
    }

    public static /* synthetic */ LinkMessage copy$default(LinkMessage linkMessage, String str, String str2, Link link, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = linkMessage.accessibilityLabel;
        }
        if ((i14 & 2) != 0) {
            str2 = linkMessage.value;
        }
        if ((i14 & 4) != 0) {
            link = linkMessage.link;
        }
        return linkMessage.copy(str, str2, link);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    @NotNull
    public final LinkMessage copy(String accessibilityLabel, @NotNull String value, @NotNull Link link) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(link, "link");
        return new LinkMessage(accessibilityLabel, value, link);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkMessage)) {
            return false;
        }
        LinkMessage linkMessage = (LinkMessage) other;
        return Intrinsics.m123810e(this.accessibilityLabel, linkMessage.accessibilityLabel) && Intrinsics.m123810e(this.value, linkMessage.value) && Intrinsics.m123810e(this.link, linkMessage.link);
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    public final Link getLink() {
        return this.link;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.accessibilityLabel;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.value.hashCode()) * 31) + this.link.hashCode();
    }

    @NotNull
    public String toString() {
        return "LinkMessage(accessibilityLabel=" + this.accessibilityLabel + ", value=" + this.value + ", link=" + this.link + ")";
    }
}
