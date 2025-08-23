package yq1;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.runtime.InterfaceC3048a;
import br1.C6914h;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGClusterClickedListener;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapCameraMoveEndedListener;
import com.expedia.android.maps.api.EGMapCameraMoveStartedListener;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.EGMapPointOfInterestClickedListener;
import com.expedia.android.maps.api.EGPointOfInterest;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.android.maps.compose.EGMapEvent;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.android.maps.presenter.EGMapExternalAction;
import com.expedia.android.maps.view.MapProviderConfig;
import com.p063eg.clickstream.serde.Key;
import cr1.InterfaceC20535a;
import du3.C23268a;
import gr1.C30610u;
import java.util.List;
import java.util.Locale;
import k31.MapContentPresented;
import ke.EgdsBasicMap;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http.StatusLine;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zq1.InterfaceC88264b;
import zv3.InterfaceC88748g;

/* compiled from: DynamicMap.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÏ\u0001\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aÏ\u0001\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b!\u0010\"\u001aE\u0010)\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&H\u0001¢\u0006\u0004\b)\u0010*¨\u00062²\u0006\u000e\u0010+\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010-\u001a\u0004\u0018\u00010,8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010/\u001a\u0004\u0018\u00010.8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lke/n0;", "egdsBasicMap", "Lyq1/h0;", "properties", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "configuration", "Lyq1/b;", "eventMetadata", "", "animateInitialCamera", "isMapVisible", "", "selectedFeatureId", "contentDescription", "Landroidx/compose/foundation/layout/f1;", "mapPadding", "mergeDescendants", "Landroidx/compose/material/h3;", "snackbarHostState", "Lkotlin/Function0;", "", "cardContent", "Lkotlin/Function1;", "Lcr1/a;", "cardEvent", "forceMapRefresh", "Lzv3/g;", "Lcom/expedia/android/maps/compose/EGMapEvent;", Key.EVENTS, "w", "(Lke/n0;Lyq1/h0;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lyq1/b;ZZLjava/lang/String;Ljava/lang/String;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/material/h3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lzv3/g;Landroidx/compose/runtime/a;III)V", "Lyq1/a;", "mapData", "x", "(Lyq1/a;Lyq1/h0;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lyq1/b;ZZLjava/lang/String;Ljava/lang/String;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/material/h3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lzv3/g;Landroidx/compose/runtime/a;III)V", "egMapConfiguration", "Lcom/expedia/android/maps/api/Bounds;", "visibleMapBounds", "Ln0/i1;", "Lk31/g;", "visibleMapContent", "Y", "(Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lyq1/b;ZLcom/expedia/android/maps/api/Bounds;Ln0/i1;Landroidx/compose/runtime/a;II)V", "cameraMoveOnGoing", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "cameraState", "Lcom/expedia/android/maps/api/EGCameraState;", "currentCameraState", "wasMapVisible", "mapPresentedTracked", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yq1.f0 */
/* loaded from: classes18.dex */
public final class C85920f0 {

    /* compiled from: DynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$DynamicMap$6$1", m123675f = "DynamicMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yq1.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354320d;

        /* renamed from: e */
        public final /* synthetic */ DynamicMapData f354321e;

