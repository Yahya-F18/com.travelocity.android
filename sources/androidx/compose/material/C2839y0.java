package androidx.compose.material;

import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ju3.C38171b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import p165d1.C21061g;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Drawer.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0089\u0001\u0010\u001a\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a>\u0010\u001d\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010$\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010%\"\u0014\u0010'\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&\"\u0014\u0010(\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&\"\u0014\u0010*\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&\"\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001c0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060²\u0006\f\u0010/\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/material/a1;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/z0;", "j", "(Landroidx/compose/material/a1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Landroidx/compose/material/z0;", "Landroidx/compose/foundation/layout/q;", "", "Lkotlin/ExtensionFunctionType;", "drawerContent", "Landroidx/compose/ui/Modifier;", "modifier", "drawerState", "gesturesEnabled", "Landroidx/compose/ui/graphics/f2;", "drawerShape", "Ll2/h;", "drawerElevation", "Landroidx/compose/ui/graphics/Color;", "drawerBackgroundColor", "drawerContentColor", "scrimColor", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/z0;ZLandroidx/compose/ui/graphics/f2;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "b", "pos", "i", "(FFF)F", "open", "onClose", "fraction", "color", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/a;I)V", "F", "EndDrawerPadding", "DrawerPositionalThreshold", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "DrawerVelocityThreshold", "Lv/y1;", "d", "Lv/y1;", "AnimationSpec", "alpha", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.y0 */
/* loaded from: classes.dex */
public final class C2839y0 {

    /* renamed from: a */
    public static final float f15898a;

    /* renamed from: b */
    public static final float f15899b;

    /* renamed from: c */
    public static final float f15900c = C42759h.m134762p(400);

    /* renamed from: d */
    @NotNull
    public static final C76969y1<Float> f15901d = new C76969y1<>(256, 0, null, 6, null);

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.y0$a */
    public static final class a extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2844z0 f15902d;

        /* renamed from: e */
        public final /* synthetic */ boolean f15903e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f15904f;

        /* renamed from: g */
        public final /* synthetic */ long f15905g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f15906h;

        /* renamed from: i */
        public final /* synthetic */ long f15907i;

        /* renamed from: j */
        public final /* synthetic */ long f15908j;

        /* renamed from: k */
        public final /* synthetic */ float f15909k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15910l;

        /* renamed from: m */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f15911m;

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.y0$a$a, reason: collision with other inner class name */
        public static final class C89193a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2844z0 f15912d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC42755d f15913e;

            /* renamed from: f */
            public final /* synthetic */ float f15914f;

            /* renamed from: g */
            public final /* synthetic */ float f15915g;

            /* compiled from: Drawer.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/v0;", "Landroidx/compose/material/a1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/v0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.material.y0$a$a$a, reason: collision with other inner class name */
            public static final class C89194a extends Lambda implements Function1<C2824v0<EnumC2708a1>, Unit> {

                /* renamed from: d */
                public final /* synthetic */ float f15916d;

                /* renamed from: e */
                public final /* synthetic */ float f15917e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89194a(float f14, float f15) {
                    super(1);
                    this.f15916d = f14;
                    this.f15917e = f15;
                }

                /* renamed from: a */
                public final void m11350a(@NotNull C2824v0<EnumC2708a1> c2824v0) {
                    c2824v0.m11233a(EnumC2708a1.Closed, this.f15916d);
                    c2824v0.m11233a(EnumC2708a1.Open, this.f15917e);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C2824v0<EnumC2708a1> c2824v0) {
                    m11350a(c2824v0);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89193a(C2844z0 c2844z0, InterfaceC42755d interfaceC42755d, float f14, float f15) {
                super(0);
                this.f15912d = c2844z0;
                this.f15913e = interfaceC42755d;
                this.f15914f = f14;
                this.f15915g = f15;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f15912d.m11379j(this.f15913e);
                C2718c.m10642K(this.f15912d.m11372c(), C2712b.m10611a(new C89194a(this.f15914f, this.f15915g)), null, 2, null);
            }
        }

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.y0$a$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f15918d;

