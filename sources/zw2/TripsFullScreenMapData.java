package zw2;

import bd0.TripUIFullScreenMap;
import bd0.TripsFullScreenMapSheet;
import bd0.TripsOpenMapFloatingActionButton;
import bd0.TripsUICloseMapFloatingActionButton;
import bd0.TripsUIStaticMapAction;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullScreenMapGroup.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0014\u0012B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001fR\u0019\u0010#\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001f¨\u0006$"}, m122960d2 = {"Lzw2/x;", "", "Lzw2/x$b;", "content", "Lke/l;", "analytics", "<init>", "(Lzw2/x$b;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzw2/x$b;", "b", "()Lzw2/x$b;", "Lke/l;", "getAnalytics", "()Lke/l;", "Lke/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/n0;", "egdsBasicMap", "", "Lbd0/l$a;", "()Ljava/util/List;", "cards", "Lbd0/l$c;", "d", "enrichedCards", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zw2.x, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsFullScreenMapData {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final MapContent content;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* compiled from: TripsFullScreenMapGroup.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lzw2/x$a;", "", "<init>", "()V", "Lbd0/o0;", "action", "Lzw2/x;", "b", "(Lbd0/o0;)Lzw2/x;", "Lbd0/a0;", "floatingButton", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbd0/a0;)Lzw2/x;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.x$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: a */
        public final TripsFullScreenMapData m279154a(@NotNull TripsOpenMapFloatingActionButton floatingButton) {
            Intrinsics.checkNotNullParameter(floatingButton, "floatingButton");
            TripsFullScreenMapSheet tripsFullScreenMapSheet = floatingButton.getSheet().getTripsFullScreenMapSheet();
            return new TripsFullScreenMapData(new MapContent(tripsFullScreenMapSheet.getCloseButton().getTripsUICloseMapFloatingActionButton(), tripsFullScreenMapSheet.getMap().getTripUIFullScreenMap()), null, 2, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: b */
        public final TripsFullScreenMapData m279155b(TripsUIStaticMapAction action) {
            if (action != null) {
                return new TripsFullScreenMapData(new MapContent(action.getContent().getCloseButton().getTripsUICloseMapFloatingActionButton(), action.getContent().getMap().getTripUIFullScreenMap()), action.getAnalytics().getClientSideAnalytics());
            }
            return new TripsFullScreenMapData(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Companion() {
        }
    }

    /* compiled from: TripsFullScreenMapGroup.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzw2/x$b;", "", "Lbd0/f0;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lbd0/l;", "fullScreenMap", "<init>", "(Lbd0/f0;Lbd0/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbd0/f0;", "()Lbd0/f0;", "b", "Lbd0/l;", "()Lbd0/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.x$b, reason: from toString */
    public static final /* data */ class MapContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICloseMapFloatingActionButton closeButton;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripUIFullScreenMap fullScreenMap;

        public MapContent(@NotNull TripsUICloseMapFloatingActionButton closeButton, @NotNull TripUIFullScreenMap fullScreenMap) {
            Intrinsics.checkNotNullParameter(closeButton, "closeButton");
            Intrinsics.checkNotNullParameter(fullScreenMap, "fullScreenMap");
            this.closeButton = closeButton;
            this.fullScreenMap = fullScreenMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICloseMapFloatingActionButton getCloseButton() {
            return this.closeButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TripUIFullScreenMap getFullScreenMap() {
            return this.fullScreenMap;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapContent)) {
                return false;
            }
            MapContent mapContent = (MapContent) other;
            return Intrinsics.m123810e(this.closeButton, mapContent.closeButton) && Intrinsics.m123810e(this.fullScreenMap, mapContent.fullScreenMap);
        }

        public int hashCode() {
            return (this.closeButton.hashCode() * 31) + this.fullScreenMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapContent(closeButton=" + this.closeButton + ", fullScreenMap=" + this.fullScreenMap + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripsFullScreenMapData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final List<TripUIFullScreenMap.Card> m279150a() {
        MapContent mapContent = this.content;
        if (mapContent != null) {
            return mapContent.getFullScreenMap().m27804a();
        }
        return null;
    }

    /* renamed from: b, reason: from getter */
    public final MapContent getContent() {
        return this.content;
    }

    /* renamed from: c */
    public final EgdsBasicMap m279152c() {
        MapContent mapContent = this.content;
        if (mapContent != null) {
            return mapContent.getFullScreenMap().getMap().getEgdsBasicMap();
        }
        return null;
    }

    /* renamed from: d */
    public final List<TripUIFullScreenMap.EnrichedCard> m279153d() {
        MapContent mapContent = this.content;
        if (mapContent != null) {
            return mapContent.getFullScreenMap().m27806c();
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFullScreenMapData)) {
            return false;
        }
        TripsFullScreenMapData tripsFullScreenMapData = (TripsFullScreenMapData) other;
        return Intrinsics.m123810e(this.content, tripsFullScreenMapData.content) && Intrinsics.m123810e(this.analytics, tripsFullScreenMapData.analytics);
    }

    public int hashCode() {
        MapContent mapContent = this.content;
        int iHashCode = (mapContent == null ? 0 : mapContent.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsFullScreenMapData(content=" + this.content + ", analytics=" + this.analytics + ")";
    }

    public TripsFullScreenMapData(MapContent mapContent, ClientSideAnalytics clientSideAnalytics) {
        this.content = mapContent;
        this.analytics = clientSideAnalytics;
    }

    public /* synthetic */ TripsFullScreenMapData(MapContent mapContent, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : mapContent, (i14 & 2) != 0 ? null : clientSideAnalytics);
    }
}
