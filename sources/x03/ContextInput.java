package x03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextInput.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b!\u0010 R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\"\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b&\u0010 R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b'\u0010 R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010\u0017R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b*\u0010 R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010\u0019R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b-\u0010 ¨\u0006."}, m122960d2 = {"Lx03/i;", "", "Lma/w0;", "Lx03/f;", "clientInfo", "", "currency", "Lx03/j;", "debugContext", "Lx03/k;", "device", "", "eapid", "Lx03/h1;", "identity", C20314k.a.f69542n, "Lx03/h3;", "privacyTrackingState", "siteId", "tpid", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lx03/k;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;ILma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lx03/k;", "()Lx03/k;", "e", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "h", "i", "I", "j", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.i, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ClientInfoInput> clientInfo;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> currency;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DebugContextInput> debugContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DeviceInput device;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> eapid;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<IdentityInput> identity;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String locale;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC81303h3> privacyTrackingState;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int siteId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> tpid;

    /* JADX WARN: Multi-variable type inference failed */
    public ContextInput(@NotNull AbstractC46506w0<ClientInfoInput> clientInfo, @NotNull AbstractC46506w0<String> currency, @NotNull AbstractC46506w0<DebugContextInput> debugContext, @NotNull DeviceInput device, @NotNull AbstractC46506w0<Integer> eapid, @NotNull AbstractC46506w0<IdentityInput> identity, @NotNull String locale, @NotNull AbstractC46506w0<? extends EnumC81303h3> privacyTrackingState, int i14, @NotNull AbstractC46506w0<Integer> tpid) {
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

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ClientInfoInput> m257094a() {
        return this.clientInfo;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m257095b() {
        return this.currency;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<DebugContextInput> m257096c() {
        return this.debugContext;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DeviceInput getDevice() {
        return this.device;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Integer> m257098e() {
        return this.eapid;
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
    /* renamed from: f */
    public final AbstractC46506w0<IdentityInput> m257099f() {
        return this.identity;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<EnumC81303h3> m257101h() {
        return this.privacyTrackingState;
    }

    public int hashCode() {
        return (((((((((((((((((this.clientInfo.hashCode() * 31) + this.currency.hashCode()) * 31) + this.debugContext.hashCode()) * 31) + this.device.hashCode()) * 31) + this.eapid.hashCode()) * 31) + this.identity.hashCode()) * 31) + this.locale.hashCode()) * 31) + this.privacyTrackingState.hashCode()) * 31) + Integer.hashCode(this.siteId)) * 31) + this.tpid.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<Integer> m257103j() {
        return this.tpid;
    }

    @NotNull
    public String toString() {
        return "ContextInput(clientInfo=" + this.clientInfo + ", currency=" + this.currency + ", debugContext=" + this.debugContext + ", device=" + this.device + ", eapid=" + this.eapid + ", identity=" + this.identity + ", locale=" + this.locale + ", privacyTrackingState=" + this.privacyTrackingState + ", siteId=" + this.siteId + ", tpid=" + this.tpid + ")";
    }

    public /* synthetic */ ContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, DeviceInput deviceInput, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, String str, AbstractC46506w0 abstractC46506w06, int i14, AbstractC46506w0 abstractC46506w07, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i15 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i15 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, deviceInput, (i15 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i15 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, str, (i15 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, i14, (i15 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}
