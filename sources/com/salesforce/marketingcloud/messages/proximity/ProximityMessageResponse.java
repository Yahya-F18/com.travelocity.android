package com.salesforce.marketingcloud.messages.proximity;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.messages.C20210a;
import com.salesforce.marketingcloud.messages.MessageResponse;
import com.salesforce.marketingcloud.messages.Region;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MCKeep
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B%\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0002\b\u0010J\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0011J\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\b\u0012R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0013"}, m122960d2 = {"Lcom/salesforce/marketingcloud/messages/proximity/ProximityMessageResponse;", "Lcom/salesforce/marketingcloud/messages/MessageResponse;", TypeaheadConstants.RESPONSE_FORMAT, "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "refreshCenter", "Lcom/salesforce/marketingcloud/location/LatLon;", "refreshRadius", "", "beacons", "", "Lcom/salesforce/marketingcloud/messages/Region;", "(Lcom/salesforce/marketingcloud/location/LatLon;ILjava/util/List;)V", "()Ljava/util/List;", "()Lcom/salesforce/marketingcloud/location/LatLon;", "()I", "-deprecated_beacons", "-deprecated_refreshCenter", "-deprecated_refreshRadius", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ProximityMessageResponse implements MessageResponse {

    @NotNull
    private final List<Region> beacons;

    @NotNull
    private final LatLon refreshCenter;
    private final int refreshRadius;

    /* renamed from: com.salesforce.marketingcloud.messages.proximity.ProximityMessageResponse$a */
    public static final class C20243a extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final C20243a f69222a = new C20243a();

        public C20243a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unable to parse Region from proximity message payload.";
        }
    }

    public ProximityMessageResponse(@NotNull LatLon refreshCenter, int i14, @NotNull List<Region> beacons) {
        Intrinsics.checkNotNullParameter(refreshCenter, "refreshCenter");
        Intrinsics.checkNotNullParameter(beacons, "beacons");
        this.refreshCenter = refreshCenter;
        this.refreshRadius = i14;
        this.beacons = beacons;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_beacons, reason: not valid java name */
    public final List<Region> m280259deprecated_beacons() {
        return this.beacons;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_refreshCenter, reason: not valid java name */
    public final LatLon m280260deprecated_refreshCenter() {
        return getRefreshCenter();
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_refreshRadius, reason: not valid java name */
    public final int m280261deprecated_refreshRadius() {
        return getRefreshRadius();
    }

    @JvmName
    @NotNull
    public final List<Region> beacons() {
        return this.beacons;
    }

    @Override // com.salesforce.marketingcloud.messages.MessageResponse
    @JvmName
    @NotNull
    /* renamed from: refreshCenter, reason: from getter */
    public LatLon getRefreshCenter() {
        return this.refreshCenter;
    }

    @Override // com.salesforce.marketingcloud.messages.MessageResponse
    @JvmName
    /* renamed from: refreshRadius, reason: from getter */
    public int getRefreshRadius() {
        return this.refreshRadius;
    }

    public ProximityMessageResponse(@NotNull JSONObject json) throws JSONException {
        List listM123527n;
        Region region;
        Object string;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(json, "json");
        LatLon latLonM58360a = C20210a.m58360a(json);
        int iM58361b = C20210a.m58361b(json);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("beacons");
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeM123966D = C41123b.m123966D(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
            Iterator<Integer> it = intRangeM123966D.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                KClass kClassM123839c = Reflection.m123839c(JSONObject.class);
                if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(JSONObject.class))) {
                    jSONObject = jSONArrayOptJSONArray.getJSONObject(iNextInt);
                    if (jSONObject == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                } else {
                    if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Integer.TYPE))) {
                        string = Integer.valueOf(jSONArrayOptJSONArray.getInt(iNextInt));
                    } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Double.TYPE))) {
                        string = Double.valueOf(jSONArrayOptJSONArray.getDouble(iNextInt));
                    } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Long.TYPE))) {
                        string = Long.valueOf(jSONArrayOptJSONArray.getLong(iNextInt));
                    } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Boolean.TYPE))) {
                        string = Boolean.valueOf(jSONArrayOptJSONArray.getBoolean(iNextInt));
                    } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(String.class))) {
                        string = jSONArrayOptJSONArray.getString(iNextInt);
                        if (string == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                    } else {
                        string = jSONArrayOptJSONArray.get(iNextInt);
                        if (string == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                    }
                    jSONObject = (JSONObject) string;
                }
                arrayList.add(jSONObject);
            }
            listM123527n = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                try {
                    region = new Region((JSONObject) it4.next());
                } catch (Exception e14) {
                    C20144g.f68663a.m57944b(Region.INSTANCE.m280185TAG(), e14, C20243a.f69222a);
                    region = null;
                }
                if (region != null) {
                    listM123527n.add(region);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        this(latLonM58360a, iM58361b, listM123527n);
    }
}
