package ae2;

import ae2.C0725p0;
import ae2.InterfaceC0701h;
import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.LodgingCardData;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGClusterClickedListener;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapCameraMoveEndedListener;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapExternalActionProvider;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.EGMapLifecycleEventListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.delegate.EGMapExternalActionsDelegate;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cr1.InterfaceC20535a;
import db3.C21571b;
import db3.C21575f;
import db3.C21584o;
import db3.EGDSColorTheme;
import de2.C21689e;
import du3.C23268a;
import ge2.C29729c0;
import iz2.InterfaceC35841c;
import java.util.List;
import java.util.Locale;
import ke.EgdsBasicMap;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.DestinationInput;
import md0.xx1;
import mr1.C53097f;
import mr1.C53098g;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchMapQuery;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p497oy.LodgingCard;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xv3.InterfaceC84103o0;
import yq1.DynamicMapEventMetadata;
import yq1.DynamicMapProperties;

/* compiled from: PropertyListingMap.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u009f\u0001\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\f2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0089\u0001\u0010+\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e0\fH\u0001¢\u0006\u0004\b+\u0010,\u001a;\u0010-\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e0\fH\u0002¢\u0006\u0004\b-\u0010.\u001a\u007f\u00104\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010!\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\r2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00103\u001a\u0002022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0001¢\u0006\u0004\b4\u00105\u001a\u0093\u0002\u0010T\u001a\u00020\u000e2\u0006\u00107\u001a\u0002062\u001e\u0010<\u001a\u001a\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000e082\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0016\b\u0002\u0010B\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010F\u001a\u00020E2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010I\u001a\u00020\n2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010M\u001a\u00020L2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001b2\u0014\b\u0002\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u000e0\f2\b\u0010S\u001a\u0004\u0018\u00010RH\u0003¢\u0006\u0004\bT\u0010U\u001a+\u0010W\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u0006\u00103\u001a\u0002022\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bH\u0003¢\u0006\u0004\bW\u0010X\u001a%\u0010Z\u001a\u00020Y2\u0006\u0010F\u001a\u00020E2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020&0\u001bH\u0001¢\u0006\u0004\bZ\u0010[¨\u0006_²\u0006\f\u0010D\u001a\u00020&8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\\\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010]\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010^\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Liv/a$d;", "state", "Lmd0/af0;", "destination", "Liz2/c;", "forceRefresh", "", "mergeDescendants", "Lkotlin/Function1;", "", "", "markerClickedCallback", "Lae2/x0;", "propertyMapConfiguration", "Lae2/j1;", "mapListViewModel", "Lae2/h;", "mapInteraction", "propertyQuickFilterBar", "a0", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lmd0/af0;Liz2/c;ZLkotlin/jvm/functions/Function1;Lae2/x0;Lae2/j1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Liv/a$a;", "action", "Lkotlin/Function0;", "searchThisArea", "z0", "(Liv/a$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "animateVisibility", "showCard", "allowEmptyImage", "Lcd2/k;", "cardData", "cardIndex", "", "", "impressionURLs", "lodgingCardDismissAction", "Lcd2/j1;", "cardInteraction", "P", "(Landroidx/compose/ui/Modifier;ZZZLcd2/k;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "E0", "(Lcd2/k;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lge2/c0;", "compareViewModel", "Ltz2/v;", "tracking", "V", "(Landroidx/compose/ui/Modifier;Lcd2/k;ZLjava/lang/Integer;Lge2/c0;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lke/n0;", "egdsBasicMap", "Lkotlin/Function3;", "Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/Bounds;", "Lcom/expedia/android/maps/api/CameraMoveReason;", "cameraMoveEnded", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeatureClickListener", "clusterClickListener", "mapClickListener", "Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "externalActionProvider", "onMapContentPresented", "regionId", "Lmd0/xx1;", "lineOfBusinessDomain", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "configuration", "isMapVisible", "Landroidx/compose/foundation/layout/f1;", "mapPadding", "Lyq1/h0;", "properties", "selectedFeatureId", "cardContent", "Lcr1/a;", "cardEvent", "Landroidx/compose/material/h3;", "snackbarHostState", "H", "(Lke/n0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lmd0/xx1;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;ZLandroidx/compose/foundation/layout/f1;ZLyq1/h0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;III)V", "onLodgingCardDismiss", "F0", "(Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "Lyq1/b;", "D0", "(Lmd0/xx1;Lkotlin/jvm/functions/Function0;)Lyq1/b;", "autoRetryTriggered", "isFirstRender", "mapHeight", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ae2.p0 */
/* loaded from: classes19.dex */
public final class C0725p0 {

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JC\u0010\u000e\u001a\u00020\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"ae2/p0$a", "Lcom/expedia/android/maps/api/EGMapLifecycleEventListener;", "", "Lcom/expedia/android/maps/api/MapFeature;", "visibleFeatures", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "visibleClusters", "Lcom/expedia/android/maps/api/Bounds;", "visibleBounds", "", "visibleZoom", "Lcom/expedia/android/maps/api/EGLatLng;", "visibleCenter", "", "onMapContentPresented", "(Ljava/util/List;Ljava/util/List;Lcom/expedia/android/maps/api/Bounds;FLcom/expedia/android/maps/api/EGLatLng;)V", "Lcom/expedia/android/maps/api/EGCameraState;", "cameraState", "onMapLoaded", "(Lcom/expedia/android/maps/api/EGCameraState;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.p0$a */
    public static final class a implements EGMapLifecycleEventListener {

