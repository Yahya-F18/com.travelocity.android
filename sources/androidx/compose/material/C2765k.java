package androidx.compose.material;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2747h1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.input.nestedscroll.C3263c;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3339r0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3337q0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import ju3.C38171b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.C42776y;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BottomSheetScaffold.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aç\u0001\u0010+\u001a\u00020\u00122\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00182\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u00052\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020!2\b\b\u0002\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020#2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001am\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020!2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u0013H\u0003ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a\u0082\u0001\u00104\u001a\u00020\u00122\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010&\u001a\u00020!2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\bH\u0003ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a#\u0010:\u001a\u0002092\n\u0010-\u001a\u0006\u0012\u0002\b\u0003062\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;\"\u0014\u0010=\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010<\"\u0014\u0010>\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010<\"\u0014\u0010?\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006@"}, m122960d2 = {"Landroidx/compose/material/n;", "initialValue", "Lv/i;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/m;", "l", "(Landroidx/compose/material/n;Lv/i;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Landroidx/compose/material/m;", "bottomSheetState", "Landroidx/compose/material/h3;", "snackbarHostState", "Landroidx/compose/material/l;", "k", "(Landroidx/compose/material/m;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;II)Landroidx/compose/material/l;", "Landroidx/compose/foundation/layout/q;", "", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/Modifier;", "modifier", "scaffoldState", "Lkotlin/Function0;", "topBar", "snackbarHost", "floatingActionButton", "Landroidx/compose/material/h1;", "floatingActionButtonPosition", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/f2;", "sheetShape", "Ll2/h;", "sheetElevation", "Landroidx/compose/ui/graphics/Color;", "sheetBackgroundColor", "sheetContentColor", "sheetPeekHeight", "backgroundColor", "contentColor", "Landroidx/compose/foundation/layout/f1;", "content", "b", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/ui/graphics/f2;FJJFJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "state", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/m;ZLandroidx/compose/ui/graphics/f2;FJJFLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "body", "bottomSheet", "sheetOffset", "sheetState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function0;ILandroidx/compose/material/m;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/c;", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/ui/input/nestedscroll/a;", "d", "(Landroidx/compose/material/c;Landroidx/compose/foundation/gestures/c0;)Landroidx/compose/ui/input/nestedscroll/a;", "F", "FabSpacing", "BottomSheetScaffoldPositionalThreshold", "BottomSheetScaffoldVelocityThreshold", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.k */
/* loaded from: classes.dex */
public final class C2765k {

    /* renamed from: a */
    public static final float f14827a = C42759h.m134762p(16);

    /* renamed from: b */
    public static final float f14828b = C42759h.m134762p(56);

