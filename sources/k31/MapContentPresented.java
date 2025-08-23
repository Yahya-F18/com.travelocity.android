package k31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapContentPresented.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002MNBm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006O"}, m122960d2 = {"Lk31/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Lk31/d;", "event", "Lk31/f;", "identifiers", "Lk31/e;", "experience", "Lk31/k;", ReqResponseLog.KEY_REQUEST, "Lk31/h;", "mapObj", "Lk31/b;", "destination", "Lk31/i;", "mapProductDetail", "", "Lk31/c;", "destinationList", "Lk31/a;", "additionalContext", "<init>", "(Lk31/d;Lk31/f;Lk31/e;Lk31/k;Lk31/h;Lk31/b;Lk31/i;[Lk31/c;Lk31/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lk31/d;", "getEvent", "()Lk31/d;", "setEvent", "(Lk31/d;)V", "e", "Lk31/f;", "getIdentifiers", "()Lk31/f;", "setIdentifiers", "(Lk31/f;)V", PhoneLaunchActivity.TAG, "Lk31/e;", "getExperience", "()Lk31/e;", "setExperience", "(Lk31/e;)V", "g", "Lk31/h;", "getMapObj", "()Lk31/h;", "setMapObj", "(Lk31/h;)V", "h", "Lk31/b;", "getDestination", "()Lk31/b;", "setDestination", "(Lk31/b;)V", "i", "Lk31/i;", "getMapProductDetail", "()Lk31/i;", "setMapProductDetail", "(Lk31/i;)V", "j", "[Lk31/c;", "getDestinationList", "()[Lk31/c;", "setDestinationList", "([Lk31/c;)V", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k31.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class MapContentPresented implements Event {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: l */
    public static final int f149510l = 8;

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
    public MapObj mapObj;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination")
    public Destination destination;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("map_product_detail")
    public MapProductDetail mapProductDetail;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination_list")
    public C38651c[] destinationList;

    /* compiled from: MapContentPresented.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lk31/g$a;", "", "Lk31/d;", "event", "Lk31/f;", "identifiers", "Lk31/e;", "experience", "<init>", "(Lk31/d;Lk31/f;Lk31/e;)V", "Lk31/h;", "mapObj", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lk31/h;)Lk31/g$a;", "Lk31/b;", "destination", "b", "(Lk31/b;)Lk31/g$a;", "Lk31/i;", "mapProductDetail", "d", "(Lk31/i;)Lk31/g$a;", "Lk31/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lk31/g;", "Lk31/d;", "Lk31/f;", "Lk31/e;", "Lk31/h;", "e", "Lk31/b;", PhoneLaunchActivity.TAG, "Lk31/i;", "", "Lk31/c;", "g", "[Lk31/c;", "destinationList", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k31.g$a */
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
        public MapObj mapObj;

        /* renamed from: e, reason: from kotlin metadata */
        public Destination destination;

        /* renamed from: f, reason: from kotlin metadata */
        public MapProductDetail mapProductDetail;

        /* renamed from: g, reason: from kotlin metadata */
        public C38651c[] destinationList;

        public a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.identifiers = identifiers;
            this.experience = experience;
        }

        @NotNull
        /* renamed from: a */
        public final MapContentPresented m115577a() {
            return new MapContentPresented(this.event, this.identifiers, this.experience, null, this.mapObj, this.destination, this.mapProductDetail, this.destinationList, null);
        }

        @NotNull
        /* renamed from: b */
        public final a m115578b(Destination destination) {
            this.destination = destination;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m115579c(MapObj mapObj) {
            this.mapObj = mapObj;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m115580d(MapProductDetail mapProductDetail) {
            this.mapProductDetail = mapProductDetail;
            return this;
        }
    }

    /* compiled from: MapContentPresented.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lk31/g$b;", "", "<init>", "()V", "Lk31/d;", "event", "Lk31/f;", "identifiers", "Lk31/e;", "experience", "Lk31/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk31/d;Lk31/f;Lk31/e;)Lk31/g$a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k31.g$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m115581a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, identifiers, experience);
        }

        public Companion() {
        }
    }

    public MapContentPresented(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C38659k c38659k, MapObj mapObj, Destination destination, MapProductDetail mapProductDetail, C38651c[] c38651cArr, C38649a c38649a) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.mapObj = mapObj;
        this.destination = destination;
        this.mapProductDetail = mapProductDetail;
        this.destinationList = c38651cArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapContentPresented)) {
            return false;
        }
        MapContentPresented mapContentPresented = (MapContentPresented) other;
        return Intrinsics.m123810e(this.event, mapContentPresented.event) && Intrinsics.m123810e(this.identifiers, mapContentPresented.identifiers) && Intrinsics.m123810e(this.experience, mapContentPresented.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.mapObj, mapContentPresented.mapObj) && Intrinsics.m123810e(this.destination, mapContentPresented.destination) && Intrinsics.m123810e(this.mapProductDetail, mapContentPresented.mapProductDetail) && Intrinsics.m123810e(this.destinationList, mapContentPresented.destinationList) && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 961;
        MapObj mapObj = this.mapObj;
        int iHashCode2 = (iHashCode + (mapObj == null ? 0 : mapObj.hashCode())) * 31;
        Destination destination = this.destination;
        int iHashCode3 = (iHashCode2 + (destination == null ? 0 : destination.hashCode())) * 31;
        MapProductDetail mapProductDetail = this.mapProductDetail;
        int iHashCode4 = (iHashCode3 + (mapProductDetail == null ? 0 : mapProductDetail.hashCode())) * 31;
        C38651c[] c38651cArr = this.destinationList;
        return (iHashCode4 + (c38651cArr != null ? Arrays.hashCode(c38651cArr) : 0)) * 31;
    }

    @NotNull
    public String toString() {
        return "MapContentPresented(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", request=" + ((Object) null) + ", mapObj=" + this.mapObj + ", destination=" + this.destination + ", mapProductDetail=" + this.mapProductDetail + ", destinationList=" + Arrays.toString(this.destinationList) + ", additionalContext=" + ((Object) null) + ")";
    }
}
