package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ju3.C38171b;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p794z.InterfaceC86420k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Pager.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÝ\u0001\u0010#\u001a\u00020 2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2,\u0010\"\u001a(\u0012\u0004\u0012\u00020\u001e\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u001d¢\u0006\u0002\b!H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001aÝ\u0001\u0010'\u001a\u00020 2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2,\u0010\"\u001a(\u0012\u0004\u0012\u00020\u001e\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u001d¢\u0006\u0002\b!H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001aS\u00101\u001a\u00020\b*\u00020\u001b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\bH\u0000¢\u0006\u0004\b1\u00102\u001a3\u00106\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u00102\u0006\u00105\u001a\u0002042\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b6\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00068"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Landroidx/compose/foundation/pager/f;", "pageSize", "", "beyondViewportPageCount", "Ll2/h;", "pageSpacing", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Landroidx/compose/foundation/gestures/r0;", "flingBehavior", "", "userScrollEnabled", "reverseLayout", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "Landroidx/compose/ui/input/nestedscroll/a;", "pageNestedScrollConnection", "Lz/k;", "snapPosition", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/u;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "Lkotlin/ExtensionFunctionType;", "pageContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/pager/f;IFLandroidx/compose/ui/c$c;Landroidx/compose/foundation/gestures/r0;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Lz/k;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "b", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/pager/f;IFLandroidx/compose/ui/c$b;Landroidx/compose/foundation/gestures/r0;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Lz/k;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "layoutSize", "spaceBetweenPages", "beforeContentPadding", "afterContentPadding", "currentPage", "", "currentPageOffsetFraction", "pageCount", "e", "(Lz/k;IIIIIIFI)I", "isVertical", "Lxv3/o0;", "scope", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;ZLxv3/o0;Z)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.l */
/* loaded from: classes.dex */
public final class C2287l {

    /* compiled from: Pager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.l$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f11497d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f11498e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f11499f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2281f f11500g;

        /* renamed from: h */
        public final /* synthetic */ int f11501h;

        /* renamed from: i */
        public final /* synthetic */ float f11502i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3070c.c f11503j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC1936r0 f11504k;

        /* renamed from: l */
        public final /* synthetic */ boolean f11505l;

        /* renamed from: m */
        public final /* synthetic */ boolean f11506m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Integer, Object> f11507n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC3261a f11508o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC86420k f11509p;

        /* renamed from: q */
        public final /* synthetic */ Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> f11510q;

        /* renamed from: r */
        public final /* synthetic */ int f11511r;

        /* renamed from: s */
        public final /* synthetic */ int f11512s;

        /* renamed from: t */
        public final /* synthetic */ int f11513t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PagerState pagerState, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, InterfaceC2281f interfaceC2281f, int i14, float f14, InterfaceC3070c.c cVar, InterfaceC1936r0 interfaceC1936r0, boolean z14, boolean z15, Function1<? super Integer, ? extends Object> function1, InterfaceC3261a interfaceC3261a, InterfaceC86420k interfaceC86420k, Function4<? super InterfaceC2296u, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f11497d = pagerState;
            this.f11498e = modifier;
            this.f11499f = interfaceC2006f1;
            this.f11500g = interfaceC2281f;
            this.f11501h = i14;
            this.f11502i = f14;
            this.f11503j = cVar;
            this.f11504k = interfaceC1936r0;
            this.f11505l = z14;
            this.f11506m = z15;
            this.f11507n = function1;
            this.f11508o = interfaceC3261a;
            this.f11509p = interfaceC86420k;
            this.f11510q = function4;
            this.f11511r = i15;
            this.f11512s = i16;
            this.f11513t = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2287l.m8566a(this.f11497d, this.f11498e, this.f11499f, this.f11500g, this.f11501h, this.f11502i, this.f11503j, this.f11504k, this.f11505l, this.f11506m, this.f11507n, this.f11508o, this.f11509p, this.f11510q, interfaceC3048a, C53512x1.m167679a(this.f11511r | 1), C53512x1.m167679a(this.f11512s), this.f11513t);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.l$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f11514d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f11515e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f11516f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2281f f11517g;

        /* renamed from: h */
        public final /* synthetic */ int f11518h;

        /* renamed from: i */
        public final /* synthetic */ float f11519i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3070c.b f11520j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC1936r0 f11521k;

        /* renamed from: l */
        public final /* synthetic */ boolean f11522l;

        /* renamed from: m */
        public final /* synthetic */ boolean f11523m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Integer, Object> f11524n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC3261a f11525o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC86420k f11526p;

        /* renamed from: q */
        public final /* synthetic */ Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> f11527q;

        /* renamed from: r */
        public final /* synthetic */ int f11528r;

        /* renamed from: s */
        public final /* synthetic */ int f11529s;

