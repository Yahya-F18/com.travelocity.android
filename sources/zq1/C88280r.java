package zq1;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.material.C2749h3;
import ar1.C5115a;
import ar1.C5116b;
import ar1.C5117c;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.BoundsExhaustive;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePrediction;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import ir1.EnumC35430a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.UUID;
import jr1.C37913d;
import jr3.C37921a;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41080w;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import tz2.InterfaceC74590v;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import yq1.DynamicMapEventMetadata;

/* compiled from: CustomPlacesState.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0001\u0018\u0000 .2\u00020\u0001:\u00012Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u001d\u0010&\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\r2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0#H\u0000¢\u0006\u0004\b)\u0010'J\r\u0010*\u001a\u00020\r¢\u0006\u0004\b*\u0010 J\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R \u0010A\u001a\b\u0012\u0004\u0012\u00020$0<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R!\u0010G\u001a\b\u0012\u0004\u0012\u00020B0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR+\u0010\\\u001a\u00020T2\u0006\u0010U\u001a\u00020T8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R+\u0010`\u001a\u00020T2\u0006\u0010U\u001a\u00020T8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010W\u001a\u0004\b^\u0010Y\"\u0004\b_\u0010[R\u0014\u0010b\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010aR\u0014\u0010c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010aR\u0014\u0010e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010aR\u0014\u0010f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010aR\u0014\u0010g\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010a¨\u0006h"}, m122960d2 = {"Lzq1/r;", "", "Lzq1/a;", "entry", "Lyq1/b;", "eventMetadata", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "Lcom/expedia/android/maps/api/EGCameraState;", "cameraStateProvider", "Lkotlin/Function1;", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "", "requestNewCamera", "Landroidx/compose/material/h3;", "snackbarHostState", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lzq1/a;Lyq1/b;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/h3;Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "target", "B", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;)V", "", "placeName", "n", "(Ljava/lang/String;)V", "A", "()V", "coordinates", "w", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "customPlaces", "D", "(Ljava/util/List;)V", "newSelections", "C", "x", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzq1/a;", "s", "()Lzq1/a;", "b", "Lyq1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltz2/v;", "d", "Lkotlin/jvm/functions/Function0;", "q", "()Lkotlin/jvm/functions/Function0;", "e", "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "Landroidx/compose/material/h3;", "Ly0/v;", "g", "Ly0/v;", Defaults.ABLY_VERSION_PARAM, "()Ly0/v;", "selections", "Lcom/expedia/android/maps/api/MapFeature;", "h", "Ln0/d3;", "t", "()Ljava/util/List;", "features", "Lxv3/o0;", "i", "Lxv3/o0;", "scope", "Lar1/b;", "j", "Lar1/b;", "persistence", "Landroid/view/accessibility/AccessibilityManager;", "k", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "", "<set-?>", "l", "Ln0/i1;", "u", "()Z", "z", "(Z)V", "savedPlacesLoaded", "m", "r", "y", "dialogOpen", "Ljava/lang/String;", "outOfViewToastMessage", "outOfViewToastCTAText", "p", "addedToMapMessage", "errorToastMessage", "errorToastCTAText", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq1.r */
/* loaded from: classes18.dex */
public final class C88280r {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t */
    public static final int f365282t = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC88263a entry;

    /* renamed from: b, reason: from kotlin metadata */
    public final DynamicMapEventMetadata eventMetadata;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<EGCameraState> cameraStateProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<MapStates.CameraState, Unit> requestNewCamera;

    /* renamed from: f, reason: from kotlin metadata */
    public final C2749h3 snackbarHostState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<SuggestionV4> selections;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 features;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C5116b persistence;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AccessibilityManager accessibilityManager;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 savedPlacesLoaded;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 dialogOpen;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String outOfViewToastMessage;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String outOfViewToastCTAText;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String addedToMapMessage;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final String errorToastMessage;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final String errorToastCTAText;

    /* compiled from: CustomPlacesState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zq1.r$a */
    public static final class a implements Function0 {

        /* renamed from: d */
        public static final a f365301d = new a();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: CustomPlacesState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.customplaces.presentation.CustomPlacesState$3", m123675f = "CustomPlacesState.kt", m123676l = {142}, m123677m = "invokeSuspend")
    /* renamed from: zq1.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365302d;

        /* compiled from: CustomPlacesState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.customplaces.presentation.CustomPlacesState$3$1", m123675f = "CustomPlacesState.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: zq1.r$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f365304d;

            /* renamed from: e */
            public final /* synthetic */ C88280r f365305e;

