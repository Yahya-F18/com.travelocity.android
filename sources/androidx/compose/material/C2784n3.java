package androidx.compose.material;

import androidx.compose.foundation.gestures.C1945w;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C90423g0;
import kotlin.Deprecated;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Swipeable.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\b\t\u001a\\\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a¶\u0001\u0010\"\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0001*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u001728\b\u0002\u0010\u001d\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a+\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040&2\u0006\u0010$\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0002¢\u0006\u0004\b'\u0010(\u001aW\u0010+\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040%2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010*\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, m122960d2 = {"", "T", "initialValue", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "Landroidx/compose/material/o3;", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Lv/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Landroidx/compose/material/o3;", "Landroidx/compose/ui/Modifier;", "state", "", "anchors", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "enabled", "reverseDirection", "La0/l;", "interactionSource", "Lkotlin/Function2;", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "Landroidx/compose/material/b4;", "thresholds", "Landroidx/compose/material/p2;", "resistance", "Ll2/h;", "velocityThreshold", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/o3;Ljava/util/Map;Landroidx/compose/foundation/gestures/c0;ZZLa0/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/p2;F)Landroidx/compose/ui/Modifier;", "offset", "", "", "d", "(FLjava/util/Set;)Ljava/util/List;", "lastValue", "velocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F", "e", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.n3 */
/* loaded from: classes.dex */
public final class C2784n3 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Swipeable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.n3$a */
    public static final class a<T> extends Lambda implements Function1<T, Boolean> {

        /* renamed from: d */
        public static final a f15123d = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull T t14) {
            return Boolean.TRUE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return invoke((a<T>) obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "T", "Landroidx/compose/material/o3;", "g", "()Landroidx/compose/material/o3;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.n3$b */
    public static final class b<T> extends Lambda implements Function0<C2789o3<T>> {

        /* renamed from: d */
        public final /* synthetic */ T f15124d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76910i<Float> f15125e;

        /* renamed from: f */
        public final /* synthetic */ Function1<T, Boolean> f15126f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(T t14, InterfaceC76910i<Float> interfaceC76910i, Function1<? super T, Boolean> function1) {
            super(0);
            this.f15124d = t14;
            this.f15125e = interfaceC76910i;
            this.f15126f = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2789o3<T> invoke() {
            return new C2789o3<>(this.f15124d, this.f15125e, this.f15126f);
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "<anonymous parameter 0>", "<anonymous parameter 1>", "Landroidx/compose/material/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/material/k1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.n3$c */
    public static final class c extends Lambda implements Function2 {

        /* renamed from: d */
        public static final c f15127d = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FixedThreshold invoke(Object obj, Object obj2) {
            return new FixedThreshold(C42759h.m134762p(56), null);
        }
    }

    /* compiled from: Swipeable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.n3$d */
    public static final class d extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Map<Float, T> f15128d;

        /* renamed from: e */
        public final /* synthetic */ C2789o3<T> f15129e;

        /* renamed from: f */
        public final /* synthetic */ ResistanceConfig f15130f;

        /* renamed from: g */
        public final /* synthetic */ Function2<T, T, InterfaceC2717b4> f15131g;

        /* renamed from: h */
        public final /* synthetic */ float f15132h;

        /* renamed from: i */
        public final /* synthetic */ EnumC1906c0 f15133i;

        /* renamed from: j */
        public final /* synthetic */ boolean f15134j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC0016l f15135k;

        /* renamed from: l */
        public final /* synthetic */ boolean f15136l;

        /* compiled from: Swipeable.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.SwipeableKt$swipeable$3$3$1", m123675f = "Swipeable.kt", m123676l = {617}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material.n3$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f15137d;

            /* renamed from: e */
            public final /* synthetic */ C2789o3<T> f15138e;

            /* renamed from: f */
            public final /* synthetic */ Map<Float, T> f15139f;

            /* renamed from: g */
            public final /* synthetic */ ResistanceConfig f15140g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC42755d f15141h;

            /* renamed from: i */
            public final /* synthetic */ Function2<T, T, InterfaceC2717b4> f15142i;

            /* renamed from: j */
            public final /* synthetic */ float f15143j;

            /* compiled from: Swipeable.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0004"}, m122960d2 = {"T", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "(FF)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.material.n3$d$a$a, reason: collision with other inner class name */
            public static final class C89182a extends Lambda implements Function2<Float, Float, Float> {

                /* renamed from: d */
                public final /* synthetic */ Map<Float, T> f15144d;

                /* renamed from: e */
                public final /* synthetic */ Function2<T, T, InterfaceC2717b4> f15145e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC42755d f15146f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89182a(Map<Float, ? extends T> map, Function2<? super T, ? super T, ? extends InterfaceC2717b4> function2, InterfaceC42755d interfaceC42755d) {
                    super(2);
                    this.f15144d = map;
                    this.f15145e = function2;
                    this.f15146f = interfaceC42755d;
                }

                @NotNull
                /* renamed from: a */
                public final Float m11041a(float f14, float f15) {
                    return Float.valueOf(this.f15145e.invoke(C41077t.m123591k(this.f15144d, Float.valueOf(f14)), C41077t.m123591k(this.f15144d, Float.valueOf(f15))).mo10641a(this.f15146f, f14, f15));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Float invoke(Float f14, Float f15) {
                    return m11041a(f14.floatValue(), f15.floatValue());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C2789o3<T> c2789o3, Map<Float, ? extends T> map, ResistanceConfig resistanceConfig, InterfaceC42755d interfaceC42755d, Function2<? super T, ? super T, ? extends InterfaceC2717b4> function2, float f14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f15138e = c2789o3;
                this.f15139f = map;
                this.f15140g = resistanceConfig;
                this.f15141h = interfaceC42755d;
                this.f15142i = function2;
                this.f15143j = f14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f15138e, this.f15139f, this.f15140g, this.f15141h, this.f15142i, this.f15143j, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f15137d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Map mapM11067l = this.f15138e.m11067l();
                    this.f15138e.m11081z(this.f15139f);
                    this.f15138e.m11060C(this.f15140g);
                    this.f15138e.m11061D(new C89182a(this.f15139f, this.f15142i, this.f15141h));
                    this.f15138e.m11062E(this.f15141h.mo6765w1(this.f15143j));
                    C2789o3<T> c2789o3 = this.f15138e;
                    Object obj2 = this.f15139f;
                    this.f15137d = 1;
                    if (c2789o3.m11080y(mapM11067l, obj2, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Swipeable.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lxv3/o0;", "", "velocity", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1", m123675f = "Swipeable.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material.n3$d$b */
        public static final class b extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f15147d;

            /* renamed from: e */
            public /* synthetic */ Object f15148e;

            /* renamed from: f */
            public /* synthetic */ float f15149f;

            /* renamed from: g */
            public final /* synthetic */ C2789o3<T> f15150g;

            /* compiled from: Swipeable.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.SwipeableKt$swipeable$3$4$1$1", m123675f = "Swipeable.kt", m123676l = {626}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.n3$d$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f15151d;

                /* renamed from: e */
                public final /* synthetic */ C2789o3<T> f15152e;

                /* renamed from: f */
                public final /* synthetic */ float f15153f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2789o3<T> c2789o3, float f14, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f15152e = c2789o3;
                    this.f15153f = f14;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f15152e, this.f15153f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f15151d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2789o3<T> c2789o3 = this.f15152e;
                        float f14 = this.f15153f;
                        this.f15151d = 1;
                        if (c2789o3.m11079x(f14, this) == objM68194g) {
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
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2789o3<T> c2789o3, Continuation<? super b> continuation) {
                super(3, continuation);
                this.f15150g = c2789o3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
                return invoke(interfaceC84103o0, f14.floatValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f15147d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C84086k.m264625d((InterfaceC84103o0) this.f15148e, null, null, new a(this.f15150g, this.f15149f, null), 3, null);
                return Unit.f159932a;
            }

            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
                b bVar = new b(this.f15150g, continuation);
                bVar.f15148e = interfaceC84103o0;
                bVar.f15149f = f14;
                return bVar.invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Map<Float, ? extends T> map, C2789o3<T> c2789o3, ResistanceConfig resistanceConfig, Function2<? super T, ? super T, ? extends InterfaceC2717b4> function2, float f14, EnumC1906c0 enumC1906c0, boolean z14, InterfaceC0016l interfaceC0016l, boolean z15) {
            super(3);
            this.f15128d = map;
            this.f15129e = c2789o3;
            this.f15130f = resistanceConfig;
            this.f15131g = function2;
            this.f15132h = f14;
            this.f15133i = enumC1906c0;
            this.f15134j = z14;
            this.f15135k = interfaceC0016l;
            this.f15136l = z15;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m11040a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(43594985);
            if (C3049b.m12463J()) {
                C3049b.m12472S(43594985, i14, -1, "androidx.compose.material.swipeable.<anonymous> (Swipeable.kt:596)");
            }
            if (this.f15128d.isEmpty()) {
                throw new IllegalArgumentException("You must have at least one anchor.");
            }
            if (CollectionsKt.m123341l0(this.f15128d.values()).size() != this.f15128d.size()) {
                throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            this.f15129e.m11066k(this.f15128d);
            Object obj = this.f15128d;
            Object obj2 = this.f15129e;
            boolean zMo12268t = interfaceC3048a.mo12268t(obj2) | interfaceC3048a.mo12203Q(this.f15128d) | interfaceC3048a.mo12268t(this.f15130f) | interfaceC3048a.mo12268t(this.f15131g) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12277w(this.f15132h);
            C2789o3<T> c2789o3 = this.f15129e;
            Map<Float, T> map = this.f15128d;
            ResistanceConfig resistanceConfig = this.f15130f;
            Function2<T, T, InterfaceC2717b4> function2 = this.f15131g;
            float f14 = this.f15132h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object aVar = new a(c2789o3, map, resistanceConfig, interfaceC42755d, function2, f14, null);
                interfaceC3048a.mo12187I(aVar);
                objMo12199O = aVar;
            }
            C90423g0.m167426f(obj, obj2, (Function2) objMo12199O, interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zM11078w = this.f15129e.m11078w();
            InterfaceC1949y interfaceC1949yM11071p = this.f15129e.getDraggableState();
            EnumC1906c0 enumC1906c0 = this.f15133i;
            boolean z14 = this.f15134j;
            InterfaceC0016l interfaceC0016l = this.f15135k;
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f15129e);
            C2789o3<T> c2789o32 = this.f15129e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(c2789o32, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Modifier modifierM7117h = C1945w.m7117h(companion, interfaceC1949yM11071p, enumC1906c0, z14, interfaceC0016l, zM11078w, null, (Function3) objMo12199O2, this.f15136l, 32, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7117h;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11040a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.n3$e */
    public static final class e extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2789o3 f15154d;

        /* renamed from: e */
        public final /* synthetic */ Map f15155e;

        /* renamed from: f */
        public final /* synthetic */ EnumC1906c0 f15156f;

        /* renamed from: g */
        public final /* synthetic */ boolean f15157g;

        /* renamed from: h */
        public final /* synthetic */ boolean f15158h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f15159i;

        /* renamed from: j */
        public final /* synthetic */ Function2 f15160j;

        /* renamed from: k */
        public final /* synthetic */ ResistanceConfig f15161k;

        /* renamed from: l */
        public final /* synthetic */ float f15162l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2789o3 c2789o3, Map map, EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, Function2 function2, ResistanceConfig resistanceConfig, float f14) {
            super(1);
            this.f15154d = c2789o3;
            this.f15155e = map;
            this.f15156f = enumC1906c0;
            this.f15157g = z14;
            this.f15158h = z15;
            this.f15159i = interfaceC0016l;
            this.f15160j = function2;
            this.f15161k = resistanceConfig;
            this.f15162l = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("swipeable");
            c3523r1.getProperties().m15356c("state", this.f15154d);
            c3523r1.getProperties().m15356c("anchors", this.f15155e);
            c3523r1.getProperties().m15356c(ListElement.JSON_PROPERTY_ORIENTATION, this.f15156f);
            c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.f15157g));
            c3523r1.getProperties().m15356c("reverseDirection", Boolean.valueOf(this.f15158h));
            c3523r1.getProperties().m15356c("interactionSource", this.f15159i);
            c3523r1.getProperties().m15356c("thresholds", this.f15160j);
            c3523r1.getProperties().m15356c("resistance", this.f15161k);
            c3523r1.getProperties().m15356c("velocityThreshold", C42759h.m134760k(this.f15162l));
        }
    }

    /* renamed from: c */
    public static final float m11032c(float f14, float f15, Set<Float> set, Function2<? super Float, ? super Float, Float> function2, float f16, float f17) {
        List<Float> listM11033d = m11033d(f14, set);
        int size = listM11033d.size();
        if (size == 0) {
            return f15;
        }
        if (size == 1) {
            return listM11033d.get(0).floatValue();
        }
        float fFloatValue = listM11033d.get(0).floatValue();
        float fFloatValue2 = listM11033d.get(1).floatValue();
        return (f15 > f14 ? f16 > (-f17) && f14 > function2.invoke(Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue)).floatValue() : f16 >= f17 || f14 >= function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)).floatValue()) ? fFloatValue2 : fFloatValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* renamed from: d */
    public static final List<Float> m11033d(float f14, Set<Float> set) {
        Object obj;
        Set<Float> set2 = set;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set2) {
            if (((Number) obj2).floatValue() <= f14 + 0.001d) {
                arrayList.add(obj2);
            }
        }
        Float f15 = null;
        int i14 = 1;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            float fFloatValue = ((Number) obj).floatValue();
            int iM123529p = C41063f.m123529p(arrayList);
            if (1 <= iM123529p) {
                int i15 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i15);
                    float fFloatValue2 = ((Number) obj3).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        obj = obj3;
                        fFloatValue = fFloatValue2;
                    }
                    if (i15 == iM123529p) {
                        break;
                    }
                    i15++;
                }
            }
        }
        Float f16 = (Float) obj;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : set2) {
            if (((Number) obj4).floatValue() >= f14 - 0.001d) {
                arrayList2.add(obj4);
            }
        }
        if (!arrayList2.isEmpty()) {
            ?? r132 = arrayList2.get(0);
            float fFloatValue3 = ((Number) r132).floatValue();
            int iM123529p2 = C41063f.m123529p(arrayList2);
            boolean z14 = r132;
            if (1 <= iM123529p2) {
                while (true) {
                    Object obj5 = arrayList2.get(i14);
                    float fFloatValue4 = ((Number) obj5).floatValue();
                    r132 = z14;
                    if (Float.compare(fFloatValue3, fFloatValue4) > 0) {
                        r132 = obj5;
                        fFloatValue3 = fFloatValue4;
                    }
                    if (i14 == iM123529p2) {
                        break;
                    }
                    i14++;
                    z14 = r132;
                }
            }
            f15 = r132;
        }
        Float f17 = f15;
        return f16 == null ? C41063f.m123531r(f17) : f17 == null ? C41062e.m123518e(f16) : Intrinsics.m123809d(f16, f17) ? C41062e.m123518e(f16) : C41063f.m123530q(f16, f17);
    }

    /* renamed from: e */
    public static final <T> Float m11034e(Map<Float, ? extends T> map, T t14) {
        T next;
        Iterator<T> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((Map.Entry) next).getValue(), t14)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Float) entry.getKey();
        }
        return null;
    }

    @Deprecated
    @NotNull
    /* renamed from: f */
    public static final <T> C2789o3<T> m11035f(@NotNull T t14, InterfaceC76910i<Float> interfaceC76910i, Function1<? super T, Boolean> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = C2779m3.f15098a.m11018a();
        }
        if ((i15 & 4) != 0) {
            function1 = a.f15123d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1237755169, i14, -1, "androidx.compose.material.rememberSwipeableState (Swipeable.kt:479)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<C2789o3<T>, T> interfaceC81233kM11082a = C2789o3.INSTANCE.m11082a(interfaceC76910i, function1);
        boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12203Q(t14)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(interfaceC76910i) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(t14, interfaceC76910i, function1);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C2789o3<T> c2789o3 = (C2789o3) C81225c.m256795d(objArr, interfaceC81233kM11082a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2789o3;
    }

    @Deprecated
    @NotNull
    /* renamed from: g */
    public static final <T> Modifier m11036g(@NotNull Modifier modifier, @NotNull C2789o3<T> c2789o3, @NotNull Map<Float, ? extends T> map, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, @NotNull Function2<? super T, ? super T, ? extends InterfaceC2717b4> function2, ResistanceConfig resistanceConfig, float f14) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new e(c2789o3, map, enumC1906c0, z14, z15, interfaceC0016l, function2, resistanceConfig, f14) : C3513p1.m15202a(), new d(map, c2789o3, resistanceConfig, function2, f14, enumC1906c0, z14, interfaceC0016l, z15));
    }
}
