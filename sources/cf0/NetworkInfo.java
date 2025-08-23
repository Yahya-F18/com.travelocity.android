package cf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.C19437o;
import com.google.gson.JsonParseException;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkInfo.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0002\u001a\u001eBY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b#\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b$\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b%\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b \u0010\u0012¨\u0006&"}, m122960d2 = {"Lcf0/d;", "", "Lcf0/d$b;", "connectivity", "", "carrierName", "", "carrierId", "upKbps", "downKbps", "strength", "cellularTechnology", "<init>", "(Lcf0/d$b;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "Lcom/google/gson/k;", "h", "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcf0/d$b;", "d", "()Lcf0/d$b;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Long;", "()Ljava/lang/Long;", "g", "e", PhoneLaunchActivity.TAG, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cf0.d, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class NetworkInfo {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final b connectivity;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String carrierName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Long carrierId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Long upKbps;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Long downKbps;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Long strength;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String cellularTechnology;

    /* compiled from: NetworkInfo.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcf0/d$a;", "", "<init>", "()V", "", "jsonString", "Lcf0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lcf0/d;", "Lcom/google/gson/m;", "jsonObject", "b", "(Lcom/google/gson/m;)Lcf0/d;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cf0.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final NetworkInfo m33371a(@NotNull String jsonString) throws JsonParseException {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                C19435m jsonObject = C19436n.m53978d(jsonString).m53956k();
                Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
                return m33372b(jsonObject);
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type NetworkInfo", e14);
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final NetworkInfo m33372b(@NotNull C19435m jsonObject) throws JsonParseException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                b.Companion companion = b.INSTANCE;
                String strMo53949o = jsonObject.m53965D("connectivity").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"connectivity\").asString");
                b bVarM33376a = companion.m33376a(strMo53949o);
                AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("carrier_name");
                String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("carrier_id");
                Long lValueOf = abstractC19433kM53965D2 != null ? Long.valueOf(abstractC19433kM53965D2.mo53947m()) : null;
                AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("up_kbps");
                Long lValueOf2 = abstractC19433kM53965D3 != null ? Long.valueOf(abstractC19433kM53965D3.mo53947m()) : null;
                AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("down_kbps");
                Long lValueOf3 = abstractC19433kM53965D4 != null ? Long.valueOf(abstractC19433kM53965D4.mo53947m()) : null;
                AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("strength");
                Long lValueOf4 = abstractC19433kM53965D5 != null ? Long.valueOf(abstractC19433kM53965D5.mo53947m()) : null;
                AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("cellular_technology");
                return new NetworkInfo(bVarM33376a, strMo53949o2, lValueOf, lValueOf2, lValueOf3, lValueOf4, abstractC19433kM53965D6 != null ? abstractC19433kM53965D6.mo53949o() : null);
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type NetworkInfo", e14);
            } catch (NullPointerException e15) {
                throw new JsonParseException("Unable to parse json into type NetworkInfo", e15);
            } catch (NumberFormatException e16) {
                throw new JsonParseException("Unable to parse json into type NetworkInfo", e16);
            }
        }

        public Companion() {
        }
    }

    /* compiled from: NetworkInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m122960d2 = {"Lcf0/d$b;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cf0.d$b */
    public enum b {
        NETWORK_NOT_CONNECTED("network_not_connected"),
        NETWORK_ETHERNET("network_ethernet"),
        NETWORK_WIFI("network_wifi"),
        NETWORK_WIMAX("network_wimax"),
        NETWORK_BLUETOOTH("network_bluetooth"),
        NETWORK_2G("network_2G"),
        NETWORK_3G("network_3G"),
        NETWORK_4G("network_4G"),
        NETWORK_5G("network_5G"),
        NETWORK_MOBILE_OTHER("network_mobile_other"),
        NETWORK_CELLULAR("network_cellular"),
        NETWORK_OTHER("network_other");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: NetworkInfo.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcf0/d$b$a;", "", "<init>", "()V", "", "jsonString", "Lcf0/d$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lcf0/d$b;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: cf0.d$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final b m33376a(@NotNull String jsonString) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                try {
                    for (b bVar : b.values()) {
                        if (Intrinsics.m123810e(bVar.jsonValue, jsonString)) {
                            return bVar;
                        }
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                } catch (NoSuchElementException e14) {
                    throw new JsonParseException("Unable to parse json into type NetworkInfo.Connectivity", e14);
                }
            }

            public Companion() {
            }
        }

        b(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m33375i() {
            return new C19437o(this.jsonValue);
        }
    }

    public NetworkInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: a, reason: from getter */
    public final Long getCarrierId() {
        return this.carrierId;
    }

    /* renamed from: b, reason: from getter */
    public final String getCarrierName() {
        return this.carrierName;
    }

    /* renamed from: c, reason: from getter */
    public final String getCellularTechnology() {
        return this.cellularTechnology;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final b getConnectivity() {
        return this.connectivity;
    }

    /* renamed from: e, reason: from getter */
    public final Long getDownKbps() {
        return this.downKbps;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkInfo)) {
            return false;
        }
        NetworkInfo networkInfo = (NetworkInfo) other;
        return this.connectivity == networkInfo.connectivity && Intrinsics.m123810e(this.carrierName, networkInfo.carrierName) && Intrinsics.m123810e(this.carrierId, networkInfo.carrierId) && Intrinsics.m123810e(this.upKbps, networkInfo.upKbps) && Intrinsics.m123810e(this.downKbps, networkInfo.downKbps) && Intrinsics.m123810e(this.strength, networkInfo.strength) && Intrinsics.m123810e(this.cellularTechnology, networkInfo.cellularTechnology);
    }

    /* renamed from: f, reason: from getter */
    public final Long getStrength() {
        return this.strength;
    }

    /* renamed from: g, reason: from getter */
    public final Long getUpKbps() {
        return this.upKbps;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC19433k m33370h() {
        C19435m c19435m = new C19435m();
        c19435m.m53972u("connectivity", this.connectivity.m33375i());
        String str = this.carrierName;
        if (str != null) {
            c19435m.m53962A("carrier_name", str);
        }
        Long l14 = this.carrierId;
        if (l14 != null) {
            c19435m.m53975y("carrier_id", Long.valueOf(l14.longValue()));
        }
        Long l15 = this.upKbps;
        if (l15 != null) {
            c19435m.m53975y("up_kbps", Long.valueOf(l15.longValue()));
        }
        Long l16 = this.downKbps;
        if (l16 != null) {
            c19435m.m53975y("down_kbps", Long.valueOf(l16.longValue()));
        }
        Long l17 = this.strength;
        if (l17 != null) {
            c19435m.m53975y("strength", Long.valueOf(l17.longValue()));
        }
        String str2 = this.cellularTechnology;
        if (str2 != null) {
            c19435m.m53962A("cellular_technology", str2);
        }
        return c19435m;
    }

    public int hashCode() {
        int iHashCode = this.connectivity.hashCode() * 31;
        String str = this.carrierName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l14 = this.carrierId;
        int iHashCode3 = (iHashCode2 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.upKbps;
        int iHashCode4 = (iHashCode3 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.downKbps;
        int iHashCode5 = (iHashCode4 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.strength;
        int iHashCode6 = (iHashCode5 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str2 = this.cellularTechnology;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NetworkInfo(connectivity=" + this.connectivity + ", carrierName=" + this.carrierName + ", carrierId=" + this.carrierId + ", upKbps=" + this.upKbps + ", downKbps=" + this.downKbps + ", strength=" + this.strength + ", cellularTechnology=" + this.cellularTechnology + ")";
    }

    public NetworkInfo(@NotNull b connectivity, String str, Long l14, Long l15, Long l16, Long l17, String str2) {
        Intrinsics.checkNotNullParameter(connectivity, "connectivity");
        this.connectivity = connectivity;
        this.carrierName = str;
        this.carrierId = l14;
        this.upKbps = l15;
        this.downKbps = l16;
        this.strength = l17;
        this.cellularTechnology = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ NetworkInfo(cf0.NetworkInfo.b r2, java.lang.String r3, java.lang.Long r4, java.lang.Long r5, java.lang.Long r6, java.lang.Long r7, java.lang.String r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L6
            cf0.d$b r2 = cf0.NetworkInfo.b.NETWORK_NOT_CONNECTED
        L6:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto Lc
            r3 = r0
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L11
            r4 = r0
        L11:
            r10 = r9 & 8
            if (r10 == 0) goto L16
            r5 = r0
        L16:
            r10 = r9 & 16
            if (r10 == 0) goto L1b
            r6 = r0
        L1b:
            r10 = r9 & 32
            if (r10 == 0) goto L20
            r7 = r0
        L20:
            r9 = r9 & 64
            if (r9 == 0) goto L2d
            r10 = r0
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L35
        L2d:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L35:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf0.NetworkInfo.<init>(cf0.d$b, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
