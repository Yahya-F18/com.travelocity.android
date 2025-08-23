package com.vacsdk.vacwebsocket.model;

import com.expedia.cars.utils.ReqResponseLog;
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
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011HÇ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J@\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0017¨\u0006+"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;", "", "", "clientInfo", ReqResponseLog.KEY_TRACE_ID, "messageId", "parentMessageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getClientInfo", "getTraceId", "getMessageId", "getParentMessageId", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class HaystackHeaders {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String clientInfo;
    private final String messageId;
    private final String parentMessageId;
    private final String traceId;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/HaystackHeaders$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<HaystackHeaders> serializer() {
            return HaystackHeaders$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public HaystackHeaders() {
        this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ HaystackHeaders copy$default(HaystackHeaders haystackHeaders, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = haystackHeaders.clientInfo;
        }
        if ((i14 & 2) != 0) {
            str2 = haystackHeaders.traceId;
        }
        if ((i14 & 4) != 0) {
            str3 = haystackHeaders.messageId;
        }
        if ((i14 & 8) != 0) {
            str4 = haystackHeaders.parentMessageId;
        }
        return haystackHeaders.copy(str, str2, str3, str4);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(HaystackHeaders self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (output.mo196960F(serialDesc, 0) || self.clientInfo != null) {
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.clientInfo);
        }
        if (output.mo196960F(serialDesc, 1) || self.traceId != null) {
            output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.traceId);
        }
        if (output.mo196960F(serialDesc, 2) || self.messageId != null) {
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.messageId);
        }
        if (!output.mo196960F(serialDesc, 3) && self.parentMessageId == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.parentMessageId);
    }

    /* renamed from: component1, reason: from getter */
    public final String getClientInfo() {
        return this.clientInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getParentMessageId() {
        return this.parentMessageId;
    }

    @NotNull
    public final HaystackHeaders copy(String clientInfo, String traceId, String messageId, String parentMessageId) {
        return new HaystackHeaders(clientInfo, traceId, messageId, parentMessageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HaystackHeaders)) {
            return false;
        }
        HaystackHeaders haystackHeaders = (HaystackHeaders) other;
        return Intrinsics.m123810e(this.clientInfo, haystackHeaders.clientInfo) && Intrinsics.m123810e(this.traceId, haystackHeaders.traceId) && Intrinsics.m123810e(this.messageId, haystackHeaders.messageId) && Intrinsics.m123810e(this.parentMessageId, haystackHeaders.parentMessageId);
    }

    public final String getClientInfo() {
        return this.clientInfo;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getParentMessageId() {
        return this.parentMessageId;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        String str = this.clientInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.traceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.messageId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.parentMessageId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HaystackHeaders(clientInfo=" + this.clientInfo + ", traceId=" + this.traceId + ", messageId=" + this.messageId + ", parentMessageId=" + this.parentMessageId + ')';
    }

    @Deprecated
    public /* synthetic */ HaystackHeaders(int i14, String str, String str2, String str3, String str4, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.clientInfo = null;
        } else {
            this.clientInfo = str;
        }
        if ((i14 & 2) == 0) {
            this.traceId = null;
        } else {
            this.traceId = str2;
        }
        if ((i14 & 4) == 0) {
            this.messageId = null;
        } else {
            this.messageId = str3;
        }
        if ((i14 & 8) == 0) {
            this.parentMessageId = null;
        } else {
            this.parentMessageId = str4;
        }
    }

    public HaystackHeaders(String str, String str2, String str3, String str4) {
        this.clientInfo = str;
        this.traceId = str2;
        this.messageId = str3;
        this.parentMessageId = str4;
    }

    public /* synthetic */ HaystackHeaders(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4);
    }
}