        /* renamed from: f */
        public final /* synthetic */ boolean f354322f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f354323g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<MapStates.CameraState> f354324h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DynamicMapData dynamicMapData, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<MapStates.CameraState> interfaceC53449i12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f354321e = dynamicMapData;
            this.f354322f = z14;
            this.f354323g = interfaceC53449i1;
            this.f354324h = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f354321e, this.f354322f, this.f354323g, this.f354324h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f354320d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!C85920f0.m269834z(this.f354323g)) {
                C85920f0.m269772C(this.f354324h, C85926i0.f354368a.m269842a(this.f354321e, this.f354322f));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$DynamicMap$7$1", m123675f = "DynamicMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yq1.f0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354325d;

        /* renamed from: e */
        public final /* synthetic */ String f354326e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f354327f;

        /* renamed from: g */
        public final /* synthetic */ List<MapFeature> f354328g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC88748g<EGMapEvent> f354329h;

        /* compiled from: DynamicMap.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$DynamicMap$7$1$1", m123675f = "DynamicMap.kt", m123676l = {291}, m123677m = "invokeSuspend")
        /* renamed from: yq1.f0$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f354330d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC88748g<EGMapEvent> f354331e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC88748g<EGMapEvent> interfaceC88748g, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f354331e = interfaceC88748g;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f354331e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f354330d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC88748g<EGMapEvent> interfaceC88748g = this.f354331e;
                    EGMapEvent.FeatureDeselect featureDeselect = EGMapEvent.FeatureDeselect.INSTANCE;
                    this.f354330d = 1;
                    if (interfaceC88748g.mo136340t(featureDeselect, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: DynamicMap.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$DynamicMap$7$1$2$1", m123675f = "DynamicMap.kt", m123676l = {294}, m123677m = "invokeSuspend")
        /* renamed from: yq1.f0$b$b, reason: collision with other inner class name */
        public static final class C90343b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f354332d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC88748g<EGMapEvent> f354333e;

            /* renamed from: f */
            public final /* synthetic */ MapFeature f354334f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90343b(InterfaceC88748g<EGMapEvent> interfaceC88748g, MapFeature mapFeature, Continuation<? super C90343b> continuation) {
                super(2, continuation);
                this.f354333e = interfaceC88748g;
                this.f354334f = mapFeature;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90343b(this.f354333e, this.f354334f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f354332d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC88748g<EGMapEvent> interfaceC88748g = this.f354333e;
                    EGMapEvent.FeatureSelect featureSelect = new EGMapEvent.FeatureSelect(this.f354334f);
                    this.f354332d = 1;
                    if (interfaceC88748g.mo136340t(featureSelect, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90343b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, InterfaceC84103o0 interfaceC84103o0, List<MapFeature> list, InterfaceC88748g<EGMapEvent> interfaceC88748g, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f354326e = str;
            this.f354327f = interfaceC84103o0;
            this.f354328g = list;
            this.f354329h = interfaceC88748g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f354326e, this.f354327f, this.f354328g, this.f354329h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f354325d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            String str = this.f354326e;
            if (str == null) {
                C84086k.m264625d(this.f354327f, null, null, new a(this.f354329h, null), 3, null);
            } else {
                MapFeature mapFeatureM269845d = C85926i0.f354368a.m269845d(this.f354328g, str);
                if (mapFeatureM269845d != null) {
                    C84086k.m264625d(this.f354327f, null, null, new C90343b(this.f354329h, mapFeatureM269845d, null), 3, null);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$DynamicMap$8$1$1", m123675f = "DynamicMap.kt", m123676l = {StatusLine.HTTP_TEMP_REDIRECT}, m123677m = "invokeSuspend")
    /* renamed from: yq1.f0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354335d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC88748g<EGMapEvent> f354336e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC88748g<EGMapEvent> interfaceC88748g, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f354336e = interfaceC88748g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f354336e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354335d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g<EGMapEvent> interfaceC88748g = this.f354336e;
                EGMapEvent.FeatureDeselect featureDeselect = EGMapEvent.FeatureDeselect.INSTANCE;
                this.f354335d = 1;
                if (interfaceC88748g.mo136340t(featureDeselect, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$DynamicMap$9$4$1$1", m123675f = "DynamicMap.kt", m123676l = {385}, m123677m = "invokeSuspend")
    /* renamed from: yq1.f0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354337d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC88748g<EGMapEvent> f354338e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC88748g<EGMapEvent> interfaceC88748g, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f354338e = interfaceC88748g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f354338e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354337d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g<EGMapEvent> interfaceC88748g = this.f354338e;
                EGMapEvent.FeatureDeselect featureDeselect = EGMapEvent.FeatureDeselect.INSTANCE;
                this.f354337d = 1;
                if (interfaceC88748g.mo136340t(featureDeselect, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DynamicMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yq1.f0$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<EGCameraState, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C6914h f354339d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<EGCameraState> f354340e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C6914h c6914h, InterfaceC53449i1<EGCameraState> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "updateCurrentCameraState", "DynamicMap$updateCurrentCameraState(Lcom/eg/shareduicomponents/common/map/mapcard/presentation/MapCardState;Landroidx/compose/runtime/MutableState;Lcom/expedia/android/maps/api/EGCameraState;)V", 0);
            this.f354339d = c6914h;
            this.f354340e = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EGCameraState eGCameraState) {
            m269835r(eGCameraState);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m269835r(EGCameraState p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C85920f0.m269793X(this.f354339d, this.f354340e, p04);
        }
    }

    /* compiled from: DynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$MapTracking$2$1", m123675f = "DynamicMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yq1.f0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354341d;

        /* renamed from: e */
        public final /* synthetic */ boolean f354342e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f354343f;

        /* renamed from: g */
        public final /* synthetic */ DynamicMapEventMetadata f354344g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f354345h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z14, InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f354342e = z14;
            this.f354343f = interfaceC74590v;
            this.f354344g = dynamicMapEventMetadata;
            this.f354345h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f354342e, this.f354343f, this.f354344g, this.f354345h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f354341d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C85920f0.m269797a0(this.f354345h) && !this.f354342e) {
                C85917e.m269755j(this.f354343f, this.f354344g);
            }
            C85920f0.m269799b0(this.f354345h, this.f354342e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$MapTracking$4$1", m123675f = "DynamicMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yq1.f0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354346d;

        /* renamed from: e */
        public final /* synthetic */ boolean f354347e;

        /* renamed from: f */
        public final /* synthetic */ Bounds f354348f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f354349g;

        /* renamed from: h */
        public final /* synthetic */ DynamicMapEventMetadata f354350h;

        /* renamed from: i */
        public final /* synthetic */ boolean f354351i;

        /* renamed from: j */
        public final /* synthetic */ EGMapConfiguration f354352j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f354353k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, Bounds bounds, InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, boolean z15, EGMapConfiguration eGMapConfiguration, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f354347e = z14;
            this.f354348f = bounds;
            this.f354349g = interfaceC74590v;
            this.f354350h = dynamicMapEventMetadata;
            this.f354351i = z15;
            this.f354352j = eGMapConfiguration;
            this.f354353k = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f354347e, this.f354348f, this.f354349g, this.f354350h, this.f354351i, this.f354352j, this.f354353k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f354346d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f354347e && this.f354348f != null && !C85920f0.m269803d0(this.f354353k)) {
                C85920f0.m269805e0(this.f354353k, true);
                C85917e.m269758m(this.f354349g, this.f354350h, this.f354351i ? this.f354352j.getMapProvider() == MapProviderConfig.GOOGLE ? this.f354352j.getStyleConfiguration().getGoogleMapDarkStyleId() : this.f354352j.getStyleConfiguration().getMapboxDarkStyleId() : this.f354352j.getMapProvider() == MapProviderConfig.GOOGLE ? this.f354352j.getStyleConfiguration().getGoogleMapStyleId() : this.f354352j.getStyleConfiguration().getMapboxStyleId(), this.f354348f);
            }
            if (!this.f354347e) {
                C85920f0.m269805e0(this.f354353k, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.DynamicMapKt$MapTracking$5$1", m123675f = "DynamicMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yq1.f0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354354d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<MapContentPresented> f354355e;

        /* renamed from: f */
        public final /* synthetic */ boolean f354356f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f354357g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC53449i1<MapContentPresented> interfaceC53449i1, boolean z14, InterfaceC74590v interfaceC74590v, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f354355e = interfaceC53449i1;
            this.f354356f = z14;
            this.f354357g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f354355e, this.f354356f, this.f354357g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f354354d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            MapContentPresented value = this.f354355e.getValue();
            if (this.f354356f && value != null) {
                InterfaceC74590v.a.m234668b(this.f354357g, value, null, 2, null);
                this.f354355e.setValue(null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"yq1/f0$i", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yq1.f0$i */
    public static final class i implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC74590v f354358a;

        /* renamed from: b */
        public final /* synthetic */ DynamicMapEventMetadata f354359b;

        public i(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata) {
            this.f354358a = interfaceC74590v;
            this.f354359b = dynamicMapEventMetadata;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C85917e.m269755j(this.f354358a, this.f354359b);
        }
    }

    /* renamed from: A */
    public static final void m269770A(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public static final MapStates.CameraState m269771B(InterfaceC53449i1<MapStates.CameraState> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: C */
    public static final void m269772C(InterfaceC53449i1<MapStates.CameraState> interfaceC53449i1, MapStates.CameraState cameraState) {
        interfaceC53449i1.setValue(cameraState);
    }

    /* renamed from: D */
    public static final Unit m269773D(InterfaceC53449i1 interfaceC53449i1, MapStates.CameraState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m269772C(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final EGCameraState m269774E(InterfaceC53449i1<EGCameraState> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: F */
    public static final void m269775F(InterfaceC53449i1<EGCameraState> interfaceC53449i1, EGCameraState eGCameraState) {
        interfaceC53449i1.setValue(eGCameraState);
    }

    /* renamed from: G */
    public static final Unit m269776G() {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m269777H(InterfaceC53449i1 interfaceC53449i1, MapContentPresented it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I */
    public static final void m269778I(C30610u c30610u, Ref.ObjectRef objectRef, InterfaceC53449i1 interfaceC53449i1, CameraMoveReason it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m269770A(interfaceC53449i1, true);
        if (it == CameraMoveReason.USER && c30610u != null) {
            c30610u.m91394I();
        }
        EGMapCameraMoveStartedListener cameraMoveStartedListener = ((EGMapConfiguration) objectRef.f160328d).getCameraMoveStartedListener();
        if (cameraMoveStartedListener != null) {
            cameraMoveStartedListener.onCameraMoveStarted(it);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J */
    public static final void m269779J(Ref.ObjectRef objectRef, InterfaceC53449i1 interfaceC53449i1, C6914h c6914h, InterfaceC53449i1 interfaceC53449i12, EGCameraState cameraState, CameraMoveReason cameraMoveReason) {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(cameraMoveReason, "cameraMoveReason");
        m269770A(interfaceC53449i1, false);
        m269793X(c6914h, interfaceC53449i12, cameraState);
        EGMapCameraMoveEndedListener cameraMoveEndedListener = ((EGMapConfiguration) objectRef.f160328d).getCameraMoveEndedListener();
        if (cameraMoveEndedListener != null) {
            cameraMoveEndedListener.onCameraMoveEnded(cameraState, cameraMoveReason);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    public static final void m269780K(C6914h c6914h, Ref.ObjectRef objectRef, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c6914h.m29696f();
        EGMapClickedListener mapClickListener = ((EGMapConfiguration) objectRef.f160328d).getMapClickListener();
        if (mapClickListener != null) {
            mapClickListener.onMapClick(it);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L */
    public static final void m269781L(DynamicMapProperties dynamicMapProperties, C6914h c6914h, Ref.ObjectRef objectRef, MapFeature feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (feature.get_qualifiers().contains("GAIA_PLACE") && dynamicMapProperties.getEnablePlaceOfInterest()) {
            EGLatLng latLng = feature.getLatLng();
            if (latLng != null) {
                c6914h.m29697g(feature.getId(), latLng);
            }
        } else if (feature.get_qualifiers().contains("GOOGLE_PLACE") && dynamicMapProperties.getEnablePlaceOfInterest()) {
            EGLatLng latLng2 = feature.getLatLng();
            if (latLng2 != null) {
                c6914h.m29698h(feature.getId(), latLng2);
            }
        } else {
            c6914h.m29696f();
        }
        EGMapFeatureClickedListener mapFeatureClickedListener = ((EGMapConfiguration) objectRef.f160328d).getMapFeatureClickedListener();
        if (mapFeatureClickedListener != null) {
            mapFeatureClickedListener.onMapFeatureClick(feature);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: M */
    public static final void m269782M(C6914h c6914h, Ref.ObjectRef objectRef, EGMapCluster it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c6914h.m29696f();
        EGClusterClickedListener clusterClickedListener = ((EGMapConfiguration) objectRef.f160328d).getClusterClickedListener();
        if (clusterClickedListener != null) {
            clusterClickedListener.onClusterClick(it);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public static final void m269783N(DynamicMapProperties dynamicMapProperties, C6914h c6914h, DynamicMapEventMetadata dynamicMapEventMetadata, Ref.ObjectRef objectRef, InterfaceC74590v interfaceC74590v, EGPointOfInterest poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        if (dynamicMapProperties.getEnablePlaceOfInterest()) {
            c6914h.m29698h(poi.getPlaceId(), poi.getLatLng());
            if (dynamicMapEventMetadata != null) {
                C85917e.m269757l(interfaceC74590v, dynamicMapEventMetadata, poi.getPlaceId(), C41062e.m123518e("GOOGLE_PLACE"));
            }
        }
        EGMapPointOfInterestClickedListener pointOfInterestClickedListener = ((EGMapConfiguration) objectRef.f160328d).getPointOfInterestClickedListener();
        if (pointOfInterestClickedListener != null) {
            pointOfInterestClickedListener.onPointOfInterestClicked(poi);
        }
    }

    /* renamed from: O */
    public static final void m269784O(InterfaceC84103o0 interfaceC84103o0, InterfaceC88748g interfaceC88748g, EGMapExternalAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof EGMapExternalAction.ClearSelectedMapFeature) {
            C84086k.m264625d(interfaceC84103o0, null, null, new c(interfaceC88748g, null), 3, null);
        }
    }

    /* renamed from: P */
    public static final Unit m269785P(EgdsBasicMap egdsBasicMap, DynamicMapProperties dynamicMapProperties, EGMapConfiguration eGMapConfiguration, DynamicMapEventMetadata dynamicMapEventMetadata, boolean z14, boolean z15, String str, String str2, InterfaceC2006f1 interfaceC2006f1, boolean z16, C2749h3 c2749h3, Function2 function2, Function1 function1, Function0 function0, InterfaceC88748g interfaceC88748g, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m269831w(egdsBasicMap, dynamicMapProperties, eGMapConfiguration, dynamicMapEventMetadata, z14, z15, str, str2, interfaceC2006f1, z16, c2749h3, function2, function1, function0, interfaceC88748g, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final EGCameraState m269786Q(InterfaceC53449i1 interfaceC53449i1) {
        return m269774E(interfaceC53449i1);
    }

    /* renamed from: R */
    public static final Unit m269787R(InterfaceC53449i1 interfaceC53449i1, MapStates.CameraState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m269772C(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m269788S(InterfaceC88264b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m123810e(event, InterfaceC88264b.a.f365235a) || Intrinsics.m123810e(event, InterfaceC88264b.b.f365236a)) {
            return Unit.f159932a;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: T */
    public static final Unit m269789T(InterfaceC84103o0 interfaceC84103o0, Function1 function1, InterfaceC88748g interfaceC88748g, InterfaceC20535a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof InterfaceC20535a.MapCardVisible) && ((InterfaceC20535a.MapCardVisible) event).getClearSelectedMarker()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new d(interfaceC88748g, null), 3, null);
        }
        function1.invoke(event);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m269790U(DynamicMapData dynamicMapData, DynamicMapProperties dynamicMapProperties, EGMapConfiguration eGMapConfiguration, DynamicMapEventMetadata dynamicMapEventMetadata, boolean z14, boolean z15, String str, String str2, InterfaceC2006f1 interfaceC2006f1, boolean z16, C2749h3 c2749h3, Function2 function2, Function1 function1, Function0 function0, InterfaceC88748g interfaceC88748g, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m269832x(dynamicMapData, dynamicMapProperties, eGMapConfiguration, dynamicMapEventMetadata, z14, z15, str, str2, interfaceC2006f1, z16, c2749h3, function2, function1, function0, interfaceC88748g, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m269791V(InterfaceC20535a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m269792W() {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m269793X(C6914h c6914h, InterfaceC53449i1<EGCameraState> interfaceC53449i1, EGCameraState eGCameraState) {
        m269775F(interfaceC53449i1, eGCameraState);
        c6914h.m29694d(eGCameraState.getBounds().getBounds());
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269794Y(@org.jetbrains.annotations.NotNull final com.expedia.android.maps.api.configuration.EGMapConfiguration r23, yq1.DynamicMapEventMetadata r24, boolean r25, com.expedia.android.maps.api.Bounds r26, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<k31.MapContentPresented> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yq1.C85920f0.m269794Y(com.expedia.android.maps.api.configuration.EGMapConfiguration, yq1.b, boolean, com.expedia.android.maps.api.Bounds, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Z */
    public static final Unit m269795Z(EGMapConfiguration eGMapConfiguration, DynamicMapEventMetadata dynamicMapEventMetadata, boolean z14, Bounds bounds, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269794Y(eGMapConfiguration, dynamicMapEventMetadata, z14, bounds, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final boolean m269797a0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: b0 */
    public static final void m269799b0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: c0 */
    public static final InterfaceC53418c0 m269801c0(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, EGMapConfiguration eGMapConfiguration, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        String lowerCase = eGMapConfiguration.getMapProvider().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        C85917e.m269756k(interfaceC74590v, dynamicMapEventMetadata, lowerCase, dynamicMapEventMetadata.getSelectionId(), dynamicMapEventMetadata.getSelectionId() != null ? dynamicMapEventMetadata.getProductType() : null);
        return new i(interfaceC74590v, dynamicMapEventMetadata);
    }

    /* renamed from: d0 */
    public static final boolean m269803d0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e0 */
    public static final void m269805e0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f0 */
    public static final Unit m269807f0(EGMapConfiguration eGMapConfiguration, DynamicMapEventMetadata dynamicMapEventMetadata, boolean z14, Bounds bounds, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269794Y(eGMapConfiguration, dynamicMapEventMetadata, z14, bounds, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269831w(@org.jetbrains.annotations.NotNull final ke.EgdsBasicMap r43, yq1.DynamicMapProperties r44, com.expedia.android.maps.api.configuration.EGMapConfiguration r45, yq1.DynamicMapEventMetadata r46, boolean r47, boolean r48, java.lang.String r49, java.lang.String r50, androidx.compose.foundation.layout.InterfaceC2006f1 r51, boolean r52, androidx.compose.material.C2749h3 r53, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r54, kotlin.jvm.functions.Function1<? super cr1.InterfaceC20535a, kotlin.Unit> r55, kotlin.jvm.functions.Function0<kotlin.Unit> r56, zv3.InterfaceC88748g<com.expedia.android.maps.compose.EGMapEvent> r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yq1.C85920f0.m269831w(ke.n0, yq1.h0, com.expedia.android.maps.api.configuration.EGMapConfiguration, yq1.b, boolean, boolean, java.lang.String, java.lang.String, androidx.compose.foundation.layout.f1, boolean, androidx.compose.material.h3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, zv3.g, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0a30  */
    /* JADX WARN: Removed duplicated region for block: B:396:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e  */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, com.expedia.android.maps.api.configuration.EGMapConfiguration] */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, com.expedia.android.maps.api.configuration.EGMapConfiguration] */
    @kotlin.jvm.JvmOverloads
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269832x(@org.jetbrains.annotations.NotNull final yq1.DynamicMapData r80, yq1.DynamicMapProperties r81, com.expedia.android.maps.api.configuration.EGMapConfiguration r82, yq1.DynamicMapEventMetadata r83, boolean r84, boolean r85, java.lang.String r86, java.lang.String r87, androidx.compose.foundation.layout.InterfaceC2006f1 r88, boolean r89, androidx.compose.material.C2749h3 r90, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r91, kotlin.jvm.functions.Function1<? super cr1.InterfaceC20535a, kotlin.Unit> r92, kotlin.jvm.functions.Function0<kotlin.Unit> r93, zv3.InterfaceC88748g<com.expedia.android.maps.compose.EGMapEvent> r94, androidx.compose.runtime.InterfaceC3048a r95, final int r96, final int r97, final int r98) {
        /*
            Method dump skipped, instructions count: 2630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yq1.C85920f0.m269832x(yq1.a, yq1.h0, com.expedia.android.maps.api.configuration.EGMapConfiguration, yq1.b, boolean, boolean, java.lang.String, java.lang.String, androidx.compose.foundation.layout.f1, boolean, androidx.compose.material.h3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, zv3.g, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m269833y(InterfaceC20535a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final boolean m269834z(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }
}