            /* renamed from: f */
            public final /* synthetic */ List<SuggestionV4> f365306f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C88280r c88280r, List<SuggestionV4> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f365305e = c88280r;
                this.f365306f = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f365305e, this.f365306f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f365304d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f365305e.m277840v().addAll(this.f365306f);
                this.f365305e.m277844z(true);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C88280r.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f365302d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<SuggestionV4> listM24107b = C88280r.this.persistence.m24107b();
                AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
                a aVar = new a(C88280r.this, listM24107b, null);
                this.f365302d = 1;
                if (C84078i.m264606g(abstractC84089k2M264496c, aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CustomPlacesState.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00040\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lzq1/r$c;", "", "<init>", "()V", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "Lcom/expedia/android/maps/api/MapFeature;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;)Lcom/expedia/android/maps/api/MapFeature;", "", "d", "(Ljava/util/List;)Ljava/util/List;", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "Lcom/expedia/android/maps/api/EGLatLng;", "b", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;)Lcom/expedia/android/maps/api/EGLatLng;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "GAIA_PLACE_QUALIFIER", "Ljava/lang/String;", "GOOGLE_PLACE_QUALIFIER", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zq1.r$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m277846a() {
            return C41080w.m123628d(EnumC35430a.f135338E.getValue());
        }

        /* renamed from: b */
        public final EGLatLng m277847b(@NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "<this>");
            if (coordinates.getLat() == null || coordinates.getLong() == null) {
                return null;
            }
            return new EGLatLng(Double.parseDouble(coordinates.getLat()), Double.parseDouble(coordinates.getLong()));
        }

        /* renamed from: c */
        public final MapFeature m277848c(@NotNull SuggestionV4 suggestionV4) {
            String placeId;
            Intrinsics.checkNotNullParameter(suggestionV4, "<this>");
            Coordinates coordinates = suggestionV4.getCoordinates();
            if (coordinates == null) {
                return null;
            }
            boolean z14 = suggestionV4.getGaiaId() != null;
            if (z14) {
                placeId = suggestionV4.getGaiaId();
            } else {
                GooglePrediction googlePrediction = suggestionV4.getGooglePrediction();
                placeId = googlePrediction != null ? googlePrediction.getPlaceId() : null;
            }
            if (placeId == null) {
                placeId = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(placeId, "toString(...)");
            }
            String str = placeId;
            Companion companion = C88280r.INSTANCE;
            EGLatLng eGLatLngM277847b = companion.m277847b(coordinates);
            MapFeature.Type type = MapFeature.Type.PLACE;
            Set setM123638n = C41082y.m123638n(companion.m277846a(), z14 ? "GAIA_PLACE" : "GOOGLE_PLACE");
            RegionNames regionNames = suggestionV4.getRegionNames();
            String shortestRegionName = regionNames != null ? regionNames.getShortestRegionName(true) : null;
            if (shortestRegionName == null) {
                shortestRegionName = "";
            }
            return new MapFeature(str, eGLatLngM277847b, null, null, setM123638n, type, null, shortestRegionName, null, false, 844, null);
        }

