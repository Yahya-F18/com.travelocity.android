package yq1;

import a41.EnumC0229f;
import a41.MapProductSelected;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapCameraMoveEndedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.EGMapLifecycleEventListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.p063eg.clickstream.serde.Key;
import e41.EnumC23940f;
import e41.MapViewportViewed;
import i31.ContentCardListItem;
import i31.EnumC33566f;
import i31.MapCardPresented;
import ir1.EnumC35430a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k31.Destination;
import k31.EnumC38658j;
import k31.Event;
import k31.Experience;
import k31.Identifiers;
import k31.MapContentPresented;
import k31.MapObj;
import k31.MapProductDetail;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41404j;
import md0.xx1;
import n31.EnumC53656f;
import n31.MapHidden;
import o31.EnumC56886f;
import o31.MapInitiated;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import x31.EnumC81537c;
import x31.EnumC81541g;
import x31.MapPlaceSelected;
import y31.EnumC84758g;
import y31.MapPresented;
import yq1.C85917e;

/* compiled from: DynamicMapEvents.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000b\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0010\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aK\u0010\u001a\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b0\u0015H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010%\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a3\u0010)\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'H\u0000¢\u0006\u0004\b)\u0010*\u001a#\u0010+\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010-\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\b-\u0010.\u001a\u001d\u00101\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Ltz2/v;", "Lyq1/b;", Key.METADATA, "", "cardId", "", "isPlace", "missingElements", "", "h", "(Ltz2/v;Lyq1/b;Ljava/lang/String;ZLjava/lang/String;)V", "j", "(Ltz2/v;Lyq1/b;)V", "mapProvider", "mapSelectionId", "mapSelectionType", "k", "(Ltz2/v;Lyq1/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "eventMetadata", "tracking", "Lkotlin/Function1;", "Lcom/expedia/android/maps/api/EGCameraState;", "initializedMapBounds", "Lk31/g;", "onMapContentChange", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lyq1/b;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "mapId", "Lcom/expedia/android/maps/api/Bounds;", "bounds", "m", "(Ltz2/v;Lyq1/b;Ljava/lang/String;Lcom/expedia/android/maps/api/Bounds;)V", "Lyq1/l0;", "movementType", "", "zoomLevel", "o", "(Ltz2/v;Lyq1/b;Lcom/expedia/android/maps/api/Bounds;Lyq1/l0;F)V", "", "qualifiers", "l", "(Ltz2/v;Lyq1/b;Ljava/lang/String;Ljava/util/List;)V", "n", "(Ltz2/v;Lyq1/b;Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "(Lcom/expedia/android/maps/api/Bounds;)Ljava/lang/String;", "", "num", "g", "(Ljava/lang/Double;)Ljava/lang/Double;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yq1.e */
/* loaded from: classes18.dex */
public final class C85917e {

