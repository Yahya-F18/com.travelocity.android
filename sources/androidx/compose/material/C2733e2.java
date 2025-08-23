package androidx.compose.material;

import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.C42776y;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ModalBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aG\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0089\u0001\u0010\u001e\u001a\u00020\r2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010 \u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!\u001a0\u0010%\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010$\u001a\u00020\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a#\u0010,\u001a\u00020+2\n\u0010(\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-\"\u0014\u0010/\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010.\"\u0014\u00100\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010.\"\u0014\u00101\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063²\u0006\f\u00102\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/material/g2;", "initialValue", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "skipHalfExpanded", "Landroidx/compose/material/f2;", "j", "(Landroidx/compose/material/g2;Lv/i;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)Landroidx/compose/material/f2;", "Landroidx/compose/foundation/layout/q;", "", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/Modifier;", "modifier", "sheetState", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/f2;", "sheetShape", "Ll2/h;", "sheetElevation", "Landroidx/compose/ui/graphics/Color;", "sheetBackgroundColor", "sheetContentColor", "scrimColor", "Lkotlin/Function0;", "content", "b", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/f2;ZLandroidx/compose/ui/graphics/f2;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "i", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/f2;)Landroidx/compose/ui/Modifier;", "color", "onDismiss", "visible", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/material/c;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/ui/input/nestedscroll/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/c;Landroidx/compose/foundation/gestures/c0;)Landroidx/compose/ui/input/nestedscroll/a;", "F", "ModalBottomSheetPositionalThreshold", "ModalBottomSheetVelocityThreshold", "MaxModalBottomSheetWidth", "alpha", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.e2 */
/* loaded from: classes.dex */
public final class C2733e2 {

    /* renamed from: a */
    public static final float f14506a = C42759h.m134762p(56);