        /* renamed from: a */
        public final /* synthetic */ Function0<Unit> f3531a;

        /* renamed from: b */
        public final /* synthetic */ EGMapConfiguration f3532b;

        public a(Function0<Unit> function0, EGMapConfiguration eGMapConfiguration) {
            this.f3531a = function0;
            this.f3532b = eGMapConfiguration;
        }

        @Override // com.expedia.android.maps.api.EGMapLifecycleEventListener
        public void onMapContentPresented(List<MapFeature> visibleFeatures, List<EGMapCluster> visibleClusters, Bounds visibleBounds, float visibleZoom, EGLatLng visibleCenter) {
            EGMapLifecycleEventListener mapLifecycleEventListener;
            Intrinsics.checkNotNullParameter(visibleFeatures, "visibleFeatures");
            Intrinsics.checkNotNullParameter(visibleClusters, "visibleClusters");
            Intrinsics.checkNotNullParameter(visibleBounds, "visibleBounds");
            Intrinsics.checkNotNullParameter(visibleCenter, "visibleCenter");
            this.f3531a.invoke();
            EGMapConfiguration eGMapConfiguration = this.f3532b;
            if (eGMapConfiguration == null || (mapLifecycleEventListener = eGMapConfiguration.getMapLifecycleEventListener()) == null) {
                return;
            }
            mapLifecycleEventListener.onMapContentPresented(visibleFeatures, visibleClusters, visibleBounds, visibleZoom, visibleCenter);
        }