            /* renamed from: e */
            public final /* synthetic */ C2844z0 f15919e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f15920f;

            /* compiled from: Drawer.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m123675f = "Drawer.kt", m123676l = {542}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.y0$a$b$a, reason: collision with other inner class name */
            public static final class C89195a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f15921d;

                /* renamed from: e */
                public final /* synthetic */ C2844z0 f15922e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89195a(C2844z0 c2844z0, Continuation<? super C89195a> continuation) {
                    super(2, continuation);
                    this.f15922e = c2844z0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89195a(this.f15922e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f15921d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2844z0 c2844z0 = this.f15922e;
                        this.f15921d = 1;
                        if (c2844z0.m11371b(this) == objM68194g) {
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
                    return ((C89195a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z14, C2844z0 c2844z0, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f15918d = z14;
                this.f15919e = c2844z0;
                this.f15920f = interfaceC84103o0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.f15918d && this.f15919e.m11372c().m10670r().invoke(EnumC2708a1.Closed).booleanValue()) {
                    C84086k.m264625d(this.f15920f, null, null, new C89195a(this.f15919e, null), 3, null);
                }
            }
        }

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.y0$a$c */
        public static final class c extends Lambda implements Function0<Float> {

            /* renamed from: d */
            public final /* synthetic */ float f15923d;

            /* renamed from: e */
            public final /* synthetic */ float f15924e;

            /* renamed from: f */
            public final /* synthetic */ C2844z0 f15925f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(float f14, float f15, C2844z0 c2844z0) {
                super(0);
                this.f15923d = f14;
                this.f15924e = f15;
                this.f15925f = c2844z0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(C2839y0.m11347i(this.f15923d, this.f15924e, this.f15925f.m11378i()));
            }
        }

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/d;", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.y0$a$d */
        public static final class d extends Lambda implements Function1<InterfaceC42755d, C42765n> {

            /* renamed from: d */
            public final /* synthetic */ C2844z0 f15926d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C2844z0 c2844z0) {
                super(1);
                this.f15926d = c2844z0;
            }

            /* renamed from: a */
            public final long m11351a(@NotNull InterfaceC42755d interfaceC42755d) {
                return C42766o.m134819a(C38171b.m114355d(this.f15926d.m11378i()), 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C42765n invoke(InterfaceC42755d interfaceC42755d) {
                return C42765n.m134802b(m11351a(interfaceC42755d));
            }
        }

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.y0$a$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f15927d;

            /* renamed from: e */
            public final /* synthetic */ C2844z0 f15928e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f15929f;

            /* compiled from: Drawer.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.material.y0$a$e$a, reason: collision with other inner class name */
            public static final class C89196a extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ C2844z0 f15930d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC84103o0 f15931e;

                /* compiled from: Drawer.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m123675f = "Drawer.kt", m123676l = {577}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.material.y0$a$e$a$a, reason: collision with other inner class name */
                public static final class C89197a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f15932d;

                    /* renamed from: e */
                    public final /* synthetic */ C2844z0 f15933e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89197a(C2844z0 c2844z0, Continuation<? super C89197a> continuation) {
                        super(2, continuation);
                        this.f15933e = c2844z0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89197a(this.f15933e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f15932d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            C2844z0 c2844z0 = this.f15933e;
                            this.f15932d = 1;
                            if (c2844z0.m11371b(this) == objM68194g) {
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
                        return ((C89197a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89196a(C2844z0 c2844z0, InterfaceC84103o0 interfaceC84103o0) {
                    super(0);
                    this.f15930d = c2844z0;
                    this.f15931e = interfaceC84103o0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    if (this.f15930d.m11372c().m10670r().invoke(EnumC2708a1.Closed).booleanValue()) {
                        C84086k.m264625d(this.f15931e, null, null, new C89197a(this.f15930d, null), 3, null);
                    }
                    return Boolean.TRUE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(String str, C2844z0 c2844z0, InterfaceC84103o0 interfaceC84103o0) {
                super(1);
                this.f15927d = str;
                this.f15928e = c2844z0;
                this.f15929f = interfaceC84103o0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
                C77035t.m241646k0(interfaceC77038w, this.f15927d);
                if (this.f15928e.m11375f()) {
                    C77035t.m241651n(interfaceC77038w, null, new C89196a(this.f15928e, this.f15929f), 1, null);
                }
            }
        }

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.y0$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f15934d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f15934d = function3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1941234439, i14, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                }
                Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f15934d;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                function3.invoke(C2044s.f10280a, interfaceC3048a, 6);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C2844z0 c2844z0, boolean z14, InterfaceC84103o0 interfaceC84103o0, long j14, InterfaceC3172f2 interfaceC3172f2, long j15, long j16, float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(3);
            this.f15902d = c2844z0;
            this.f15903e = z14;
            this.f15904f = interfaceC84103o0;
            this.f15905g = j14;
            this.f15906h = interfaceC3172f2;
            this.f15907i = j15;
            this.f15908j = j16;
            this.f15909k = f14;
            this.f15910l = function2;
            this.f15911m = function3;
        }

        /* renamed from: a */
        public final void m11349a(@NotNull InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC2030n interfaceC2030n2;
            int i15;
            if ((i14 & 6) == 0) {
                interfaceC2030n2 = interfaceC2030n;
                i15 = i14 | (interfaceC3048a.mo12268t(interfaceC2030n2) ? 4 : 2);
            } else {
                interfaceC2030n2 = interfaceC2030n;
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(816674999, i15, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
            }
            long jMo7529e = interfaceC2030n2.getConstraints();
            if (!C42753b.m134723h(jMo7529e)) {
                throw new IllegalStateException("Drawer shouldn't have infinite width");
            }
            float f14 = -C42753b.m134727l(jMo7529e);
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f15902d) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12277w(f14);
            C2844z0 c2844z0 = this.f15902d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89193a(c2844z0, interfaceC42755d, f14, 0.0f);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048a, 0);
            boolean z14 = interfaceC3048a.mo12231e(C3448c1.m14932m()) == EnumC42771t.Rtl;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM10615e = C2712b.m10615e(companion, this.f15902d.m11372c(), EnumC1906c0.Horizontal, this.f15903e, z14, null, false, 48, null);
            C2844z0 c2844z02 = this.f15902d;
            boolean z15 = this.f15903e;
            InterfaceC84103o0 interfaceC84103o0 = this.f15904f;
            long j14 = this.f15905g;
            InterfaceC3172f2 interfaceC3172f2 = this.f15906h;
            long j15 = this.f15907i;
            long j16 = this.f15908j;
            float f15 = this.f15909k;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f15910l;
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f15911m;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM10615e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            boolean zM11375f = c2844z02.m11375f();
            boolean zMo12274v = interfaceC3048a.mo12274v(z15) | interfaceC3048a.mo12268t(c2844z02) | interfaceC3048a.mo12203Q(interfaceC84103o0);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(z15, c2844z02, interfaceC84103o0);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            boolean zMo12277w = interfaceC3048a.mo12277w(f14) | interfaceC3048a.mo12268t(c2844z02);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new c(f14, 0.0f, c2844z02);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            C2839y0.m11340b(zM11375f, function0, (Function0) objMo12199O3, j14, interfaceC3048a, 0);
            String strM10950a = C2769k3.m10950a(C2764j3.INSTANCE.m10922e(), interfaceC3048a, 6);
            InterfaceC42755d interfaceC42755d2 = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            Modifier modifierM7590y = C2043r1.m7590y(companion, interfaceC42755d2.mo6764w(C42753b.m134729n(jMo7529e)), interfaceC42755d2.mo6764w(C42753b.m134728m(jMo7529e)), interfaceC42755d2.mo6764w(C42753b.m134727l(jMo7529e)), interfaceC42755d2.mo6764w(C42753b.m134726k(jMo7529e)));
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c2844z02);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new d(c2844z02);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Modifier modifierM7352o = C1998d1.m7352o(C2066z0.m7642c(modifierM7590y, (Function1) objMo12199O4), 0.0f, 0.0f, C2839y0.f15898a, 0.0f, 11, null);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(strM10950a) | interfaceC3048a.mo12268t(c2844z02) | interfaceC3048a.mo12203Q(interfaceC84103o0);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new e(strM10950a, c2844z02, interfaceC84103o0);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            C2774l3.m10993a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O5, 1, null), interfaceC3172f2, j15, j16, null, f15, C76975c.m241308e(-1941234439, true, new f(function3), interfaceC3048a, 54), interfaceC3048a, 1572864, 16);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m11349a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.y0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f15935d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f15936e;

        /* renamed from: f */
        public final /* synthetic */ C2844z0 f15937f;

        /* renamed from: g */
        public final /* synthetic */ boolean f15938g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f15939h;

        /* renamed from: i */
        public final /* synthetic */ float f15940i;

        /* renamed from: j */
        public final /* synthetic */ long f15941j;

        /* renamed from: k */
        public final /* synthetic */ long f15942k;

        /* renamed from: l */
        public final /* synthetic */ long f15943l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15944m;

        /* renamed from: n */
        public final /* synthetic */ int f15945n;

        /* renamed from: o */
        public final /* synthetic */ int f15946o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, Modifier modifier, C2844z0 c2844z0, boolean z14, InterfaceC3172f2 interfaceC3172f2, float f14, long j14, long j15, long j16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f15935d = function3;
            this.f15936e = modifier;
            this.f15937f = c2844z0;
            this.f15938g = z14;
            this.f15939h = interfaceC3172f2;
            this.f15940i = f14;
            this.f15941j = j14;
            this.f15942k = j15;
            this.f15943l = j16;
            this.f15944m = function2;
            this.f15945n = i14;
            this.f15946o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2839y0.m11339a(this.f15935d, this.f15936e, this.f15937f, this.f15938g, this.f15939h, this.f15940i, this.f15941j, this.f15942k, this.f15943l, this.f15944m, interfaceC3048a, C53512x1.m167679a(this.f15945n | 1), this.f15946o);
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y0$c */
    public static final class c extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f15947d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Float> f15948e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, Function0<Float> function0) {
            super(1);
            this.f15947d = j14;
            this.f15948e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            InterfaceC26244f.m77888i1(interfaceC26244f, this.f15947d, 0L, 0L, this.f15948e.invoke().floatValue(), null, null, 0, 118, null);
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.y0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f15949d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f15950e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Float> f15951f;

        /* renamed from: g */
        public final /* synthetic */ long f15952g;

        /* renamed from: h */
        public final /* synthetic */ int f15953h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, Function0<Unit> function0, Function0<Float> function02, long j14, int i14) {
            super(2);
            this.f15949d = z14;
            this.f15950e = function0;
            this.f15951f = function02;
            this.f15952g = j14;
            this.f15953h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2839y0.m11340b(this.f15949d, this.f15950e, this.f15951f, this.f15952g, interfaceC3048a, C53512x1.m167679a(this.f15953h | 1));
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.DrawerKt$Scrim$dismissDrawer$1$1", m123675f = "Drawer.kt", m123676l = {834}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.y0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f15954d;

        /* renamed from: e */
        public /* synthetic */ Object f15955e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f15956f;

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.y0$e$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f15957d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(1);
                this.f15957d = function0;
            }

            /* renamed from: a */
            public final void m11352a(long j14) {
                this.f15957d.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m11352a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f15956f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            e eVar = new e(this.f15956f, continuation);
            eVar.f15955e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f15954d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f15955e;
                a aVar = new a(this.f15956f);
                this.f15954d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, aVar, this, 7, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y0$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f15958d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f15959e;

        /* compiled from: Drawer.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.y0$f$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f15960d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f15960d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f15960d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Function0<Unit> function0) {
            super(1);
            this.f15958d = str;
            this.f15959e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f15958d);
            C77035t.m241593B(interfaceC77038w, null, new a(this.f15959e), 1, null);
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.y0$g */
    public static final class g extends Lambda implements Function1<EnumC2708a1, Boolean> {

        /* renamed from: d */
        public static final g f15961d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull EnumC2708a1 enumC2708a1) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: Drawer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/z0;", "g", "()Landroidx/compose/material/z0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y0$h */
    public static final class h extends Lambda implements Function0<C2844z0> {

        /* renamed from: d */
        public final /* synthetic */ EnumC2708a1 f15962d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC2708a1, Boolean> f15963e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(EnumC2708a1 enumC2708a1, Function1<? super EnumC2708a1, Boolean> function1) {
            super(0);
            this.f15962d = enumC2708a1;
            this.f15963e = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2844z0 invoke() {
            return new C2844z0(this.f15962d, this.f15963e);
        }
    }

    static {
        float f14 = 56;
        f15898a = C42759h.m134762p(f14);
        f15899b = C42759h.m134762p(f14);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0105  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11339a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.p019ui.Modifier r32, androidx.compose.material.C2844z0 r33, boolean r34, androidx.compose.p019ui.graphics.InterfaceC3172f2 r35, float r36, long r37, long r39, long r41, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2839y0.m11339a(kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, androidx.compose.material.z0, boolean, androidx.compose.ui.graphics.f2, float, long, long, long, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m11340b(boolean z14, Function0<Unit> function0, Function0<Float> function02, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifierM241497e;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1983403750);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1983403750, i15, -1, "androidx.compose.material.Scrim (Drawer.kt:829)");
            }
            String strM10950a = C2769k3.m10950a(C2764j3.INSTANCE.m10918a(), interfaceC3048aMo12172C, 6);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(487729414);
                Modifier.Companion companion = Modifier.INSTANCE;
                int i16 = i15 & 112;
                boolean z15 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new e(function0, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Modifier modifierM144485d = C45869m0.m144485d(companion, function0, (Function2) objMo12199O);
                boolean zMo12268t = (i16 == 32) | interfaceC3048aMo12172C.mo12268t(strM10950a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new f(strM10950a, function0);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                modifierM241497e = C77028m.m241497e(modifierM144485d, true, (Function1) objMo12199O2);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(487978282);
                interfaceC3048aMo12172C.mo12262r();
                modifierM241497e = Modifier.INSTANCE;
            }
            Modifier modifierThen = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null).then(modifierM241497e);
            boolean z16 = ((i15 & 7168) == 2048) | ((i15 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new c(j14, function02);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            C1965l.m7193a(modifierThen, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(z14, function0, function02, j14, i14));
        }
    }

    /* renamed from: i */
    public static final float m11347i(float f14, float f15, float f16) {
        float f17 = (f16 - f14) / (f15 - f14);
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 1.0f) {
            return 1.0f;
        }
        return f17;
    }

    @NotNull
    /* renamed from: j */
    public static final C2844z0 m11348j(@NotNull EnumC2708a1 enumC2708a1, Function1<? super EnumC2708a1, Boolean> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            function1 = g.f15961d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1435874229, i14, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:429)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<C2844z0, EnumC2708a1> interfaceC81233kM11380a = C2844z0.INSTANCE.m11380a(function1);
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(enumC2708a1)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function1)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new h(enumC2708a1, function1);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C2844z0 c2844z0 = (C2844z0) C81225c.m256795d(objArr, interfaceC81233kM11380a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2844z0;
    }
}