    /* renamed from: b */
    public static final float f14507b = C42759h.m134762p(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    /* renamed from: c */
    public static final float f14508c = C42759h.m134762p(640);

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\"\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"androidx/compose/material/e2$a", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Ld1/g;", "b", "(F)J", "Ll2/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.e2$a */
    public static final class a implements InterfaceC3261a {

        /* renamed from: d */
        public final /* synthetic */ C2718c<?> f14509d;

        /* renamed from: e */
        public final /* synthetic */ EnumC1906c0 f14510e;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m123675f = "ModalBottomSheet.kt", m123676l = {590}, m123677m = "onPostFling-RZ2iAVY")
        /* renamed from: androidx.compose.material.e2$a$a, reason: collision with other inner class name */
        public static final class C89166a extends ContinuationImpl {

            /* renamed from: d */
            public long f14511d;

            /* renamed from: e */
            public /* synthetic */ Object f14512e;

            /* renamed from: g */
            public int f14514g;

            public C89166a(Continuation<? super C89166a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f14512e = obj;
                this.f14514g |= Integer.MIN_VALUE;
                return a.this.mo279717onPostFlingRZ2iAVY(0L, 0L, this);
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m123675f = "ModalBottomSheet.kt", m123676l = {581}, m123677m = "onPreFling-QWom1Mo")
        /* renamed from: androidx.compose.material.e2$a$b */
        public static final class b extends ContinuationImpl {

            /* renamed from: d */
            public long f14515d;

            /* renamed from: e */
            public /* synthetic */ Object f14516e;

            /* renamed from: g */
            public int f14518g;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f14516e = obj;
                this.f14518g |= Integer.MIN_VALUE;
                return a.this.mo279761onPreFlingQWom1Mo(0L, this);
            }
        }

        public a(C2718c<?> c2718c, EnumC1906c0 enumC1906c0) {
            this.f14509d = c2718c;
            this.f14510e = enumC1906c0;
        }

        @JvmName
        /* renamed from: a */
        private final float m10780a(long j14) {
            return this.f14510e == EnumC1906c0.Horizontal ? C21061g.m61896m(j14) : C21061g.m61897n(j14);
        }

        /* renamed from: b */
        private final long m10781b(float f14) {
            EnumC1906c0 enumC1906c0 = this.f14510e;
            float f15 = enumC1906c0 == EnumC1906c0.Horizontal ? f14 : 0.0f;
            if (enumC1906c0 != EnumC1906c0.Vertical) {
                f14 = 0.0f;
            }
            return C21062h.m61909a(f15, f14);
        }

        @JvmName
        /* renamed from: c */
        private final float m10782c(long j14) {
            return this.f14510e == EnumC1906c0.Horizontal ? C42776y.m134900h(j14) : C42776y.m134901i(j14);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPostFling-RZ2iAVY */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo279717onPostFlingRZ2iAVY(long r3, long r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r7) {
            /*
                r2 = this;
                boolean r3 = r7 instanceof androidx.compose.material.C2733e2.a.C89166a
                if (r3 == 0) goto L13
                r3 = r7
                androidx.compose.material.e2$a$a r3 = (androidx.compose.material.C2733e2.a.C89166a) r3
                int r4 = r3.f14514g
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r4 & r0
                if (r1 == 0) goto L13
                int r4 = r4 - r0
                r3.f14514g = r4
                goto L18
            L13:
                androidx.compose.material.e2$a$a r3 = new androidx.compose.material.e2$a$a
                r3.<init>(r7)
            L18:
                java.lang.Object r4 = r3.f14512e
                java.lang.Object r7 = du3.C23268a.m68194g()
                int r0 = r3.f14514g
                r1 = 1
                if (r0 == 0) goto L33
                if (r0 != r1) goto L2b
                long r5 = r3.f14511d
                kotlin.ResultKt.m122984b(r4)
                goto L47
            L2b:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
            L33:
                kotlin.ResultKt.m122984b(r4)
                androidx.compose.material.c<?> r4 = r2.f14509d
                float r2 = r2.m10782c(r5)
                r3.f14511d = r5
                r3.f14514g = r1
                java.lang.Object r2 = r4.m10659H(r2, r3)
                if (r2 != r7) goto L47
                return r7
            L47:
                l2.y r2 = p396l2.C42776y.m134894b(r5)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2733e2.a.mo279717onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPostScroll-DzOQY0M */
        public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
            return C3266f.m13866f(source, C3266f.INSTANCE.m13870d()) ? m10781b(this.f14509d.m10666n(m10780a(available))) : C21061g.INSTANCE.m61908c();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo279761onPreFlingQWom1Mo(long r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r8) {
            /*
                r5 = this;
                boolean r0 = r8 instanceof androidx.compose.material.C2733e2.a.b
                if (r0 == 0) goto L13
                r0 = r8
                androidx.compose.material.e2$a$b r0 = (androidx.compose.material.C2733e2.a.b) r0
                int r1 = r0.f14518g
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f14518g = r1
                goto L18
            L13:
                androidx.compose.material.e2$a$b r0 = new androidx.compose.material.e2$a$b
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f14516e
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f14518g
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                long r6 = r0.f14515d
                kotlin.ResultKt.m122984b(r8)
                goto L66
            L2b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L33:
                kotlin.ResultKt.m122984b(r8)
                float r8 = r5.m10782c(r6)
                androidx.compose.material.c<?> r2 = r5.f14509d
                float r2 = r2.m10653B()
                r4 = 0
                int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r4 >= 0) goto L60
                androidx.compose.material.c<?> r4 = r5.f14509d
                androidx.compose.material.u0 r4 = r4.m10667o()
                float r4 = r4.mo11196d()
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 <= 0) goto L60
                androidx.compose.material.c<?> r5 = r5.f14509d
                r0.f14515d = r6
                r0.f14518g = r3
                java.lang.Object r5 = r5.m10659H(r8, r0)
                if (r5 != r1) goto L66
                return r1
            L60:
                l2.y$a r5 = p396l2.C42776y.INSTANCE
                long r6 = r5.m134908a()
            L66:
                l2.y r5 = p396l2.C42776y.m134894b(r6)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2733e2.a.mo279761onPreFlingQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPreScroll-OzD1aCk */
        public long mo279749onPreScrollOzD1aCk(long available, int source) {
            float fM10780a = m10780a(available);
            return (fM10780a >= 0.0f || !C3266f.m13866f(source, C3266f.INSTANCE.m13870d())) ? C21061g.INSTANCE.m61908c() : m10781b(this.f14509d.m10666n(fM10780a));
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.e2$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f14519d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f14520e;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", m123675f = "ModalBottomSheet.kt", m123676l = {372}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material.e2$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f14521d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f14522e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14522e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f14522e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f14521d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f14522e;
                    this.f14521d = 1;
                    if (c2738f2.m10810j(this) == objM68194g) {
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
        public b(C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0) {
            super(0);
            this.f14519d = c2738f2;
            this.f14520e = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f14519d.m10804d().m10670r().invoke(EnumC2743g2.Hidden).booleanValue()) {
                C84086k.m264625d(this.f14520e, null, null, new a(this.f14519d, null), 3, null);
            }
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.e2$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f14523d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f14524e;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.e2$c$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2738f2 f14525d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f14526e;

            /* compiled from: ModalBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", m123675f = "ModalBottomSheet.kt", m123676l = {410}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.e2$c$a$a, reason: collision with other inner class name */
            public static final class C89167a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f14527d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f14528e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89167a(C2738f2 c2738f2, Continuation<? super C89167a> continuation) {
                    super(2, continuation);
                    this.f14528e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89167a(this.f14528e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f14527d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f14528e;
                        this.f14527d = 1;
                        if (c2738f2.m10810j(this) == objM68194g) {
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
                    return ((C89167a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f14525d = c2738f2;
                this.f14526e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                if (this.f14525d.m10804d().m10670r().invoke(EnumC2743g2.Hidden).booleanValue()) {
                    C84086k.m264625d(this.f14526e, null, null, new C89167a(this.f14525d, null), 3, null);
                }
                return Boolean.TRUE;
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.e2$c$b */
        public static final class b extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2738f2 f14529d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f14530e;

            /* compiled from: ModalBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", m123675f = "ModalBottomSheet.kt", m123676l = {422}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.e2$c$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f14531d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f14532e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f14532e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f14532e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f14531d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f14532e;
                        this.f14531d = 1;
                        if (c2738f2.m10803c(this) == objM68194g) {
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
            public b(C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f14529d = c2738f2;
                this.f14530e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                if (this.f14529d.m10804d().m10670r().invoke(EnumC2743g2.Expanded).booleanValue()) {
                    C84086k.m264625d(this.f14530e, null, null, new a(this.f14529d, null), 3, null);
                }
                return Boolean.TRUE;
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.e2$c$c, reason: collision with other inner class name */
        public static final class C89168c extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2738f2 f14533d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f14534e;

            /* compiled from: ModalBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", m123675f = "ModalBottomSheet.kt", m123676l = {432}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.e2$c$c$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f14535d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f14536e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f14536e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f14536e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f14535d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f14536e;
                        this.f14535d = 1;
                        if (c2738f2.m10809i(this) == objM68194g) {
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
            public C89168c(C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f14533d = c2738f2;
                this.f14534e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                if (this.f14533d.m10804d().m10670r().invoke(EnumC2743g2.HalfExpanded).booleanValue()) {
                    C84086k.m264625d(this.f14534e, null, null, new a(this.f14533d, null), 3, null);
                }
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0) {
            super(1);
            this.f14523d = c2738f2;
            this.f14524e = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            if (this.f14523d.m10812l()) {
                C77035t.m241651n(interfaceC77038w, null, new a(this.f14523d, this.f14524e), 1, null);
                if (this.f14523d.m10804d().m10671s() == EnumC2743g2.HalfExpanded) {
                    C77035t.m241657q(interfaceC77038w, null, new b(this.f14523d, this.f14524e), 1, null);
                } else if (this.f14523d.m10806f()) {
                    C77035t.m241635f(interfaceC77038w, null, new C89168c(this.f14523d, this.f14524e), 1, null);
                }
            }
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.e2$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14537d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f14537d = function3;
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
                C3049b.m12472S(17396558, i14, -1, "androidx.compose.material.ModalBottomSheetLayout.<anonymous>.<anonymous> (ModalBottomSheet.kt:445)");
            }
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f14537d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            function3.invoke(C2044s.f10280a, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.e2$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14538d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14539e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f14540f;

        /* renamed from: g */
        public final /* synthetic */ boolean f14541g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f14542h;

        /* renamed from: i */
        public final /* synthetic */ float f14543i;

        /* renamed from: j */
        public final /* synthetic */ long f14544j;

        /* renamed from: k */
        public final /* synthetic */ long f14545k;

        /* renamed from: l */
        public final /* synthetic */ long f14546l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14547m;

        /* renamed from: n */
        public final /* synthetic */ int f14548n;

        /* renamed from: o */
        public final /* synthetic */ int f14549o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, Modifier modifier, C2738f2 c2738f2, boolean z14, InterfaceC3172f2 interfaceC3172f2, float f14, long j14, long j15, long j16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f14538d = function3;
            this.f14539e = modifier;
            this.f14540f = c2738f2;
            this.f14541g = z14;
            this.f14542h = interfaceC3172f2;
            this.f14543i = f14;
            this.f14544j = j14;
            this.f14545k = j15;
            this.f14546l = j16;
            this.f14547m = function2;
            this.f14548n = i14;
            this.f14549o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2733e2.m10771b(this.f14538d, this.f14539e, this.f14540f, this.f14541g, this.f14542h, this.f14543i, this.f14544j, this.f14545k, this.f14546l, this.f14547m, interfaceC3048a, C53512x1.m167679a(this.f14548n | 1), this.f14549o);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.e2$f */
    public static final class f extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f14550d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Float> f14551e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j14, InterfaceC53426d3<Float> interfaceC53426d3) {
            super(1);
            this.f14550d = j14;
            this.f14551e = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            InterfaceC26244f.m77888i1(interfaceC26244f, this.f14550d, 0L, 0L, C2733e2.m10773d(this.f14551e), null, null, 0, 118, null);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.e2$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f14552d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f14553e;

        /* renamed from: f */
        public final /* synthetic */ boolean f14554f;

        /* renamed from: g */
        public final /* synthetic */ int f14555g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j14, Function0<Unit> function0, boolean z14, int i14) {
            super(2);
            this.f14552d = j14;
            this.f14553e = function0;
            this.f14554f = z14;
            this.f14555g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2733e2.m10772c(this.f14552d, this.f14553e, this.f14554f, interfaceC3048a, C53512x1.m167679a(this.f14555g | 1));
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.ModalBottomSheetKt$Scrim$dismissModifier$1$1", m123675f = "ModalBottomSheet.kt", m123676l = {506}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.e2$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14556d;

        /* renamed from: e */
        public /* synthetic */ Object f14557e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f14558f;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.e2$h$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f14559d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(1);
                this.f14559d = function0;
            }

            /* renamed from: a */
            public final void m10783a(long j14) {
                this.f14559d.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m10783a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0<Unit> function0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f14558f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            h hVar = new h(this.f14558f, continuation);
            hVar.f14557e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14556d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f14557e;
                a aVar = new a(this.f14558f);
                this.f14556d = 1;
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
            return ((h) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.e2$i */
    public static final class i extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f14560d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f14561e;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.e2$i$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f14562d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f14562d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f14562d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, Function0<Unit> function0) {
            super(1);
            this.f14560d = str;
            this.f14561e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f14560d);
            C77035t.m241593B(interfaceC77038w, null, new a(this.f14561e), 1, null);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Ll2/r;", "sheetSize", "Ll2/b;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material/u0;", "Landroidx/compose/material/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.e2$j */
    public static final class j extends Lambda implements Function2<C42769r, C42753b, Pair<? extends InterfaceC2819u0<EnumC2743g2>, ? extends EnumC2743g2>> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f14563d;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.e2$j$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f14564a;

            static {
                int[] iArr = new int[EnumC2743g2.values().length];
                try {
                    iArr[EnumC2743g2.Hidden.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2743g2.HalfExpanded.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2743g2.Expanded.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14564a = iArr;
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/v0;", "Landroidx/compose/material/g2;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/v0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.e2$j$b */
        public static final class b extends Lambda implements Function1<C2824v0<EnumC2743g2>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f14565d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f14566e;

            /* renamed from: f */
            public final /* synthetic */ long f14567f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(float f14, C2738f2 c2738f2, long j14) {
                super(1);
                this.f14565d = f14;
                this.f14566e = c2738f2;
                this.f14567f = j14;
            }

            /* renamed from: a */
            public final void m10785a(@NotNull C2824v0<EnumC2743g2> c2824v0) {
                c2824v0.m11233a(EnumC2743g2.Hidden, this.f14565d);
                float f14 = this.f14565d / 2.0f;
                if (!this.f14566e.getIsSkipHalfExpanded() && C42769r.m134845f(this.f14567f) > f14) {
                    c2824v0.m11233a(EnumC2743g2.HalfExpanded, f14);
                }
                if (C42769r.m134845f(this.f14567f) != 0) {
                    c2824v0.m11233a(EnumC2743g2.Expanded, Math.max(0.0f, this.f14565d - C42769r.m134845f(this.f14567f)));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2824v0<EnumC2743g2> c2824v0) {
                m10785a(c2824v0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2738f2 c2738f2) {
            super(2);
            this.f14563d = c2738f2;
        }

        @NotNull
        /* renamed from: a */
        public final Pair<InterfaceC2819u0<EnumC2743g2>, EnumC2743g2> m10784a(long j14, long j15) {
            InterfaceC2819u0 interfaceC2819u0M10611a = C2712b.m10611a(new b(C42753b.m134726k(j15), this.f14563d, j14));
            boolean z14 = this.f14563d.m10804d().m10667o().getSize() > 0;
            EnumC2743g2 enumC2743g2M10805e = this.f14563d.m10805e();
            if (z14 || !interfaceC2819u0M10611a.mo11195c(enumC2743g2M10805e)) {
                int i14 = a.f14564a[this.f14563d.m10808h().ordinal()];
                if (i14 == 1) {
                    enumC2743g2M10805e = EnumC2743g2.Hidden;
                } else {
                    if (i14 != 2 && i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    EnumC2743g2 enumC2743g2 = EnumC2743g2.HalfExpanded;
                    if (!interfaceC2819u0M10611a.mo11195c(enumC2743g2)) {
                        enumC2743g2 = EnumC2743g2.Expanded;
                        if (!interfaceC2819u0M10611a.mo11195c(enumC2743g2)) {
                            enumC2743g2 = EnumC2743g2.Hidden;
                        }
                    }
                    enumC2743g2M10805e = enumC2743g2;
                }
            }
            return TuplesKt.m122991a(interfaceC2819u0M10611a, enumC2743g2M10805e);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends InterfaceC2819u0<EnumC2743g2>, ? extends EnumC2743g2> invoke(C42769r c42769r, C42753b c42753b) {
            return m10784a(c42769r.getPackedValue(), c42753b.getValue());
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.e2$k */
    public static final class k extends Lambda implements Function1<EnumC2743g2, Boolean> {

        /* renamed from: d */
        public static final k f14568d = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull EnumC2743g2 enumC2743g2) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/f2;", "g", "()Landroidx/compose/material/f2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.e2$l */
    public static final class l extends Lambda implements Function0<C2738f2> {

        /* renamed from: d */
        public final /* synthetic */ EnumC2743g2 f14569d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42755d f14570e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC2743g2, Boolean> f14571f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC76910i<Float> f14572g;

        /* renamed from: h */
        public final /* synthetic */ boolean f14573h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(EnumC2743g2 enumC2743g2, InterfaceC42755d interfaceC42755d, Function1<? super EnumC2743g2, Boolean> function1, InterfaceC76910i<Float> interfaceC76910i, boolean z14) {
            super(0);
            this.f14569d = enumC2743g2;
            this.f14570e = interfaceC42755d;
            this.f14571f = function1;
            this.f14572g = interfaceC76910i;
            this.f14573h = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2738f2 invoke() {
            return new C2738f2(this.f14569d, this.f14570e, this.f14571f, this.f14572g, this.f14573h);
        }
    }

    /* renamed from: a */
    public static final InterfaceC3261a m10770a(C2718c<?> c2718c, EnumC1906c0 enumC1906c0) {
        return new a(c2718c, enumC1906c0);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010d  */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10771b(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.p019ui.Modifier r34, androidx.compose.material.C2738f2 r35, boolean r36, androidx.compose.p019ui.graphics.InterfaceC3172f2 r37, float r38, long r39, long r41, long r43, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, int r47, int r48) {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2733e2.m10771b(kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, androidx.compose.material.f2, boolean, androidx.compose.ui.graphics.f2, float, long, long, long, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m10772c(long j14, Function0<Unit> function0, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifierM241497e;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-526532668);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12286z(j14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-526532668, i15, -1, "androidx.compose.material.Scrim (ModalBottomSheet.kt:496)");
            }
            if (j14 != 16) {
                interfaceC3048aMo12172C.mo12271u(477285297);
                int i16 = i15;
                InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(z14 ? 1.0f : 0.0f, new C76969y1(0, 0, null, 7, null), 0.0f, null, null, interfaceC3048aMo12172C, 48, 28);
                String strM10950a = C2769k3.m10950a(C2764j3.INSTANCE.m10919b(), interfaceC3048aMo12172C, 6);
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(477511845);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    int i17 = i16 & 112;
                    boolean z15 = i17 == 32;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new h(function0, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Modifier modifierM144485d = C45869m0.m144485d(companion, function0, (Function2) objMo12199O);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM10950a) | (i17 == 32);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new i(strM10950a, function0);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    modifierM241497e = C77028m.m241497e(modifierM144485d, true, (Function1) objMo12199O2);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(477792674);
                    interfaceC3048aMo12172C.mo12262r();
                    modifierM241497e = Modifier.INSTANCE;
                }
                Modifier modifierThen = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null).then(modifierM241497e);
                boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M240890d) | ((i16 & 14) == 4);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new f(j14, interfaceC53426d3M240890d);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                C1965l.m7193a(modifierThen, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(478008930);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(j14, function0, z14, i14));
        }
    }

    /* renamed from: d */
    public static final float m10773d(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: i */
    public static final Modifier m10778i(Modifier modifier, C2738f2 c2738f2) {
        return C2712b.m10618h(modifier, c2738f2.m10804d(), EnumC1906c0.Vertical, new j(c2738f2));
    }

    @NotNull
    /* renamed from: j */
    public static final C2738f2 m10779j(@NotNull EnumC2743g2 enumC2743g2, InterfaceC76910i<Float> interfaceC76910i, Function1<? super EnumC2743g2, Boolean> function1, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = C2727d2.f14470a.m10756a();
        }
        InterfaceC76910i<Float> interfaceC76910i2 = interfaceC76910i;
        Function1<? super EnumC2743g2, Boolean> function12 = (i15 & 4) != 0 ? k.f14568d : function1;
        boolean z15 = (i15 & 8) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-126412120, i14, -1, "androidx.compose.material.rememberModalBottomSheetState (ModalBottomSheet.kt:291)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        interfaceC3048a.mo12209T(976450751, enumC2743g2);
        Object[] objArr = {enumC2743g2, interfaceC76910i2, Boolean.valueOf(z15), function12, interfaceC42755d};
        InterfaceC81233k<C2738f2, ?> interfaceC81233kM10815a = C2738f2.INSTANCE.m10815a(interfaceC76910i2, function12, z15, interfaceC42755d);
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(enumC2743g2)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC42755d) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function12)) || (i14 & 384) == 256) | interfaceC3048a.mo12203Q(interfaceC76910i2) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12274v(z15)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object lVar = new l(enumC2743g2, interfaceC42755d, function12, interfaceC76910i2, z15);
            interfaceC3048a.mo12187I(lVar);
            objMo12199O = lVar;
        }
        C2738f2 c2738f2 = (C2738f2) C81225c.m256795d(objArr, interfaceC81233kM10815a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        interfaceC3048a.mo12219Y();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2738f2;
    }
}