        @Override // com.expedia.android.maps.api.EGMapLifecycleEventListener
        public void onMapLoaded(EGCameraState cameraState) {
            EGMapLifecycleEventListener mapLifecycleEventListener;
            Intrinsics.checkNotNullParameter(cameraState, "cameraState");
            EGMapConfiguration eGMapConfiguration = this.f3532b;
            if (eGMapConfiguration == null || (mapLifecycleEventListener = eGMapConfiguration.getMapLifecycleEventListener()) == null) {
                return;
            }
            mapLifecycleEventListener.onMapLoaded(cameraState);
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyListingMapKt$MapLodgingCardContainer$1$1", m123675f = "PropertyListingMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ae2.p0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3533d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f3534e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f3535f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f3536g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<String> list, List<String> list2, Function1<? super AbstractC7918j1, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f3534e = list;
            this.f3535f = list2;
            this.f3536g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f3534e, this.f3535f, this.f3536g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f3533d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<String> list = this.f3534e;
            List<String> list2 = this.f3535f;
            Function1<AbstractC7918j1, Unit> function1 = this.f3536g;
            for (String str : list) {
                if (!list2.contains(str)) {
                    list2.add(str);
                    function1.invoke(new AbstractC7918j1.r0(str));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ae2.p0$c */
    public static final class c implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCardData f3537d;

        /* renamed from: e */
        public final /* synthetic */ boolean f3538e;

        /* renamed from: f */
        public final /* synthetic */ Integer f3539f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f3540g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f3541h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f3542i;

        /* renamed from: j */
        public final /* synthetic */ boolean f3543j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Integer, Unit> f3544k;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ae2/p0$c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ae2.p0$c$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ Function1 f3545a;

            public a(Function1 function1) {
                this.f3545a = function1;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f3545a.invoke(0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(LodgingCardData lodgingCardData, boolean z14, Integer num, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function1<? super AbstractC7918j1, Unit> function1, boolean z15, Function1<? super Integer, Unit> function12) {
            this.f3537d = lodgingCardData;
            this.f3538e = z14;
            this.f3539f = num;
            this.f3540g = interfaceC74590v;
            this.f3541h = function0;
            this.f3542i = function1;
            this.f3543j = z15;
            this.f3544k = function12;
        }

        /* renamed from: i */
        public static final Unit m2386i(boolean z14, Function1 function1, int i14) {
            if (z14) {
                function1.invoke(Integer.valueOf(i14));
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final InterfaceC53418c0 m2387k(Function1 function1, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new a(function1);
        }

        /* renamed from: h */
        public final void m2388h(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-678962639, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.MapLodgingCardContainer.<anonymous> (PropertyListingMap.kt:380)");
            }
            LodgingCardData lodgingCardData = this.f3537d;
            boolean z14 = this.f3538e;
            Integer num = this.f3539f;
            InterfaceC74590v interfaceC74590v = this.f3540g;
            Function0<Unit> function0 = this.f3541h;
            Function1<AbstractC7918j1, Unit> function1 = this.f3542i;
            interfaceC3048a.mo12271u(-37294824);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f3543j) | interfaceC3048a.mo12268t(this.f3544k);
            final boolean z15 = this.f3543j;
            final Function1<Integer, Unit> function12 = this.f3544k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ae2.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0725p0.c.m2386i(z15, function12, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C0725p0.m2327V(null, lodgingCardData, z14, num, null, interfaceC74590v, function0, function1, (Function1) objMo12199O, interfaceC3048a, 24576, 1);
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(-37289869);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f3544k);
            final Function1<Integer, Unit> function13 = this.f3544k;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ae2.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0725p0.c.m2387k(function13, (C53423d0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m2388h(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ae2.p0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3546d;

        /* renamed from: e */
        public /* synthetic */ Object f3547e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f3548f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f3549g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f3550h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f3551i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f3548f = interfaceC77835d;
            this.f3549g = coroutineContext;
            this.f3550h = function1;
            this.f3551i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f3548f, this.f3549g, this.f3550h, this.f3551i, continuation);
            dVar.f3547e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f3546d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f3547e;
            this.f3548f.subscribe(Reflection.m123839c(C53097f.class), interfaceC84103o0, this.f3549g, this.f3550h, this.f3551i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyListingMapKt$PropertyListingMap$2$1", m123675f = "PropertyListingMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ae2.p0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3552d;

        /* renamed from: e */
        public final /* synthetic */ C0709j1 f3553e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC0701h, Unit> f3554f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C0709j1 c0709j1, Function1<? super InterfaceC0701h, Unit> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3553e = c0709j1;
            this.f3554f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f3553e, this.f3554f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f3552d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f3553e.m2236L4(this.f3554f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyListingMapKt$PropertyListingMap$3$1", m123675f = "PropertyListingMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ae2.p0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3555d;

        /* renamed from: e */
        public final /* synthetic */ C0709j1 f3556e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f3557f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(C0709j1 c0709j1, Function1<? super Integer, Unit> function1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f3556e = c0709j1;
            this.f3557f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f3556e, this.f3557f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f3555d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f3556e.m2242O4(this.f3557f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyListingMapKt$PropertyListingMap$4$1", m123675f = "PropertyListingMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ae2.p0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3558d;

        /* renamed from: e */
        public final /* synthetic */ C0709j1 f3559e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertySearchMapQuery.Data>> f3560f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(C0709j1 c0709j1, InterfaceC53426d3<? extends AbstractC76863d<PropertySearchMapQuery.Data>> interfaceC53426d3, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f3559e = c0709j1;
            this.f3560f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f3559e, this.f3560f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f3558d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f3559e.m2240N4(this.f3560f.getValue());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.p0$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        public h(Object obj) {
            super(0, obj, C0709j1.class, "handleContentPresented", "handleContentPresented$lodging_productionRelease()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C0709j1) this.receiver).m2271e4();
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ae2.p0$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f3561d;

        /* renamed from: e */
        public final /* synthetic */ C0709j1 f3562e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f3563f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC0701h, Unit> f3564g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f3565h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f3566i;

        /* renamed from: j */
        public final /* synthetic */ int f3567j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Integer> f3568k;

        /* compiled from: PropertyListingMap.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ae2.p0$i$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, C0709j1.class, "handleMapCardDismissClick", "handleMapCardDismissClick$lodging_productionRelease()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((C0709j1) this.receiver).m2273f4();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC2021k interfaceC2021k, C0709j1 c0709j1, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC0701h, Unit> function1, Function1<? super Integer, Unit> function12, Function1<? super AbstractC7918j1, Unit> function13, int i14, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f3561d = interfaceC2021k;
            this.f3562e = c0709j1;
            this.f3563f = interfaceC74590v;
            this.f3564g = function1;
            this.f3565h = function12;
            this.f3566i = function13;
            this.f3567j = i14;
            this.f3568k = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m2390h(C0709j1 c0709j1, int i14, Function1 function1, Function1 function12, InterfaceC53449i1 interfaceC53449i1, int i15) {
            c0709j1.m2275g4(i14 + i15, C0725p0.m2351j0(interfaceC53449i1));
            function1.invoke(new InterfaceC0701h.MarkerClicked(i15));
            function12.invoke(Integer.valueOf(i15));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m2391g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1876199181, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyListingMap.<anonymous>.<anonymous>.<anonymous> (PropertyListingMap.kt:207)");
            }
            Modifier modifierMo7508d = this.f3561d.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12799b());
            Pair<LodgingCardData, Integer> pairM2241O3 = this.f3562e.m2241O3();
            LodgingCardData lodgingCardDataM122970e = pairM2241O3 != null ? pairM2241O3.m122970e() : null;
            Pair<LodgingCardData, Integer> pairM2241O32 = this.f3562e.m2241O3();
            Integer numM122971f = pairM2241O32 != null ? pairM2241O32.m122971f() : null;
            InterfaceC74590v interfaceC74590v = this.f3563f;
            C0709j1 c0709j1 = this.f3562e;
            interfaceC3048a.mo12271u(-2129863656);
            boolean zMo12268t = interfaceC3048a.mo12268t(c0709j1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c0709j1);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Function0 function0M2310F0 = C0725p0.m2310F0(interfaceC74590v, (Function0) ((KFunction) objMo12199O), interfaceC3048a, 0);
            boolean zM2261Z3 = this.f3562e.m2261Z3();
            boolean z14 = this.f3562e.getCom.expedia.cars.utils.CarConstants.KEY_LINE_OF_BUSINESS java.lang.String() != xx1.f206404h;
            boolean zM2227H3 = this.f3562e.m2227H3();
            List<String> listM2237M3 = this.f3562e.m2237M3();
            interfaceC3048a.mo12271u(-2129857495);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f3562e) | interfaceC3048a.mo12268t(this.f3564g) | interfaceC3048a.mo12268t(this.f3565h);
            final C0709j1 c0709j12 = this.f3562e;
            final int i15 = this.f3567j;
            final Function1<InterfaceC0701h, Unit> function1 = this.f3564g;
            final Function1<Integer, Unit> function12 = this.f3565h;
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f3568k;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function13 = new Function1() { // from class: ae2.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0725p0.i.m2390h(c0709j12, i15, function1, function12, interfaceC53449i1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(function13);
                objMo12199O2 = function13;
            }
            interfaceC3048a.mo12262r();
            C0725p0.m2321P(modifierMo7508d, zM2227H3, zM2261Z3, z14, lodgingCardDataM122970e, numM122971f, listM2237M3, function0M2310F0, (Function1) objMo12199O2, this.f3566i, interfaceC3048a, 0, 0);
            Unit unit = Unit.f159932a;
            this.f3562e.m2261Z3();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m2391g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.p0$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {
        public j(Object obj) {
            super(0, obj, C0709j1.class, "searchThisArea", "searchThisArea$lodging_productionRelease()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C0709j1) this.receiver).m2288x4();
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.p0$k */
    public static final class k implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C0709j1 f3569d;

        public k(C0709j1 c0709j1) {
            this.f3569d = c0709j1;
        }

        /* renamed from: a */
        public final void m2392a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(916566358, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyListingMap.<anonymous>.<anonymous> (PropertyListingMap.kt:274)");
            }
            C21689e.m63728c(null, this.f3569d, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m2392a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ae2.p0$l */
    public static final class l implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertySearchMapQuery.Action f3570d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f3571e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f3572f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f3573g;

        public l(PropertySearchMapQuery.Action action, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, Modifier modifier) {
            this.f3570d = action;
            this.f3571e = function0;
            this.f3572f = interfaceC74590v;
            this.f3573g = modifier;
        }

        /* renamed from: h */
        public static final Unit m2394h(Function0 function0, InterfaceC74590v interfaceC74590v, PropertySearchMapQuery.Action action) {
            PropertySearchMapQuery.OnUIPrimaryButton onUIPrimaryButton;
            PropertySearchMapQuery.Analytics analytics;
            function0.invoke();
            C68042r.m213549l(interfaceC74590v, (action == null || (onUIPrimaryButton = action.getOnUIPrimaryButton()) == null || (analytics = onUIPrimaryButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m2395g(InterfaceC3048a interfaceC3048a, int i14) {
            PropertySearchMapQuery.OnUIPrimaryButton onUIPrimaryButton;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1013789600, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.SearchThisAreaButton.<anonymous> (PropertyListingMap.kt:306)");
            }
            AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
            String primary = null;
            AbstractC82436f.Leading leading = new AbstractC82436f.Leading(C18515R.drawable.icon__search, null, 2, null);
            PropertySearchMapQuery.Action action = this.f3570d;
            if (action != null && (onUIPrimaryButton = action.getOnUIPrimaryButton()) != null) {
                primary = onUIPrimaryButton.getPrimary();
            }
            if (primary == null) {
                primary = "";
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(bVar, leading, primary, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048a.mo12271u(-459373327);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f3571e) | interfaceC3048a.mo12203Q(this.f3572f) | interfaceC3048a.mo12203Q(this.f3570d);
            final Function0<Unit> function0 = this.f3571e;
            final InterfaceC74590v interfaceC74590v = this.f3572f;
            final PropertySearchMapQuery.Action action2 = this.f3570d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ae2.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C0725p0.l.m2394h(function0, interfaceC74590v, action2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C1998d1.m7352o(this.f3573g, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2395g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final Unit m2300A0(PropertySearchMapQuery.Action action, Function0 function0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2383z0(action, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: D0 */
    public static final DynamicMapEventMetadata m2306D0(@NotNull xx1 lineOfBusinessDomain, @NotNull Function0<String> regionId) {
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        String rawValue = lineOfBusinessDomain.getRawValue();
        Locale locale = Locale.ROOT;
        String lowerCase = rawValue.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase + "-srp-map-actionLocation";
        String lowerCase2 = lineOfBusinessDomain.getRawValue().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return new DynamicMapEventMetadata(str, ClickstreamConstants.SEARCH_RESULTS_PAGE, lineOfBusinessDomain, lowerCase2, null, regionId, 16, null);
    }

    /* renamed from: E0 */
    public static final void m2308E0(LodgingCardData lodgingCardData, List<String> list, Function1<? super AbstractC7918j1, Unit> function1) {
        LodgingCard.ImpressionAnalytics impressionAnalytics;
        String url;
        if (lodgingCardData == null || (impressionAnalytics = lodgingCardData.getImpressionAnalytics()) == null || (url = impressionAnalytics.getUrl()) == null || list.contains(url)) {
            return;
        }
        list.add(url);
        function1.invoke(new AbstractC7918j1.r0(url));
    }

    /* renamed from: F0 */
    public static final Function0<Unit> m2310F0(final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-625387595);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-625387595, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.lodgingCardDismissAction (PropertyListingMap.kt:572)");
        }
        interfaceC3048a.mo12271u(1751331969);
        boolean zMo12203Q = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function0)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(interfaceC74590v);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: ae2.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0725p0.m2312G0(interfaceC74590v, function0);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function0<Unit> function02 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function02;
    }

    /* renamed from: G0 */
    public static final Unit m2312G0(InterfaceC74590v interfaceC74590v, Function0 function0) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR.Module.Map.HotelCard.Closed", null, null, null, 14, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2313H(final ke.EgdsBasicMap r77, final kotlin.jvm.functions.Function3<? super com.expedia.android.maps.api.EGLatLng, ? super com.expedia.android.maps.api.Bounds, ? super com.expedia.android.maps.api.CameraMoveReason, kotlin.Unit> r78, final kotlin.jvm.functions.Function1<? super com.expedia.android.maps.api.MapFeature, kotlin.Unit> r79, final kotlin.jvm.functions.Function0<kotlin.Unit> r80, final kotlin.jvm.functions.Function0<kotlin.Unit> r81, kotlin.jvm.functions.Function1<? super com.expedia.android.maps.api.delegate.EGMapExternalActionsDelegate, kotlin.Unit> r82, final kotlin.jvm.functions.Function0<kotlin.Unit> r83, final kotlin.jvm.functions.Function0<java.lang.String> r84, final md0.xx1 r85, com.expedia.android.maps.api.configuration.EGMapConfiguration r86, final boolean r87, androidx.compose.foundation.layout.InterfaceC2006f1 r88, boolean r89, final yq1.DynamicMapProperties r90, java.lang.String r91, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r92, kotlin.jvm.functions.Function1<? super cr1.InterfaceC20535a, kotlin.Unit> r93, final androidx.compose.material.C2749h3 r94, androidx.compose.runtime.InterfaceC3048a r95, final int r96, final int r97, final int r98) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae2.C0725p0.m2313H(ke.n0, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, md0.xx1, com.expedia.android.maps.api.configuration.EGMapConfiguration, boolean, androidx.compose.foundation.layout.f1, boolean, yq1.h0, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.material.h3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m2314I(InterfaceC20535a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m2315J(Function3 function3, EGMapConfiguration eGMapConfiguration, EGCameraState cameraState, CameraMoveReason cameraMoveReason) {
        EGMapCameraMoveEndedListener cameraMoveEndedListener;
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(cameraMoveReason, "cameraMoveReason");
        function3.invoke(cameraState.getCenter(), cameraState.getBounds().getBounds(), cameraMoveReason);
        if (eGMapConfiguration == null || (cameraMoveEndedListener = eGMapConfiguration.getCameraMoveEndedListener()) == null) {
            return;
        }
        cameraMoveEndedListener.onCameraMoveEnded(cameraState, cameraMoveReason);
    }

    /* renamed from: K */
    public static final void m2316K(Function1 function1, EGMapConfiguration eGMapConfiguration, MapFeature it) {
        EGMapFeatureClickedListener mapFeatureClickedListener;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        if (eGMapConfiguration == null || (mapFeatureClickedListener = eGMapConfiguration.getMapFeatureClickedListener()) == null) {
            return;
        }
        mapFeatureClickedListener.onMapFeatureClick(it);
    }

    /* renamed from: L */
    public static final void m2317L(Function0 function0, EGMapConfiguration eGMapConfiguration, EGMapCluster it) {
        EGClusterClickedListener clusterClickedListener;
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        if (eGMapConfiguration == null || (clusterClickedListener = eGMapConfiguration.getClusterClickedListener()) == null) {
            return;
        }
        clusterClickedListener.onClusterClick(it);
    }

    /* renamed from: M */
    public static final void m2318M(Function0 function0, EGMapConfiguration eGMapConfiguration, EGLatLng it) {
        EGMapClickedListener mapClickListener;
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        if (eGMapConfiguration == null || (mapClickListener = eGMapConfiguration.getMapClickListener()) == null) {
            return;
        }
        mapClickListener.onMapClick(it);
    }

    /* renamed from: N */
    public static final void m2319N(Function1 function1, EGMapConfiguration eGMapConfiguration, EGMapExternalActionsDelegate it) {
        EGMapExternalActionProvider externalActionProvider;
        Intrinsics.checkNotNullParameter(it, "it");
        if (function1 != null) {
            function1.invoke(it);
        }
        if (eGMapConfiguration == null || (externalActionProvider = eGMapConfiguration.getExternalActionProvider()) == null) {
            return;
        }
        externalActionProvider.provideActionDelegate(it);
    }

    /* renamed from: O */
    public static final Unit m2320O(EgdsBasicMap egdsBasicMap, Function3 function3, Function1 function1, Function0 function0, Function0 function02, Function1 function12, Function0 function03, Function0 function04, xx1 xx1Var, EGMapConfiguration eGMapConfiguration, boolean z14, InterfaceC2006f1 interfaceC2006f1, boolean z15, DynamicMapProperties dynamicMapProperties, String str, Function2 function2, Function1 function13, C2749h3 c2749h3, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m2313H(egdsBasicMap, function3, function1, function0, function02, function12, function03, function04, xx1Var, eGMapConfiguration, z14, interfaceC2006f1, z15, dynamicMapProperties, str, function2, function13, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2321P(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r31, final boolean r32, final boolean r33, boolean r34, final cd2.LodgingCardData r35, final java.lang.Integer r36, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae2.C0725p0.m2321P(androidx.compose.ui.Modifier, boolean, boolean, boolean, cd2.k, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public static final Unit m2322Q(LodgingCardData lodgingCardData, Function1 function1, AbstractC7918j1 wrappedInteraction) {
        Intrinsics.checkNotNullParameter(wrappedInteraction, "wrappedInteraction");
        if ((wrappedInteraction instanceof AbstractC7918j1.l0) && lodgingCardData != null) {
            function1.invoke(new AbstractC7918j1.m0(lodgingCardData));
        }
        function1.invoke(wrappedInteraction);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m2323R(LodgingCardData lodgingCardData, List list, Function1 function1) {
        m2308E0(lodgingCardData, list, function1);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final C42765n m2324S(C42769r c42769r) {
        return C42765n.m134802b(C42766o.m134819a(0, C42769r.m134845f(c42769r.getPackedValue())));
    }

    /* renamed from: T */
    public static final C42765n m2325T(C42769r c42769r) {
        return C42765n.m134802b(C42766o.m134819a(0, C42769r.m134845f(c42769r.getPackedValue())));
    }

    /* renamed from: U */
    public static final Unit m2326U(Modifier modifier, boolean z14, boolean z15, boolean z16, LodgingCardData lodgingCardData, Integer num, List list, Function0 function0, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m2321P(modifier, z14, z15, z16, lodgingCardData, num, list, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2327V(androidx.compose.p019ui.Modifier r28, final cd2.LodgingCardData r29, boolean r30, final java.lang.Integer r31, final ge2.C29729c0 r32, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae2.C0725p0.m2327V(androidx.compose.ui.Modifier, cd2.k, boolean, java.lang.Integer, ge2.c0, tz2.v, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W */
    public static final Unit m2328W(InterfaceC74590v interfaceC74590v, Integer num, Function1 function1, AbstractC7918j1 interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC7918j1.e) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR:HotelModule:" + num, "Maps Property Card Click", null, null, 12, null);
        }
        function1.invoke(interaction);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m2329X(Function1 function1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(Integer.valueOf(C42769r.m134845f(it.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m2330Y(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m2331Z(Modifier modifier, LodgingCardData lodgingCardData, boolean z14, Integer num, C29729c0 c29729c0, InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m2327V(modifier, lodgingCardData, z14, num, c29729c0, interfaceC74590v, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x097c  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:425:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.lang.Object, v.n0] */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2333a0(androidx.compose.p019ui.Modifier r52, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p325iv.PropertySearchMapQuery.Data>> r53, md0.DestinationInput r54, iz2.InterfaceC35841c r55, boolean r56, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r57, ae2.PropertyMapConfiguration r58, @org.jetbrains.annotations.NotNull final ae2.C0709j1 r59, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ae2.InterfaceC0701h, kotlin.Unit> r60, kotlin.jvm.functions.Function3<? super ae2.C0709j1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r61, androidx.compose.runtime.InterfaceC3048a r62, final int r63, final int r64) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae2.C0725p0.m2333a0(androidx.compose.ui.Modifier, n0.d3, md0.af0, iz2.c, boolean, kotlin.jvm.functions.Function1, ae2.x0, ae2.j1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m2335b0(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final boolean m2337c0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: d0 */
    public static final void m2339d0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: e0 */
    public static final Unit m2341e0(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, DestinationInput destinationInput, InterfaceC35841c interfaceC35841c, boolean z14, Function1 function1, PropertyMapConfiguration propertyMapConfiguration, C0709j1 c0709j1, Function1 function12, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m2333a0(modifier, interfaceC53426d3, destinationInput, interfaceC35841c, z14, function1, propertyMapConfiguration, c0709j1, function12, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final boolean m2343f0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g0 */
    public static final void m2345g0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h0 */
    public static final Unit m2347h0(InterfaceC53449i1 interfaceC53449i1, C53098g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m2345g0(interfaceC53449i1, it.getPayload().booleanValue());
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m2349i0(C0709j1 c0709j1, Function1 function1, AbstractC7918j1 wrappedInteraction) {
        Intrinsics.checkNotNullParameter(wrappedInteraction, "wrappedInteraction");
        if (wrappedInteraction instanceof AbstractC7918j1.m0) {
            c0709j1.m2274f5(((AbstractC7918j1.m0) wrappedInteraction).getLodgingCardData());
        }
        function1.invoke(new InterfaceC0701h.CardInteraction(wrappedInteraction));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final int m2351j0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: k0 */
    public static final void m2353k0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: l0 */
    public static final Unit m2355l0(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m2353k0(interfaceC53449i1, C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m2357m0(C0709j1 c0709j1, PropertyMapConfiguration propertyMapConfiguration, EGLatLng latLng, Bounds bounds, CameraMoveReason reason) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(reason, "reason");
        c0709j1.m2267c4(reason, propertyMapConfiguration.getSearchThisAreaEnabled(), latLng, bounds);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m2359n0(C0709j1 c0709j1, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c0709j1.m2278i4(it);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m2361o0(C0709j1 c0709j1) {
        c0709j1.m2269d4();
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m2363p0(C0709j1 c0709j1, InterfaceC74590v interfaceC74590v) {
        if (c0709j1.m2261Z3()) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR.Module.Map.HotelCard.ClosedByMapClick", null, null, null, 14, null);
        }
        c0709j1.m2277h4();
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m2365q0(C0709j1 c0709j1, EGMapExternalActionsDelegate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c0709j1.m2289z4(it);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final String m2367r0(InterfaceC53426d3 interfaceC53426d3) {
        return m2373u0(interfaceC53426d3);
    }

    /* renamed from: s0 */
    public static final Unit m2369s0(Function1 function1, Function1 function12, InterfaceC20535a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof InterfaceC20535a.MapCardVisible) {
            InterfaceC20535a.MapCardVisible mapCardVisible = (InterfaceC20535a.MapCardVisible) event;
            function1.invoke(new InterfaceC0701h.MarkerClicked(mapCardVisible.getHeight()));
            function12.invoke(Integer.valueOf(mapCardVisible.getHeight()));
        } else {
            if (!Intrinsics.m123810e(event, InterfaceC20535a.a.f70595a)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(InterfaceC0701h.e.f3361a);
        }
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final String m2371t0(InterfaceC53426d3 interfaceC53426d3) {
        return m2373u0(interfaceC53426d3);
    }

    /* renamed from: u0 */
    public static final String m2373u0(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: v0 */
    public static final Unit m2375v0(InterfaceC35841c interfaceC35841c, C53097f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m2377w0(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, DestinationInput destinationInput, InterfaceC35841c interfaceC35841c, boolean z14, Function1 function1, PropertyMapConfiguration propertyMapConfiguration, C0709j1 c0709j1, Function1 function12, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m2333a0(modifier, interfaceC53426d3, destinationInput, interfaceC35841c, z14, function1, propertyMapConfiguration, c0709j1, function12, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final boolean m2379x0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y0 */
    public static final void m2381y0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z0 */
    public static final void m2383z0(final PropertySearchMapQuery.Action action, @NotNull final Function0<Unit> searchThisArea, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(searchThisArea, "searchThisArea");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-474134868);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchThisArea) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-474134868, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.SearchThisAreaButton (PropertyListingMap.kt:302)");
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-1486130183);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1486129446);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21575f.m63405d(eGDSColorThemeM63419a, C76975c.m241308e(-1013789600, true, new l(action, searchThisArea, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ae2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0725p0.m2300A0(action, searchThisArea, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
