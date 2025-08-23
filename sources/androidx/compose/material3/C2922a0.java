package androidx.compose.material3;

import android.content.res.Resources;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1991b2;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.material3.internal.C2953d;
import androidx.compose.material3.internal.C2958i;
import androidx.compose.material3.internal.C2965p;
import androidx.compose.material3.internal.C2966q;
import androidx.compose.material3.internal.InterfaceC2957h;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3208o2;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76886c;
import kotlin.C76926m;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42769r;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p437n2.C53612b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ModalBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aµ\u0001\u0010\u0019\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aä\u0001\u0010'\u001a\u00020\u0001*\u00020\u001b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00010\u00152\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00002\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010+\u001a\u00020\u001d*\u00020)2\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010,\u001a\u001b\u0010-\u001a\u00020\u001d*\u00020)2\u0006\u0010*\u001a\u00020\u001dH\u0002¢\u0006\u0004\b-\u0010,\u001a/\u00102\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020.2\u0014\b\u0002\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020.0\u0015H\u0007¢\u0006\u0004\b2\u00103\u001a0\u00106\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u00105\u001a\u00020.H\u0003ø\u0001\u0000¢\u0006\u0004\b6\u00107\"\u0014\u00109\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00108\"\u0014\u0010:\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00108\"\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?²\u0006\f\u0010>\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/z0;", "sheetState", "Ll2/h;", "sheetMaxWidth", "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "tonalElevation", "scrimColor", "dragHandle", "Landroidx/compose/foundation/layout/y1;", "contentWindowInsets", "Landroidx/compose/material3/b0;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/z0;FLandroidx/compose/ui/graphics/f2;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/b0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/layout/k;", "Lv/a;", "", "Lv/m;", "predictiveBackProgress", "Lxv3/o0;", "scope", "animateToDismiss", "Lkotlin/ParameterName;", "name", "velocity", "settleToDismiss", "b", "(Landroidx/compose/foundation/layout/k;Lv/a;Lxv3/o0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/z0;FLandroidx/compose/ui/graphics/f2;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/graphics/z0;", "progress", "j", "(Landroidx/compose/ui/graphics/z0;F)F", "k", "", "skipPartiallyExpanded", "Landroidx/compose/material3/a1;", "confirmValueChange", "l", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Landroidx/compose/material3/z0;", "color", "visible", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;I)V", "F", "PredictiveBackMaxScaleXDistance", "PredictiveBackMaxScaleYDistance", "Landroidx/compose/ui/graphics/n2;", "J", "PredictiveBackChildTransformOrigin", "alpha", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.a0 */
/* loaded from: classes.dex */
public final class C2922a0 {

    /* renamed from: a */
    public static final float f16430a = C42759h.m134762p(48);

    /* renamed from: b */
    public static final float f16431b = C42759h.m134762p(24);

