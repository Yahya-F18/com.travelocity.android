package gr1;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2743g2;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import hr1.C32762c;
import hr1.C32763d;
import hr1.C32768i;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import jr3.C37921a;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import sb3.Option;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yq1.DynamicMapEventMetadata;
import zq1.C88277o;

/* compiled from: ProximityState.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b \u0010\u001bJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010\u001bJ\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\b¢\u0006\u0004\b+\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R+\u0010D\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u001bR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010HR/\u0010Q\u001a\u0004\u0018\u00010F2\b\u0010>\u001a\u0004\u0018\u00010F8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010@\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001d\u0010X\u001a\u00020R8\u0006¢\u0006\u0012\n\u0004\bS\u0010T\u0012\u0004\bW\u0010\u001d\u001a\u0004\bU\u0010VR+\u0010$\u001a\u00020#2\u0006\u0010>\u001a\u00020#8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010@\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010&R+\u0010\u001f\u001a\u00020\u00182\u0006\u0010>\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010@\u001a\u0004\b^\u0010B\"\u0004\b_\u0010\u001bR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00180`8\u0006¢\u0006\f\n\u0004\ba\u0010@\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010l\u001a\u00020e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010f\u001a\u0004\bk\u0010hR!\u0010o\u001a\b\u0012\u0004\u0012\u00020'0E8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010f\u001a\u0004\bm\u0010nR+\u0010u\u001a\u00020p2\u0006\u0010>\u001a\u00020p8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010@\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR+\u0010x\u001a\u00020p2\u0006\u0010>\u001a\u00020p8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010@\u001a\u0004\bv\u0010r\"\u0004\bw\u0010tR\u001b\u0010{\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010f\u001a\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010\u007fR\u0016\u0010\u0082\u0001\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b^\u0010\u0081\u0001R\u0016\u0010\u0083\u0001\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010\u0081\u0001¨\u0006\u0084\u0001"}, m122960d2 = {"Lgr1/u;", "", "Lgr1/p;", "data", "Lxv3/o0;", "coroutineScope", "Lkotlin/Function1;", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "", "requestNewCamera", "Lkotlin/Function0;", "forceMapRefresh", "Landroidx/compose/material/h3;", "snackbarHostState", "Ltz2/v;", "tracking", "Lyq1/b;", "eventMetadata", "Ll2/d;", "density", "Landroid/content/Context;", "context", "<init>", "(Lgr1/p;Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material/h3;Ltz2/v;Lyq1/b;Ll2/d;Landroid/content/Context;)V", "", "updateCamera", "T", "(Z)V", "p", "()V", "Q", "enabled", "E", "expanded", "F", "Lgr1/v;", "travelType", "H", "(Lgr1/v;)V", "Lsb3/t;", "travelTime", "G", "(Lsb3/t;)V", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgr1/p;", "u", "()Lgr1/p;", "b", "Lxv3/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "getRequestNewCamera", "()Lkotlin/jvm/functions/Function1;", "d", "Lkotlin/jvm/functions/Function0;", "e", "Landroidx/compose/material/h3;", PhoneLaunchActivity.TAG, "Ltz2/v;", "g", "Lyq1/b;", "<set-?>", "h", "Ln0/i1;", "y", "()Z", "N", "initialized", "", "Lcom/expedia/android/maps/api/MapFeature;", "i", "Ljava/util/List;", "walkPolygons", "j", "drivePolygons", "k", "t", "()Lcom/expedia/android/maps/api/MapFeature;", "K", "(Lcom/expedia/android/maps/api/MapFeature;)V", "currentPolygon", "Landroidx/compose/material/f2;", "l", "Landroidx/compose/material/f2;", "r", "()Landroidx/compose/material/f2;", "getBottomSheetState$annotations", "bottomSheetState", "m", "C", "()Lgr1/v;", "O", "n", "x", "M", "Ln0/i1;", "o", "w", "()Ln0/i1;", "dropdownExpanded", "", "Ln0/d3;", "s", "()Ljava/lang/String;", "collapsedTravelTypeLabel", "q", "A", "travelTimeLabel", "B", "()Ljava/util/List;", "travelTimeOptions", "", "D", "()I", "P", "(I)V", "walkTime", Defaults.ABLY_VERSION_PARAM, "L", "driveTime", "z", "()Lsb3/t;", "selectedTravelTimeOption", "Z", "shouldUpdateCamera", "Landroid/view/accessibility/AccessibilityManager;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Ljava/lang/String;", "somethingWentWrongMessage", "tryAgainMessage", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gr1.u */
/* loaded from: classes18.dex */
public final class C30610u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ProximityData data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<MapStates.CameraState, Unit> requestNewCamera;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> forceMapRefresh;

    /* renamed from: e, reason: from kotlin metadata */
    public final C2749h3 snackbarHostState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: g, reason: from kotlin metadata */
    public final DynamicMapEventMetadata eventMetadata;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 initialized;

    /* renamed from: i, reason: from kotlin metadata */
    public List<MapFeature> walkPolygons;

    /* renamed from: j, reason: from kotlin metadata */
    public List<MapFeature> drivePolygons;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentPolygon;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C2738f2 bottomSheetState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 travelType;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 enabled;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> dropdownExpanded;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 collapsedTravelTypeLabel;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 travelTimeLabel;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 travelTimeOptions;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 walkTime;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 driveTime;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 selectedTravelTimeOption;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean shouldUpdateCamera;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final AccessibilityManager accessibilityManager;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final String somethingWentWrongMessage;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final String tryAgainMessage;

    /* compiled from: ProximityState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.proximity.ProximityState$2", m123675f = "ProximityState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gr1.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f114389d;

        /* renamed from: e */
        public /* synthetic */ Object f114390e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C30610u.this.new a(continuation);
            aVar.f114390e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM122974b;
            MapFeature mapFeature;
            C23268a.m68194g();
            if (this.f114389d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C30610u c30610u = C30610u.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                Pair<List<MapFeature>, List<MapFeature>> pairM97259m = C32768i.m97259m(c30610u.getData());
                c30610u.walkPolygons = pairM97259m.m122970e();
                c30610u.drivePolygons = pairM97259m.m122971f();
                objM122974b = Result.m122974b(Unit.f159932a);
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            C30610u c30610u2 = C30610u.this;
            if (Result.m122977e(objM122974b) != null) {
                c30610u2.m91401Q();
            }
            C30610u c30610u3 = C30610u.this;
            if (Result.m122980h(objM122974b)) {
                List list = c30610u3.walkPolygons;
                List list2 = null;
                if (list == null) {
                    Intrinsics.m123828w("walkPolygons");
                    list = null;
                }
                if (list.size() == 3) {
                    List list3 = c30610u3.drivePolygons;
                    if (list3 == null) {
                        Intrinsics.m123828w("drivePolygons");
                        list3 = null;
                    }
                    if (list3.size() == 3) {
                        if (c30610u3.getData().getDefaultTravelType() == EnumC30611v.f114399d) {
                            List list4 = c30610u3.walkPolygons;
                            if (list4 == null) {
                                Intrinsics.m123828w("walkPolygons");
                            } else {
                                list2 = list4;
                            }
                            mapFeature = (MapFeature) list2.get(C41123b.m123979q(c30610u3.getData().getDefaultWalkTimeOption(), 0, 2));
                        } else {
                            List list5 = c30610u3.drivePolygons;
                            if (list5 == null) {
                                Intrinsics.m123828w("drivePolygons");
                            } else {
                                list2 = list5;
                            }
                            mapFeature = (MapFeature) list2.get(C41123b.m123979q(c30610u3.getData().getDefaultDriveTimeOption(), 0, 2));
                        }
                        c30610u3.m91395K(mapFeature);
                        c30610u3.m91398N(true);
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProximityState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gr1.u$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114392a;

        static {
            int[] iArr = new int[EnumC30611v.values().length];
            try {
                iArr[EnumC30611v.f114399d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30611v.f114400e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f114392a = iArr;
        }
    }

    /* compiled from: ProximityState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.proximity.ProximityState$handleExpandedChanged$1", m123675f = "ProximityState.kt", m123676l = {157}, m123677m = "invokeSuspend")
    /* renamed from: gr1.u$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f114393d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30610u.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f114393d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 bottomSheetState = C30610u.this.getBottomSheetState();
                this.f114393d = 1;
                if (bottomSheetState.m10814n(this) == objM68194g) {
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

    /* compiled from: ProximityState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.proximity.ProximityState$handleExpandedChanged$2", m123675f = "ProximityState.kt", m123676l = {159}, m123677m = "invokeSuspend")
    /* renamed from: gr1.u$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f114395d;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30610u.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f114395d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 bottomSheetState = C30610u.this.getBottomSheetState();
                this.f114395d = 1;
                if (bottomSheetState.m10810j(this) == objM68194g) {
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

    /* compiled from: ProximityState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.proximity.ProximityState$showTryAgainToast$1", m123675f = "ProximityState.kt", m123676l = {256}, m123677m = "invokeSuspend")
    /* renamed from: gr1.u$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f114397d;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30610u.this.new e(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f114397d
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.m122984b(r6)
                goto L39
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                kotlin.ResultKt.m122984b(r6)
                gr1.u r6 = gr1.C30610u.this
                androidx.compose.material.h3 r6 = gr1.C30610u.m91376g(r6)
                if (r6 == 0) goto L3c
                gr1.u r1 = gr1.C30610u.this
                java.lang.String r1 = gr1.C30610u.m91377h(r1)
                gr1.u r3 = gr1.C30610u.this
                java.lang.String r3 = gr1.C30610u.m91378i(r3)
                androidx.compose.material.f3 r4 = androidx.compose.material.EnumC2739f3.Long
                r5.f114397d = r2
                java.lang.Object r6 = r6.m10862d(r1, r3, r4, r5)
                if (r6 != r0) goto L39
                return r0
            L39:
                androidx.compose.material.i3 r6 = (androidx.compose.material.EnumC2754i3) r6
                goto L3d
            L3c:
                r6 = 0
            L3d:
                androidx.compose.material.i3 r0 = androidx.compose.material.EnumC2754i3.ActionPerformed
                if (r6 != r0) goto L4a
                gr1.u r5 = gr1.C30610u.this
                kotlin.jvm.functions.Function0 r5 = gr1.C30610u.m91375f(r5)
                r5.invoke()
            L4a:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: gr1.C30610u.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C30610u(@NotNull ProximityData data, @NotNull InterfaceC84103o0 coroutineScope, @NotNull Function1<? super MapStates.CameraState, Unit> requestNewCamera, @NotNull Function0<Unit> forceMapRefresh, C2749h3 c2749h3, @NotNull InterfaceC74590v tracking, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull InterfaceC42755d density, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(requestNewCamera, "requestNewCamera");
        Intrinsics.checkNotNullParameter(forceMapRefresh, "forceMapRefresh");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(context, "context");
        this.data = data;
        this.coroutineScope = coroutineScope;
        this.requestNewCamera = requestNewCamera;
        this.forceMapRefresh = forceMapRefresh;
        this.snackbarHostState = c2749h3;
        this.tracking = tracking;
        this.eventMetadata = dynamicMapEventMetadata;
        Boolean bool = Boolean.FALSE;
        this.initialized = C53513x2.m167685f(bool, null, 2, null);
        this.currentPolygon = C53513x2.m167685f(null, null, 2, null);
        C84086k.m264625d(coroutineScope, null, null, new a(null), 3, null);
        this.bottomSheetState = new C2738f2(EnumC2743g2.Hidden, density, null, null, true, 12, null);
        this.travelType = C53513x2.m167685f(data.getDefaultTravelType(), null, 2, null);
        this.enabled = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this.dropdownExpanded = C53513x2.m167685f(bool, null, 2, null);
        this.collapsedTravelTypeLabel = C53493s2.m167617d(new Function0() { // from class: gr1.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30610u.m91385q(this.f114360d);
            }
        });
        this.travelTimeLabel = C53493s2.m167617d(new Function0() { // from class: gr1.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30610u.m91368R(this.f114361d);
            }
        });
        this.travelTimeOptions = C53493s2.m167617d(new Function0() { // from class: gr1.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30610u.m91369S(this.f114362d);
            }
        });
        this.walkTime = C53513x2.m167685f(Integer.valueOf(data.getDefaultWalkTimeOption()), null, 2, null);
        this.driveTime = C53513x2.m167685f(Integer.valueOf(data.getDefaultDriveTimeOption()), null, 2, null);
        this.selectedTravelTimeOption = C53493s2.m167617d(new Function0() { // from class: gr1.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30610u.m91367J(this.f114363d);
            }
        });
        this.shouldUpdateCamera = true;
        Object systemService = context.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        C32762c c32762c = C32762c.f123330a;
        this.somethingWentWrongMessage = c32762c.m97238a(context);
        this.tryAgainMessage = c32762c.m97239b(context);
    }

    /* renamed from: J */
    public static final Option m91367J(C30610u c30610u) {
        int i14 = b.f114392a[c30610u.m91388C().ordinal()];
        if (i14 == 1) {
            return c30610u.m91387B().get(c30610u.m91389D());
        }
        if (i14 == 2) {
            return c30610u.m91387B().get(c30610u.m91408v());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: R */
    public static final String m91368R(C30610u c30610u) {
        return !c30610u.m91410x() ? c30610u.data.getOffLabel() : c30610u.m91412z().getLabel();
    }

    /* renamed from: S */
    public static final List m91369S(C30610u c30610u) {
        List<String> listM91366x;
        int i14 = b.f114392a[c30610u.m91388C().ordinal()];
        if (i14 == 1) {
            listM91366x = c30610u.data.m91366x();
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listM91366x = c30610u.data.m91351i();
        }
        List<String> list = listM91366x;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (String str : list) {
            arrayList.add(new Option(str, str));
        }
        return arrayList;
    }

    /* renamed from: q */
    public static final String m91385q(C30610u c30610u) {
        int i14 = b.f114392a[c30610u.m91388C().ordinal()];
        if (i14 == 1) {
            return c30610u.data.getCollapsedWalkTimeLabel();
        }
        if (i14 == 2) {
            return c30610u.data.getCollapsedDriveTimeLabel();
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: A */
    public final String m91386A() {
        return (String) this.travelTimeLabel.getValue();
    }

    @NotNull
    /* renamed from: B */
    public final List<Option> m91387B() {
        return (List) this.travelTimeOptions.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: C */
    public final EnumC30611v m91388C() {
        return (EnumC30611v) this.travelType.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public final int m91389D() {
        return ((Number) this.walkTime.getValue()).intValue();
    }

    /* renamed from: E */
    public final void m91390E(boolean enabled) {
        m91397M(enabled);
        C32763d.m97242c(this.tracking, this.eventMetadata, enabled);
        m91402T(false);
    }

    /* renamed from: F */
    public final void m91391F(boolean expanded) {
        if (expanded) {
            C84086k.m264625d(this.coroutineScope, null, null, new c(null), 3, null);
        } else {
            C84086k.m264625d(this.coroutineScope, null, null, new d(null), 3, null);
        }
    }

    /* renamed from: G */
    public final void m91392G(@NotNull Option travelTime) {
        Intrinsics.checkNotNullParameter(travelTime, "travelTime");
        C32763d.m97241b(this.tracking, this.eventMetadata, travelTime.getLabel());
        int i14 = b.f114392a[m91388C().ordinal()];
        if (i14 == 1) {
            m91400P(m91387B().indexOf(travelTime));
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m91396L(m91387B().indexOf(travelTime));
        }
        m91402T(true);
    }

    /* renamed from: H */
    public final void m91393H(@NotNull EnumC30611v travelType) {
        Intrinsics.checkNotNullParameter(travelType, "travelType");
        m91399O(travelType);
        C32763d.m97240a(this.tracking, this.eventMetadata, travelType);
        m91402T(true);
        this.dropdownExpanded.setValue(Boolean.FALSE);
    }

    /* renamed from: I */
    public final void m91394I() {
        this.shouldUpdateCamera = false;
    }

    /* renamed from: K */
    public final void m91395K(MapFeature mapFeature) {
        this.currentPolygon.setValue(mapFeature);
    }

    /* renamed from: L */
    public final void m91396L(int i14) {
        this.driveTime.setValue(Integer.valueOf(i14));
    }

    /* renamed from: M */
    public final void m91397M(boolean z14) {
        this.enabled.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public final void m91398N(boolean z14) {
        this.initialized.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public final void m91399O(EnumC30611v enumC30611v) {
        this.travelType.setValue(enumC30611v);
    }

    /* renamed from: P */
    public final void m91400P(int i14) {
        this.walkTime.setValue(Integer.valueOf(i14));
    }

    /* renamed from: Q */
    public final void m91401Q() {
        C84086k.m264625d(this.coroutineScope, null, null, new e(null), 3, null);
    }

    /* renamed from: T */
    public final void m91402T(boolean updateCamera) {
        MapFeature mapFeatureM91406t;
        MapStates.CameraState.CameraBounds cameraBoundsM97258l;
        MapFeature mapFeature = null;
        List<MapFeature> list = null;
        List<MapFeature> list2 = null;
        if (m91410x()) {
            int i14 = b.f114392a[m91388C().ordinal()];
            if (i14 == 1) {
                List<MapFeature> list3 = this.walkPolygons;
                if (list3 == null) {
                    Intrinsics.m123828w("walkPolygons");
                } else {
                    list2 = list3;
                }
                mapFeature = list2.get(m91389D());
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                List<MapFeature> list4 = this.drivePolygons;
                if (list4 == null) {
                    Intrinsics.m123828w("drivePolygons");
                } else {
                    list = list4;
                }
                mapFeature = list.get(m91408v());
            }
        }
        m91395K(mapFeature);
        if (updateCamera && this.shouldUpdateCamera && (mapFeatureM91406t = m91406t()) != null && (cameraBoundsM97258l = C32768i.m97258l(mapFeatureM91406t)) != null) {
            this.requestNewCamera.invoke(cameraBoundsM97258l);
        }
        m91403p();
    }

    /* renamed from: p */
    public final void m91403p() {
        String polygonUpdatedAnnouncementMode0;
        AccessibilityEvent accessibilityEventM277814a;
        int i14 = b.f114392a[m91388C().ordinal()];
        if (i14 == 1) {
            polygonUpdatedAnnouncementMode0 = this.data.getPolygonUpdatedAnnouncementMode0();
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            polygonUpdatedAnnouncementMode0 = this.data.getPolygonUpdatedAnnouncementMode1();
        }
        if (this.accessibilityManager.isEnabled() && m91406t() != null && StringsKt.m130301U(polygonUpdatedAnnouncementMode0, "{increment}", false, 2, null)) {
            String string = C37921a.m113653e(polygonUpdatedAnnouncementMode0).m113662l("increment", m91386A()).m113657b().toString();
            if (Build.VERSION.SDK_INT < 30) {
                accessibilityEventM277814a = AccessibilityEvent.obtain(Http2.INITIAL_MAX_FRAME_SIZE);
                accessibilityEventM277814a.setClassName(C30610u.class.getName());
                accessibilityEventM277814a.getText().add(string);
            } else {
                accessibilityEventM277814a = C88277o.m277814a(Http2.INITIAL_MAX_FRAME_SIZE);
                accessibilityEventM277814a.getText().add(string);
            }
            this.accessibilityManager.sendAccessibilityEvent(accessibilityEventM277814a);
        }
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final C2738f2 getBottomSheetState() {
        return this.bottomSheetState;
    }

    @NotNull
    /* renamed from: s */
    public final String m91405s() {
        return (String) this.collapsedTravelTypeLabel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final MapFeature m91406t() {
        return (MapFeature) this.currentPolygon.getValue();
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final ProximityData getData() {
        return this.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public final int m91408v() {
        return ((Number) this.driveTime.getValue()).intValue();
    }

    @NotNull
    /* renamed from: w */
    public final InterfaceC53449i1<Boolean> m91409w() {
        return this.dropdownExpanded;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public final boolean m91410x() {
        return ((Boolean) this.enabled.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public final boolean m91411y() {
        return ((Boolean) this.initialized.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: z */
    public final Option m91412z() {
        return (Option) this.selectedTravelTimeOption.getValue();
    }
}