    /* compiled from: DynamicMapEvents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yq1.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f354312a;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206408l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206403g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xx1.f206404h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xx1.f206405i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[xx1.f206406j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[xx1.f206407k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[xx1.f206409m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[xx1.f206410n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f354312a = iArr;
        }
    }

    /* compiled from: DynamicMapEvents.kt */
    @Metadata(m122959d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JG\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"yq1/e$b", "Lcom/expedia/android/maps/api/EGMapLifecycleEventListener;", "", "Lcom/expedia/android/maps/api/MapFeature;", "visibleFeatures", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "visibleClusters", "Lcom/expedia/android/maps/api/Bounds;", "visibleBounds", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "visibleZoom", "Lcom/expedia/android/maps/api/EGLatLng;", "visibleCenter", "", "onMapContentPresented", "(Ljava/util/List;Ljava/util/List;Lcom/expedia/android/maps/api/Bounds;FLcom/expedia/android/maps/api/EGLatLng;)V", "Lcom/expedia/android/maps/api/EGCameraState;", "cameraState", "onMapLoaded", "(Lcom/expedia/android/maps/api/EGCameraState;)V", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yq1.e$b */
    public static final class b implements EGMapLifecycleEventListener {

        /* renamed from: a */
        public final /* synthetic */ EGMapConfiguration f354313a;

        /* renamed from: b */
        public final /* synthetic */ Function1<MapContentPresented, Unit> f354314b;

        /* renamed from: c */
        public final /* synthetic */ DynamicMapEventMetadata f354315c;

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<Bounds> f354316d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EGCameraState, Unit> f354317e;

        /* compiled from: DynamicMapEvents.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yq1.e$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f354318a;

            static {
                int[] iArr = new int[xx1.values().length];
                try {
                    iArr[xx1.f206408l.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[xx1.f206403g.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[xx1.f206404h.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[xx1.f206405i.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[xx1.f206406j.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[xx1.f206407k.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[xx1.f206409m.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[xx1.f206410n.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f354318a = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(EGMapConfiguration eGMapConfiguration, Function1<? super MapContentPresented, Unit> function1, DynamicMapEventMetadata dynamicMapEventMetadata, Ref.ObjectRef<Bounds> objectRef, Function1<? super EGCameraState, Unit> function12) {
            this.f354313a = eGMapConfiguration;
            this.f354314b = function1;
            this.f354315c = dynamicMapEventMetadata;
            this.f354316d = objectRef;
            this.f354317e = function12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: e */
        public static final int m269765e(List<MapFeature> list, List<EGMapCluster> list2, Function1<? super MapFeature, Boolean> function1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (function1.invoke(obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            Iterator<T> it = list2.iterator();
            int size2 = 0;
            while (it.hasNext()) {
                List<MapFeature> mapFeatures = ((EGMapCluster) it.next()).getMapFeatures();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : mapFeatures) {
                    if (function1.invoke(obj2).booleanValue()) {
                        arrayList2.add(obj2);
                    }
                }
                size2 += arrayList2.size();
            }
            return size + size2;
        }

        /* renamed from: f */
        public static final boolean m269766f(MapFeature it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getType() == MapFeature.Type.PROPERTY && Intrinsics.m123810e(it.getStatus(), MapIdentifiable.Status.Available.INSTANCE);
        }

        /* renamed from: g */
        public static final boolean m269767g(MapFeature it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getType() == MapFeature.Type.PROPERTY && Intrinsics.m123810e(it.getStatus(), MapIdentifiable.Status.Unavailable.INSTANCE);
        }

        /* renamed from: h */
        public static final boolean m269768h(MapFeature it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getType() == MapFeature.Type.PROPERTY && it.getQualifiers().contains(EnumC35430a.f135341H.getValue());
        }

        /* renamed from: i */
        public static final boolean m269769i(MapFeature it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getQualifiers().contains("pinned");
        }

        @Override // com.expedia.android.maps.api.EGMapLifecycleEventListener
        public void onMapContentPresented(List<MapFeature> visibleFeatures, List<EGMapCluster> visibleClusters, Bounds visibleBounds, float visibleZoom, EGLatLng visibleCenter) {
            EnumC38658j enumC38658j;
            EnumC38658j enumC38658j2;
            Intrinsics.checkNotNullParameter(visibleFeatures, "visibleFeatures");
            Intrinsics.checkNotNullParameter(visibleClusters, "visibleClusters");
            Intrinsics.checkNotNullParameter(visibleBounds, "visibleBounds");
            Intrinsics.checkNotNullParameter(visibleCenter, "visibleCenter");
            EGMapLifecycleEventListener mapLifecycleEventListener = this.f354313a.getMapLifecycleEventListener();
            if (mapLifecycleEventListener != null) {
                mapLifecycleEventListener.onMapContentPresented(visibleFeatures, visibleClusters, visibleBounds, visibleZoom, visibleCenter);
            }
            Function1<MapContentPresented, Unit> function1 = this.f354314b;
            MapContentPresented.Companion companion = MapContentPresented.INSTANCE;
            Event event = new Event(null, null, null, null, this.f354315c.getActionLocation(), null, null, null, 239, null);
            String pageName = this.f354315c.getPageName();
            xx1 pageProductLine = this.f354315c.getPageProductLine();
            switch (pageProductLine == null ? -1 : a.f354318a[pageProductLine.ordinal()]) {
                case 1:
                    enumC38658j = EnumC38658j.f149543d;
                    enumC38658j2 = enumC38658j;
                    break;
                case 2:
                    enumC38658j = EnumC38658j.f149547h;
                    enumC38658j2 = enumC38658j;
                    break;
                case 3:
                    enumC38658j = EnumC38658j.f149545f;
                    enumC38658j2 = enumC38658j;
                    break;
                case 4:
                    enumC38658j = EnumC38658j.f149546g;
                    enumC38658j2 = enumC38658j;
                    break;
                case 5:
                    enumC38658j = EnumC38658j.f149544e;
                    enumC38658j2 = enumC38658j;
                    break;
                case 6:
                    enumC38658j = EnumC38658j.f149548i;
                    enumC38658j2 = enumC38658j;
                    break;
                case 7:
                    enumC38658j = EnumC38658j.f149549j;
                    enumC38658j2 = enumC38658j;
                    break;
                case 8:
                    enumC38658j = EnumC38658j.f149551l;
                    enumC38658j2 = enumC38658j;
                    break;
                default:
                    enumC38658j2 = null;
                    break;
            }
            MapContentPresented.a aVarM115579c = companion.m115581a(event, Identifiers.INSTANCE.m115576a().m115575a(), new Experience(pageName, null, enumC38658j2, null, null, 26, null)).m115579c(new MapObj(null, RewardsTrackingProviderFactoryKt.USER, C85917e.m269751f(visibleBounds), Double.valueOf(visibleCenter.getLatitude()), Double.valueOf(visibleCenter.getLongitude()), Float.valueOf(visibleZoom), null, 65, null));
            Function0<String> function0M269744e = this.f354315c.m269744e();
            MapContentPresented.a aVarM115578b = aVarM115579c.m115578b(new Destination(null, null, null, null, function0M269744e != null ? function0M269744e.invoke() : null, null, 47, null));
            int iM269765e = m269765e(visibleFeatures, visibleClusters, new Function1() { // from class: yq1.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C85917e.b.m269766f((MapFeature) obj));
                }
            });
            int iM269765e2 = m269765e(visibleFeatures, visibleClusters, new Function1() { // from class: yq1.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C85917e.b.m269767g((MapFeature) obj));
                }
            });
            int iM269765e3 = m269765e(visibleFeatures, visibleClusters, new Function1() { // from class: yq1.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C85917e.b.m269768h((MapFeature) obj));
                }
            });
            int iM269765e4 = m269765e(visibleFeatures, visibleClusters, new Function1() { // from class: yq1.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C85917e.b.m269769i((MapFeature) obj));
                }
            });
            ArrayList arrayList = new ArrayList();
            for (Object obj : visibleClusters) {
                if (((EGMapCluster) obj).getType() == MapFeature.Type.PROPERTY) {
                    arrayList.add(obj);
                }
            }
            function1.invoke(aVarM115578b.m115580d(new MapProductDetail(null, null, Integer.valueOf(arrayList.size()), Integer.valueOf(iM269765e), Integer.valueOf(iM269765e2), Integer.valueOf(iM269765e3), Integer.valueOf(iM269765e4), 3, null)).m115577a());
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, com.expedia.android.maps.api.Bounds] */
        @Override // com.expedia.android.maps.api.EGMapLifecycleEventListener
        public void onMapLoaded(EGCameraState cameraState) {
            Intrinsics.checkNotNullParameter(cameraState, "cameraState");
            EGMapLifecycleEventListener mapLifecycleEventListener = this.f354313a.getMapLifecycleEventListener();
            if (mapLifecycleEventListener != null) {
                mapLifecycleEventListener.onMapLoaded(cameraState);
            }
            this.f354316d.f160328d = cameraState.getBounds().getBounds();
            this.f354317e.invoke(cameraState);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final EGMapConfiguration m269748c(@NotNull final EGMapConfiguration eGMapConfiguration, @NotNull final DynamicMapEventMetadata eventMetadata, @NotNull final InterfaceC74590v tracking, @NotNull Function1<? super EGCameraState, Unit> initializedMapBounds, @NotNull Function1<? super MapContentPresented, Unit> onMapContentChange) {
        Intrinsics.checkNotNullParameter(eGMapConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(eventMetadata, "eventMetadata");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(initializedMapBounds, "initializedMapBounds");
        Intrinsics.checkNotNullParameter(onMapContentChange, "onMapContentChange");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return eGMapConfiguration.copy(((-269189137) & 1) != 0 ? eGMapConfiguration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? eGMapConfiguration._mapProvider : null, ((-269189137) & 4) != 0 ? eGMapConfiguration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? eGMapConfiguration.centerCamera : false, ((-269189137) & 16) != 0 ? eGMapConfiguration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? eGMapConfiguration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? eGMapConfiguration.cameraPadding : 0, ((-269189137) & 128) != 0 ? eGMapConfiguration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? eGMapConfiguration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? eGMapConfiguration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? eGMapConfiguration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? eGMapConfiguration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? eGMapConfiguration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? eGMapConfiguration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGMapConfiguration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? eGMapConfiguration.markerFactory : null, ((-269189137) & 65536) != 0 ? eGMapConfiguration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? eGMapConfiguration.popupFactory : null, ((-269189137) & 262144) != 0 ? eGMapConfiguration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? eGMapConfiguration.mapFeatureClickedListener : new EGMapFeatureClickedListener() { // from class: yq1.c
            @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
            public final void onMapFeatureClick(MapFeature mapFeature) {
                C85917e.m269749d(tracking, eventMetadata, eGMapConfiguration, mapFeature);
            }
        }, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? eGMapConfiguration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? eGMapConfiguration.mapClickListener : null, ((-269189137) & 4194304) != 0 ? eGMapConfiguration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? eGMapConfiguration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? eGMapConfiguration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? eGMapConfiguration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? eGMapConfiguration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? eGMapConfiguration.cameraMoveEndedListener : new EGMapCameraMoveEndedListener() { // from class: yq1.d
            @Override // com.expedia.android.maps.api.EGMapCameraMoveEndedListener
            public final void onCameraMoveEnded(EGCameraState eGCameraState, CameraMoveReason cameraMoveReason) {
                C85917e.m269750e(objectRef, tracking, eventMetadata, eGMapConfiguration, eGCameraState, cameraMoveReason);
            }
        }, ((-269189137) & 268435456) != 0 ? eGMapConfiguration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? eGMapConfiguration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? eGMapConfiguration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? eGMapConfiguration.centerChangeListener : null, (407 & 1) != 0 ? eGMapConfiguration.mapLifecycleEventListener : new b(eGMapConfiguration, onMapContentChange, eventMetadata, objectRef, initializedMapBounds), (407 & 2) != 0 ? eGMapConfiguration.externalActionProvider : null, (407 & 4) != 0 ? eGMapConfiguration.mapLogger : null, (407 & 8) != 0 ? eGMapConfiguration._placeFeatureConfiguration : null, (407 & 16) != 0 ? eGMapConfiguration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? eGMapConfiguration._gesturesConfiguration : null, (407 & 64) != 0 ? eGMapConfiguration._styleConfiguration : null, (407 & 128) != 0 ? eGMapConfiguration._routesConfiguration : null, (407 & 256) != 0 ? eGMapConfiguration._tileServerConfiguration : null);
    }

    /* renamed from: d */
    public static final void m269749d(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, EGMapConfiguration eGMapConfiguration, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == MapFeature.Type.PLACE) {
            m269757l(interfaceC74590v, dynamicMapEventMetadata, it.getId(), CollectionsKt.m123352q1(it.getQualifiers()));
        } else if (it.getType() == MapFeature.Type.PROPERTY) {
            m269759n(interfaceC74590v, dynamicMapEventMetadata, it.getId());
        }
        EGMapFeatureClickedListener mapFeatureClickedListener = eGMapConfiguration.getMapFeatureClickedListener();
        if (mapFeatureClickedListener != null) {
            mapFeatureClickedListener.onMapFeatureClick(it);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, com.expedia.android.maps.api.Bounds] */
    /* renamed from: e */
    public static final void m269750e(Ref.ObjectRef objectRef, InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, EGMapConfiguration eGMapConfiguration, EGCameraState cameraState, CameraMoveReason cameraMoveOrigin) {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(cameraMoveOrigin, "cameraMoveOrigin");
        Bounds bounds = (Bounds) objectRef.f160328d;
        double latitude = bounds != null ? bounds.getNortheast().getLatitude() - bounds.getSouthwest().getLatitude() : MapConstants.DEFAULT_COORDINATE;
        Bounds bounds2 = cameraState.getBounds().getBounds();
        double latitude2 = bounds2.getNortheast().getLatitude() - bounds2.getSouthwest().getLatitude();
        m269760o(interfaceC74590v, dynamicMapEventMetadata, cameraState.getBounds().getBounds(), Math.abs(latitude2 - latitude) < 1.0E-5d ? EnumC85932l0.f354388g : latitude2 > latitude ? EnumC85932l0.f354387f : EnumC85932l0.f354386e, cameraState.getZoomLevel());
        objectRef.f160328d = cameraState.getBounds().getBounds();
        EGMapCameraMoveEndedListener cameraMoveEndedListener = eGMapConfiguration.getCameraMoveEndedListener();
        if (cameraMoveEndedListener != null) {
            cameraMoveEndedListener.onCameraMoveEnded(cameraState, cameraMoveOrigin);
        }
    }

    @NotNull
    /* renamed from: f */
    public static final String m269751f(Bounds bounds) {
        EGLatLng southwest;
        EGLatLng southwest2;
        EGLatLng northeast;
        EGLatLng northeast2;
        Double dValueOf = null;
        Double dM269752g = m269752g((bounds == null || (northeast2 = bounds.getNortheast()) == null) ? null : Double.valueOf(northeast2.getLatitude()));
        Double dM269752g2 = m269752g((bounds == null || (northeast = bounds.getNortheast()) == null) ? null : Double.valueOf(northeast.getLongitude()));
        Double dM269752g3 = m269752g((bounds == null || (southwest2 = bounds.getSouthwest()) == null) ? null : Double.valueOf(southwest2.getLatitude()));
        if (bounds != null && (southwest = bounds.getSouthwest()) != null) {
            dValueOf = Double.valueOf(southwest.getLongitude());
        }
        Double dM269752g4 = m269752g(dValueOf);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.ENGLISH, "\\(%f %f) \\(%f %f)", Arrays.copyOf(new Object[]{dM269752g, dM269752g2, dM269752g3, dM269752g4}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* renamed from: g */
    public static final Double m269752g(Double d14) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format(Locale.ENGLISH, "%.2f", Arrays.copyOf(new Object[]{d14}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return C41404j.m130396m(str);
    }

    /* renamed from: h */
    public static final void m269753h(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DynamicMapEventMetadata metadata, String str, boolean z14, String str2) {
        EnumC33566f enumC33566f;
        EnumC33566f enumC33566f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        MapCardPresented.Companion companion = MapCardPresented.INSTANCE;
        i31.Event event = new i31.Event(null, null, null, null, metadata.getActionLocation(), null, null, null, 239, null);
        String pageName = metadata.getPageName();
        xx1 pageProductLine = metadata.getPageProductLine();
        switch (pageProductLine == null ? -1 : a.f354312a[pageProductLine.ordinal()]) {
            case 1:
                enumC33566f = EnumC33566f.f126780d;
                enumC33566f2 = enumC33566f;
                break;
            case 2:
                enumC33566f = EnumC33566f.f126784h;
                enumC33566f2 = enumC33566f;
                break;
            case 3:
                enumC33566f = EnumC33566f.f126782f;
                enumC33566f2 = enumC33566f;
                break;
            case 4:
                enumC33566f = EnumC33566f.f126783g;
                enumC33566f2 = enumC33566f;
                break;
            case 5:
                enumC33566f = EnumC33566f.f126781e;
                enumC33566f2 = enumC33566f;
                break;
            case 6:
                enumC33566f = EnumC33566f.f126785i;
                enumC33566f2 = enumC33566f;
                break;
            case 7:
                enumC33566f = EnumC33566f.f126786j;
                enumC33566f2 = enumC33566f;
                break;
            case 8:
                enumC33566f = EnumC33566f.f126788l;
                enumC33566f2 = enumC33566f;
                break;
            default:
                enumC33566f2 = null;
                break;
        }
        i31.Experience experience = new i31.Experience(pageName, null, enumC33566f2, null, null, 26, null);
        i31.Identifiers identifiersM99687a = i31.Identifiers.INSTANCE.m99688a().m99687a();
        List listM123516c = C41062e.m123516c();
        listM123516c.add(new ContentCardListItem(str, z14 ? "place" : metadata.getProductType()));
        if (str2 != null) {
            listM123516c.add(new ContentCardListItem(str, str2));
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m99690a(event, identifiersM99687a, experience, (ContentCardListItem[]) C41062e.m123514a(listM123516c).toArray(new ContentCardListItem[0])).m99689a(), null, 2, null);
    }

    /* renamed from: i */
    public static /* synthetic */ void m269754i(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, String str, boolean z14, String str2, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        m269753h(interfaceC74590v, dynamicMapEventMetadata, str, z14, str2);
    }

    /* renamed from: j */
    public static final void m269755j(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DynamicMapEventMetadata metadata) {
        EnumC53656f enumC53656f;
        EnumC53656f enumC53656f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        MapHidden.Companion companion = MapHidden.INSTANCE;
        n31.Event event = new n31.Event(null, null, null, null, metadata.getActionLocation(), null, null, null, 239, null);
        String pageName = metadata.getPageName();
        xx1 pageProductLine = metadata.getPageProductLine();
        switch (pageProductLine == null ? -1 : a.f354312a[pageProductLine.ordinal()]) {
            case 1:
                enumC53656f = EnumC53656f.f214969d;
                enumC53656f2 = enumC53656f;
                break;
            case 2:
                enumC53656f = EnumC53656f.f214973h;
                enumC53656f2 = enumC53656f;
                break;
            case 3:
                enumC53656f = EnumC53656f.f214971f;
                enumC53656f2 = enumC53656f;
                break;
            case 4:
                enumC53656f = EnumC53656f.f214972g;
                enumC53656f2 = enumC53656f;
                break;
            case 5:
                enumC53656f = EnumC53656f.f214970e;
                enumC53656f2 = enumC53656f;
                break;
            case 6:
                enumC53656f = EnumC53656f.f214974i;
                enumC53656f2 = enumC53656f;
                break;
            case 7:
                enumC53656f = EnumC53656f.f214975j;
                enumC53656f2 = enumC53656f;
                break;
            case 8:
                enumC53656f = EnumC53656f.f214977l;
                enumC53656f2 = enumC53656f;
                break;
            default:
                enumC53656f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m168270a(event, n31.Identifiers.INSTANCE.m168268a().m168267a(), new n31.Experience(pageName, null, enumC53656f2, null, null, 26, null)).m168269a(), null, 2, null);
    }

    /* renamed from: k */
    public static final void m269756k(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DynamicMapEventMetadata metadata, @NotNull String mapProvider, String str, String str2) {
        EnumC56886f enumC56886f;
        EnumC56886f enumC56886f2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(mapProvider, "mapProvider");
        MapInitiated.Companion companion = MapInitiated.INSTANCE;
        o31.Event event = new o31.Event(null, null, null, null, metadata.getActionLocation(), null, null, null, 239, null);
        String pageName = metadata.getPageName();
        xx1 pageProductLine = metadata.getPageProductLine();
        switch (pageProductLine == null ? -1 : a.f354312a[pageProductLine.ordinal()]) {
            case 1:
                enumC56886f = EnumC56886f.f225437d;
                enumC56886f2 = enumC56886f;
                break;
            case 2:
                enumC56886f = EnumC56886f.f225441h;
                enumC56886f2 = enumC56886f;
                break;
            case 3:
                enumC56886f = EnumC56886f.f225439f;
                enumC56886f2 = enumC56886f;
                break;
            case 4:
                enumC56886f = EnumC56886f.f225440g;
                enumC56886f2 = enumC56886f;
                break;
            case 5:
                enumC56886f = EnumC56886f.f225438e;
                enumC56886f2 = enumC56886f;
                break;
            case 6:
                enumC56886f = EnumC56886f.f225442i;
                enumC56886f2 = enumC56886f;
                break;
            case 7:
                enumC56886f = EnumC56886f.f225443j;
                enumC56886f2 = enumC56886f;
                break;
            case 8:
                enumC56886f = EnumC56886f.f225445l;
                enumC56886f2 = enumC56886f;
                break;
            default:
                enumC56886f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m177425a(event, o31.Identifiers.INSTANCE.m177423a().m177422a(), new o31.Experience(pageName, null, enumC56886f2, null, null, 26, null), new o31.MapObj(mapProvider, str, str2)).m177424a(), null, 2, null);
    }

    /* renamed from: l */
    public static final void m269757l(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DynamicMapEventMetadata metadata, @NotNull String mapSelectionId, List<String> list) {
        EnumC81541g enumC81541g;
        EnumC81541g enumC81541g2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(mapSelectionId, "mapSelectionId");
        MapPlaceSelected.Companion companion = MapPlaceSelected.INSTANCE;
        x31.Event event = new x31.Event(null, null, null, null, metadata.getActionLocation(), null, null, null, 239, null);
        String pageName = metadata.getPageName();
        xx1 pageProductLine = metadata.getPageProductLine();
        switch (pageProductLine == null ? -1 : a.f354312a[pageProductLine.ordinal()]) {
            case 1:
                enumC81541g = EnumC81541g.f337097d;
                enumC81541g2 = enumC81541g;
                break;
            case 2:
                enumC81541g = EnumC81541g.f337101h;
                enumC81541g2 = enumC81541g;
                break;
            case 3:
                enumC81541g = EnumC81541g.f337099f;
                enumC81541g2 = enumC81541g;
                break;
            case 4:
                enumC81541g = EnumC81541g.f337100g;
                enumC81541g2 = enumC81541g;
                break;
            case 5:
                enumC81541g = EnumC81541g.f337098e;
                enumC81541g2 = enumC81541g;
                break;
            case 6:
                enumC81541g = EnumC81541g.f337102i;
                enumC81541g2 = enumC81541g;
                break;
            case 7:
                enumC81541g = EnumC81541g.f337103j;
                enumC81541g2 = enumC81541g;
                break;
            case 8:
                enumC81541g = EnumC81541g.f337105l;
                enumC81541g2 = enumC81541g;
                break;
            default:
                enumC81541g2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m258215a(event, x31.Identifiers.INSTANCE.m258213a().m258212a(), new x31.Experience(pageName, null, enumC81541g2, null, null, 26, null), new x31.MapObj(EnumC81537c.f337062d, mapSelectionId, (list == null || !list.contains("GAIA_PLACE")) ? (list == null || !list.contains("GOOGLE_PLACE")) ? null : OTVendorListMode.GOOGLE : "gaia", list != null ? (String[]) list.toArray(new String[0]) : null, null, 16, null)).m258214a(), null, 2, null);
    }

    /* renamed from: m */
    public static final void m269758m(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DynamicMapEventMetadata metadata, @NotNull String mapId, Bounds bounds) {
        EnumC84758g enumC84758g;
        EnumC84758g enumC84758g2;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        MapPresented.Companion companion = MapPresented.INSTANCE;
        y31.Event event = new y31.Event(null, null, null, null, metadata.getActionLocation(), null, null, null, 239, null);
        String pageName = metadata.getPageName();
        xx1 pageProductLine = metadata.getPageProductLine();
        switch (pageProductLine == null ? -1 : a.f354312a[pageProductLine.ordinal()]) {
            case 1:
                enumC84758g = EnumC84758g.f349116d;
                enumC84758g2 = enumC84758g;
                break;
            case 2:
                enumC84758g = EnumC84758g.f349120h;
                enumC84758g2 = enumC84758g;
                break;
            case 3:
                enumC84758g = EnumC84758g.f349118f;
                enumC84758g2 = enumC84758g;
                break;
            case 4:
                enumC84758g = EnumC84758g.f349119g;
                enumC84758g2 = enumC84758g;
                break;
            case 5:
                enumC84758g = EnumC84758g.f349117e;
                enumC84758g2 = enumC84758g;
                break;
            case 6:
                enumC84758g = EnumC84758g.f349121i;
                enumC84758g2 = enumC84758g;
                break;
            case 7:
                enumC84758g = EnumC84758g.f349122j;
                enumC84758g2 = enumC84758g;
                break;
            case 8:
                enumC84758g = EnumC84758g.f349124l;
                enumC84758g2 = enumC84758g;
                break;
            default:
                enumC84758g2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m266781a(event, y31.Identifiers.INSTANCE.m266779a().m266778a(), new y31.Experience(pageName, null, enumC84758g2, null, null, 26, null), new y31.MapObj(mapId, m269751f(bounds), null, null, 12, null)).m266780a(), null, 2, null);
    }

    /* renamed from: n */
    public static final void m269759n(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, String str) {
        EnumC0229f enumC0229f;
        EnumC0229f enumC0229f2;
        MapProductSelected.Companion companion = MapProductSelected.INSTANCE;
        a41.Event event = new a41.Event(null, null, null, null, dynamicMapEventMetadata.getActionLocation(), null, null, null, 239, null);
        String pageName = dynamicMapEventMetadata.getPageName();
        xx1 pageProductLine = dynamicMapEventMetadata.getPageProductLine();
        switch (pageProductLine == null ? -1 : a.f354312a[pageProductLine.ordinal()]) {
            case 1:
                enumC0229f = EnumC0229f.f1087d;
                enumC0229f2 = enumC0229f;
                break;
            case 2:
                enumC0229f = EnumC0229f.f1091h;
                enumC0229f2 = enumC0229f;
                break;
            case 3:
                enumC0229f = EnumC0229f.f1089f;
                enumC0229f2 = enumC0229f;
                break;
            case 4:
                enumC0229f = EnumC0229f.f1090g;
                enumC0229f2 = enumC0229f;
                break;
            case 5:
                enumC0229f = EnumC0229f.f1088e;
                enumC0229f2 = enumC0229f;
                break;
            case 6:
                enumC0229f = EnumC0229f.f1092i;
                enumC0229f2 = enumC0229f;
                break;
            case 7:
                enumC0229f = EnumC0229f.f1093j;
                enumC0229f2 = enumC0229f;
                break;
            case 8:
                enumC0229f = EnumC0229f.f1095l;
                enumC0229f2 = enumC0229f;
                break;
            default:
                enumC0229f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m677a(event, a41.Identifiers.INSTANCE.m675a().m674a(), new a41.Experience(pageName, null, enumC0229f2, null, null, 26, null), new a41.MapObj(str, dynamicMapEventMetadata.getProductType(), null, 4, null)).m676a(), null, 2, null);
    }

    /* renamed from: o */
    public static final void m269760o(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, Bounds bounds, EnumC85932l0 enumC85932l0, float f14) {
        EnumC23940f enumC23940f;
        EnumC23940f enumC23940f2;
        MapViewportViewed.Companion companion = MapViewportViewed.INSTANCE;
        e41.Event event = new e41.Event(null, null, null, null, dynamicMapEventMetadata.getActionLocation(), null, null, null, 239, null);
        String pageName = dynamicMapEventMetadata.getPageName();
        xx1 pageProductLine = dynamicMapEventMetadata.getPageProductLine();
        switch (pageProductLine == null ? -1 : a.f354312a[pageProductLine.ordinal()]) {
            case 1:
                enumC23940f = EnumC23940f.f84124d;
                enumC23940f2 = enumC23940f;
                break;
            case 2:
                enumC23940f = EnumC23940f.f84128h;
                enumC23940f2 = enumC23940f;
                break;
            case 3:
                enumC23940f = EnumC23940f.f84126f;
                enumC23940f2 = enumC23940f;
                break;
            case 4:
                enumC23940f = EnumC23940f.f84127g;
                enumC23940f2 = enumC23940f;
                break;
            case 5:
                enumC23940f = EnumC23940f.f84125e;
                enumC23940f2 = enumC23940f;
                break;
            case 6:
                enumC23940f = EnumC23940f.f84129i;
                enumC23940f2 = enumC23940f;
                break;
            case 7:
                enumC23940f = EnumC23940f.f84130j;
                enumC23940f2 = enumC23940f;
                break;
            case 8:
                enumC23940f = EnumC23940f.f84132l;
                enumC23940f2 = enumC23940f;
                break;
            default:
                enumC23940f2 = null;
                break;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, companion.m70412a(event, e41.Identifiers.INSTANCE.m70410a().m70409a(), new e41.Experience(pageName, null, enumC23940f2, null, null, 26, null), new e41.MapObj(m269751f(bounds), enumC85932l0.getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), Float.valueOf(f14), null, 8, null)).m70411a(), null, 2, null);
    }
}
