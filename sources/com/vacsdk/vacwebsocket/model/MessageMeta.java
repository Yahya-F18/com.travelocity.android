package com.vacsdk.vacwebsocket.model;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBW\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013HÇ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019JT\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b+\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b,\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b-\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b.\u0010\u0019¨\u00061"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageMeta;", "", "", "sentDateTime", "receivedDateTime", "userAgent", "ipAddress", "currentPageUrl", "currentPageTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/MessageMeta;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/vacsdk/vacwebsocket/model/MessageMeta;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSentDateTime", "getReceivedDateTime", "getUserAgent", "getIpAddress", "getCurrentPageUrl", "getCurrentPageTitle", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class MessageMeta {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String currentPageTitle;
    private final String currentPageUrl;
    private final String ipAddress;

    @NotNull
    private final String receivedDateTime;

    @NotNull
    private final String sentDateTime;
    private final String userAgent;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageMeta$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/MessageMeta;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<MessageMeta> serializer() {
            return MessageMeta$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ MessageMeta(int i14, String str, String str2, String str3, String str4, String str5, String str6, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, MessageMeta$$serializer.INSTANCE.getDescriptor());
        }
        this.sentDateTime = str;
        this.receivedDateTime = str2;
        if ((i14 & 4) == 0) {
            this.userAgent = null;
        } else {
            this.userAgent = str3;
        }
        if ((i14 & 8) == 0) {
            this.ipAddress = null;
        } else {
            this.ipAddress = str4;
        }
        if ((i14 & 16) == 0) {
            this.currentPageUrl = null;
        } else {
            this.currentPageUrl = str5;
        }
        if ((i14 & 32) == 0) {
            this.currentPageTitle = null;
        } else {
            this.currentPageTitle = str6;
        }
    }

    public static /* synthetic */ MessageMeta copy$default(MessageMeta messageMeta, String str, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = messageMeta.sentDateTime;
        }
        if ((i14 & 2) != 0) {
            str2 = messageMeta.receivedDateTime;
        }
        if ((i14 & 4) != 0) {
            str3 = messageMeta.userAgent;
        }
        if ((i14 & 8) != 0) {
            str4 = messageMeta.ipAddress;
        }
        if ((i14 & 16) != 0) {
            str5 = messageMeta.currentPageUrl;
        }
        if ((i14 & 32) != 0) {
            str6 = messageMeta.currentPageTitle;
        }
        String str7 = str5;
        String str8 = str6;
        return messageMeta.copy(str, str2, str3, str4, str7, str8);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(MessageMeta self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.sentDateTime);
        output.mo196984w(serialDesc, 1, self.receivedDateTime);
        if (output.mo196960F(serialDesc, 2) || self.userAgent != null) {
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.userAgent);
        }
        if (output.mo196960F(serialDesc, 3) || self.ipAddress != null) {
            output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.ipAddress);
        }
        if (output.mo196960F(serialDesc, 4) || self.currentPageUrl != null) {
            output.mo196987z(serialDesc, 4, C66302x2.f265857a, self.currentPageUrl);
        }
        if (!output.mo196960F(serialDesc, 5) && self.currentPageTitle == null) {
            return;
        }
        output.mo196987z(serialDesc, 5, C66302x2.f265857a, self.currentPageTitle);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getReceivedDateTime() {
        return this.receivedDateTime;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIpAddress() {
        return this.ipAddress;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCurrentPageUrl() {
        return this.currentPageUrl;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCurrentPageTitle() {
        return this.currentPageTitle;
    }

    @NotNull
    public final MessageMeta copy(@NotNull String sentDateTime, @NotNull String receivedDateTime, String userAgent, String ipAddress, String currentPageUrl, String currentPageTitle) {
        Intrinsics.checkNotNullParameter(sentDateTime, "sentDateTime");
        Intrinsics.checkNotNullParameter(receivedDateTime, "receivedDateTime");
        return new MessageMeta(sentDateTime, receivedDateTime, userAgent, ipAddress, currentPageUrl, currentPageTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageMeta)) {
            return false;
        }
        MessageMeta messageMeta = (MessageMeta) other;
        return Intrinsics.m123810e(this.sentDateTime, messageMeta.sentDateTime) && Intrinsics.m123810e(this.receivedDateTime, messageMeta.receivedDateTime) && Intrinsics.m123810e(this.userAgent, messageMeta.userAgent) && Intrinsics.m123810e(this.ipAddress, messageMeta.ipAddress) && Intrinsics.m123810e(this.currentPageUrl, messageMeta.currentPageUrl) && Intrinsics.m123810e(this.currentPageTitle, messageMeta.currentPageTitle);
    }

    public final String getCurrentPageTitle() {
        return this.currentPageTitle;
    }

    public final String getCurrentPageUrl() {
        return this.currentPageUrl;
    }

    public final String getIpAddress() {
        return this.ipAddress;
    }

    @NotNull
    public final String getReceivedDateTime() {
        return this.receivedDateTime;
    }

    @NotNull
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        int iHashCode = ((this.sentDateTime.hashCode() * 31) + this.receivedDateTime.hashCode()) * 31;
        String str = this.userAgent;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ipAddress;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currentPageUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.currentPageTitle;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageMeta(sentDateTime=" + this.sentDateTime + ", receivedDateTime=" + this.receivedDateTime + ", userAgent=" + this.userAgent + ", ipAddress=" + this.ipAddress + ", currentPageUrl=" + this.currentPageUrl + ", currentPageTitle=" + this.currentPageTitle + ')';
    }

    public MessageMeta(@NotNull String sentDateTime, @NotNull String receivedDateTime, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(sentDateTime, "sentDateTime");
        Intrinsics.checkNotNullParameter(receivedDateTime, "receivedDateTime");
        this.sentDateTime = sentDateTime;
        this.receivedDateTime = receivedDateTime;
        this.userAgent = str;
        this.ipAddress = str2;
        this.currentPageUrl = str3;
        this.currentPageTitle = str4;
    }

    public /* synthetic */ MessageMeta(String str, String str2, String str3, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6);
    }
}