        /* renamed from: t */
        public final /* synthetic */ int f11530t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(PagerState pagerState, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, InterfaceC2281f interfaceC2281f, int i14, float f14, InterfaceC3070c.b bVar, InterfaceC1936r0 interfaceC1936r0, boolean z14, boolean z15, Function1<? super Integer, ? extends Object> function1, InterfaceC3261a interfaceC3261a, InterfaceC86420k interfaceC86420k, Function4<? super InterfaceC2296u, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f11514d = pagerState;
            this.f11515e = modifier;
            this.f11516f = interfaceC2006f1;
            this.f11517g = interfaceC2281f;
            this.f11518h = i14;
            this.f11519i = f14;
            this.f11520j = bVar;
            this.f11521k = interfaceC1936r0;
            this.f11522l = z14;
            this.f11523m = z15;
            this.f11524n = function1;
            this.f11525o = interfaceC3261a;
            this.f11526p = interfaceC86420k;
            this.f11527q = function4;
            this.f11528r = i15;
            this.f11529s = i16;
            this.f11530t = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2287l.m8567b(this.f11514d, this.f11515e, this.f11516f, this.f11517g, this.f11518h, this.f11519i, this.f11520j, this.f11521k, this.f11522l, this.f11523m, this.f11524n, this.f11525o, this.f11526p, this.f11527q, interfaceC3048a, C53512x1.m167679a(this.f11528r | 1), C53512x1.m167679a(this.f11529s), this.f11530t);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.l$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11531d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f11532e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f11533f;

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.pager.l$c$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f11534d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f11535e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f11534d = pagerState;
                this.f11535e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(C2287l.m8572g(this.f11534d, this.f11535e));
            }
        }

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.pager.l$c$b */
        public static final class b extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f11536d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f11537e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f11536d = pagerState;
                this.f11537e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(C2287l.m8573h(this.f11536d, this.f11537e));
            }
        }

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.pager.l$c$c, reason: collision with other inner class name */
        public static final class C89106c extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f11538d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f11539e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89106c(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f11538d = pagerState;
                this.f11539e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(C2287l.m8572g(this.f11538d, this.f11539e));
            }
        }

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.pager.l$c$d */
        public static final class d extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f11540d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f11541e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f11540d = pagerState;
                this.f11541e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(C2287l.m8573h(this.f11540d, this.f11541e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
            super(1);
            this.f11531d = z14;
            this.f11532e = pagerState;
            this.f11533f = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            if (this.f11531d) {
                C77035t.m241612N(interfaceC77038w, null, new a(this.f11532e, this.f11533f), 1, null);
                C77035t.m241605H(interfaceC77038w, null, new b(this.f11532e, this.f11533f), 1, null);
            } else {
                C77035t.m241608J(interfaceC77038w, null, new C89106c(this.f11532e, this.f11533f), 1, null);
                C77035t.m241610L(interfaceC77038w, null, new d(this.f11532e, this.f11533f), 1, null);
            }
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1", m123675f = "Pager.kt", m123676l = {474}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.pager.l$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11542d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f11543e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagerState pagerState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f11543e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f11543e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11542d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f11543e;
                this.f11542d = 1;
                if (C2275a0.m8527f(pagerState, this) == objM68194g) {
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

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1", m123675f = "Pager.kt", m123676l = {463}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.pager.l$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11544d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f11545e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PagerState pagerState, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f11545e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.f11545e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11544d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f11545e;
                this.f11544d = 1;
                if (C2275a0.m8526e(pagerState, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8566a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.PagerState r34, androidx.compose.p019ui.Modifier r35, androidx.compose.foundation.layout.InterfaceC2006f1 r36, androidx.compose.foundation.pager.InterfaceC2281f r37, int r38, float r39, androidx.compose.p019ui.InterfaceC3070c.c r40, androidx.compose.foundation.gestures.InterfaceC1936r0 r41, boolean r42, boolean r43, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r44, androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a r45, p794z.InterfaceC86420k r46, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.InterfaceC2296u, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.C2287l.m8566a(androidx.compose.foundation.pager.PagerState, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, androidx.compose.foundation.pager.f, int, float, androidx.compose.ui.c$c, androidx.compose.foundation.gestures.r0, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.input.nestedscroll.a, z.k, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8567b(@org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.PagerState r34, androidx.compose.p019ui.Modifier r35, androidx.compose.foundation.layout.InterfaceC2006f1 r36, androidx.compose.foundation.pager.InterfaceC2281f r37, int r38, float r39, androidx.compose.p019ui.InterfaceC3070c.b r40, androidx.compose.foundation.gestures.InterfaceC1936r0 r41, boolean r42, boolean r43, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r44, androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a r45, p794z.InterfaceC86420k r46, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.InterfaceC2296u, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.C2287l.m8567b(androidx.compose.foundation.pager.PagerState, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, androidx.compose.foundation.pager.f, int, float, androidx.compose.ui.c$b, androidx.compose.foundation.gestures.r0, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.input.nestedscroll.a, z.k, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final int m8570e(@NotNull InterfaceC86420k interfaceC86420k, int i14, int i15, int i16, int i17, int i18, int i19, float f14, int i24) {
        return C38171b.m114355d(interfaceC86420k.mo198563a(i14, i15, i17, i18, i19, i24) - (f14 * (i15 + i16)));
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m8571f(@NotNull Modifier modifier, @NotNull PagerState pagerState, boolean z14, @NotNull InterfaceC84103o0 interfaceC84103o0, boolean z15) {
        return z15 ? modifier.then(C77028m.m241498f(Modifier.INSTANCE, false, new c(z14, pagerState, interfaceC84103o0), 1, null)) : modifier.then(Modifier.INSTANCE);
    }

    /* renamed from: g */
    public static final boolean m8572g(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
        if (!pagerState.getCanScrollBackward()) {
            return false;
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new d(pagerState, null), 3, null);
        return true;
    }

    /* renamed from: h */
    public static final boolean m8573h(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
        if (!pagerState.getCanScrollForward()) {
            return false;
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new e(pagerState, null), 3, null);
        return true;
    }
}
