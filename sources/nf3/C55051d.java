package nf3;

import androidx.compose.animation.C1835r0;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.selection.C2322d;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3222t0;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76938p;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p275h1.AbstractC31158c;
import p367k1.C38596b;
import p367k1.InterfaceC38595a;
import p659v1.C77024i;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001ai\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010\u001f\u001a\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010!\u001aq\u0010/\u001a\u00020.2\u0006\u0010&\u001a\u00020%2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020(0'2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020*0'2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020*0'2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020*0'H\u0082@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b/\u00100\u001a7\u00106\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00068²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "checked", "", "count", "Lh1/c;", IconElement.JSON_PROPERTY_ICON, "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "La0/l;", "interactionSource", "Lkotlin/Function0;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZILh1/c;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/f1;La0/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ld1/g;", "center", "", "radius", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "shiftAngle", "o", "(JFII)J", "dotProgress", "maxOuterDotRadius", "l", "(FF)F", "m", "(F)F", "maxInnerDotRadius", "j", "k", "Landroidx/compose/ui/graphics/Color;", "initialColor", "Lv/a;", "Lv/p;", "circleColorAnimatable", "Lv/m;", "dotProgressAnimatable", "circleRadiusAnimatable", "holeRadiusAnimatable", "Lxv3/b2;", "p", "(JLv/a;Lv/a;Lv/a;Lv/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "startMin", "startMax", "endMin", "endMax", "n", "(FFFFF)F", "trips_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nf3.d */
/* loaded from: classes6.dex */
public final class C55051d {

    /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: nf3.d$a */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f217712d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f217713e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC38595a f217714f;

        /* renamed from: g */
        public final /* synthetic */ boolean f217715g;

        /* renamed from: h */
        public final /* synthetic */ long f217716h;

        /* renamed from: i */
        public final /* synthetic */ C76878a<Color, C76938p> f217717i;

        /* renamed from: j */
        public final /* synthetic */ C76878a<Float, C76926m> f217718j;

        /* renamed from: k */
        public final /* synthetic */ C76878a<Float, C76926m> f217719k;

        /* renamed from: l */
        public final /* synthetic */ C76878a<Float, C76926m> f217720l;

        /* renamed from: m */
        public final /* synthetic */ long f217721m;

        /* renamed from: n */
        public final /* synthetic */ C76878a<Float, C76926m> f217722n;

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$EGDSTeamAnimatedActionCountToggle$2$1$1", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {162}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$a$a, reason: collision with other inner class name */
        public static final class C89997a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217723d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC38595a f217724e;

            /* renamed from: f */
            public final /* synthetic */ boolean f217725f;

            /* renamed from: g */
            public final /* synthetic */ long f217726g;

            /* renamed from: h */
            public final /* synthetic */ C76878a<Color, C76938p> f217727h;

            /* renamed from: i */
            public final /* synthetic */ C76878a<Float, C76926m> f217728i;

            /* renamed from: j */
            public final /* synthetic */ C76878a<Float, C76926m> f217729j;

            /* renamed from: k */
            public final /* synthetic */ C76878a<Float, C76926m> f217730k;

            /* renamed from: l */
            public final /* synthetic */ long f217731l;

            /* renamed from: m */
            public final /* synthetic */ C76878a<Float, C76926m> f217732m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89997a(InterfaceC38595a interfaceC38595a, boolean z14, long j14, C76878a<Color, C76938p> c76878a, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, long j15, C76878a<Float, C76926m> c76878a5, Continuation<? super C89997a> continuation) {
                super(2, continuation);
                this.f217724e = interfaceC38595a;
                this.f217725f = z14;
                this.f217726g = j14;
                this.f217727h = c76878a;
                this.f217728i = c76878a2;
                this.f217729j = c76878a3;
                this.f217730k = c76878a4;
                this.f217731l = j15;
                this.f217732m = c76878a5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89997a(this.f217724e, this.f217725f, this.f217726g, this.f217727h, this.f217728i, this.f217729j, this.f217730k, this.f217731l, this.f217732m, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217723d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    this.f217724e.mo115458a(C38596b.INSTANCE.m115461a());
                    boolean z14 = this.f217725f;
                    long j14 = this.f217726g;
                    C76878a<Color, C76938p> c76878a = this.f217727h;
                    C76878a<Float, C76926m> c76878a2 = this.f217728i;
                    C76878a<Float, C76926m> c76878a3 = this.f217729j;
                    C76878a<Float, C76926m> c76878a4 = this.f217730k;
                    long j15 = this.f217731l;
                    C76878a<Float, C76926m> c76878a5 = this.f217732m;
                    this.f217723d = 1;
                    if (C55051d.m171272b(z14, j14, c76878a, c76878a2, c76878a3, c76878a4, j15, c76878a5, this) == objM68194g) {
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
                return ((C89997a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, InterfaceC38595a interfaceC38595a, boolean z14, long j14, C76878a<Color, C76938p> c76878a, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, long j15, C76878a<Float, C76926m> c76878a5) {
            super(1);
            this.f217712d = interfaceC84103o0;
            this.f217713e = function0;
            this.f217714f = interfaceC38595a;
            this.f217715g = z14;
            this.f217716h = j14;
            this.f217717i = c76878a;
            this.f217718j = c76878a2;
            this.f217719k = c76878a3;
            this.f217720l = c76878a4;
            this.f217721m = j15;
            this.f217722n = c76878a5;
        }

        /* renamed from: a */
        public final void m171287a(boolean z14) {
            C84086k.m264625d(this.f217712d, null, null, new C89997a(this.f217714f, this.f217715g, this.f217716h, this.f217717i, this.f217718j, this.f217719k, this.f217720l, this.f217721m, this.f217722n, null), 3, null);
            Function0<Unit> function0 = this.f217713e;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m171287a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: nf3.d$b */
    public static final class b extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76878a<Float, C76926m> f217733d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76878a<Float, C76926m> c76878a) {
            super(1);
            this.f217733d = c76878a;
        }

        /* renamed from: a */
        public final void m171288a(@NotNull InterfaceC3247z0 graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.mo13174l(this.f217733d.m240822n().floatValue());
            graphicsLayer.mo13171j(this.f217733d.m240822n().floatValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m171288a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: nf3.d$c */
    public static final class c extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76878a<Color, C76938p> f217734d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f217735e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f217736f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f217737g;

        /* renamed from: h */
        public final /* synthetic */ Pair<Color, Color> f217738h;

        /* renamed from: i */
        public final /* synthetic */ Pair<Color, Color> f217739i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C76878a<Color, C76938p> c76878a, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, Pair<Color, Color> pair, Pair<Color, Color> pair2) {
            super(1);
            this.f217734d = c76878a;
            this.f217735e = c76878a2;
            this.f217736f = c76878a3;
            this.f217737g = c76878a4;
            this.f217738h = pair;
            this.f217739i = pair2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f Canvas) {
            int i14;
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            InterfaceC26244f.m77887a1(Canvas, this.f217734d.m240822n().getValue(), (this.f217735e.m240822n().floatValue() * C21067m.m61967h(Canvas.mo77893d())) / 2.0f, 0L, 0.0f, null, null, 0, 124, null);
            InterfaceC26244f.m77887a1(Canvas, Color.INSTANCE.m13137g(), (this.f217736f.m240822n().floatValue() * C21067m.m61967h(Canvas.mo77893d())) / 2.0f, 0L, 0.0f, null, null, C3237w.INSTANCE.m13726a(), 60, null);
            float fM61896m = C21061g.m61896m(Canvas.mo77895v0()) - 20.0f;
            float f14 = 0.8f * fM61896m;
            float fM171281k = C55051d.m171281k(this.f217737g.m240822n().floatValue());
            float fM171283m = C55051d.m171283m(this.f217737g.m240822n().floatValue());
            float fM171282l = C55051d.m171282l(this.f217737g.m240822n().floatValue(), fM61896m);
            float fM171280j = C55051d.m171280j(this.f217737g.m240822n().floatValue(), f14);
            Pair<Color, Color> pair = this.f217738h;
            int i15 = 0;
            int i16 = 0;
            while (true) {
                i14 = 6;
                if (i16 >= 6) {
                    break;
                }
                InterfaceC26244f.m77887a1(Canvas, (i16 % 2 == 0 ? pair.m122970e() : pair.m122971f()).getValue(), fM171283m, C55051d.m171285o(Canvas.mo77895v0(), fM171282l, i16, i15), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
                i16++;
                i15 = i15;
                pair = pair;
            }
            Pair<Color, Color> pair2 = this.f217739i;
            int i17 = i15;
            while (i17 < i14) {
                float f15 = fM171281k;
                InterfaceC26244f.m77887a1(Canvas, (i17 % 2 == 0 ? pair2.m122970e() : pair2.m122971f()).getValue(), f15, C55051d.m171285o(Canvas.mo77895v0(), fM171280j, i17, 30), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
                i17++;
                i14 = i14;
                fM171281k = f15;
            }
        }
    }

    /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nf3.d$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f217740d;

        /* renamed from: e */
        public final /* synthetic */ int f217741e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC31158c f217742f;

        /* renamed from: g */
        public final /* synthetic */ String f217743g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f217744h;

        /* renamed from: i */
        public final /* synthetic */ boolean f217745i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC2006f1 f217746j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC0016l f217747k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f217748l;

        /* renamed from: m */
        public final /* synthetic */ int f217749m;

        /* renamed from: n */
        public final /* synthetic */ int f217750n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, int i14, AbstractC31158c abstractC31158c, String str, Modifier modifier, boolean z15, InterfaceC2006f1 interfaceC2006f1, InterfaceC0016l interfaceC0016l, Function0<Unit> function0, int i15, int i16) {
            super(2);
            this.f217740d = z14;
            this.f217741e = i14;
            this.f217742f = abstractC31158c;
            this.f217743g = str;
            this.f217744h = modifier;
            this.f217745i = z15;
            this.f217746j = interfaceC2006f1;
            this.f217747k = interfaceC0016l;
            this.f217748l = function0;
            this.f217749m = i15;
            this.f217750n = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C55051d.m171271a(this.f217740d, this.f217741e, this.f217742f, this.f217743g, this.f217744h, this.f217745i, this.f217746j, this.f217747k, this.f217748l, interfaceC3048a, C53512x1.m167679a(this.f217749m | 1), this.f217750n);
        }
    }

    /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$EGDSTeamAnimatedActionCountToggle$animate$2", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {107, 131}, m123677m = "invokeSuspend")
    /* renamed from: nf3.d$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f217751d;

        /* renamed from: e */
        public /* synthetic */ Object f217752e;

        /* renamed from: f */
        public final /* synthetic */ boolean f217753f;

        /* renamed from: g */
        public final /* synthetic */ long f217754g;

        /* renamed from: h */
        public final /* synthetic */ C76878a<Color, C76938p> f217755h;

        /* renamed from: i */
        public final /* synthetic */ C76878a<Float, C76926m> f217756i;

        /* renamed from: j */
        public final /* synthetic */ C76878a<Float, C76926m> f217757j;

        /* renamed from: k */
        public final /* synthetic */ C76878a<Float, C76926m> f217758k;

        /* renamed from: l */
        public final /* synthetic */ long f217759l;

        /* renamed from: m */
        public final /* synthetic */ C76878a<Float, C76926m> f217760m;

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$EGDSTeamAnimatedActionCountToggle$animate$2$1", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {109}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217761d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Color, C76938p> f217762e;

            /* renamed from: f */
            public final /* synthetic */ long f217763f;

            /* renamed from: g */
            public final /* synthetic */ int f217764g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76878a<Color, C76938p> c76878a, long j14, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f217762e = c76878a;
                this.f217763f = j14;
                this.f217764g = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f217762e, this.f217763f, this.f217764g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217761d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Color, C76938p> c76878a = this.f217762e;
                    Color colorM13116j = Color.m13116j(this.f217763f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(this.f217764g, 0, null, 6, null);
                    this.f217761d = 1;
                    if (C76878a.m240813g(c76878a, colorM13116j, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$EGDSTeamAnimatedActionCountToggle$animate$2$2", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {112}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$e$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217765d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f217766e;

            /* renamed from: f */
            public final /* synthetic */ int f217767f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C76878a<Float, C76926m> c76878a, int i14, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f217766e = c76878a;
                this.f217767f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f217766e, this.f217767f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217765d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f217766e;
                    Float fM123671c = Boxing.m123671c(1.0f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(this.f217767f, 0, null, 6, null);
                    this.f217765d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$EGDSTeamAnimatedActionCountToggle$animate$2$3", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {115}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$e$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217768d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f217769e;

            /* renamed from: f */
            public final /* synthetic */ int f217770f;

            /* renamed from: g */
            public final /* synthetic */ int f217771g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C76878a<Float, C76926m> c76878a, int i14, int i15, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f217769e = c76878a;
                this.f217770f = i14;
                this.f217771g = i15;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new c(this.f217769e, this.f217770f, this.f217771g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217768d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f217769e;
                    Float fM123671c = Boxing.m123671c(1.01f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(this.f217770f, this.f217771g, null, 4, null);
                    this.f217768d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$EGDSTeamAnimatedActionCountToggle$animate$2$4", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {121, 122}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$e$d */
        public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217772d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f217773e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C76878a<Float, C76926m> c76878a, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f217773e = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new d(this.f217773e, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
            
                if (kotlin.C76878a.m240813g(r3, r4, r5, null, null, r11, 12, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r11.f217772d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r12)
                    goto L51
                L12:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L1a:
                    kotlin.ResultKt.m122984b(r12)
                    goto L31
                L1e:
                    kotlin.ResultKt.m122984b(r12)
                    v.a<java.lang.Float, v.m> r12 = r11.f217773e
                    r1 = 0
                    java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)
                    r11.f217772d = r3
                    java.lang.Object r12 = r12.m240829u(r1, r11)
                    if (r12 != r0) goto L31
                    goto L50
                L31:
                    v.a<java.lang.Float, v.m> r3 = r11.f217773e
                    r12 = 1065353216(0x3f800000, float:1.0)
                    java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r12)
                    r12 = 1137180672(0x43c80000, float:400.0)
                    r1 = 4
                    r5 = 1056964608(0x3f000000, float:0.5)
                    r6 = 0
                    v.o1 r5 = kotlin.C76914j.m240972l(r5, r12, r6, r1, r6)
                    r11.f217772d = r2
                    r7 = 0
                    r9 = 12
                    r10 = 0
                    r8 = r11
                    java.lang.Object r11 = kotlin.C76878a.m240813g(r3, r4, r5, r6, r7, r8, r9, r10)
                    if (r11 != r0) goto L51
                L50:
                    return r0
                L51:
                    kotlin.Unit r11 = kotlin.Unit.f159932a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: nf3.C55051d.e.d.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$EGDSTeamAnimatedActionCountToggle$animate$2$5", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {128}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$e$e, reason: collision with other inner class name */
        public static final class C89998e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217774d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f217775e;

            /* renamed from: f */
            public final /* synthetic */ int f217776f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89998e(C76878a<Float, C76926m> c76878a, int i14, Continuation<? super C89998e> continuation) {
                super(2, continuation);
                this.f217775e = c76878a;
                this.f217776f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89998e(this.f217775e, this.f217776f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217774d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f217775e;
                    Float fM123671c = Boxing.m123671c(1.0f);
                    C76969y1 c76969y1M240974n = C76914j.m240974n(this.f217776f, 0, null, 6, null);
                    this.f217774d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
                return ((C89998e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, long j14, C76878a<Color, C76938p> c76878a, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, long j15, C76878a<Float, C76926m> c76878a5, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f217753f = z14;
            this.f217754g = j14;
            this.f217755h = c76878a;
            this.f217756i = c76878a2;
            this.f217757j = c76878a3;
            this.f217758k = c76878a4;
            this.f217759l = j15;
            this.f217760m = c76878a5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            e eVar = new e(this.f217753f, this.f217754g, this.f217755h, this.f217756i, this.f217757j, this.f217758k, this.f217759l, this.f217760m, continuation);
            eVar.f217752e = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x00a4, code lost:
        
            if (nf3.C55051d.m171286p(r3, r5, r6, r7, r8, r13) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r13.f217751d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r14)
                goto La7
            L13:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1b:
                kotlin.ResultKt.m122984b(r14)
                goto L93
            L1f:
                kotlin.ResultKt.m122984b(r14)
                java.lang.Object r14 = r13.f217752e
                r4 = r14
                xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                boolean r14 = r13.f217753f
                if (r14 == 0) goto L2e
                kotlin.Unit r13 = kotlin.Unit.f159932a
                return r13
            L2e:
                nf3.d$e$a r5 = new nf3.d$e$a
                v.a<androidx.compose.ui.graphics.Color, v.p> r6 = r13.f217755h
                long r7 = r13.f217759l
                r10 = 0
                r9 = 300(0x12c, float:4.2E-43)
                r5.<init>(r6, r7, r9, r10)
                r14 = r9
                r8 = 3
                r9 = 0
                r7 = r5
                r5 = 0
                r6 = 0
                xv3.b2 r1 = xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                nf3.d$e$b r7 = new nf3.d$e$b
                v.a<java.lang.Float, v.m> r5 = r13.f217757j
                r7.<init>(r5, r14, r10)
                r5 = 0
                xv3.b2 r11 = xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                nf3.d$e$c r7 = new nf3.d$e$c
                v.a<java.lang.Float, v.m> r5 = r13.f217758k
                r6 = 200(0xc8, float:2.8E-43)
                r7.<init>(r5, r14, r6, r10)
                r5 = 0
                r6 = 0
                xv3.b2 r14 = xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                nf3.d$e$d r7 = new nf3.d$e$d
                v.a<java.lang.Float, v.m> r5 = r13.f217760m
                r7.<init>(r5, r10)
                r5 = 0
                xv3.b2 r12 = xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                nf3.d$e$e r7 = new nf3.d$e$e
                v.a<java.lang.Float, v.m> r5 = r13.f217756i
                r6 = 900(0x384, float:1.261E-42)
                r7.<init>(r5, r6, r10)
                r5 = 0
                r6 = 0
                xv3.b2 r4 = xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                r5 = 5
                xv3.b2[] r5 = new xv3.InterfaceC84046b2[r5]
                r6 = 0
                r5[r6] = r1
                r5[r3] = r11
                r5[r2] = r14
                r14 = 3
                r5[r14] = r12
                r14 = 4
                r5[r14] = r4
                r13.f217751d = r3
                java.lang.Object r14 = xv3.C84063f.m264517c(r5, r13)
                if (r14 != r0) goto L93
                goto La6
            L93:
                long r3 = r13.f217754g
                v.a<androidx.compose.ui.graphics.Color, v.p> r5 = r13.f217755h
                v.a<java.lang.Float, v.m> r6 = r13.f217756i
                v.a<java.lang.Float, v.m> r7 = r13.f217757j
                v.a<java.lang.Float, v.m> r8 = r13.f217758k
                r13.f217751d = r2
                r9 = r13
                java.lang.Object r13 = nf3.C55051d.m171279i(r3, r5, r6, r7, r8, r9)
                if (r13 != r0) goto La7
            La6:
                return r0
            La7:
                kotlin.Unit r13 = kotlin.Unit.f159932a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: nf3.C55051d.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$resetAnimation$2", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nf3.d$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f217777d;

        /* renamed from: e */
        public /* synthetic */ Object f217778e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Color, C76938p> f217779f;

        /* renamed from: g */
        public final /* synthetic */ long f217780g;

        /* renamed from: h */
        public final /* synthetic */ C76878a<Float, C76926m> f217781h;

        /* renamed from: i */
        public final /* synthetic */ C76878a<Float, C76926m> f217782i;

        /* renamed from: j */
        public final /* synthetic */ C76878a<Float, C76926m> f217783j;

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$resetAnimation$2$1", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {285}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217784d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Color, C76938p> f217785e;

            /* renamed from: f */
            public final /* synthetic */ long f217786f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76878a<Color, C76938p> c76878a, long j14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f217785e = c76878a;
                this.f217786f = j14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f217785e, this.f217786f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217784d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Color, C76938p> c76878a = this.f217785e;
                    Color colorM13116j = Color.m13116j(this.f217786f);
                    this.f217784d = 1;
                    if (c76878a.m240829u(colorM13116j, this) == objM68194g) {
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

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$resetAnimation$2$2", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {286}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$f$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217787d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f217788e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C76878a<Float, C76926m> c76878a, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f217788e = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f217788e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217787d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f217788e;
                    Float fM123671c = Boxing.m123671c(0.0f);
                    this.f217787d = 1;
                    if (c76878a.m240829u(fM123671c, this) == objM68194g) {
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
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$resetAnimation$2$3", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {287}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$f$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217789d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f217790e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C76878a<Float, C76926m> c76878a, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f217790e = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new c(this.f217790e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217789d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f217790e;
                    Float fM123671c = Boxing.m123671c(0.0f);
                    this.f217789d = 1;
                    if (c76878a.m240829u(fM123671c, this) == objM68194g) {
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
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSTeamAnimatedActionCountToggle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggleKt$resetAnimation$2$4", m123675f = "EGDSTeamAnimatedActionCountToggle.kt", m123676l = {288}, m123677m = "invokeSuspend")
        /* renamed from: nf3.d$f$d */
        public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f217791d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f217792e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C76878a<Float, C76926m> c76878a, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f217792e = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new d(this.f217792e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f217791d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f217792e;
                    Float fM123671c = Boxing.m123671c(0.0f);
                    this.f217791d = 1;
                    if (c76878a.m240829u(fM123671c, this) == objM68194g) {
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
                return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C76878a<Color, C76938p> c76878a, long j14, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f217779f = c76878a;
            this.f217780g = j14;
            this.f217781h = c76878a2;
            this.f217782i = c76878a3;
            this.f217783j = c76878a4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = new f(this.f217779f, this.f217780g, this.f217781h, this.f217782i, this.f217783j, continuation);
            fVar.f217778e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f217777d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f217778e;
            C84086k.m264625d(interfaceC84103o0, null, null, new a(this.f217779f, this.f217780g, null), 3, null);
            C84086k.m264625d(interfaceC84103o0, null, null, new b(this.f217781h, null), 3, null);
            C84086k.m264625d(interfaceC84103o0, null, null, new c(this.f217782i, null), 3, null);
            return C84086k.m264625d(interfaceC84103o0, null, null, new d(this.f217783j, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final void m171271a(boolean z14, int i14, @NotNull AbstractC31158c icon, @NotNull String contentDescription, Modifier modifier, boolean z15, InterfaceC2006f1 interfaceC2006f1, InterfaceC0016l interfaceC0016l, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        InterfaceC2006f1 interfaceC2006f1M7338a;
        int i17;
        InterfaceC0016l interfaceC0016l2;
        Object obj;
        long jM47391Z6;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-429730053);
        Modifier modifier2 = (i16 & 16) != 0 ? Modifier.INSTANCE : modifier;
        boolean z16 = (i16 & 32) != 0 ? true : z15;
        if ((i16 & 64) != 0) {
            i17 = i15 & (-3670017);
            interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
        } else {
            interfaceC2006f1M7338a = interfaceC2006f1;
            i17 = i15;
        }
        if ((i16 & 128) != 0) {
            interfaceC3048aMo12172C.mo12197N(-492369756);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC0016l2 = (InterfaceC0016l) objMo12199O;
        } else {
            interfaceC0016l2 = interfaceC0016l;
        }
        Function0<Unit> function02 = (i16 & 256) != 0 ? null : function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-429730053, i17, -1, "com.expediagroup.egds.components.trips.composables.EGDSTeamAnimatedActionCountToggle (EGDSTeamAnimatedActionCountToggle.kt:76)");
        }
        C18516a c18516a = C18516a.f60310a;
        int i18 = C18516a.f60311b;
        long jM13117k = Color.m13117k(c18516a.m47412a1(interfaceC3048aMo12172C, i18));
        long jM13117k2 = Color.m13117k(c18516a.m47359Y0(interfaceC3048aMo12172C, i18));
        Pair pair = new Pair(Color.m13116j(Color.m13117k(c18516a.m47359Y0(interfaceC3048aMo12172C, i18))), Color.m13116j(Color.m13117k(c18516a.m47493d1(interfaceC3048aMo12172C, i18))));
        Pair pair2 = new Pair(Color.m13116j(Color.m13117k(c18516a.m47412a1(interfaceC3048aMo12172C, i18))), Color.m13116j(Color.m13117k(c18516a.m47466c1(interfaceC3048aMo12172C, i18))));
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C1835r0.m6485a(jM13117k);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C76878a c76878a = (C76878a) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        int i19 = i17;
        if (objMo12199O3 == companion.m12453a()) {
            obj = null;
            objMo12199O3 = C76882b.m240842b(0.0f, 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        } else {
            obj = null;
        }
        interfaceC3048aMo12172C.mo12221Z();
        C76878a c76878a2 = (C76878a) objMo12199O3;
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C76882b.m240842b(0.0f, 0.0f, 2, obj);
            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C76878a c76878a3 = (C76878a) objMo12199O4;
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = C76882b.m240842b(1.0f, 0.0f, 2, obj);
            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C76878a c76878a4 = (C76878a) objMo12199O5;
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = C76882b.m240842b(0.0f, 0.0f, 2, obj);
            interfaceC3048aMo12172C.mo12187I(objMo12199O6);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C76878a c76878a5 = (C76878a) objMo12199O6;
        interfaceC3048aMo12172C.mo12197N(773894976);
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O7 == companion.m12453a()) {
            C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
            interfaceC3048aMo12172C.mo12187I(c53498u);
            objMo12199O7 = c53498u;
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O7).getCoroutineScope();
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC38595a interfaceC38595a = (InterfaceC38595a) interfaceC3048aMo12172C.mo12231e(C3448c1.m14930k());
        InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12802e, false, interfaceC3048aMo12172C, 6);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifier2);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        if (z14) {
            interfaceC3048aMo12172C.mo12197N(1968246645);
            jM47391Z6 = c18516a.m47339X6(interfaceC3048aMo12172C, i18);
        } else {
            interfaceC3048aMo12172C.mo12197N(1968246679);
            jM47391Z6 = c18516a.m47391Z6(interfaceC3048aMo12172C, i18);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Function0<Unit> function03 = function02;
        boolean z17 = z16;
        C55048a.m171264a(i14, jM47391Z6, icon, z17, contentDescription, C3244y0.m13758a(C2322d.m8692a(Modifier.INSTANCE, z14, interfaceC0016l2, null, z16, C77024i.m241438h(C77024i.INSTANCE.m241446b()), new a(coroutineScope, function02, interfaceC38595a, z14, jM13117k, c76878a, c76878a5, c76878a2, c76878a3, jM13117k2, c76878a4)), new b(c76878a4)), interfaceC2006f1M7338a, interfaceC0016l2, interfaceC3048aMo12172C, ((i19 >> 3) & 14) | 512 | ((i19 >> 6) & 7168) | (57344 & (i19 << 3)) | (i19 & 3670016) | (i19 & 29360128), 0);
        C1965l.m7193a(C3244y0.m13760c(c2024l.mo7509j(modifier2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, C3222t0.INSTANCE.m13589c(), Settings.DEFAULT_INITIAL_WINDOW_SIZE, null), new c(c76878a, c76878a2, c76878a3, c76878a5, pair, pair2), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new d(z14, i14, icon, contentDescription, modifier2, z17, interfaceC2006f1M7338a, interfaceC0016l2, function03, i15, i16));
    }

    /* renamed from: b */
    public static final Object m171272b(boolean z14, long j14, C76878a<Color, C76938p> c76878a, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, long j15, C76878a<Float, C76926m> c76878a5, Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new e(z14, j14, c76878a, c76878a2, c76878a3, c76878a4, j15, c76878a5, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: j */
    public static final float m171280j(float f14, float f15) {
        return f14 < 0.3f ? m171284n(f14, 0.0f, 0.3f, 0.0f, f15) : f15;
    }

    /* renamed from: k */
    public static final float m171281k(float f14) {
        if (f14 == 0.0f) {
            return 0.0f;
        }
        if (f14 < 0.2f) {
            return 10.0f;
        }
        return f14 < 0.5f ? m171284n(f14, 0.2f, 0.5f, 10.0f, 3.0f) : m171284n(f14, 0.5f, 1.0f, 3.0f, 0.0f);
    }

    /* renamed from: l */
    public static final float m171282l(float f14, float f15) {
        return f14 < 0.3f ? m171284n(f14, 0.0f, 0.3f, 0.0f, f15 * 0.8f) : m171284n(f14, 0.3f, 1.0f, 0.8f * f15, f15);
    }

    /* renamed from: m */
    public static final float m171283m(float f14) {
        if (f14 == 0.0f) {
            return 0.0f;
        }
        if (f14 < 0.7f) {
            return 10.0f;
        }
        return m171284n(f14, 0.7f, 1.0f, 10.0f, 0.0f);
    }

    /* renamed from: n */
    public static final float m171284n(float f14, float f15, float f16, float f17, float f18) {
        return f17 + (((f14 - f15) / (f16 - f15)) * (f18 - f17));
    }

    /* renamed from: o */
    public static final long m171285o(long j14, float f14, int i14, int i15) {
        double d14 = ((i14 * 60) - i15) * 0.017453292f;
        return C21062h.m61909a(C21061g.m61896m(j14) + (((float) Math.cos(d14)) * f14), C21061g.m61897n(j14) + (f14 * ((float) Math.sin(d14))));
    }

    /* renamed from: p */
    public static final Object m171286p(long j14, C76878a<Color, C76938p> c76878a, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, Continuation<? super InterfaceC84046b2> continuation) {
        return C84107p0.m264718e(new f(c76878a, j14, c76878a2, c76878a3, c76878a4, null), continuation);
    }
}
