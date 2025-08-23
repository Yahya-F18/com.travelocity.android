package ci1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!¨\u0006\""}, m122960d2 = {"Lci1/o;", "", "Lci1/d;", "callBackMessage", "", "offerNaturalKey", "", "offerNaturalKeys", "oldOfferNaturalKey", "Lke/l;", "clientSideAnalytics", "<init>", "(Lci1/d;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lci1/d;", "()Lci1/d;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "e", "Lke/l;", "()Lke/l;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.o, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class OfferTripAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CallBackMessage callBackMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String offerNaturalKey;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<String> offerNaturalKeys;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String oldOfferNaturalKey;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    public OfferTripAction(@NotNull CallBackMessage callBackMessage, String str, List<String> list, String str2, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(callBackMessage, "callBackMessage");
        this.callBackMessage = callBackMessage;
        this.offerNaturalKey = str;
        this.offerNaturalKeys = list;
        this.oldOfferNaturalKey = str2;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CallBackMessage getCallBackMessage() {
        return this.callBackMessage;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getOfferNaturalKey() {
        return this.offerNaturalKey;
    }

    /* renamed from: d */
    public final List<String> m33673d() {
        return this.offerNaturalKeys;
    }

    /* renamed from: e, reason: from getter */
    public final String getOldOfferNaturalKey() {
        return this.oldOfferNaturalKey;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferTripAction)) {
            return false;
        }
        OfferTripAction offerTripAction = (OfferTripAction) other;
        return Intrinsics.m123810e(this.callBackMessage, offerTripAction.callBackMessage) && Intrinsics.m123810e(this.offerNaturalKey, offerTripAction.offerNaturalKey) && Intrinsics.m123810e(this.offerNaturalKeys, offerTripAction.offerNaturalKeys) && Intrinsics.m123810e(this.oldOfferNaturalKey, offerTripAction.oldOfferNaturalKey) && Intrinsics.m123810e(this.clientSideAnalytics, offerTripAction.clientSideAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.callBackMessage.hashCode() * 31;
        String str = this.offerNaturalKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.offerNaturalKeys;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.oldOfferNaturalKey;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return iHashCode4 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OfferTripAction(callBackMessage=" + this.callBackMessage + ", offerNaturalKey=" + this.offerNaturalKey + ", offerNaturalKeys=" + this.offerNaturalKeys + ", oldOfferNaturalKey=" + this.oldOfferNaturalKey + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }

    public /* synthetic */ OfferTripAction(CallBackMessage callBackMessage, String str, List list, String str2, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(callBackMessage, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? null : str2, clientSideAnalytics);
    }
}