        @NotNull
        /* renamed from: d */
        public final List<MapFeature> m277849d(@NotNull List<SuggestionV4> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                MapFeature mapFeatureM277848c = C88280r.INSTANCE.m277848c((SuggestionV4) it.next());
                if (mapFeatureM277848c != null) {
                    arrayList.add(mapFeatureM277848c);
                }
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    /* compiled from: CustomPlacesState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.customplaces.presentation.CustomPlacesState$showErrorToast$1", m123675f = "CustomPlacesState.kt", m123676l = {293}, m123677m = "invokeSuspend")
    /* renamed from: zq1.r$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365307d;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C88280r.this.new d(continuation);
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
                int r1 = r5.f365307d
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
                zq1.r r6 = zq1.C88280r.this
                androidx.compose.material.h3 r6 = zq1.C88280r.m277824j(r6)
                if (r6 == 0) goto L3c
                zq1.r r1 = zq1.C88280r.this
                java.lang.String r1 = zq1.C88280r.m277819e(r1)
                zq1.r r3 = zq1.C88280r.this
                java.lang.String r3 = zq1.C88280r.m277818d(r3)
                androidx.compose.material.f3 r4 = androidx.compose.material.EnumC2739f3.Long
                r5.f365307d = r2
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
                if (r6 != r0) goto L46
                zq1.r r5 = zq1.C88280r.this
                r5.m277842x()
            L46:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: zq1.C88280r.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CustomPlacesState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.customplaces.presentation.CustomPlacesState$showOutOfViewToast$1", m123675f = "CustomPlacesState.kt", m123676l = {248}, m123677m = "invokeSuspend")
    /* renamed from: zq1.r$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365309d;

        /* renamed from: f */
        public final /* synthetic */ Coordinates f365311f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Coordinates coordinates, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f365311f = coordinates;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C88280r.this.new e(this.f365311f, continuation);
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
                int r1 = r5.f365309d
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
                zq1.r r6 = zq1.C88280r.this
                androidx.compose.material.h3 r6 = zq1.C88280r.m277824j(r6)
                if (r6 == 0) goto L3c
                zq1.r r1 = zq1.C88280r.this
                java.lang.String r1 = zq1.C88280r.m277822h(r1)
                zq1.r r3 = zq1.C88280r.this
                java.lang.String r3 = zq1.C88280r.m277821g(r3)
                androidx.compose.material.f3 r4 = androidx.compose.material.EnumC2739f3.Long
                r5.f365309d = r2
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
                if (r6 != r0) goto L63
                zq1.r r6 = zq1.C88280r.this
                com.eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates r0 = r5.f365311f
                zq1.C88280r.m277826l(r6, r0)
                zq1.r r6 = zq1.C88280r.this
                kotlin.jvm.functions.Function0 r6 = r6.m277835q()
                java.lang.Object r6 = r6.invoke()
                com.expedia.android.maps.api.EGCameraState r6 = (com.expedia.android.maps.api.EGCameraState) r6
                if (r6 == 0) goto L63
                zq1.r r5 = zq1.C88280r.this
                tz2.v r0 = zq1.C88280r.m277825k(r5)
                yq1.b r5 = zq1.C88280r.m277820f(r5)
                ar1.C5115a.m24103d(r0, r5, r6)
            L63:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: zq1.C88280r.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CustomPlacesState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.customplaces.presentation.CustomPlacesState$updateSelections$2", m123675f = "CustomPlacesState.kt", m123676l = {166}, m123677m = "invokeSuspend")
    /* renamed from: zq1.r$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365312d;

        /* renamed from: f */
        public final /* synthetic */ List<SuggestionV4> f365314f;

        /* compiled from: CustomPlacesState.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.customplaces.presentation.CustomPlacesState$updateSelections$2$1", m123675f = "CustomPlacesState.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: zq1.r$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f365315d;

            /* renamed from: e */
            public final /* synthetic */ C88280r f365316e;

            /* renamed from: f */
            public final /* synthetic */ List<SuggestionV4> f365317f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C88280r c88280r, List<SuggestionV4> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f365316e = c88280r;
                this.f365317f = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f365316e, this.f365317f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f365315d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f365316e.m277840v().clear();
                this.f365316e.m277840v().addAll(this.f365317f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<SuggestionV4> list, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f365314f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C88280r.this.new f(this.f365314f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f365312d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C88280r.this.persistence.m24106a(this.f365314f);
                AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
                a aVar = new a(C88280r.this, this.f365314f, null);
                this.f365312d = 1;
                if (C84078i.m264606g(abstractC84089k2M264496c, aVar, this) == objM68194g) {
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
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C88280r(@NotNull EnumC88263a entry, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull InterfaceC74590v tracking, @NotNull Function0<EGCameraState> cameraStateProvider, @NotNull Function1<? super MapStates.CameraState, Unit> requestNewCamera, C2749h3 c2749h3, @NotNull Context context, @NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(cameraStateProvider, "cameraStateProvider");
        Intrinsics.checkNotNullParameter(requestNewCamera, "requestNewCamera");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.entry = entry;
        this.eventMetadata = dynamicMapEventMetadata;
        this.tracking = tracking;
        this.cameraStateProvider = cameraStateProvider;
        this.requestNewCamera = requestNewCamera;
        this.snackbarHostState = c2749h3;
        this.selections = C53493s2.m167619f();
        this.features = C53493s2.m167617d(new Function0() { // from class: zq1.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C88280r.m277828p(this.f365280d);
            }
        });
        InterfaceC84103o0 interfaceC84103o0M264714a = C84107p0.m264714a(dispatcher);
        this.scope = interfaceC84103o0M264714a;
        this.persistence = new C5116b(context);
        Object systemService = context.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        Boolean bool = Boolean.FALSE;
        this.savedPlacesLoaded = C53513x2.m167685f(bool, null, 2, null);
        C84086k.m264625d(interfaceC84103o0M264714a, null, null, new b(null), 3, null);
        this.dialogOpen = C53513x2.m167685f(bool, null, 2, null);
        C5117c c5117c = C5117c.f27778a;
        this.outOfViewToastMessage = c5117c.m24118i(context);
        this.outOfViewToastCTAText = c5117c.m24117h(context);
        this.addedToMapMessage = c5117c.m24115f(context);
        this.errorToastMessage = c5117c.m24114e(context);
        this.errorToastCTAText = c5117c.m24113d(context);
    }

    /* renamed from: c */
    public static final Unit m277817c(MapStates.CameraState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final List m277828p(C88280r c88280r) {
        return INSTANCE.m277849d(c88280r.selections);
    }

    /* renamed from: A */
    public final void m277829A() {
        C84086k.m264625d(this.scope, null, null, new d(null), 3, null);
    }

    /* renamed from: B */
    public final void m277830B(Coordinates target) {
        C84086k.m264625d(this.scope, null, null, new e(target, null), 3, null);
        EGCameraState eGCameraStateInvoke = this.cameraStateProvider.invoke();
        if (eGCameraStateInvoke != null) {
            C5115a.m24102c(this.tracking, this.eventMetadata, eGCameraStateInvoke, INSTANCE.m277846a());
        }
    }

    /* renamed from: C */
    public final void m277831C(@NotNull List<SuggestionV4> newSelections) {
        EGLatLng center;
        SuggestionV4 suggestionV4Previous;
        SuggestionV4 suggestionV4;
        EGLatLng eGLatLngM277847b;
        Intrinsics.checkNotNullParameter(newSelections, "newSelections");
        List<SuggestionV4> list = newSelections;
        Set setM123635k = C41082y.m123635k(CollectionsKt.m123362v1(list), CollectionsKt.m123362v1(this.selections));
        Iterator it = C41082y.m123635k(CollectionsKt.m123362v1(this.selections), CollectionsKt.m123362v1(list)).iterator();
        while (it.hasNext()) {
            C5115a.m24105f(this.tracking, (SuggestionV4) it.next(), this.eventMetadata);
        }
        C84086k.m264625d(this.scope, null, null, new f(newSelections, null), 3, null);
        EGCameraState eGCameraStateInvoke = this.cameraStateProvider.invoke();
        if (eGCameraStateInvoke == null || (center = eGCameraStateInvoke.getCenter()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM123635k) {
            if (((SuggestionV4) obj).getCoordinates() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            Coordinates coordinates = ((SuggestionV4) obj2).getCoordinates();
            if (coordinates == null || (eGLatLngM277847b = INSTANCE.m277847b(coordinates)) == null || C37913d.m113598e(eGLatLngM277847b, center) >= 1000.0d) {
                arrayList3.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List<SuggestionV4> list2 = (List) pair.m122967a();
        List list3 = (List) pair.m122968b();
        if (!list2.isEmpty()) {
            m277832D(list2);
        }
        if (list3.isEmpty()) {
            list3 = null;
        }
        Coordinates coordinates2 = (list3 == null || (suggestionV4 = (SuggestionV4) CollectionsKt.firstOrNull(list3)) == null) ? null : suggestionV4.getCoordinates();
        int size = setM123635k.size();
        Set set = setM123635k;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : set) {
            if (((SuggestionV4) obj3).getCoordinates() != null) {
                arrayList4.add(obj3);
            }
        }
        boolean z14 = size == arrayList4.size();
        if (coordinates2 != null) {
            m277830B(coordinates2);
        } else if (!z14) {
            m277829A();
        }
        if (z14) {
            Iterator it4 = set.iterator();
            while (it4.hasNext()) {
                C5115a.m24104e(this.tracking, (SuggestionV4) it4.next(), this.eventMetadata);
            }
            if (this.accessibilityManager.isEnabled()) {
                ListIterator<SuggestionV4> listIterator = newSelections.listIterator(newSelections.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        suggestionV4Previous = null;
                        break;
                    }
                    suggestionV4Previous = listIterator.previous();
                    RegionNames regionNames = suggestionV4Previous.getRegionNames();
                    String shortestRegionName = regionNames != null ? regionNames.getShortestRegionName(true) : null;
                    if (!(shortestRegionName == null || StringsKt.m130339n0(shortestRegionName))) {
                        break;
                    }
                }
                SuggestionV4 suggestionV42 = suggestionV4Previous;
                if (suggestionV42 != null) {
                    RegionNames regionNames2 = suggestionV42.getRegionNames();
                    String shortestRegionName2 = regionNames2 != null ? regionNames2.getShortestRegionName(true) : null;
                    if (shortestRegionName2 == null) {
                        shortestRegionName2 = "";
                    }
                    m277833n(shortestRegionName2);
                }
            }
        }
    }

    /* renamed from: D */
    public final void m277832D(List<SuggestionV4> customPlaces) {
        BoundsExhaustive bounds;
        Bounds bounds2;
        EGCameraState eGCameraStateInvoke = this.cameraStateProvider.invoke();
        if (eGCameraStateInvoke == null || (bounds = eGCameraStateInvoke.getBounds()) == null || (bounds2 = bounds.getBounds()) == null) {
            return;
        }
        Function1<MapStates.CameraState, Unit> function1 = this.requestNewCamera;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = customPlaces.iterator();
        while (it.hasNext()) {
            Coordinates coordinates = ((SuggestionV4) it.next()).getCoordinates();
            EGLatLng eGLatLngM277847b = coordinates != null ? INSTANCE.m277847b(coordinates) : null;
            if (eGLatLngM277847b != null) {
                arrayList.add(eGLatLngM277847b);
            }
        }
        function1.invoke(new MapStates.CameraState.CenterAndZoomLatLngList(CollectionsKt.m123320W0(CollectionsKt.m123320W0(arrayList, bounds2.getNortheast()), bounds2.getSouthwest()), null, null, null, 14, null));
    }

    /* renamed from: n */
    public final void m277833n(String placeName) {
        AccessibilityEvent accessibilityEventM277814a;
        String string = C37921a.m113653e(this.addedToMapMessage).m113662l("place", placeName).m113657b().toString();
        if (Build.VERSION.SDK_INT < 30) {
            accessibilityEventM277814a = AccessibilityEvent.obtain(Http2.INITIAL_MAX_FRAME_SIZE);
            accessibilityEventM277814a.setClassName(C88280r.class.getName());
            accessibilityEventM277814a.getText().add(string);
        } else {
            accessibilityEventM277814a = C88277o.m277814a(Http2.INITIAL_MAX_FRAME_SIZE);
            accessibilityEventM277814a.getText().add(string);
        }
        this.accessibilityManager.sendAccessibilityEvent(accessibilityEventM277814a);
    }

    /* renamed from: o */
    public final void m277834o() {
        m277843y(false);
    }

    @NotNull
    /* renamed from: q */
    public final Function0<EGCameraState> m277835q() {
        return this.cameraStateProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final boolean m277836r() {
        return ((Boolean) this.dialogOpen.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final EnumC88263a getEntry() {
        return this.entry;
    }

    @NotNull
    /* renamed from: t */
    public final List<MapFeature> m277838t() {
        return (List) this.features.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final boolean m277839u() {
        return ((Boolean) this.savedPlacesLoaded.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: v */
    public final SnapshotStateList<SuggestionV4> m277840v() {
        return this.selections;
    }

    /* renamed from: w */
    public final void m277841w(Coordinates coordinates) {
        EGLatLng eGLatLngM277847b = INSTANCE.m277847b(coordinates);
        if (eGLatLngM277847b != null) {
            this.requestNewCamera.invoke(new MapStates.CameraState.CenterAndZoomLatLng(eGLatLngM277847b, null, null, null, null, null, 62, null));
        }
    }

    /* renamed from: x */
    public final void m277842x() {
        C5115a.m24101b(this.tracking, this.eventMetadata);
        m277843y(true);
    }

    /* renamed from: y */
    public final void m277843y(boolean z14) {
        this.dialogOpen.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public final void m277844z(boolean z14) {
        this.savedPlacesLoaded.setValue(Boolean.valueOf(z14));
    }

    public /* synthetic */ C88280r(EnumC88263a enumC88263a, DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function1, C2749h3 c2749h3, Context context, CoroutineContext coroutineContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC88263a, dynamicMapEventMetadata, interfaceC74590v, (i14 & 8) != 0 ? a.f365301d : function0, (i14 & 16) != 0 ? new Function1() { // from class: zq1.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C88280r.m277817c((MapStates.CameraState) obj);
            }
        } : function1, (i14 & 32) != 0 ? null : c2749h3, context, (i14 & 128) != 0 ? C84060e1.m264495b() : coroutineContext);
    }
}