    /* renamed from: c */
    public static final long f16432c = C3208o2.m13518a(0.5f, 0.0f);

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, InterfaceC2064y1> {

        /* renamed from: d */
        public static final a f16433d = new a();

        public a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC2064y1 m11562a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(58488196);
            if (C3049b.m12463J()) {
                C3049b.m12472S(58488196, i14, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:129)");
            }
            InterfaceC2064y1 interfaceC2064y1M11597h = C2928c.f16582a.m11597h(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC2064y1M11597h;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC2064y1 invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m11562a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3017z0 f16434d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f16435e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f16436f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f16437g;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$1", m123675f = "ModalBottomSheet.kt", m123676l = {161}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.a0$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16438d;

            /* renamed from: e */
            public final /* synthetic */ C76878a<Float, C76926m> f16439e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76878a<Float, C76926m> c76878a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16439e = c76878a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f16439e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16438d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C76878a<Float, C76926m> c76878a = this.f16439e;
                    Float fM123671c = Boxing.m123671c(0.0f);
                    this.f16438d = 1;
                    if (C76878a.m240813g(c76878a, fM123671c, null, null, null, this, 14, null) == objM68194g) {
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

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$2", m123675f = "ModalBottomSheet.kt", m123676l = {162}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.a0$b$b, reason: collision with other inner class name */
        public static final class C89203b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16440d;

            /* renamed from: e */
            public final /* synthetic */ C3017z0 f16441e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89203b(C3017z0 c3017z0, Continuation<? super C89203b> continuation) {
                super(2, continuation);
                this.f16441e = c3017z0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89203b(this.f16441e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16440d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C3017z0 c3017z0 = this.f16441e;
                    this.f16440d = 1;
                    if (c3017z0.m12145l(this) == objM68194g) {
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
                return ((C89203b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$3", m123675f = "ModalBottomSheet.kt", m123676l = {164}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.a0$b$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16442d;

            /* renamed from: e */
            public final /* synthetic */ C3017z0 f16443e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3017z0 c3017z0, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f16443e = c3017z0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new c(this.f16443e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16442d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C3017z0 c3017z0 = this.f16443e;
                    this.f16442d = 1;
                    if (c3017z0.m12143j(this) == objM68194g) {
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

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.a0$b$d */
        public static final class d extends Lambda implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f16444d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Function0<Unit> function0) {
                super(1);
                this.f16444d = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                this.f16444d.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3017z0 c3017z0, InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, Function0<Unit> function0) {
            super(0);
            this.f16434d = c3017z0;
            this.f16435e = interfaceC84103o0;
            this.f16436f = c76878a;
            this.f16437g = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f16434d.m12138e() != EnumC2923a1.Expanded || !this.f16434d.m12140g()) {
                C84086k.m264625d(this.f16435e, null, null, new c(this.f16434d, null), 3, null).mo264438x(new d(this.f16437g));
            } else {
                C84086k.m264625d(this.f16435e, null, null, new a(this.f16436f, null), 3, null);
                C84086k.m264625d(this.f16435e, null, null, new C89203b(this.f16434d, null), 3, null);
            }
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.a0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f16445d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f16446e;

        /* renamed from: f */
        public final /* synthetic */ C3017z0 f16447f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f16448g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f16449h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Float, Unit> f16450i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f16451j;

        /* renamed from: k */
        public final /* synthetic */ float f16452k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3172f2 f16453l;

        /* renamed from: m */
        public final /* synthetic */ long f16454m;

        /* renamed from: n */
        public final /* synthetic */ long f16455n;

        /* renamed from: o */
        public final /* synthetic */ float f16456o;

        /* renamed from: p */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f16457p;

        /* renamed from: q */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, InterfaceC2064y1> f16458q;

        /* renamed from: r */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f16459r;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.a0$c$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f16460d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
                C77035t.m241598D0(interfaceC77038w, true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(long j14, Function0<Unit> function0, C3017z0 c3017z0, C76878a<Float, C76926m> c76878a, InterfaceC84103o0 interfaceC84103o0, Function1<? super Float, Unit> function1, Modifier modifier, float f14, InterfaceC3172f2 interfaceC3172f2, long j15, long j16, float f15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, ? extends InterfaceC2064y1> function22, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f16445d = j14;
            this.f16446e = function0;
            this.f16447f = c3017z0;
            this.f16448g = c76878a;
            this.f16449h = interfaceC84103o0;
            this.f16450i = function1;
            this.f16451j = modifier;
            this.f16452k = f14;
            this.f16453l = interfaceC3172f2;
            this.f16454m = j15;
            this.f16455n = j16;
            this.f16456o = f15;
            this.f16457p = function2;
            this.f16458q = function22;
            this.f16459r = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-314673510, i14, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:168)");
            }
            Modifier modifierM241498f = C77028m.m241498f(C1995c2.m7303a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null)), false, a.f16460d, 1, null);
            long j14 = this.f16445d;
            Function0<Unit> function0 = this.f16446e;
            C3017z0 c3017z0 = this.f16447f;
            C76878a<Float, C76926m> c76878a = this.f16448g;
            InterfaceC84103o0 interfaceC84103o0 = this.f16449h;
            Function1<Float, Unit> function1 = this.f16450i;
            Modifier modifier = this.f16451j;
            float f14 = this.f16452k;
            InterfaceC3172f2 interfaceC3172f2 = this.f16453l;
            long j15 = this.f16454m;
            long j16 = this.f16455n;
            float f15 = this.f16456o;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f16457p;
            Function2<InterfaceC3048a, Integer, InterfaceC2064y1> function22 = this.f16458q;
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f16459r;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2922a0.m11552c(j14, function0, c3017z0.m12142i() != EnumC2923a1.Hidden, interfaceC3048a, 0);
            C2922a0.m11551b(c2024l, c76878a, interfaceC84103o0, function0, function1, modifier, c3017z0, f14, interfaceC3172f2, j15, j16, f15, function2, function22, function3, interfaceC3048a, (C76878a.f312035o << 3) | 6, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$4$1", m123675f = "ModalBottomSheet.kt", m123676l = {194}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.a0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16461d;

        /* renamed from: e */
        public final /* synthetic */ C3017z0 f16462e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3017z0 c3017z0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f16462e = c3017z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f16462e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16461d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C3017z0 c3017z0 = this.f16462e;
                this.f16461d = 1;
                if (c3017z0.m12148o(this) == objM68194g) {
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

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f16463d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f16464e;

        /* renamed from: f */
        public final /* synthetic */ C3017z0 f16465f;

        /* renamed from: g */
        public final /* synthetic */ float f16466g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f16467h;

        /* renamed from: i */
        public final /* synthetic */ long f16468i;

        /* renamed from: j */
        public final /* synthetic */ long f16469j;

        /* renamed from: k */
        public final /* synthetic */ float f16470k;

        /* renamed from: l */
        public final /* synthetic */ long f16471l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f16472m;

        /* renamed from: n */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, InterfaceC2064y1> f16473n;

        /* renamed from: o */
        public final /* synthetic */ C2926b0 f16474o;

        /* renamed from: p */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f16475p;

        /* renamed from: q */
        public final /* synthetic */ int f16476q;

        /* renamed from: r */
        public final /* synthetic */ int f16477r;

        /* renamed from: s */
        public final /* synthetic */ int f16478s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function0<Unit> function0, Modifier modifier, C3017z0 c3017z0, float f14, InterfaceC3172f2 interfaceC3172f2, long j14, long j15, float f15, long j16, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, ? extends InterfaceC2064y1> function22, C2926b0 c2926b0, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15, int i16) {
            super(2);
            this.f16463d = function0;
            this.f16464e = modifier;
            this.f16465f = c3017z0;
            this.f16466g = f14;
            this.f16467h = interfaceC3172f2;
            this.f16468i = j14;
            this.f16469j = j15;
            this.f16470k = f15;
            this.f16471l = j16;
            this.f16472m = function2;
            this.f16473n = function22;
            this.f16474o = c2926b0;
            this.f16475p = function3;
            this.f16476q = i14;
            this.f16477r = i15;
            this.f16478s = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2922a0.m11550a(this.f16463d, this.f16464e, this.f16465f, this.f16466g, this.f16467h, this.f16468i, this.f16469j, this.f16470k, this.f16471l, this.f16472m, this.f16473n, this.f16474o, this.f16475p, interfaceC3048a, C53512x1.m167679a(this.f16476q | 1), C53512x1.m167679a(this.f16477r), this.f16478s);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3017z0 f16479d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f16480e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f16481f;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1", m123675f = "ModalBottomSheet.kt", m123676l = {138}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.a0$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16482d;

            /* renamed from: e */
            public final /* synthetic */ C3017z0 f16483e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3017z0 c3017z0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16483e = c3017z0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f16483e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16482d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C3017z0 c3017z0 = this.f16483e;
                    this.f16482d = 1;
                    if (c3017z0.m12143j(this) == objM68194g) {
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

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.a0$f$b */
        public static final class b extends Lambda implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3017z0 f16484d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f16485e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3017z0 c3017z0, Function0<Unit> function0) {
                super(1);
                this.f16484d = c3017z0;
                this.f16485e = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                if (this.f16484d.m12144k()) {
                    return;
                }
                this.f16485e.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C3017z0 c3017z0, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0) {
            super(0);
            this.f16479d = c3017z0;
            this.f16480e = interfaceC84103o0;
            this.f16481f = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f16479d.m12137d().m11833r().invoke(EnumC2923a1.Hidden).booleanValue()) {
                C84086k.m264625d(this.f16480e, null, null, new a(this.f16479d, null), 3, null).mo264438x(new b(this.f16479d, this.f16481f));
            }
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.a0$g */
    public static final class g extends Lambda implements Function1<Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f16486d;

        /* renamed from: e */
        public final /* synthetic */ C3017z0 f16487e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f16488f;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", m123675f = "ModalBottomSheet.kt", m123676l = {148}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material3.a0$g$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f16489d;

            /* renamed from: e */
            public final /* synthetic */ C3017z0 f16490e;

            /* renamed from: f */
            public final /* synthetic */ float f16491f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3017z0 c3017z0, float f14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16490e = c3017z0;
                this.f16491f = f14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f16490e, this.f16491f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f16489d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C3017z0 c3017z0 = this.f16490e;
                    float f14 = this.f16491f;
                    this.f16489d = 1;
                    if (c3017z0.m12147n(f14, this) == objM68194g) {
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

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.a0$g$b */
        public static final class b extends Lambda implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3017z0 f16492d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f16493e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3017z0 c3017z0, Function0<Unit> function0) {
                super(1);
                this.f16492d = c3017z0;
                this.f16493e = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                if (this.f16492d.m12144k()) {
                    return;
                }
                this.f16493e.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0, Function0<Unit> function0) {
            super(1);
            this.f16486d = interfaceC84103o0;
            this.f16487e = c3017z0;
            this.f16488f = function0;
        }

        /* renamed from: a */
        public final void m11563a(float f14) {
            C84086k.m264625d(this.f16486d, null, null, new a(this.f16487e, f14, null), 3, null).mo264438x(new b(this.f16487e, this.f16488f));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m11563a(f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, InterfaceC2064y1> {

        /* renamed from: d */
        public static final h f16494d = new h();

        public h() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC2064y1 m11564a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-11444670);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-11444670, i14, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:212)");
            }
            InterfaceC2064y1 interfaceC2064y1M11597h = C2928c.f16582a.m11597h(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC2064y1M11597h;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC2064y1 invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m11564a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Ll2/r;", "sheetSize", "Ll2/b;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/h;", "Landroidx/compose/material3/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.a0$i */
    public static final class i extends Lambda implements Function2<C42769r, C42753b, Pair<? extends InterfaceC2957h<EnumC2923a1>, ? extends EnumC2923a1>> {

        /* renamed from: d */
        public final /* synthetic */ C3017z0 f16495d;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.a0$i$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f16496a;

            static {
                int[] iArr = new int[EnumC2923a1.values().length];
                try {
                    iArr[EnumC2923a1.Hidden.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2923a1.PartiallyExpanded.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC2923a1.Expanded.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16496a = iArr;
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material3/internal/i;", "Landroidx/compose/material3/a1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/internal/i;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.a0$i$b */
        public static final class b extends Lambda implements Function1<C2958i<EnumC2923a1>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f16497d;

            /* renamed from: e */
            public final /* synthetic */ long f16498e;

            /* renamed from: f */
            public final /* synthetic */ C3017z0 f16499f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(float f14, long j14, C3017z0 c3017z0) {
                super(1);
                this.f16497d = f14;
                this.f16498e = j14;
                this.f16499f = c3017z0;
            }

            /* renamed from: a */
            public final void m11566a(@NotNull C2958i<EnumC2923a1> c2958i) {
                c2958i.m11857a(EnumC2923a1.Hidden, this.f16497d);
                if (C42769r.m134845f(this.f16498e) > this.f16497d / 2 && !this.f16499f.getSkipPartiallyExpanded()) {
                    c2958i.m11857a(EnumC2923a1.PartiallyExpanded, this.f16497d / 2.0f);
                }
                if (C42769r.m134845f(this.f16498e) != 0) {
                    c2958i.m11857a(EnumC2923a1.Expanded, Math.max(0.0f, this.f16497d - C42769r.m134845f(this.f16498e)));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2958i<EnumC2923a1> c2958i) {
                m11566a(c2958i);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C3017z0 c3017z0) {
            super(2);
            this.f16495d = c3017z0;
        }

        @NotNull
        /* renamed from: a */
        public final Pair<InterfaceC2957h<EnumC2923a1>, EnumC2923a1> m11565a(long j14, long j15) {
            EnumC2923a1 enumC2923a1;
            InterfaceC2957h interfaceC2957hM11797a = C2953d.m11797a(new b(C42753b.m134726k(j15), j14, this.f16495d));
            int i14 = a.f16496a[this.f16495d.m12137d().m11839x().ordinal()];
            if (i14 == 1) {
                enumC2923a1 = EnumC2923a1.Hidden;
            } else {
                if (i14 != 2 && i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC2923a1 = EnumC2923a1.PartiallyExpanded;
                if (!interfaceC2957hM11797a.mo11853c(enumC2923a1)) {
                    enumC2923a1 = EnumC2923a1.Expanded;
                    if (!interfaceC2957hM11797a.mo11853c(enumC2923a1)) {
                        enumC2923a1 = EnumC2923a1.Hidden;
                    }
                }
            }
            return TuplesKt.m122991a(interfaceC2957hM11797a, enumC2923a1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends InterfaceC2957h<EnumC2923a1>, ? extends EnumC2923a1> invoke(C42769r c42769r, C42753b c42753b) {
            return m11565a(c42769r.getPackedValue(), c42753b.getValue());
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "", "it", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", m123675f = "ModalBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.a0$j */
    public static final class j extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16500d;

        /* renamed from: e */
        public /* synthetic */ float f16501e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Float, Unit> f16502f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super Float, Unit> function1, Continuation<? super j> continuation) {
            super(3, continuation);
            this.f16502f = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
            return invoke(interfaceC84103o0, f14.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f16500d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f16502f.invoke(Boxing.m123671c(this.f16501e));
            return Unit.f159932a;
        }

        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
            j jVar = new j(this.f16502f, continuation);
            jVar.f16501e = f14;
            return jVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.a0$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f16503d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(1);
            this.f16503d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241646k0(interfaceC77038w, this.f16503d);
            C77035t.m241600E0(interfaceC77038w, 0.0f);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.a0$l */
    public static final class l extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3017z0 f16504d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f16505e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C3017z0 c3017z0, C76878a<Float, C76926m> c76878a) {
            super(1);
            this.f16504d = c3017z0;
            this.f16505e = c76878a;
        }

        /* renamed from: a */
        public final void m11567a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            float fM11838w = this.f16504d.m12137d().m11838w();
            float fM61966g = C21067m.m61966g(interfaceC3247z0.getSize());
            if (Float.isNaN(fM11838w) || Float.isNaN(fM61966g) || fM61966g == 0.0f) {
                return;
            }
            float fFloatValue = this.f16505e.m240822n().floatValue();
            interfaceC3247z0.mo13171j(C2922a0.m11559j(interfaceC3247z0, fFloatValue));
            interfaceC3247z0.mo13174l(C2922a0.m11560k(interfaceC3247z0, fFloatValue));
            interfaceC3247z0.mo13159W(C3208o2.m13518a(0.5f, (fM11838w + fM61966g) / fM61966g));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m11567a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.a0$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, InterfaceC2064y1> f16506d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f16507e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f16508f;

        /* renamed from: g */
        public final /* synthetic */ C3017z0 f16509g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f16510h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f16511i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f16512j;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.a0$m$a */
        public static final class a extends Lambda implements Function1<InterfaceC3247z0, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C76878a<Float, C76926m> f16513d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76878a<Float, C76926m> c76878a) {
                super(1);
                this.f16513d = c76878a;
            }

            /* renamed from: a */
            public final void m11568a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
                float fFloatValue = this.f16513d.m240822n().floatValue();
                float fM11559j = C2922a0.m11559j(interfaceC3247z0, fFloatValue);
                float fM11560k = C2922a0.m11560k(interfaceC3247z0, fFloatValue);
                interfaceC3247z0.mo13174l(fM11560k == 0.0f ? 1.0f : fM11559j / fM11560k);
                interfaceC3247z0.mo13159W(C2922a0.f16432c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
                m11568a(interfaceC3247z0);
                return Unit.f159932a;
            }
        }

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.a0$m$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3017z0 f16514d;

            /* renamed from: e */
            public final /* synthetic */ String f16515e;

            /* renamed from: f */
            public final /* synthetic */ String f16516f;

            /* renamed from: g */
            public final /* synthetic */ String f16517g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f16518h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC84103o0 f16519i;

            /* compiled from: ModalBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.material3.a0$m$b$a */
            public static final class a extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ Function0<Unit> f16520d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Function0<Unit> function0) {
                    super(0);
                    this.f16520d = function0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    this.f16520d.invoke();
                    return Boolean.TRUE;
                }
            }

            /* compiled from: ModalBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.material3.a0$m$b$b, reason: collision with other inner class name */
            public static final class C89204b extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ C3017z0 f16521d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC84103o0 f16522e;

                /* renamed from: f */
                public final /* synthetic */ C3017z0 f16523f;

                /* compiled from: ModalBottomSheet.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2$1", m123675f = "ModalBottomSheet.kt", m123676l = {321}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.material3.a0$m$b$b$a */
                public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f16524d;

                    /* renamed from: e */
                    public final /* synthetic */ C3017z0 f16525e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(C3017z0 c3017z0, Continuation<? super a> continuation) {
                        super(2, continuation);
                        this.f16525e = c3017z0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new a(this.f16525e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f16524d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            C3017z0 c3017z0 = this.f16525e;
                            this.f16524d = 1;
                            if (c3017z0.m12136c(this) == objM68194g) {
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
                public C89204b(C3017z0 c3017z0, InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z02) {
                    super(0);
                    this.f16521d = c3017z0;
                    this.f16522e = interfaceC84103o0;
                    this.f16523f = c3017z02;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    if (this.f16521d.m12137d().m11833r().invoke(EnumC2923a1.Expanded).booleanValue()) {
                        C84086k.m264625d(this.f16522e, null, null, new a(this.f16523f, null), 3, null);
                    }
                    return Boolean.TRUE;
                }
            }

            /* compiled from: ModalBottomSheet.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.material3.a0$m$b$c */
            public static final class c extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ C3017z0 f16526d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC84103o0 f16527e;

                /* compiled from: ModalBottomSheet.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$3$1", m123675f = "ModalBottomSheet.kt", m123676l = {330}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.material3.a0$m$b$c$a */
                public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f16528d;

                    /* renamed from: e */
                    public final /* synthetic */ C3017z0 f16529e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(C3017z0 c3017z0, Continuation<? super a> continuation) {
                        super(2, continuation);
                        this.f16529e = c3017z0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new a(this.f16529e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f16528d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            C3017z0 c3017z0 = this.f16529e;
                            this.f16528d = 1;
                            if (c3017z0.m12145l(this) == objM68194g) {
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
                public c(C3017z0 c3017z0, InterfaceC84103o0 interfaceC84103o0) {
                    super(0);
                    this.f16526d = c3017z0;
                    this.f16527e = interfaceC84103o0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    if (this.f16526d.m12137d().m11833r().invoke(EnumC2923a1.PartiallyExpanded).booleanValue()) {
                        C84086k.m264625d(this.f16527e, null, null, new a(this.f16526d, null), 3, null);
                    }
                    return Boolean.TRUE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3017z0 c3017z0, String str, String str2, String str3, Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0) {
                super(1);
                this.f16514d = c3017z0;
                this.f16515e = str;
                this.f16516f = str2;
                this.f16517g = str3;
                this.f16518h = function0;
                this.f16519i = interfaceC84103o0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
                C3017z0 c3017z0 = this.f16514d;
                String str = this.f16515e;
                String str2 = this.f16516f;
                String str3 = this.f16517g;
                Function0<Unit> function0 = this.f16518h;
                InterfaceC84103o0 interfaceC84103o0 = this.f16519i;
                C77035t.m241649m(interfaceC77038w, str, new a(function0));
                if (c3017z0.m12138e() == EnumC2923a1.PartiallyExpanded) {
                    C77035t.m241655p(interfaceC77038w, str2, new C89204b(c3017z0, interfaceC84103o0, c3017z0));
                } else if (c3017z0.m12140g()) {
                    C77035t.m241633e(interfaceC77038w, str3, new c(c3017z0, interfaceC84103o0));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(Function2<? super InterfaceC3048a, ? super Integer, ? extends InterfaceC2064y1> function2, C76878a<Float, C76926m> c76878a, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, C3017z0 c3017z0, Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f16506d = function2;
            this.f16507e = c76878a;
            this.f16508f = function22;
            this.f16509g = c3017z0;
            this.f16510h = function0;
            this.f16511i = interfaceC84103o0;
            this.f16512j = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-692668920, i14, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:289)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7287d = C1991b2.m7287d(C2043r1.m7573h(companion, 0.0f, 1, null), this.f16506d.invoke(interfaceC3048a, 0));
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f16507e);
            C76878a<Float, C76926m> c76878a = this.f16507e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c76878a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierM13758a = C3244y0.m13758a(modifierM7287d, (Function1) objMo12199O);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f16508f;
            C3017z0 c3017z0 = this.f16509g;
            Function0<Unit> function0 = this.f16510h;
            InterfaceC84103o0 interfaceC84103o0 = this.f16511i;
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f16512j;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM13758a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-1636564008);
            if (function2 != null) {
                C2965p.Companion companion4 = C2965p.INSTANCE;
                String strM11878a = C2966q.m11878a(C2965p.m11877a(C2867R.string.m3c_bottom_sheet_collapse_description), interfaceC3048a, 0);
                String strM11878a2 = C2966q.m11878a(C2965p.m11877a(C2867R.string.m3c_bottom_sheet_dismiss_description), interfaceC3048a, 0);
                String strM11878a3 = C2966q.m11878a(C2965p.m11877a(C2867R.string.m3c_bottom_sheet_expand_description), interfaceC3048a, 0);
                Modifier modifierMo7548c = c2044s.mo7548c(companion, companion2.m12804g());
                boolean zMo12268t = interfaceC3048a.mo12268t(c3017z0) | interfaceC3048a.mo12268t(strM11878a2) | interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12268t(strM11878a3) | interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(strM11878a);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(c3017z0, strM11878a2, strM11878a3, strM11878a, function0, interfaceC84103o0);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Modifier modifierM241497e = C77028m.m241497e(modifierMo7548c, true, (Function1) objMo12199O2);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241497e);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            function3.invoke(c2044s, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f16530d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f16531e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f16532f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f16533g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Float, Unit> f16534h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f16535i;

        /* renamed from: j */
        public final /* synthetic */ C3017z0 f16536j;

        /* renamed from: k */
        public final /* synthetic */ float f16537k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3172f2 f16538l;

        /* renamed from: m */
        public final /* synthetic */ long f16539m;

        /* renamed from: n */
        public final /* synthetic */ long f16540n;

        /* renamed from: o */
        public final /* synthetic */ float f16541o;

        /* renamed from: p */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f16542p;

        /* renamed from: q */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, InterfaceC2064y1> f16543q;

        /* renamed from: r */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f16544r;

        /* renamed from: s */
        public final /* synthetic */ int f16545s;

        /* renamed from: t */
        public final /* synthetic */ int f16546t;

        /* renamed from: u */
        public final /* synthetic */ int f16547u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(InterfaceC2021k interfaceC2021k, C76878a<Float, C76926m> c76878a, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, Function1<? super Float, Unit> function1, Modifier modifier, C3017z0 c3017z0, float f14, InterfaceC3172f2 interfaceC3172f2, long j14, long j15, float f15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, ? extends InterfaceC2064y1> function22, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15, int i16) {
            super(2);
            this.f16530d = interfaceC2021k;
            this.f16531e = c76878a;
            this.f16532f = interfaceC84103o0;
            this.f16533g = function0;
            this.f16534h = function1;
            this.f16535i = modifier;
            this.f16536j = c3017z0;
            this.f16537k = f14;
            this.f16538l = interfaceC3172f2;
            this.f16539m = j14;
            this.f16540n = j15;
            this.f16541o = f15;
            this.f16542p = function2;
            this.f16543q = function22;
            this.f16544r = function3;
            this.f16545s = i14;
            this.f16546t = i15;
            this.f16547u = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C2922a0.m11551b(this.f16530d, this.f16531e, this.f16532f, this.f16533g, this.f16534h, this.f16535i, this.f16536j, this.f16537k, this.f16538l, this.f16539m, this.f16540n, this.f16541o, this.f16542p, this.f16543q, this.f16544r, interfaceC3048a, C53512x1.m167679a(this.f16545s | 1), C53512x1.m167679a(this.f16546t), this.f16547u);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.a0$o */
    public static final class o extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f16548d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Float> f16549e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(long j14, InterfaceC53426d3<Float> interfaceC53426d3) {
            super(1);
            this.f16548d = j14;
            this.f16549e = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            InterfaceC26244f.m77888i1(interfaceC26244f, this.f16548d, 0L, 0L, C41123b.m123978p(C2922a0.m11553d(this.f16549e), 0.0f, 1.0f), null, null, 0, 118, null);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f16550d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f16551e;

        /* renamed from: f */
        public final /* synthetic */ boolean f16552f;

        /* renamed from: g */
        public final /* synthetic */ int f16553g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(long j14, Function0<Unit> function0, boolean z14, int i14) {
            super(2);
            this.f16550d = j14;
            this.f16551e = function0;
            this.f16552f = z14;
            this.f16553g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C2922a0.m11552c(this.f16550d, this.f16551e, this.f16552f, interfaceC3048a, C53512x1.m167679a(this.f16553g | 1));
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.ModalBottomSheetKt$Scrim$dismissSheet$1$1", m123675f = "ModalBottomSheet.kt", m123676l = {415}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.a0$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16554d;

        /* renamed from: e */
        public /* synthetic */ Object f16555e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f16556f;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.a0$q$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f16557d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(1);
                this.f16557d = function0;
            }

            /* renamed from: a */
            public final void m11569a(long j14) {
                this.f16557d.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m11569a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Function0<Unit> function0, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f16556f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            q qVar = new q(this.f16556f, continuation);
            qVar.f16555e = obj;
            return qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16554d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f16555e;
                a aVar = new a(this.f16556f);
                this.f16554d = 1;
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
            return ((q) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.a0$r */
    public static final class r extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f16558d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f16559e;

        /* compiled from: ModalBottomSheet.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material3.a0$r$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f16560d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f16560d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f16560d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, Function0<Unit> function0) {
            super(1);
            this.f16558d = str;
            this.f16559e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241600E0(interfaceC77038w, 1.0f);
            C77035t.m241632d0(interfaceC77038w, this.f16558d);
            C77035t.m241593B(interfaceC77038w, null, new a(this.f16559e), 1, null);
        }
    }

    /* compiled from: ModalBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.a0$s */
    public static final class s extends Lambda implements Function1<EnumC2923a1, Boolean> {

        /* renamed from: d */
        public static final s f16561d = new s();

        public s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull EnumC2923a1 enumC2923a1) {
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11550a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.p019ui.Modifier r46, androidx.compose.material3.C3017z0 r47, float r48, androidx.compose.p019ui.graphics.InterfaceC3172f2 r49, long r50, long r52, float r54, long r55, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, ? extends androidx.compose.foundation.layout.InterfaceC2064y1> r58, androidx.compose.material3.C2926b0 r59, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, int r62, int r63, int r64) {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2922a0.m11550a(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.material3.z0, float, androidx.compose.ui.graphics.f2, long, long, float, long, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.b0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11551b(@org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2021k r44, @org.jetbrains.annotations.NotNull kotlin.C76878a<java.lang.Float, kotlin.C76926m> r45, @org.jetbrains.annotations.NotNull xv3.InterfaceC84103o0 r46, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r48, androidx.compose.p019ui.Modifier r49, androidx.compose.material3.C3017z0 r50, float r51, androidx.compose.p019ui.graphics.InterfaceC3172f2 r52, long r53, long r55, float r57, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r58, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, ? extends androidx.compose.foundation.layout.InterfaceC2064y1> r59, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, int r62, int r63, int r64) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2922a0.m11551b(androidx.compose.foundation.layout.k, v.a, xv3.o0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.material3.z0, float, androidx.compose.ui.graphics.f2, long, long, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m11552c(long j14, Function0<Unit> function0, boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        int i15;
        Modifier modifierM241497e;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(951870469);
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
                C3049b.m12472S(951870469, i15, -1, "androidx.compose.material3.Scrim (ModalBottomSheet.kt:407)");
            }
            if (j14 != 16) {
                int i16 = i15;
                InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(z14 ? 1.0f : 0.0f, new C76969y1(0, 0, null, 7, null), 0.0f, null, null, interfaceC3048aMo12172C, 48, 28);
                C2965p.Companion companion = C2965p.INSTANCE;
                String strM11878a = C2966q.m11878a(C2965p.m11877a(C3067R.string.close_sheet), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1785653838);
                if (z14) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    int i17 = i16 & 112;
                    boolean z15 = i17 == 32;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new q(function0, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Modifier modifierM144485d = C45869m0.m144485d(companion2, function0, (Function2) objMo12199O);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM11878a) | (i17 == 32);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new r(strM11878a, function0);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    modifierM241497e = C77028m.m241497e(modifierM144485d, true, (Function1) objMo12199O2);
                } else {
                    modifierM241497e = Modifier.INSTANCE;
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierThen = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null).then(modifierM241497e);
                boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M240890d) | ((i16 & 14) == 4);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new o(j14, interfaceC53426d3M240890d);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                C1965l.m7193a(modifierThen, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(j14, function0, z14, i14));
        }
    }

    /* renamed from: d */
    public static final float m11553d(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: j */
    public static final float m11559j(InterfaceC3247z0 interfaceC3247z0, float f14) {
        float fM61968i = C21067m.m61968i(interfaceC3247z0.getSize());
        if (Float.isNaN(fM61968i) || fM61968i == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (C53612b.m168073b(0.0f, Math.min(interfaceC3247z0.mo6765w1(f16430a), fM61968i), f14) / fM61968i);
    }

    /* renamed from: k */
    public static final float m11560k(InterfaceC3247z0 interfaceC3247z0, float f14) {
        float fM61966g = C21067m.m61966g(interfaceC3247z0.getSize());
        if (Float.isNaN(fM61966g) || fM61966g == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (C53612b.m168073b(0.0f, Math.min(interfaceC3247z0.mo6765w1(f16431b), fM61966g), f14) / fM61966g);
    }

    @NotNull
    /* renamed from: l */
    public static final C3017z0 m11561l(boolean z14, Function1<? super EnumC2923a1, Boolean> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i15 & 2) != 0) {
            function1 = s.f16561d;
        }
        Function1<? super EnumC2923a1, Boolean> function12 = function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-778250030, i14, -1, "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:400)");
        }
        C3017z0 c3017z0M12120d = C3015y0.m12120d(z15, function12, EnumC2923a1.Hidden, false, interfaceC3048a, (i14 & 14) | 384 | (i14 & 112), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c3017z0M12120d;
    }
}
