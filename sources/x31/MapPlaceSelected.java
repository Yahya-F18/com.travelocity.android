package x31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapPlaceSelected.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000223B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00064"}, m122960d2 = {"Lx31/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Lx31/a;", "event", "Lx31/d;", "identifiers", "Lx31/b;", "experience", "Lx31/h;", ReqResponseLog.KEY_REQUEST, "Lx31/e;", "mapObj", "<init>", "(Lx31/a;Lx31/d;Lx31/b;Lx31/h;Lx31/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx31/a;", "getEvent", "()Lx31/a;", "setEvent", "(Lx31/a;)V", "e", "Lx31/d;", "getIdentifiers", "()Lx31/d;", "setIdentifiers", "(Lx31/d;)V", PhoneLaunchActivity.TAG, "Lx31/b;", "getExperience", "()Lx31/b;", "setExperience", "(Lx31/b;)V", "g", "Lx31/e;", "getMapObj", "()Lx31/e;", "setMapObj", "(Lx31/e;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x31.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapPlaceSelected implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f337088i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("identifiers")
    @NotNull
    public Identifiers identifiers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_obj")
    @NotNull
    public MapObj mapObj;

    /* compiled from: MapPlaceSelected.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx31/f$a;", "", "Lx31/a;", "event", "Lx31/d;", "identifiers", "Lx31/b;", "experience", "Lx31/e;", "mapObj", "<init>", "(Lx31/a;Lx31/d;Lx31/b;Lx31/e;)V", "Lx31/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx31/f;", "Lx31/a;", "b", "Lx31/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx31/b;", "d", "Lx31/e;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x31.f$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Identifiers identifiers;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public MapObj mapObj;

        public a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull MapObj mapObj) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(mapObj, "mapObj");
            this.event = event;
            this.identifiers = identifiers;
            this.experience = experience;
            this.mapObj = mapObj;
        }

        @NotNull
        /* renamed from: a */
        public final MapPlaceSelected m258214a() {
            return new MapPlaceSelected(this.event, this.identifiers, this.experience, null, this.mapObj);
        }
    }

    /* compiled from: MapPlaceSelected.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lx31/f$b;", "", "<init>", "()V", "Lx31/a;", "event", "Lx31/d;", "identifiers", "Lx31/b;", "experience", "Lx31/e;", "mapObj", "Lx31/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx31/a;Lx31/d;Lx31/b;Lx31/e;)Lx31/f$a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x31.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m258215a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull MapObj mapObj) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(mapObj, "mapObj");
            return new a(event, identifiers, experience, mapObj);
        }

        public Companion() {
        }
    }

    public MapPlaceSelected(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C81542h c81542h, @NotNull MapObj mapObj) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(mapObj, "mapObj");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.mapObj = mapObj;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapPlaceSelected)) {
            return false;
        }
        MapPlaceSelected mapPlaceSelected = (MapPlaceSelected) other;
        return Intrinsics.m123810e(this.event, mapPlaceSelected.event) && Intrinsics.m123810e(this.identifiers, mapPlaceSelected.identifiers) && Intrinsics.m123810e(this.experience, mapPlaceSelected.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.mapObj, mapPlaceSelected.mapObj);
    }

    public int hashCode() {
        return (((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 961) + this.mapObj.hashCode();
    }

    @NotNull
    public String toString() {
        return "MapPlaceSelected(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", request=" + ((Object) null) + ", mapObj=" + this.mapObj + ")";
    }
}