    /* renamed from: c */
    public static final float f14829c = C42759h.m134762p(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Ll2/r;", "sheetSize", "Ll2/b;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material/u0;", "Landroidx/compose/material/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.k$a */
    public static final class a extends Lambda implements Function2<C42769r, C42753b, Pair<? extends InterfaceC2819u0<EnumC2780n>, ? extends EnumC2780n>> {

        /* renamed from: d */
        public final /* synthetic */ C2775m f14830d;

        /* renamed from: e */
        public final /* synthetic */ float f14831e;

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.k$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89175a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f14832a;

            static {
                int[] iArr = new int[EnumC2780n.values().length];
                try {
                    iArr[EnumC2780n.Collapsed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2780n.Expanded.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14832a = iArr;
            }
        }

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/v0;", "Landroidx/compose/material/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/v0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.k$a$b */
        public static final class b extends Lambda implements Function1<C2824v0<EnumC2780n>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f14833d;

            /* renamed from: e */
            public final /* synthetic */ float f14834e;

            /* renamed from: f */
            public final /* synthetic */ float f14835f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i14, float f14, float f15) {
                super(1);
                this.f14833d = i14;
                this.f14834e = f14;
                this.f14835f = f15;
            }

            /* renamed from: a */
            public final void m10938a(@NotNull C2824v0<EnumC2780n> c2824v0) {
                c2824v0.m11233a(EnumC2780n.Collapsed, this.f14833d - this.f14834e);
                float f14 = this.f14835f;
                if (f14 <= 0.0f || f14 == this.f14834e) {
                    return;
                }
                c2824v0.m11233a(EnumC2780n.Expanded, this.f14833d - f14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2824v0<EnumC2780n> c2824v0) {
                m10938a(c2824v0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2775m c2775m, float f14) {
            super(2);
            this.f14830d = c2775m;
            this.f14831e = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Pair<InterfaceC2819u0<EnumC2780n>, EnumC2780n> m10937a(long j14, long j15) {
            EnumC2780n enumC2780n;
            InterfaceC2819u0 interfaceC2819u0M10611a = C2712b.m10611a(new b(C42753b.m134726k(j15), this.f14831e, C42769r.m134845f(j14)));
            int i14 = C89175a.f14832a[this.f14830d.m11001c().m10677y().ordinal()];
            if (i14 == 1) {
                enumC2780n = EnumC2780n.Collapsed;
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC2780n = EnumC2780n.Expanded;
                if (!interfaceC2819u0M10611a.mo11195c(enumC2780n)) {
                    enumC2780n = EnumC2780n.Collapsed;
                }
            }
            return TuplesKt.m122991a(interfaceC2819u0M10611a, enumC2780n);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends InterfaceC2819u0<EnumC2780n>, ? extends EnumC2780n> invoke(C42769r c42769r, C42753b c42753b) {
            return m10937a(c42769r.getPackedValue(), c42753b.getValue());
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.k$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2775m f14836d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f14837e;

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.k$b$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2775m f14838d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f14839e;

            /* compiled from: BottomSheetScaffold.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m123675f = "BottomSheetScaffold.kt", m123676l = {445}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.k$b$a$a, reason: collision with other inner class name */
            public static final class C89176a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f14840d;

                /* renamed from: e */
                public final /* synthetic */ C2775m f14841e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89176a(C2775m c2775m, Continuation<? super C89176a> continuation) {
                    super(2, continuation);
                    this.f14841e = c2775m;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89176a(this.f14841e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f14840d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2775m c2775m = this.f14841e;
                        this.f14840d = 1;
                        if (c2775m.m11000b(this) == objM68194g) {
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
                    return ((C89176a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2775m c2775m, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f14838d = c2775m;
                this.f14839e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                if (this.f14838d.m11001c().m10670r().invoke(EnumC2780n.Expanded).booleanValue()) {
                    C84086k.m264625d(this.f14839e, null, null, new C89176a(this.f14838d, null), 3, null);
                }
                return Boolean.TRUE;
            }
        }

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.k$b$b, reason: collision with other inner class name */
        public static final class C89177b extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ C2775m f14842d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f14843e;

            /* compiled from: BottomSheetScaffold.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m123675f = "BottomSheetScaffold.kt", m123676l = {452}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.k$b$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f14844d;

                /* renamed from: e */
                public final /* synthetic */ C2775m f14845e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2775m c2775m, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f14845e = c2775m;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f14845e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f14844d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2775m c2775m = this.f14845e;
                        this.f14844d = 1;
                        if (c2775m.m10999a(this) == objM68194g) {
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
            public C89177b(C2775m c2775m, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f14842d = c2775m;
                this.f14843e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                if (this.f14842d.m11001c().m10670r().invoke(EnumC2780n.Collapsed).booleanValue()) {
                    C84086k.m264625d(this.f14843e, null, null, new a(this.f14842d, null), 3, null);
                }
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2775m c2775m, InterfaceC84103o0 interfaceC84103o0) {
            super(1);
            this.f14836d = c2775m;
            this.f14837e = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            if (this.f14836d.m11001c().m10667o().getSize() > 1) {
                if (this.f14836d.m11003e()) {
                    C77035t.m241657q(interfaceC77038w, null, new a(this.f14836d, this.f14837e), 1, null);
                } else {
                    C77035t.m241635f(interfaceC77038w, null, new C89177b(this.f14836d, this.f14837e), 1, null);
                }
            }
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.k$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14846d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f14846d = function3;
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
                C3049b.m12472S(2055704138, i14, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
            }
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f14846d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            function3.invoke(C2044s.f10280a, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.k$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2775m f14847d;

        /* renamed from: e */
        public final /* synthetic */ boolean f14848e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3172f2 f14849f;

        /* renamed from: g */
        public final /* synthetic */ float f14850g;

        /* renamed from: h */
        public final /* synthetic */ long f14851h;

        /* renamed from: i */
        public final /* synthetic */ long f14852i;

        /* renamed from: j */
        public final /* synthetic */ float f14853j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f14854k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14855l;

        /* renamed from: m */
        public final /* synthetic */ int f14856m;

        /* renamed from: n */
        public final /* synthetic */ int f14857n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(C2775m c2775m, boolean z14, InterfaceC3172f2 interfaceC3172f2, float f14, long j14, long j15, float f15, Modifier modifier, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f14847d = c2775m;
            this.f14848e = z14;
            this.f14849f = interfaceC3172f2;
            this.f14850g = f14;
            this.f14851h = j14;
            this.f14852i = j15;
            this.f14853j = f15;
            this.f14854k = modifier;
            this.f14855l = function3;
            this.f14856m = i14;
            this.f14857n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2765k.m10925a(this.f14847d, this.f14848e, this.f14849f, this.f14850g, this.f14851h, this.f14852i, this.f14853j, this.f14854k, this.f14855l, interfaceC3048a, C53512x1.m167679a(this.f14856m | 1), this.f14857n);
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.k$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2770l f14858d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14859e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14860f;

        /* renamed from: g */
        public final /* synthetic */ float f14861g;

        /* renamed from: h */
        public final /* synthetic */ int f14862h;

        /* renamed from: i */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f14863i;

        /* renamed from: j */
        public final /* synthetic */ boolean f14864j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3172f2 f14865k;

        /* renamed from: l */
        public final /* synthetic */ float f14866l;

        /* renamed from: m */
        public final /* synthetic */ long f14867m;

        /* renamed from: n */
        public final /* synthetic */ long f14868n;

        /* renamed from: o */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14869o;

        /* renamed from: p */
        public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f14870p;

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.k$e$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f14871d;

            /* renamed from: e */
            public final /* synthetic */ float f14872e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, float f14) {
                super(2);
                this.f14871d = function3;
                this.f14872e = f14;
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
                    C3049b.m12472S(1143451324, i14, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                }
                this.f14871d.invoke(C1998d1.m7342e(0.0f, 0.0f, 0.0f, this.f14872e, 7, null), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.k$e$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f14873d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f14874e;

            /* renamed from: f */
            public final /* synthetic */ float f14875f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC3172f2 f14876g;

            /* renamed from: h */
            public final /* synthetic */ float f14877h;

            /* renamed from: i */
            public final /* synthetic */ long f14878i;

            /* renamed from: j */
            public final /* synthetic */ long f14879j;

            /* renamed from: k */
            public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14880k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(boolean z14, C2770l c2770l, float f14, InterfaceC3172f2 interfaceC3172f2, float f15, long j14, long j15, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f14873d = z14;
                this.f14874e = c2770l;
                this.f14875f = f14;
                this.f14876g = interfaceC3172f2;
                this.f14877h = f15;
                this.f14878i = j14;
                this.f14879j = j15;
                this.f14880k = function3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                Modifier modifierM13850b;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1856649243, i14, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                }
                if (this.f14873d) {
                    interfaceC3048a.mo12271u(981693420);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f14874e.getBottomSheetState().m11001c());
                    C2770l c2770l = this.f14874e;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = C2765k.m10928d(c2770l.getBottomSheetState().m11001c(), EnumC1906c0.Vertical);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    modifierM13850b = C3263c.m13850b(companion, (InterfaceC3261a) objMo12199O, null, 2, null);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(447326218);
                    interfaceC3048a.mo12262r();
                    modifierM13850b = Modifier.INSTANCE;
                }
                C2765k.m10925a(this.f14874e.getBottomSheetState(), this.f14873d, this.f14876g, this.f14877h, this.f14878i, this.f14879j, this.f14875f, C2043r1.m7579n(C2043r1.m7573h(modifierM13850b, 0.0f, 1, null), this.f14875f, 0.0f, 2, null), this.f14880k, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.k$e$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f14881d;

            /* renamed from: e */
            public final /* synthetic */ C2770l f14882e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function3, C2770l c2770l) {
                super(2);
                this.f14881d = function3;
                this.f14882e = c2770l;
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
                    C3049b.m12472S(-1011922215, i14, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                }
                this.f14881d.invoke(this.f14882e.getSnackbarHostState(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.k$e$d */
        public static final class d extends Lambda implements Function0<Float> {

            /* renamed from: d */
            public final /* synthetic */ C2770l f14883d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C2770l c2770l) {
                super(0);
                this.f14883d = c2770l;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(this.f14883d.getBottomSheetState().m11005g());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C2770l c2770l, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, float f14, int i14, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14, InterfaceC3172f2 interfaceC3172f2, float f15, long j14, long j15, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function33) {
            super(2);
            this.f14858d = c2770l;
            this.f14859e = function2;
            this.f14860f = function22;
            this.f14861g = f14;
            this.f14862h = i14;
            this.f14863i = function3;
            this.f14864j = z14;
            this.f14865k = interfaceC3172f2;
            this.f14866l = f15;
            this.f14867m = j14;
            this.f14868n = j15;
            this.f14869o = function32;
            this.f14870p = function33;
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
                C3049b.m12472S(-131096268, i14, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
            }
            C2775m c2775mM10951a = this.f14858d.getBottomSheetState();
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f14859e;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1143451324, true, new a(this.f14863i, this.f14861g), interfaceC3048a, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(1856649243, true, new b(this.f14864j, this.f14858d, this.f14861g, this.f14865k, this.f14866l, this.f14867m, this.f14868n, this.f14869o), interfaceC3048a, 54);
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f14860f;
            InterfaceC76973a interfaceC76973aM241308e3 = C76975c.m241308e(-1011922215, true, new c(this.f14870p, this.f14858d), interfaceC3048a, 54);
            float f14 = this.f14861g;
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f14858d);
            C2770l c2770l = this.f14858d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(c2770l);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C2765k.m10927c(function2, interfaceC76973aM241308e, interfaceC76973aM241308e2, function22, interfaceC76973aM241308e3, f14, (Function0) objMo12199O, this.f14862h, c2775mM10951a, interfaceC3048a, 25008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.k$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f14884d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14885e;

        /* renamed from: f */
        public final /* synthetic */ C2770l f14886f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14887g;

        /* renamed from: h */
        public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f14888h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14889i;

        /* renamed from: j */
        public final /* synthetic */ int f14890j;

        /* renamed from: k */
        public final /* synthetic */ boolean f14891k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3172f2 f14892l;

        /* renamed from: m */
        public final /* synthetic */ float f14893m;

        /* renamed from: n */
        public final /* synthetic */ long f14894n;

        /* renamed from: o */
        public final /* synthetic */ long f14895o;

        /* renamed from: p */
        public final /* synthetic */ float f14896p;

        /* renamed from: q */
        public final /* synthetic */ long f14897q;

        /* renamed from: r */
        public final /* synthetic */ long f14898r;

        /* renamed from: s */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f14899s;

        /* renamed from: t */
        public final /* synthetic */ int f14900t;

        /* renamed from: u */
        public final /* synthetic */ int f14901u;

        /* renamed from: v */
        public final /* synthetic */ int f14902v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, Modifier modifier, C2770l c2770l, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function32, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i14, boolean z14, InterfaceC3172f2 interfaceC3172f2, float f14, long j14, long j15, float f15, long j16, long j17, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function33, int i15, int i16, int i17) {
            super(2);
            this.f14884d = function3;
            this.f14885e = modifier;
            this.f14886f = c2770l;
            this.f14887g = function2;
            this.f14888h = function32;
            this.f14889i = function22;
            this.f14890j = i14;
            this.f14891k = z14;
            this.f14892l = interfaceC3172f2;
            this.f14893m = f14;
            this.f14894n = j14;
            this.f14895o = j15;
            this.f14896p = f15;
            this.f14897q = j16;
            this.f14898r = j17;
            this.f14899s = function33;
            this.f14900t = i15;
            this.f14901u = i16;
            this.f14902v = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2765k.m10926b(this.f14884d, this.f14885e, this.f14886f, this.f14887g, this.f14888h, this.f14889i, this.f14890j, this.f14891k, this.f14892l, this.f14893m, this.f14894n, this.f14895o, this.f14896p, this.f14897q, this.f14898r, this.f14899s, interfaceC3048a, C53512x1.m167679a(this.f14900t | 1), C53512x1.m167679a(this.f14901u), this.f14902v);
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "<name for destructuring parameter 0>", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.k$g */
    public static final class g implements InterfaceC3337q0 {

        /* renamed from: a */
        public final /* synthetic */ Function0<Float> f14903a;

        /* renamed from: b */
        public final /* synthetic */ int f14904b;

        /* renamed from: c */
        public final /* synthetic */ float f14905c;

        /* renamed from: d */
        public final /* synthetic */ C2775m f14906d;

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.k$g$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Float> f14907d;

            /* renamed from: e */
            public final /* synthetic */ int f14908e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC3327m0 f14909f;

            /* renamed from: g */
            public final /* synthetic */ int f14910g;

            /* renamed from: h */
            public final /* synthetic */ int f14911h;

            /* renamed from: i */
            public final /* synthetic */ float f14912i;

            /* renamed from: j */
            public final /* synthetic */ int f14913j;

            /* renamed from: k */
            public final /* synthetic */ int f14914k;

            /* renamed from: l */
            public final /* synthetic */ C2775m f14915l;

            /* renamed from: m */
            public final /* synthetic */ int f14916m;

            /* renamed from: n */
            public final /* synthetic */ int f14917n;

            /* renamed from: o */
            public final /* synthetic */ List<AbstractC3298c1> f14918o;

            /* renamed from: p */
            public final /* synthetic */ List<AbstractC3298c1> f14919p;

            /* renamed from: q */
            public final /* synthetic */ List<AbstractC3298c1> f14920q;

            /* renamed from: r */
            public final /* synthetic */ List<AbstractC3298c1> f14921r;

            /* renamed from: s */
            public final /* synthetic */ List<AbstractC3298c1> f14922s;

            /* renamed from: t */
            public final /* synthetic */ int f14923t;

            /* compiled from: BottomSheetScaffold.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.material.k$g$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89178a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f14924a;

                static {
                    int[] iArr = new int[EnumC2780n.values().length];
                    try {
                        iArr[EnumC2780n.Collapsed.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2780n.Expanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f14924a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function0<Float> function0, int i14, InterfaceC3327m0 interfaceC3327m0, int i15, int i16, float f14, int i17, int i18, C2775m c2775m, int i19, int i24, List<? extends AbstractC3298c1> list, List<? extends AbstractC3298c1> list2, List<? extends AbstractC3298c1> list3, List<? extends AbstractC3298c1> list4, List<? extends AbstractC3298c1> list5, int i25) {
                super(1);
                this.f14907d = function0;
                this.f14908e = i14;
                this.f14909f = interfaceC3327m0;
                this.f14910g = i15;
                this.f14911h = i16;
                this.f14912i = f14;
                this.f14913j = i17;
                this.f14914k = i18;
                this.f14915l = c2775m;
                this.f14916m = i19;
                this.f14917n = i24;
                this.f14918o = list;
                this.f14919p = list2;
                this.f14920q = list3;
                this.f14921r = list4;
                this.f14922s = list5;
                this.f14923t = i25;
            }

            /* renamed from: a */
            public final void m10939a(@NotNull AbstractC3298c1.a aVar) {
                int i14;
                int iM114355d = C38171b.m114355d(this.f14907d.invoke().floatValue());
                int i15 = this.f14908e;
                C2747h1.Companion companion = C2747h1.INSTANCE;
                int iMo6757S0 = C2747h1.m10852e(i15, companion.m10855c()) ? this.f14909f.mo6757S0(C2765k.f14827a) : C2747h1.m10852e(i15, companion.m10853a()) ? (this.f14910g - this.f14911h) / 2 : (this.f14910g - this.f14911h) - this.f14909f.mo6757S0(C2765k.f14827a);
                float fMo6765w1 = this.f14909f.mo6765w1(this.f14912i);
                int i16 = this.f14913j;
                int iMo6757S02 = fMo6765w1 < ((float) (i16 / 2)) ? (iM114355d - i16) - this.f14909f.mo6757S0(C2765k.f14827a) : iM114355d - (i16 / 2);
                int i17 = (this.f14910g - this.f14914k) / 2;
                int i18 = C89178a.f14924a[this.f14915l.m11002d().ordinal()];
                if (i18 == 1) {
                    i14 = iMo6757S02 - this.f14916m;
                } else {
                    if (i18 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14 = this.f14917n - this.f14916m;
                }
                int i19 = i14;
                List<AbstractC3298c1> list = this.f14918o;
                int i24 = this.f14923t;
                int size = list.size();
                for (int i25 = 0; i25 < size; i25++) {
                    AbstractC3298c1.a.m14006m(aVar, list.get(i25), 0, i24, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list2 = this.f14919p;
                int size2 = list2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    AbstractC3298c1.a.m14006m(aVar, list2.get(i26), 0, 0, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list3 = this.f14920q;
                int size3 = list3.size();
                for (int i27 = 0; i27 < size3; i27++) {
                    AbstractC3298c1.a.m14006m(aVar, list3.get(i27), 0, 0, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list4 = this.f14921r;
                int size4 = list4.size();
                for (int i28 = 0; i28 < size4; i28++) {
                    AbstractC3298c1.a.m14006m(aVar, list4.get(i28), iMo6757S0, iMo6757S02, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list5 = this.f14922s;
                int size5 = list5.size();
                for (int i29 = 0; i29 < size5; i29++) {
                    AbstractC3298c1.a.m14006m(aVar, list5.get(i29), i17, i19, 0.0f, 4, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m10939a(aVar);
                return Unit.f159932a;
            }
        }

        public g(Function0<Float> function0, int i14, float f14, C2775m c2775m) {
            this.f14903a = function0;
            this.f14904b = i14;
            this.f14905c = f14;
            this.f14906d = c2775m;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3337q0
        @NotNull
        /* renamed from: c */
        public final InterfaceC3324l0 mo7474c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends List<? extends InterfaceC3318j0>> list, long j14) {
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            int i14;
            Object obj5;
            List<? extends InterfaceC3318j0> list2 = list.get(0);
            List<? extends InterfaceC3318j0> list3 = list.get(1);
            List<? extends InterfaceC3318j0> list4 = list.get(2);
            List<? extends InterfaceC3318j0> list5 = list.get(3);
            List<? extends InterfaceC3318j0> list6 = list.get(4);
            int iM134727l = C42753b.m134727l(j14);
            int iM134726k = C42753b.m134726k(j14);
            long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
            ArrayList arrayList = new ArrayList(list4.size());
            int size = list4.size();
            for (int i15 = 0; i15 < size; i15++) {
                arrayList.add(list4.get(i15).mo14089Y0(jM134719d));
            }
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                arrayList2.add(list2.get(i16).mo14089Y0(jM134719d));
            }
            if (arrayList2.isEmpty()) {
                obj = null;
            } else {
                obj = arrayList2.get(0);
                int i17 = ((AbstractC3298c1) obj).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int iM123529p = C41063f.m123529p(arrayList2);
                if (1 <= iM123529p) {
                    int i18 = 1;
                    while (true) {
                        Object obj6 = arrayList2.get(i18);
                        int i19 = ((AbstractC3298c1) obj6).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        if (i17 < i19) {
                            i17 = i19;
                            obj = obj6;
                        }
                        if (i18 == iM123529p) {
                            break;
                        }
                        i18++;
                    }
                }
            }
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
            int i24 = abstractC3298c1 != null ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
            long jM134719d2 = C42753b.m134719d(jM134719d, 0, 0, 0, iM134726k - i24, 7, null);
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i25 = 0; i25 < size3; i25++) {
                arrayList3.add(list3.get(i25).mo14089Y0(jM134719d2));
            }
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size4 = list5.size();
            for (int i26 = 0; i26 < size4; i26++) {
                arrayList4.add(list5.get(i26).mo14089Y0(jM134719d));
            }
            if (arrayList4.isEmpty()) {
                obj2 = null;
            } else {
                obj2 = arrayList4.get(0);
                int i27 = ((AbstractC3298c1) obj2).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                int iM123529p2 = C41063f.m123529p(arrayList4);
                if (1 <= iM123529p2) {
                    int i28 = 1;
                    while (true) {
                        Object obj7 = arrayList4.get(i28);
                        int i29 = ((AbstractC3298c1) obj7).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                        if (i27 < i29) {
                            obj2 = obj7;
                            i27 = i29;
                        }
                        if (i28 == iM123529p2) {
                            break;
                        }
                        i28++;
                    }
                }
            }
            AbstractC3298c1 abstractC3298c12 = (AbstractC3298c1) obj2;
            int i34 = abstractC3298c12 != null ? abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0;
            if (arrayList4.isEmpty()) {
                obj3 = null;
            } else {
                obj3 = arrayList4.get(0);
                int i35 = ((AbstractC3298c1) obj3).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int iM123529p3 = C41063f.m123529p(arrayList4);
                if (1 <= iM123529p3) {
                    int i36 = 1;
                    while (true) {
                        Object obj8 = arrayList4.get(i36);
                        int i37 = ((AbstractC3298c1) obj8).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        if (i35 < i37) {
                            i35 = i37;
                            obj3 = obj8;
                        }
                        if (i36 == iM123529p3) {
                            break;
                        }
                        i36++;
                    }
                }
            }
            AbstractC3298c1 abstractC3298c13 = (AbstractC3298c1) obj3;
            int i38 = abstractC3298c13 != null ? abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
            ArrayList arrayList5 = new ArrayList(list6.size());
            int size5 = list6.size();
            for (int i39 = 0; i39 < size5; i39++) {
                arrayList5.add(list6.get(i39).mo14089Y0(jM134719d));
            }
            if (arrayList5.isEmpty()) {
                obj4 = null;
            } else {
                obj4 = arrayList5.get(0);
                int i44 = ((AbstractC3298c1) obj4).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                int iM123529p4 = C41063f.m123529p(arrayList5);
                if (1 <= iM123529p4) {
                    int i45 = 1;
                    while (true) {
                        Object obj9 = arrayList5.get(i45);
                        int i46 = ((AbstractC3298c1) obj9).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                        if (i44 < i46) {
                            obj4 = obj9;
                            i44 = i46;
                        }
                        if (i45 == iM123529p4) {
                            break;
                        }
                        i45++;
                    }
                }
            }
            AbstractC3298c1 abstractC3298c14 = (AbstractC3298c1) obj4;
            int i47 = abstractC3298c14 != null ? abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0;
            if (arrayList5.isEmpty()) {
                i14 = 0;
                obj5 = null;
            } else {
                i14 = 0;
                Object obj10 = arrayList5.get(0);
                int i48 = ((AbstractC3298c1) obj10).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int iM123529p5 = C41063f.m123529p(arrayList5);
                int i49 = 1;
                if (1 <= iM123529p5) {
                    while (true) {
                        Object obj11 = arrayList5.get(i49);
                        int i54 = ((AbstractC3298c1) obj11).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        if (i48 < i54) {
                            obj10 = obj11;
                            i48 = i54;
                        }
                        if (i49 == iM123529p5) {
                            break;
                        }
                        i49++;
                    }
                }
                obj5 = obj10;
            }
            AbstractC3298c1 abstractC3298c15 = (AbstractC3298c1) obj5;
            if (abstractC3298c15 != null) {
                i14 = abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134727l, iM134726k, null, new a(this.f14903a, this.f14904b, interfaceC3327m0, iM134727l, i34, this.f14905c, i38, i47, this.f14906d, i14, iM134726k, arrayList3, arrayList2, arrayList, arrayList4, arrayList5, i24), 4, null);
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.k$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14925d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14926e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14927f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14928g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f14929h;

        /* renamed from: i */
        public final /* synthetic */ float f14930i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Float> f14931j;

        /* renamed from: k */
        public final /* synthetic */ int f14932k;

        /* renamed from: l */
        public final /* synthetic */ C2775m f14933l;

        /* renamed from: m */
        public final /* synthetic */ int f14934m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, float f14, Function0<Float> function0, int i14, C2775m c2775m, int i15) {
            super(2);
            this.f14925d = function2;
            this.f14926e = function22;
            this.f14927f = function23;
            this.f14928g = function24;
            this.f14929h = function25;
            this.f14930i = f14;
            this.f14931j = function0;
            this.f14932k = i14;
            this.f14933l = c2775m;
            this.f14934m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2765k.m10927c(this.f14925d, this.f14926e, this.f14927f, this.f14928g, this.f14929h, this.f14930i, this.f14931j, this.f14932k, this.f14933l, interfaceC3048a, C53512x1.m167679a(this.f14934m | 1));
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u0002*\u00020\u0014H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0014*\u00020\rH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0014*\u00020\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m122960d2 = {"androidx/compose/material/k$i", "Landroidx/compose/ui/input/nestedscroll/a;", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Ll2/y;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "", "b", "(F)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.k$i */
    public static final class i implements InterfaceC3261a {

        /* renamed from: d */
        public final /* synthetic */ C2718c<?> f14935d;

        /* renamed from: e */
        public final /* synthetic */ EnumC1906c0 f14936e;

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m123675f = "BottomSheetScaffold.kt", m123676l = {607}, m123677m = "onPostFling-RZ2iAVY")
        /* renamed from: androidx.compose.material.k$i$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public long f14937d;

            /* renamed from: e */
            public /* synthetic */ Object f14938e;

            /* renamed from: g */
            public int f14940g;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f14938e = obj;
                this.f14940g |= Integer.MIN_VALUE;
                return i.this.mo279717onPostFlingRZ2iAVY(0L, 0L, this);
            }
        }

        /* compiled from: BottomSheetScaffold.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", m123675f = "BottomSheetScaffold.kt", m123676l = {598}, m123677m = "onPreFling-QWom1Mo")
        /* renamed from: androidx.compose.material.k$i$b */
        public static final class b extends ContinuationImpl {

            /* renamed from: d */
            public long f14941d;

            /* renamed from: e */
            public /* synthetic */ Object f14942e;

            /* renamed from: g */
            public int f14944g;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f14942e = obj;
                this.f14944g |= Integer.MIN_VALUE;
                return i.this.mo279761onPreFlingQWom1Mo(0L, this);
            }
        }

        public i(C2718c<?> c2718c, EnumC1906c0 enumC1906c0) {
            this.f14935d = c2718c;
            this.f14936e = enumC1906c0;
        }

        @JvmName
        /* renamed from: a */
        public final float m10940a(long j14) {
            return this.f14936e == EnumC1906c0.Horizontal ? C21061g.m61896m(j14) : C21061g.m61897n(j14);
        }

        /* renamed from: b */
        public final long m10941b(float f14) {
            EnumC1906c0 enumC1906c0 = this.f14936e;
            float f15 = enumC1906c0 == EnumC1906c0.Horizontal ? f14 : 0.0f;
            if (enumC1906c0 != EnumC1906c0.Vertical) {
                f14 = 0.0f;
            }
            return C21062h.m61909a(f15, f14);
        }

        @JvmName
        /* renamed from: c */
        public final float m10942c(long j14) {
            return this.f14936e == EnumC1906c0.Horizontal ? C42776y.m134900h(j14) : C42776y.m134901i(j14);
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
                boolean r3 = r7 instanceof androidx.compose.material.C2765k.i.a
                if (r3 == 0) goto L13
                r3 = r7
                androidx.compose.material.k$i$a r3 = (androidx.compose.material.C2765k.i.a) r3
                int r4 = r3.f14940g
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r4 & r0
                if (r1 == 0) goto L13
                int r4 = r4 - r0
                r3.f14940g = r4
                goto L18
            L13:
                androidx.compose.material.k$i$a r3 = new androidx.compose.material.k$i$a
                r3.<init>(r7)
            L18:
                java.lang.Object r4 = r3.f14938e
                java.lang.Object r7 = du3.C23268a.m68194g()
                int r0 = r3.f14940g
                r1 = 1
                if (r0 == 0) goto L33
                if (r0 != r1) goto L2b
                long r5 = r3.f14937d
                kotlin.ResultKt.m122984b(r4)
                goto L47
            L2b:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
            L33:
                kotlin.ResultKt.m122984b(r4)
                androidx.compose.material.c<?> r4 = r2.f14935d
                float r2 = r2.m10942c(r5)
                r3.f14937d = r5
                r3.f14940g = r1
                java.lang.Object r2 = r4.m10659H(r2, r3)
                if (r2 != r7) goto L47
                return r7
            L47:
                l2.y r2 = p396l2.C42776y.m134894b(r5)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2765k.i.mo279717onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPostScroll-DzOQY0M */
        public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
            return C3266f.m13866f(source, C3266f.INSTANCE.m13870d()) ? m10941b(this.f14935d.m10666n(m10940a(available))) : C21061g.INSTANCE.m61908c();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPreFling-QWom1Mo */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo279761onPreFlingQWom1Mo(long r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r8) {
            /*
                r5 = this;
                boolean r0 = r8 instanceof androidx.compose.material.C2765k.i.b
                if (r0 == 0) goto L13
                r0 = r8
                androidx.compose.material.k$i$b r0 = (androidx.compose.material.C2765k.i.b) r0
                int r1 = r0.f14944g
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f14944g = r1
                goto L18
            L13:
                androidx.compose.material.k$i$b r0 = new androidx.compose.material.k$i$b
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f14942e
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f14944g
                r3 = 1
                if (r2 == 0) goto L33
                if (r2 != r3) goto L2b
                long r6 = r0.f14941d
                kotlin.ResultKt.m122984b(r8)
                goto L66
            L2b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L33:
                kotlin.ResultKt.m122984b(r8)
                float r8 = r5.m10942c(r6)
                androidx.compose.material.c<?> r2 = r5.f14935d
                float r2 = r2.m10653B()
                r4 = 0
                int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r4 >= 0) goto L60
                androidx.compose.material.c<?> r4 = r5.f14935d
                androidx.compose.material.u0 r4 = r4.m10667o()
                float r4 = r4.mo11196d()
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 <= 0) goto L60
                androidx.compose.material.c<?> r5 = r5.f14935d
                r0.f14941d = r6
                r0.f14944g = r3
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2765k.i.mo279761onPreFlingQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
        /* renamed from: onPreScroll-OzD1aCk */
        public long mo279749onPreScrollOzD1aCk(long available, int source) {
            float fM10940a = m10940a(available);
            return (fM10940a >= 0.0f || !C3266f.m13866f(source, C3266f.INSTANCE.m13870d())) ? C21061g.INSTANCE.m61908c() : m10941b(this.f14935d.m10666n(fM10940a));
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.k$j */
    public static final class j extends Lambda implements Function1<EnumC2780n, Boolean> {

        /* renamed from: d */
        public static final j f14945d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull EnumC2780n enumC2780n) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: BottomSheetScaffold.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/m;", "g", "()Landroidx/compose/material/m;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.k$k */
    public static final class k extends Lambda implements Function0<C2775m> {

        /* renamed from: d */
        public final /* synthetic */ EnumC2780n f14946d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42755d f14947e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76910i<Float> f14948f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EnumC2780n, Boolean> f14949g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(EnumC2780n enumC2780n, InterfaceC42755d interfaceC42755d, InterfaceC76910i<Float> interfaceC76910i, Function1<? super EnumC2780n, Boolean> function1) {
            super(0);
            this.f14946d = enumC2780n;
            this.f14947e = interfaceC42755d;
            this.f14948f = interfaceC76910i;
            this.f14949g = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2775m invoke() {
            return new C2775m(this.f14946d, this.f14947e, this.f14948f, this.f14949g);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10925a(androidx.compose.material.C2775m r26, boolean r27, androidx.compose.p019ui.graphics.InterfaceC3172f2 r28, float r29, long r30, long r32, float r34, androidx.compose.p019ui.Modifier r35, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2765k.m10925a(androidx.compose.material.m, boolean, androidx.compose.ui.graphics.f2, float, long, long, float, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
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
    /* JADX WARN: Removed duplicated region for block: B:97:0x011a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10926b(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.p019ui.Modifier r38, androidx.compose.material.C2770l r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super androidx.compose.material.C2749h3, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, int r43, boolean r44, androidx.compose.p019ui.graphics.InterfaceC3172f2 r45, float r46, long r47, long r49, float r51, long r52, long r54, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r56, androidx.compose.runtime.InterfaceC3048a r57, int r58, int r59, int r60) {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2765k.m10926b(kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, androidx.compose.material.l, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, int, boolean, androidx.compose.ui.graphics.f2, float, long, long, float, long, long, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m10927c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, float f14, Function0<Float> function0, int i14, C2775m c2775m, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1411837005);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function23) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function24) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function25) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 8388608 : 4194304;
        }
        if ((100663296 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c2775m) ? 67108864 : 33554432;
        }
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1411837005, i16, -1, "androidx.compose.material.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:501)");
            }
            List listM123530q = C41063f.m123530q(function2 == null ? C2713b0.f14127a.m10624b() : function2, function22, function23, function24 == null ? C2713b0.f14127a.m10625c() : function24, function25);
            boolean z14 = ((3670016 & i16) == 1048576) | ((29360128 & i16) == 8388608) | ((458752 & i16) == 131072) | ((i16 & 234881024) == 67108864);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(function0, i14, f14, c2775m);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC3337q0 interfaceC3337q0 = (InterfaceC3337q0) objMo12199O;
            Modifier.Companion companion = Modifier.INSTANCE;
            Function2<InterfaceC3048a, Integer, Unit> function2M13979b = C3297c0.m13979b(listM123530q);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC3337q0);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C3339r0.m14148a(interfaceC3337q0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O2;
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            function2M13979b.invoke(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(function2, function22, function23, function24, function25, f14, function0, i14, c2775m, i15));
        }
    }

    /* renamed from: d */
    public static final InterfaceC3261a m10928d(C2718c<?> c2718c, EnumC1906c0 enumC1906c0) {
        return new i(c2718c, enumC1906c0);
    }

    @NotNull
    /* renamed from: k */
    public static final C2770l m10935k(C2775m c2775m, C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048a2;
        if ((i15 & 1) != 0) {
            interfaceC3048a2 = interfaceC3048a;
            c2775m = m10936l(EnumC2780n.Collapsed, null, null, interfaceC3048a2, 6, 6);
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        if ((i15 & 2) != 0) {
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            c2749h3 = (C2749h3) objMo12199O;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1022285988, i14, -1, "androidx.compose.material.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:277)");
        }
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a2.mo12268t(c2775m)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a2.mo12268t(c2749h3)) || (i14 & 48) == 32);
        Object objMo12199O2 = interfaceC3048a2.mo12199O();
        if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new C2770l(c2775m, c2749h3);
            interfaceC3048a2.mo12187I(objMo12199O2);
        }
        C2770l c2770l = (C2770l) objMo12199O2;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2770l;
    }

    @NotNull
    /* renamed from: l */
    public static final C2775m m10936l(@NotNull EnumC2780n enumC2780n, InterfaceC76910i<Float> interfaceC76910i, Function1<? super EnumC2780n, Boolean> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            interfaceC76910i = C2760j.f14778a.m10884a();
        }
        if ((i15 & 4) != 0) {
            function1 = j.f14945d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1808153344, i14, -1, "androidx.compose.material.rememberBottomSheetState (BottomSheetScaffold.kt:236)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        Object[] objArr = {interfaceC76910i};
        InterfaceC81233k<C2775m, ?> interfaceC81233kM11006a = C2775m.INSTANCE.m11006a(interfaceC76910i, function1, interfaceC42755d);
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(enumC2780n)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12203Q(interfaceC76910i) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new k(enumC2780n, interfaceC42755d, interfaceC76910i, function1);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C2775m c2775m = (C2775m) C81225c.m256795d(objArr, interfaceC81233kM11006a, null, (Function0) objMo12199O, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2775m;
    }
}
