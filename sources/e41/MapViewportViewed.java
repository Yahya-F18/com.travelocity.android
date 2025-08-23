package e41;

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

/* compiled from: MapViewportViewed.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000223B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00064"}, m122960d2 = {"Le41/e;", "Lcom/eg/clickstream/schema_v5/Event;", "Le41/a;", "event", "Le41/c;", "identifiers", "Le41/b;", "experience", "Le41/g;", ReqResponseLog.KEY_REQUEST, "Le41/d;", "mapObj", "<init>", "(Le41/a;Le41/c;Le41/b;Le41/g;Le41/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le41/a;", "getEvent", "()Le41/a;", "setEvent", "(Le41/a;)V", "e", "Le41/c;", "getIdentifiers", "()Le41/c;", "setIdentifiers", "(Le41/c;)V", PhoneLaunchActivity.TAG, "Le41/b;", "getExperience", "()Le41/b;", "setExperience", "(Le41/b;)V", "g", "Le41/d;", "getMapObj", "()Le41/d;", "setMapObj", "(Le41/d;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e41.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapViewportViewed implements Event {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f84115i = 8;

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

    /* compiled from: MapViewportViewed.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le41/e$a;", "", "Le41/a;", "event", "Le41/c;", "identifiers", "Le41/b;", "experience", "Le41/d;", "mapObj", "<init>", "(Le41/a;Le41/c;Le41/b;Le41/d;)V", "Le41/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le41/e;", "Le41/a;", "b", "Le41/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le41/b;", "d", "Le41/d;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e41.e$a */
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
        public final MapViewportViewed m70411a() {
            return new MapViewportViewed(this.event, this.identifiers, this.experience, null, this.mapObj);
        }
    }

    /* compiled from: MapViewportViewed.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Le41/e$b;", "", "<init>", "()V", "Le41/a;", "event", "Le41/c;", "identifiers", "Le41/b;", "experience", "Le41/d;", "mapObj", "Le41/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le41/a;Le41/c;Le41/b;Le41/d;)Le41/e$a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e41.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m70412a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull MapObj mapObj) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(mapObj, "mapObj");
            return new a(event, identifiers, experience, mapObj);
        }

        public Companion() {
        }
    }

    public MapViewportViewed(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C23941g c23941g, @NotNull MapObj mapObj) {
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
        if (!(other instanceof MapViewportViewed)) {
            return false;
        }
        MapViewportViewed mapViewportViewed = (MapViewportViewed) other;
        return Intrinsics.m123810e(this.event, mapViewportViewed.event) && Intrinsics.m123810e(this.identifiers, mapViewportViewed.identifiers) && Intrinsics.m123810e(this.experience, mapViewportViewed.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.mapObj, mapViewportViewed.mapObj);
    }

    public int hashCode() {
        return (((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 961) + this.mapObj.hashCode();
    }

    @NotNull
    public String toString() {
        return "MapViewportViewed(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", request=" + ((Object) null) + ", mapObj=" + this.mapObj + ")";
    }
}
