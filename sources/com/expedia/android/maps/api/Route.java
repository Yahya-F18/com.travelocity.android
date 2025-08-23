package com.expedia.android.maps.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.routes.RoutesConfigurationChangeHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Route.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 E2\u00020\u0001:\u0003FGEB9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001c¢\u0006\u0004\b$\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R(\u00105\u001a\u0002048\u0010@\u0010X\u0090.¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b;\u0010<\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020\r8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010\u0011R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010-¨\u0006H"}, m122960d2 = {"Lcom/expedia/android/maps/api/Route;", "Lcom/expedia/android/maps/api/MapIdentifiable;", "", "id", "Lcom/expedia/android/maps/api/MapIdentifiable$Status;", "_status", "", "_qualifiers", "", "Lcom/expedia/android/maps/api/EGLatLng;", "points", "<init>", "(Ljava/lang/String;Lcom/expedia/android/maps/api/MapIdentifiable$Status;Ljava/util/Set;Ljava/util/List;)V", "", "forceUpdate", "", "updateConfiguration$com_expedia_android_maps", "(Z)V", "updateConfiguration", "Lcom/expedia/android/maps/api/MapIdentifiable$MapIdentifiableConfigurationChangeHandler;", "identifiableConfigProvider", "mapIdentifiableConfigurationSourceChanged$com_expedia_android_maps", "(Lcom/expedia/android/maps/api/MapIdentifiable$MapIdentifiableConfigurationChangeHandler;)V", "mapIdentifiableConfigurationSourceChanged", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/expedia/android/maps/api/MapIdentifiable$Status;", "get_status", "()Lcom/expedia/android/maps/api/MapIdentifiable$Status;", "Ljava/util/Set;", "get_qualifiers", "()Ljava/util/Set;", "Ljava/util/List;", "getPoints", "()Ljava/util/List;", "Lcom/expedia/android/maps/routes/RoutesConfigurationChangeHandler;", "configProvider", "Lcom/expedia/android/maps/routes/RoutesConfigurationChangeHandler;", "Lcom/expedia/android/maps/api/RouteConfiguration;", "configuration", "Lcom/expedia/android/maps/api/RouteConfiguration;", "getConfiguration$com_expedia_android_maps", "()Lcom/expedia/android/maps/api/RouteConfiguration;", "setConfiguration$com_expedia_android_maps", "(Lcom/expedia/android/maps/api/RouteConfiguration;)V", "getConfiguration$com_expedia_android_maps$annotations", "()V", "value", "isDarkModeEnabled", "Z", "isDarkModeEnabled$com_expedia_android_maps", "()Z", "setDarkModeEnabled$com_expedia_android_maps", "getCurrentQualifiers", "currentQualifiers", "Companion", "LineStyle", "LineType", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class Route extends MapIdentifiable {

    @NotNull
    public static final String GENERATED_ROUTE_LABEL = "generated";

    @NotNull
    private final Set<String> _qualifiers;

    @NotNull
    private final MapIdentifiable.Status _status;
    private RoutesConfigurationChangeHandler configProvider;
    public RouteConfiguration configuration;

    @NotNull
    private final String id;
    private boolean isDarkModeEnabled;

    @NotNull
    private final List<EGLatLng> points;
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<Route> CREATOR = new Creator();

    /* compiled from: Route.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<Route> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Route createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            MapIdentifiable.Status status = (MapIdentifiable.Status) parcel.readValue(Route.class.getClassLoader());
            int i14 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                linkedHashSet.add(parcel.readString());
            }
            int i16 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i16);
            for (int i17 = 0; i17 != i16; i17++) {
                arrayList.add(EGLatLng.CREATOR.createFromParcel(parcel));
            }
            return new Route(string, status, linkedHashSet, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Route[] newArray(int i14) {
            return new Route[i14];
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Route.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/api/Route$LineStyle;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "DASH", "DOT", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LineStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LineStyle[] $VALUES;
        public static final LineStyle NORMAL = new LineStyle("NORMAL", 0);
        public static final LineStyle DASH = new LineStyle("DASH", 1);
        public static final LineStyle DOT = new LineStyle("DOT", 2);

        private static final /* synthetic */ LineStyle[] $values() {
            return new LineStyle[]{NORMAL, DASH, DOT};
        }

        static {
            LineStyle[] lineStyleArr$values = $values();
            $VALUES = lineStyleArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(lineStyleArr$values);
        }

        private LineStyle(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<LineStyle> getEntries() {
            return $ENTRIES;
        }

        public static LineStyle valueOf(String str) {
            return (LineStyle) Enum.valueOf(LineStyle.class, str);
        }

        public static LineStyle[] values() {
            return (LineStyle[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Route.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/api/Route$LineType;", "", "<init>", "(Ljava/lang/String;I)V", "STRAIGHT", "GEODESIC", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LineType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LineType[] $VALUES;
        public static final LineType STRAIGHT = new LineType("STRAIGHT", 0);
        public static final LineType GEODESIC = new LineType("GEODESIC", 1);

        private static final /* synthetic */ LineType[] $values() {
            return new LineType[]{STRAIGHT, GEODESIC};
        }

        static {
            LineType[] lineTypeArr$values = $values();
            $VALUES = lineTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(lineTypeArr$values);
        }

        private LineType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<LineType> getEntries() {
            return $ENTRIES;
        }

        public static LineType valueOf(String str) {
            return (LineType) Enum.valueOf(LineType.class, str);
        }

        public static LineType[] values() {
            return (LineType[]) $VALUES.clone();
        }
    }

    public /* synthetic */ Route(String str, MapIdentifiable.Status status, Set set, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UUID.randomUUID().toString() : str, (i14 & 2) != 0 ? MapIdentifiable.Status.Unknown.INSTANCE : status, (i14 & 4) != 0 ? C41081x.m123629e() : set, list);
    }

    private final Set<String> getCurrentQualifiers() {
        Set setM123626b = C41080w.m123626b();
        if (getIsHighlighted()) {
            setM123626b.add(MapIdentifiable.HIGHLIGHTED_LABEL);
        }
        if (this.isDarkModeEnabled) {
            setM123626b.add(MapIdentifiable.DARK_MODE_LABEL);
        }
        setM123626b.addAll(CollectionsKt.m123328e1(getQualifiers()));
        setM123626b.add(getStatus().getLabel());
        return C41080w.m123625a(setM123626b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(Route.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.expedia.android.maps.api.Route");
        Route route = (Route) other;
        return Intrinsics.m123810e(getId(), route.getId()) && Intrinsics.m123810e(this.points, route.points);
    }

    @Override // com.expedia.android.maps.api.MapIdentifiable
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final List<EGLatLng> getPoints() {
        return this.points;
    }

    @NotNull
    public final Set<String> get_qualifiers() {
        return this._qualifiers;
    }

    @NotNull
    public final MapIdentifiable.Status get_status() {
        return this._status;
    }

    public int hashCode() {
        return Objects.hash(getId(), this.points);
    }

    /* renamed from: isDarkModeEnabled$com_expedia_android_maps, reason: from getter */
    public final boolean getIsDarkModeEnabled() {
        return this.isDarkModeEnabled;
    }

    @Override // com.expedia.android.maps.api.MapIdentifiable
    /* renamed from: mapIdentifiableConfigurationSourceChanged$com_expedia_android_maps */
    public void mo37474x83a824bf(@NotNull MapIdentifiable.MapIdentifiableConfigurationChangeHandler identifiableConfigProvider) {
        Intrinsics.checkNotNullParameter(identifiableConfigProvider, "identifiableConfigProvider");
        this.configProvider = (RoutesConfigurationChangeHandler) identifiableConfigProvider;
        MapIdentifiable.updateConfiguration$com_expedia_android_maps$default(this, false, 1, null);
    }

    public void setConfiguration$com_expedia_android_maps(@NotNull RouteConfiguration routeConfiguration) {
        Intrinsics.checkNotNullParameter(routeConfiguration, "<set-?>");
        this.configuration = routeConfiguration;
    }

    public final void setDarkModeEnabled$com_expedia_android_maps(boolean z14) {
        if (z14 != this.isDarkModeEnabled) {
            this.isDarkModeEnabled = z14;
            MapIdentifiable.updateConfiguration$com_expedia_android_maps$default(this, false, 1, null);
        }
    }

    @Override // com.expedia.android.maps.api.MapIdentifiable
    public void updateConfiguration$com_expedia_android_maps(boolean forceUpdate) {
        RoutesConfigurationChangeHandler routesConfigurationChangeHandler = null;
        RouteConfiguration configuration$com_expedia_android_maps = this.configuration != null ? getConfiguration$com_expedia_android_maps() : null;
        Set<String> currentQualifiers = getCurrentQualifiers();
        RoutesConfigurationChangeHandler routesConfigurationChangeHandler2 = this.configProvider;
        if (routesConfigurationChangeHandler2 == null) {
            Intrinsics.m123828w("configProvider");
            routesConfigurationChangeHandler2 = null;
        }
        setConfiguration$com_expedia_android_maps(new RouteConfiguration(currentQualifiers, routesConfigurationChangeHandler2.getEgMapRoutesConfiguration()));
        if (Intrinsics.m123810e(configuration$com_expedia_android_maps != null ? configuration$com_expedia_android_maps.getPolylineConfiguration() : null, getConfiguration$com_expedia_android_maps().getPolylineConfiguration())) {
            return;
        }
        RoutesConfigurationChangeHandler routesConfigurationChangeHandler3 = this.configProvider;
        if (routesConfigurationChangeHandler3 == null) {
            Intrinsics.m123828w("configProvider");
        } else {
            routesConfigurationChangeHandler = routesConfigurationChangeHandler3;
        }
        routesConfigurationChangeHandler.onMapIdentifiableConfigurationChange(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeValue(this._status);
        Set<String> set = this._qualifiers;
        dest.writeInt(set.size());
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next());
        }
        List<EGLatLng> list = this.points;
        dest.writeInt(list.size());
        Iterator<EGLatLng> it4 = list.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, flags);
        }
    }

    @Override // com.expedia.android.maps.api.MapIdentifiable
    @NotNull
    public RouteConfiguration getConfiguration$com_expedia_android_maps() {
        RouteConfiguration routeConfiguration = this.configuration;
        if (routeConfiguration != null) {
            return routeConfiguration;
        }
        Intrinsics.m123828w("configuration");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Route(@NotNull String id4, @NotNull MapIdentifiable.Status _status, @NotNull Set<String> _qualifiers, @NotNull List<EGLatLng> points) {
        super(id4, _status, _qualifiers);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(_status, "_status");
        Intrinsics.checkNotNullParameter(_qualifiers, "_qualifiers");
        Intrinsics.checkNotNullParameter(points, "points");
        this.id = id4;
        this._status = _status;
        this._qualifiers = _qualifiers;
        this.points = points;
    }

    public static /* synthetic */ void getConfiguration$com_expedia_android_maps$annotations() {
    }
}
