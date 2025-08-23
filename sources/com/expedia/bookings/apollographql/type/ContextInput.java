package com.expedia.bookings.apollographql.type;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextInput.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0018\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0017J¬\u0001\u0010$\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00022\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00052\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b&\u0010\u001fJ\u0010\u0010'\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b'\u0010\"J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b-\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u0017R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b/\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u001bR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b2\u0010\u0017R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b3\u0010\u0017R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u0010\u001fR\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b6\u0010\u0017R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\b8\u0010\"R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b9\u0010\u0017¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/ContextInput;", "", "Lma/w0;", "Lcom/expedia/bookings/apollographql/type/ClientInfoInput;", "clientInfo", "", "currency", "Lcom/expedia/bookings/apollographql/type/DebugContextInput;", "debugContext", "Lcom/expedia/bookings/apollographql/type/DeviceInput;", "device", "", "eapid", "Lcom/expedia/bookings/apollographql/type/IdentityInput;", "identity", C20314k.a.f69542n, "Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "privacyTrackingState", "siteId", "tpid", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lcom/expedia/bookings/apollographql/type/DeviceInput;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;ILma/w0;)V", "component1", "()Lma/w0;", "component2", "component3", "component4", "()Lcom/expedia/bookings/apollographql/type/DeviceInput;", "component5", "component6", "component7", "()Ljava/lang/String;", "component8", "component9", "()I", "component10", "copy", "(Lma/w0;Lma/w0;Lma/w0;Lcom/expedia/bookings/apollographql/type/DeviceInput;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;ILma/w0;)Lcom/expedia/bookings/apollographql/type/ContextInput;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getClientInfo", "getCurrency", "getDebugContext", "Lcom/expedia/bookings/apollographql/type/DeviceInput;", "getDevice", "getEapid", "getIdentity", "Ljava/lang/String;", "getLocale", "getPrivacyTrackingState", "I", "getSiteId", "getTpid", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ContextInput {

    @NotNull
    private final AbstractC46506w0<ClientInfoInput> clientInfo;

    @NotNull
    private final AbstractC46506w0<String> currency;

    @NotNull
    private final AbstractC46506w0<DebugContextInput> debugContext;

    @NotNull
    private final DeviceInput device;

    @NotNull
    private final AbstractC46506w0<Integer> eapid;

    @NotNull
    private final AbstractC46506w0<IdentityInput> identity;

    @NotNull
    private final String locale;

    @NotNull
    private final AbstractC46506w0<PrivacyTrackingState> privacyTrackingState;
    private final int siteId;

    @NotNull
    private final AbstractC46506w0<Integer> tpid;

    /* JADX WARN: Multi-variable type inference failed */
    public ContextInput(@NotNull AbstractC46506w0<ClientInfoInput> clientInfo, @NotNull AbstractC46506w0<String> currency, @NotNull AbstractC46506w0<DebugContextInput> debugContext, @NotNull DeviceInput device, @NotNull AbstractC46506w0<Integer> eapid, @NotNull AbstractC46506w0<IdentityInput> identity, @NotNull String locale, @NotNull AbstractC46506w0<? extends PrivacyTrackingState> privacyTrackingState, int i14, @NotNull AbstractC46506w0<Integer> tpid) {
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(debugContext, "debugContext");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(eapid, "eapid");
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(privacyTrackingState, "privacyTrackingState");
        Intrinsics.checkNotNullParameter(tpid, "tpid");
        this.clientInfo = clientInfo;
        this.currency = currency;
        this.debugContext = debugContext;
        this.device = device;
        this.eapid = eapid;
        this.identity = identity;
        this.locale = locale;
        this.privacyTrackingState = privacyTrackingState;
        this.siteId = i14;
        this.tpid = tpid;
    }

    public static /* synthetic */ ContextInput copy$default(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, DeviceInput deviceInput, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, String str, AbstractC46506w0 abstractC46506w06, int i14, AbstractC46506w0 abstractC46506w07, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            abstractC46506w0 = contextInput.clientInfo;
        }
        if ((i15 & 2) != 0) {
            abstractC46506w02 = contextInput.currency;
        }
        if ((i15 & 4) != 0) {
            abstractC46506w03 = contextInput.debugContext;
        }
        if ((i15 & 8) != 0) {
            deviceInput = contextInput.device;
        }
        if ((i15 & 16) != 0) {
            abstractC46506w04 = contextInput.eapid;
        }
        if ((i15 & 32) != 0) {
            abstractC46506w05 = contextInput.identity;
        }
        if ((i15 & 64) != 0) {
            str = contextInput.locale;
        }
        if ((i15 & 128) != 0) {
            abstractC46506w06 = contextInput.privacyTrackingState;
        }
        if ((i15 & 256) != 0) {
            i14 = contextInput.siteId;
        }
        if ((i15 & 512) != 0) {
            abstractC46506w07 = contextInput.tpid;
        }
        int i16 = i14;
        AbstractC46506w0 abstractC46506w08 = abstractC46506w07;
        String str2 = str;
        AbstractC46506w0 abstractC46506w09 = abstractC46506w06;
        AbstractC46506w0 abstractC46506w010 = abstractC46506w04;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w05;
        return contextInput.copy(abstractC46506w0, abstractC46506w02, abstractC46506w03, deviceInput, abstractC46506w010, abstractC46506w011, str2, abstractC46506w09, i16, abstractC46506w08);
    }

    @NotNull
    public final AbstractC46506w0<ClientInfoInput> component1() {
        return this.clientInfo;
    }

    @NotNull
    public final AbstractC46506w0<Integer> component10() {
        return this.tpid;
    }

    @NotNull
    public final AbstractC46506w0<String> component2() {
        return this.currency;
    }

    @NotNull
    public final AbstractC46506w0<DebugContextInput> component3() {
        return this.debugContext;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final DeviceInput getDevice() {
        return this.device;
    }

    @NotNull
    public final AbstractC46506w0<Integer> component5() {
        return this.eapid;
    }

    @NotNull
    public final AbstractC46506w0<IdentityInput> component6() {
        return this.identity;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    public final AbstractC46506w0<PrivacyTrackingState> component8() {
        return this.privacyTrackingState;
    }

    /* renamed from: component9, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final ContextInput copy(@NotNull AbstractC46506w0<ClientInfoInput> clientInfo, @NotNull AbstractC46506w0<String> currency, @NotNull AbstractC46506w0<DebugContextInput> debugContext, @NotNull DeviceInput device, @NotNull AbstractC46506w0<Integer> eapid, @NotNull AbstractC46506w0<IdentityInput> identity, @NotNull String locale, @NotNull AbstractC46506w0<? extends PrivacyTrackingState> privacyTrackingState, int siteId, @NotNull AbstractC46506w0<Integer> tpid) {
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(debugContext, "debugContext");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(eapid, "eapid");
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(privacyTrackingState, "privacyTrackingState");
        Intrinsics.checkNotNullParameter(tpid, "tpid");
        return new ContextInput(clientInfo, currency, debugContext, device, eapid, identity, locale, privacyTrackingState, siteId, tpid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextInput)) {
            return false;
        }
        ContextInput contextInput = (ContextInput) other;
        return Intrinsics.m123810e(this.clientInfo, contextInput.clientInfo) && Intrinsics.m123810e(this.currency, contextInput.currency) && Intrinsics.m123810e(this.debugContext, contextInput.debugContext) && Intrinsics.m123810e(this.device, contextInput.device) && Intrinsics.m123810e(this.eapid, contextInput.eapid) && Intrinsics.m123810e(this.identity, contextInput.identity) && Intrinsics.m123810e(this.locale, contextInput.locale) && Intrinsics.m123810e(this.privacyTrackingState, contextInput.privacyTrackingState) && this.siteId == contextInput.siteId && Intrinsics.m123810e(this.tpid, contextInput.tpid);
    }

    @NotNull
    public final AbstractC46506w0<ClientInfoInput> getClientInfo() {
        return this.clientInfo;
    }

    @NotNull
    public final AbstractC46506w0<String> getCurrency() {
        return this.currency;
    }

    @NotNull
    public final AbstractC46506w0<DebugContextInput> getDebugContext() {
        return this.debugContext;
    }

    @NotNull
    public final DeviceInput getDevice() {
        return this.device;
    }

    @NotNull
    public final AbstractC46506w0<Integer> getEapid() {
        return this.eapid;
    }

    @NotNull
    public final AbstractC46506w0<IdentityInput> getIdentity() {
        return this.identity;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    public final AbstractC46506w0<PrivacyTrackingState> getPrivacyTrackingState() {
        return this.privacyTrackingState;
    }

    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final AbstractC46506w0<Integer> getTpid() {
        return this.tpid;
    }

    public int hashCode() {
        return (((((((((((((((((this.clientInfo.hashCode() * 31) + this.currency.hashCode()) * 31) + this.debugContext.hashCode()) * 31) + this.device.hashCode()) * 31) + this.eapid.hashCode()) * 31) + this.identity.hashCode()) * 31) + this.locale.hashCode()) * 31) + this.privacyTrackingState.hashCode()) * 31) + Integer.hashCode(this.siteId)) * 31) + this.tpid.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContextInput(clientInfo=" + this.clientInfo + ", currency=" + this.currency + ", debugContext=" + this.debugContext + ", device=" + this.device + ", eapid=" + this.eapid + ", identity=" + this.identity + ", locale=" + this.locale + ", privacyTrackingState=" + this.privacyTrackingState + ", siteId=" + this.siteId + ", tpid=" + this.tpid + ")";
    }

    public /* synthetic */ ContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, DeviceInput deviceInput, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, String str, AbstractC46506w0 abstractC46506w06, int i14, AbstractC46506w0 abstractC46506w07, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i15 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i15 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, deviceInput, (i15 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i15 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, str, (i15 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, i14, (i15 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}
