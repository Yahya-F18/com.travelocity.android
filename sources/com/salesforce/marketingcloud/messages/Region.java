package com.salesforce.marketingcloud.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import com.salesforce.marketingcloud.internal.C20164m;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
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
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 C2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0002CDB\u000f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005Bo\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0002\u0010\u0015J\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\"J\u0011\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0000H\u0096\u0002J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jy\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0001J\t\u00100\u001a\u00020\u000bHÖ\u0001J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\b1J\u0013\u00102\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020\u000bHÖ\u0001J\r\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\b5J\r\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0002\b6J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0002\b7J\r\u0010\u000e\u001a\u00020\u000bH\u0007¢\u0006\u0002\b8J\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\b9J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\b:J\r\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\b;J\r\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0002\b<J\t\u0010=\u001a\u00020\u0007HÖ\u0001J\u0019\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\b\u001a\u00020\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0017R\u0013\u0010\u0006\u001a\u00020\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R,\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00198A@AX\u0080\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001d\u0010\u001fR\u0013\u0010\r\u001a\u00020\u000b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010 R\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010!R\u0013\u0010\u000e\u001a\u00020\u000b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0017R\u0013\u0010\n\u001a\u00020\u000b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010 R\u0013\u0010\u000f\u001a\u00020\u000b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 ¨\u0006E"}, m122960d2 = {"Lcom/salesforce/marketingcloud/messages/Region;", "Landroid/os/Parcelable;", "", TypeaheadConstants.RESPONSE_FORMAT, "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "id", "", "center", "Lcom/salesforce/marketingcloud/location/LatLon;", "radius", "", "proximityUuid", "major", "minor", "regionType", "name", "description", C20312i.f69494e, "", "Lcom/salesforce/marketingcloud/messages/Message;", "(Ljava/lang/String;Lcom/salesforce/marketingcloud/location/LatLon;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "()Lcom/salesforce/marketingcloud/location/LatLon;", "()Ljava/lang/String;", "<set-?>", "", "isInside", "-isInside$annotations", "()V", "-isInside", "()Z", "(Z)V", "()I", "()Ljava/util/List;", "-deprecated_center", "compareTo", "other", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "-deprecated_description", "equals", "", "hashCode", "-deprecated_id", "-deprecated_major", "-deprecated_messages", "-deprecated_minor", "-deprecated_name", "-deprecated_proximityUuid", "-deprecated_radius", "-deprecated_regionType", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "RegionType", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final /* data */ class Region implements Parcelable, Comparable<Region> {

    @NotNull
    public static final String MAGIC_REGION_ID = "~~m@g1c_f3nc3~~";
    public static final int REGION_TYPE_FENCE = 1;
    public static final int REGION_TYPE_PROXIMITY = 3;

    @NotNull
    private final LatLon center;
    private final String description;

    @NotNull
    private final String id;
    private boolean isInside;
    private final int major;

    @NotNull
    private final List<Message> messages;
    private final int minor;
    private final String name;
    private final String proximityUuid;
    private final int radius;
    private final int regionType;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<Region> CREATOR = new C20208c();

    @NotNull
    private static final String TAG = C20144g.m57918a("Region");

    @MCKeep
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0001¢\u0006\u0002\b\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\u00048AX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, m122960d2 = {"Lcom/salesforce/marketingcloud/messages/Region$Companion;", "", "()V", "MAGIC_REGION_ID", "", "REGION_TYPE_FENCE", "", "REGION_TYPE_PROXIMITY", "TAG", "-TAG", "()Ljava/lang/String;", "magicFence", "Lcom/salesforce/marketingcloud/messages/Region;", "center", "Lcom/salesforce/marketingcloud/location/LatLon;", "radius", "-magicFence", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmName
        @NotNull
        /* renamed from: -TAG, reason: not valid java name */
        public final String m280185TAG() {
            return Region.TAG;
        }

        @JvmName
        @NotNull
        /* renamed from: -magicFence, reason: not valid java name */
        public final Region m280186magicFence(@NotNull LatLon center, int radius) {
            Intrinsics.checkNotNullParameter(center, "center");
            return new Region(Region.MAGIC_REGION_ID, center, radius, null, 0, 0, -1, null, null, null, 952, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @MCKeep
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m122960d2 = {"Lcom/salesforce/marketingcloud/messages/Region$RegionType;", "", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface RegionType {
    }

    /* renamed from: com.salesforce.marketingcloud.messages.Region$a */
    public static final class C20206a extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final C20206a f69023a = new C20206a();

        public C20206a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unable to parse Message from region payload.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.Region$b */
    public static final class C20207b extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final C20207b f69024a = new C20207b();

        public C20207b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unable to parse region messages.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.Region$c */
    public static final class C20208c implements Parcelable.Creator<Region> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Region createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            LatLon latLonCreateFromParcel = LatLon.CREATOR.createFromParcel(parcel);
            int i14 = parcel.readInt();
            String string2 = parcel.readString();
            int i15 = parcel.readInt();
            int i16 = parcel.readInt();
            int i17 = parcel.readInt();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i18 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i18);
            for (int i19 = 0; i19 != i18; i19++) {
                arrayList.add(Message.CREATOR.createFromParcel(parcel));
            }
            return new Region(string, latLonCreateFromParcel, i14, string2, i15, i16, i17, string3, string4, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Region[] newArray(int i14) {
            return new Region[i14];
        }
    }

    public Region(@NotNull String id4, @NotNull LatLon center, int i14, String str, int i15, int i16, int i17, String str2, String str3, @NotNull List<Message> messages) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.id = id4;
        this.center = center;
        this.radius = i14;
        this.proximityUuid = str;
        this.major = i15;
        this.minor = i16;
        this.regionType = i17;
        this.name = str2;
        this.description = str3;
        this.messages = messages;
    }

    public static /* synthetic */ Region copy$default(Region region, String str, LatLon latLon, int i14, String str2, int i15, int i16, int i17, String str3, String str4, List list, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            str = region.id;
        }
        if ((i18 & 2) != 0) {
            latLon = region.center;
        }
        if ((i18 & 4) != 0) {
            i14 = region.radius;
        }
        if ((i18 & 8) != 0) {
            str2 = region.proximityUuid;
        }
        if ((i18 & 16) != 0) {
            i15 = region.major;
        }
        if ((i18 & 32) != 0) {
            i16 = region.minor;
        }
        if ((i18 & 64) != 0) {
            i17 = region.regionType;
        }
        if ((i18 & 128) != 0) {
            str3 = region.name;
        }
        if ((i18 & 256) != 0) {
            str4 = region.description;
        }
        if ((i18 & 512) != 0) {
            list = region.messages;
        }
        String str5 = str4;
        List list2 = list;
        int i19 = i17;
        String str6 = str3;
        int i24 = i15;
        int i25 = i16;
        return region.copy(str, latLon, i14, str2, i24, i25, i19, str6, str5, list2);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_center, reason: not valid java name and from getter */
    public final LatLon getCenter() {
        return this.center;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_description, reason: not valid java name and from getter */
    public final String getDescription() {
        return this.description;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_id, reason: not valid java name and from getter */
    public final String getId() {
        return this.id;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_major, reason: not valid java name and from getter */
    public final int getMajor() {
        return this.major;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_messages, reason: not valid java name */
    public final List<Message> m280177deprecated_messages() {
        return this.messages;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_minor, reason: not valid java name and from getter */
    public final int getMinor() {
        return this.minor;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_name, reason: not valid java name and from getter */
    public final String getName() {
        return this.name;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_proximityUuid, reason: not valid java name and from getter */
    public final String getProximityUuid() {
        return this.proximityUuid;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_radius, reason: not valid java name and from getter */
    public final int getRadius() {
        return this.radius;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_regionType, reason: not valid java name and from getter */
    public final int getRegionType() {
        return this.regionType;
    }

    @JvmName
    /* renamed from: -isInside, reason: not valid java name */
    public final void m280183isInside(boolean z14) {
        this.isInside = z14;
    }

    @JvmName
    @NotNull
    public final LatLon center() {
        return this.center;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Region other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.id.compareTo(other.id);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final List<Message> component10() {
        return this.messages;
    }

    @NotNull
    public final LatLon component2() {
        return this.center;
    }

    public final int component3() {
        return this.radius;
    }

    public final String component4() {
        return this.proximityUuid;
    }

    public final int component5() {
        return this.major;
    }

    public final int component6() {
        return this.minor;
    }

    public final int component7() {
        return this.regionType;
    }

    public final String component8() {
        return this.name;
    }

    public final String component9() {
        return this.description;
    }

    @NotNull
    public final Region copy(@NotNull String id4, @NotNull LatLon center, int radius, String proximityUuid, int major, int minor, int regionType, String name, String description, @NotNull List<Message> messages) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new Region(id4, center, radius, proximityUuid, major, minor, regionType, name, description, messages);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JvmName
    public final String description() {
        return this.description;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Region)) {
            return false;
        }
        Region region = (Region) other;
        return Intrinsics.m123810e(this.id, region.id) && Intrinsics.m123810e(this.center, region.center) && this.radius == region.radius && Intrinsics.m123810e(this.proximityUuid, region.proximityUuid) && this.major == region.major && this.minor == region.minor && this.regionType == region.regionType && Intrinsics.m123810e(this.name, region.name) && Intrinsics.m123810e(this.description, region.description) && Intrinsics.m123810e(this.messages, region.messages);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.center.hashCode()) * 31) + Integer.hashCode(this.radius)) * 31;
        String str = this.proximityUuid;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.major)) * 31) + Integer.hashCode(this.minor)) * 31) + Integer.hashCode(this.regionType)) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.messages.hashCode();
    }

    @JvmName
    @NotNull
    /* renamed from: id */
    public final String m58355id() {
        return this.id;
    }

    @JvmName
    public final int major() {
        return this.major;
    }

    @JvmName
    @NotNull
    public final List<Message> messages() {
        return this.messages;
    }

    @JvmName
    public final int minor() {
        return this.minor;
    }

    @JvmName
    public final String name() {
        return this.name;
    }

    @JvmName
    public final String proximityUuid() {
        return this.proximityUuid;
    }

    @JvmName
    public final int radius() {
        return this.radius;
    }

    @JvmName
    public final int regionType() {
        return this.regionType;
    }

    @NotNull
    public String toString() {
        return "Region(id=" + this.id + ", center=" + this.center + ", radius=" + this.radius + ", proximityUuid=" + this.proximityUuid + ", major=" + this.major + ", minor=" + this.minor + ", regionType=" + this.regionType + ", name=" + this.name + ", description=" + this.description + ", messages=" + this.messages + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.id);
        this.center.writeToParcel(parcel, flags);
        parcel.writeInt(this.radius);
        parcel.writeString(this.proximityUuid);
        parcel.writeInt(this.major);
        parcel.writeInt(this.minor);
        parcel.writeInt(this.regionType);
        parcel.writeString(this.name);
        parcel.writeString(this.description);
        List<Message> list = this.messages;
        parcel.writeInt(list.size());
        Iterator<Message> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, flags);
        }
    }

    public /* synthetic */ Region(String str, LatLon latLon, int i14, String str2, int i15, int i16, int i17, String str3, String str4, List list, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, latLon, i14, (i18 & 8) != 0 ? null : str2, (i18 & 16) != 0 ? 0 : i15, (i18 & 32) != 0 ? 0 : i16, i17, (i18 & 128) != 0 ? null : str3, (i18 & 256) != 0 ? null : str4, (i18 & 512) != 0 ? C41063f.m123527n() : list);
    }

    @JvmName
    /* renamed from: -isInside, reason: not valid java name and from getter */
    public final boolean getIsInside() {
        return this.isInside;
    }

    public Region(@NotNull JSONObject json) throws JSONException {
        List listM123527n;
        Message message;
        Object string;
        JSONObject jSONObject;
        Object objValueOf;
        Class<JSONObject> cls = JSONObject.class;
        Intrinsics.checkNotNullParameter(json, "json");
        String string2 = json.getString("id");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        JSONObject jSONObject2 = json.getJSONObject("center");
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
        LatLon latLon = new LatLon(jSONObject2);
        int iOptInt = json.optInt("radius");
        String strOptString = json.optString("proximityUuid");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = C20164m.m58132b(strOptString);
        int iOptInt2 = json.optInt("major");
        int iOptInt3 = json.optInt("minor");
        int i14 = json.getInt("locationType");
        String strOptString2 = json.optString("name");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strM58132b2 = C20164m.m58132b(strOptString2);
        String strOptString3 = json.optString("description");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strM58132b3 = C20164m.m58132b(strOptString3);
        try {
            JSONArray jSONArrayOptJSONArray = json.optJSONArray(C20312i.f69494e);
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeM123966D = C41123b.m123966D(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
                Iterator<Integer> it = intRangeM123966D.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    KClass kClassM123839c = Reflection.m123839c(cls);
                    Class<JSONObject> cls2 = cls;
                    if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(cls))) {
                        jSONObject = jSONArrayOptJSONArray.getJSONObject(iNextInt);
                        if (jSONObject == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                    } else {
                        if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Integer.TYPE))) {
                            objValueOf = Integer.valueOf(jSONArrayOptJSONArray.getInt(iNextInt));
                        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Double.TYPE))) {
                            objValueOf = Double.valueOf(jSONArrayOptJSONArray.getDouble(iNextInt));
                        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Long.TYPE))) {
                            objValueOf = Long.valueOf(jSONArrayOptJSONArray.getLong(iNextInt));
                        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Boolean.TYPE))) {
                            objValueOf = Boolean.valueOf(jSONArrayOptJSONArray.getBoolean(iNextInt));
                        } else {
                            if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(String.class))) {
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
                        jSONObject = (JSONObject) objValueOf;
                    }
                    arrayList.add(jSONObject);
                    cls = cls2;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    try {
                        message = new Message((JSONObject) it4.next());
                    } catch (Exception e14) {
                        C20144g.f68663a.m57944b(TAG, e14, C20206a.f69023a);
                        message = null;
                    }
                    if (message != null) {
                        arrayList2.add(message);
                    }
                }
                listM123527n = new ArrayList();
                for (Object obj : arrayList2) {
                    if (C20211b.m58364a((Message) obj)) {
                        listM123527n.add(obj);
                    }
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
        } catch (JSONException e15) {
            C20144g.f68663a.m57944b(TAG, e15, C20207b.f69024a);
            listM123527n = C41063f.m123527n();
        }
        this(string2, latLon, iOptInt, strM58132b, iOptInt2, iOptInt3, i14, strM58132b2, strM58132b3, listM123527n);
    }

    /* renamed from: -isInside$annotations, reason: not valid java name */
    public static /* synthetic */ void m280172isInside$annotations() {
    }
}
