package uq1;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import uq1.C76226l;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ZoomModifier.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ag\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\u000e\u0010\u0010\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", Element.JSON_PROPERTY_KEY, "", "clip", "Luq1/c;", "enhancedZoomState", "Lkotlin/Function3;", "", "Ld1/g;", "enabled", "Lkotlin/Function1;", "Luq1/k;", "zoomOnDoubleTap", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/Object;ZLuq1/c;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "zoomLevel", "currentCenterOffset", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uq1.l */
/* loaded from: classes18.dex */
public final class C76226l {

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: uq1.l$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f309184d;

        /* renamed from: e */
        public final /* synthetic */ boolean f309185e;

        /* renamed from: f */
        public final /* synthetic */ C76217c f309186f;

        /* renamed from: g */
        public final /* synthetic */ Function3 f309187g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f309188h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, boolean z14, C76217c c76217c, Function3 function3, Function1 function1) {
            super(1);
            this.f309184d = obj;
            this.f309185e = z14;
            this.f309186f = c76217c;
            this.f309187g = function3;
            this.f309188h = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("animatedZoomState");
            c3523r1.getProperties().m15356c(Element.JSON_PROPERTY_KEY, this.f309184d);
            c3523r1.getProperties().m15356c("clip", Boolean.valueOf(this.f309185e));
            c3523r1.getProperties().m15356c("animatedZoomState", this.f309186f);
            c3523r1.getProperties().m15356c("enabled", this.f309187g);
            c3523r1.getProperties().m15356c("zoomOnDoubleTap", this.f309188h);
        }
    }

    /* compiled from: ZoomModifier.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uq1.l$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ C76217c f309189d;

        /* renamed from: e */
        public final /* synthetic */ boolean f309190e;

        /* renamed from: f */
        public final /* synthetic */ Object f309191f;

        /* renamed from: g */
        public final /* synthetic */ Function3<Float, C21061g, Float, Boolean> f309192g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC76225k, Float> f309193h;

        /* compiled from: ZoomModifier.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomModifierKt$zoom$2$tapModifier$1$1", m123675f = "ZoomModifier.kt", m123676l = {109}, m123677m = "invokeSuspend")
        /* renamed from: uq1.l$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309194d;

            /* renamed from: e */
            public /* synthetic */ Object f309195e;

            /* renamed from: f */
            public final /* synthetic */ C76217c f309196f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f309197g;

            /* renamed from: h */
            public final /* synthetic */ Function1<EnumC76225k, Float> f309198h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<EnumC76225k> f309199i;

            /* compiled from: ZoomModifier.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomModifierKt$zoom$2$tapModifier$1$1$1$1", m123675f = "ZoomModifier.kt", m123676l = {117}, m123677m = "invokeSuspend")
            /* renamed from: uq1.l$b$a$a, reason: collision with other inner class name */
            public static final class C90191a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f309200d;

                /* renamed from: e */
                public final /* synthetic */ C76217c f309201e;

                /* renamed from: f */
                public final /* synthetic */ Function1<EnumC76225k, Float> f309202f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53449i1<EnumC76225k> f309203g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90191a(C76217c c76217c, Function1<? super EnumC76225k, Float> function1, InterfaceC53449i1<EnumC76225k> interfaceC53449i1, Continuation<? super C90191a> continuation) {
                    super(2, continuation);
                    this.f309201e = c76217c;
                    this.f309202f = function1;
                    this.f309203g = interfaceC53449i1;
                }

                /* renamed from: n */
                public static final Unit m238802n() {
                    return Unit.f159932a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90191a(this.f309201e, this.f309202f, this.f309203g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f309200d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC53449i1<EnumC76225k> interfaceC53449i1 = this.f309203g;
                        b.m238794v(interfaceC53449i1, C76216b0.m238745l(b.m238792n(interfaceC53449i1), this.f309201e.m238833r()));
                        float fFloatValue = this.f309202f.invoke(b.m238792n(this.f309203g)).floatValue();
                        C76217c c76217c = this.f309201e;
                        Function0 function0 = new Function0() { // from class: uq1.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C76226l.b.a.C90191a.m238802n();
                            }
                        };
                        this.f309200d = 1;
                        if (C76217c.m238753P(c76217c, 0L, fFloatValue, 0.0f, function0, this, 5, null) == objM68194g) {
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
                    return ((C90191a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C76217c c76217c, InterfaceC84103o0 interfaceC84103o0, Function1<? super EnumC76225k, Float> function1, InterfaceC53449i1<EnumC76225k> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f309196f = c76217c;
                this.f309197g = interfaceC84103o0;
                this.f309198h = function1;
                this.f309199i = interfaceC53449i1;
            }

            /* renamed from: n */
            public static final Unit m238800n(InterfaceC84103o0 interfaceC84103o0, C76217c c76217c, Function1 function1, InterfaceC53449i1 interfaceC53449i1, C21061g c21061g) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C90191a(c76217c, function1, interfaceC53449i1, null), 3, null);
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f309196f, this.f309197g, this.f309198h, this.f309199i, continuation);
                aVar.f309195e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309194d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f309195e;
                    this.f309196f.m238838y(interfaceC45853e0.getBoundsSize());
                    final InterfaceC84103o0 interfaceC84103o0 = this.f309197g;
                    final C76217c c76217c = this.f309196f;
                    final Function1<EnumC76225k, Float> function1 = this.f309198h;
                    final InterfaceC53449i1<EnumC76225k> interfaceC53449i1 = this.f309199i;
                    Function1 function12 = new Function1() { // from class: uq1.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C76226l.b.a.m238800n(interfaceC84103o0, c76217c, function1, interfaceC53449i1, (C21061g) obj2);
                        }
                    };
                    this.f309194d = 1;
                    if (C1934q0.m7069j(interfaceC45853e0, function12, null, null, null, this, 14, null) == objM68194g) {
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
            public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ZoomModifier.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomModifierKt$zoom$2$transformModifier$1$1", m123675f = "ZoomModifier.kt", m123676l = {71}, m123677m = "invokeSuspend")
        /* renamed from: uq1.l$b$b, reason: collision with other inner class name */
        public static final class C90192b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f309204d;

            /* renamed from: e */
            public /* synthetic */ Object f309205e;

            /* renamed from: f */
            public final /* synthetic */ C76217c f309206f;

            /* renamed from: g */
            public final /* synthetic */ Function3<Float, C21061g, Float, Boolean> f309207g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC84103o0 f309208h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<C21061g> f309209i;

            /* compiled from: ZoomModifier.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomModifierKt$zoom$2$transformModifier$1$1$1$1", m123675f = "ZoomModifier.kt", m123676l = {88}, m123677m = "invokeSuspend")
            /* renamed from: uq1.l$b$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f309210d;

                /* renamed from: e */
                public final /* synthetic */ C76217c f309211e;

                /* renamed from: f */
                public final /* synthetic */ C21061g f309212f;

                /* renamed from: g */
                public final /* synthetic */ boolean f309213g;

                /* renamed from: h */
                public final /* synthetic */ C21061g f309214h;

                /* renamed from: i */
                public final /* synthetic */ float f309215i;

                /* renamed from: j */
                public final /* synthetic */ float f309216j;

                /* renamed from: k */
                public final /* synthetic */ PointerInputChange f309217k;

                /* renamed from: l */
                public final /* synthetic */ List<PointerInputChange> f309218l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C76217c c76217c, C21061g c21061g, boolean z14, C21061g c21061g2, float f14, float f15, PointerInputChange pointerInputChange, List<PointerInputChange> list, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f309211e = c76217c;
                    this.f309212f = c21061g;
                    this.f309213g = z14;
                    this.f309214h = c21061g2;
                    this.f309215i = f14;
                    this.f309216j = f15;
                    this.f309217k = pointerInputChange;
                    this.f309218l = list;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f309211e, this.f309212f, this.f309213g, this.f309214h, this.f309215i, this.f309216j, this.f309217k, this.f309218l, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f309210d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76217c c76217c = this.f309211e;
                        long packedValue = this.f309212f.getPackedValue();
                        long packedValue2 = this.f309213g ? this.f309214h.getPackedValue() : C21061g.INSTANCE.m61908c();
                        float f14 = this.f309215i;
                        float f15 = this.f309216j;
                        PointerInputChange pointerInputChange = this.f309217k;
                        List<PointerInputChange> list = this.f309218l;
                        this.f309210d = 1;
                        if (c76217c.m238761Q(packedValue, packedValue2, f14, f15, pointerInputChange, list, this) == objM68194g) {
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

            /* compiled from: ZoomModifier.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.image.zoom.ZoomModifierKt$zoom$2$transformModifier$1$1$2$1", m123675f = "ZoomModifier.kt", m123676l = {75}, m123677m = "invokeSuspend")
            /* renamed from: uq1.l$b$b$b, reason: collision with other inner class name */
            public static final class C90193b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f309219d;

                /* renamed from: e */
                public final /* synthetic */ C76217c f309220e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90193b(C76217c c76217c, Continuation<? super C90193b> continuation) {
                    super(2, continuation);
                    this.f309220e = c76217c;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* renamed from: n */
                public static final Unit m238808n() {
                    return Unit.f159932a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90193b(this.f309220e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f309219d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76217c c76217c = this.f309220e;
                        Function0<Unit> function0 = new Function0() { // from class: uq1.s
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C76226l.b.C90192b.C90193b.m238808n();
                            }
                        };
                        this.f309219d = 1;
                        if (c76217c.m238762S(function0, this) == objM68194g) {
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
                    return ((C90193b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90192b(C76217c c76217c, Function3<? super Float, ? super C21061g, ? super Float, Boolean> function3, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<C21061g> interfaceC53449i1, Continuation<? super C90192b> continuation) {
                super(2, continuation);
                this.f309206f = c76217c;
                this.f309207g = function3;
                this.f309208h = interfaceC84103o0;
                this.f309209i = interfaceC53449i1;
            }

            /* renamed from: w */
            public static final Unit m238805w(C76217c c76217c, Function3 function3, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, C21061g c21061g, C21061g c21061g2, float f14, float f15, PointerInputChange pointerInputChange, List list) {
                boolean zBooleanValue = ((Boolean) function3.invoke(Float.valueOf(c76217c.m238833r()), C21061g.m61887d(c76217c.m238829n()), Float.valueOf(c76217c.m238832q()))).booleanValue();
                b.m238796x(interfaceC53449i1, c21061g.getPackedValue());
                C84086k.m264625d(interfaceC84103o0, null, null, new a(c76217c, c21061g, zBooleanValue, c21061g2, f14, f15, pointerInputChange, list, null), 3, null);
                if (zBooleanValue) {
                    pointerInputChange.m144570a();
                }
                return Unit.f159932a;
            }

            /* renamed from: x */
            public static final Unit m238806x(InterfaceC84103o0 interfaceC84103o0, C76217c c76217c, PointerInputChange pointerInputChange) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C90193b(c76217c, null), 3, null);
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C90192b c90192b = new C90192b(this.f309206f, this.f309207g, this.f309208h, this.f309209i, continuation);
                c90192b.f309205e = obj;
                return c90192b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f309204d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f309205e;
                    this.f309206f.m238838y(interfaceC45853e0.getBoundsSize());
                    final C76217c c76217c = this.f309206f;
                    final Function3<Float, C21061g, Float, Boolean> function3 = this.f309207g;
                    final InterfaceC84103o0 interfaceC84103o0 = this.f309208h;
                    final InterfaceC53449i1<C21061g> interfaceC53449i1 = this.f309209i;
                    Function6 function6 = new Function6() { // from class: uq1.q
                        @Override // kotlin.jvm.functions.Function6
                        /* renamed from: p */
                        public final Object mo10115p(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                            return C76226l.b.C90192b.m238805w(c76217c, function3, interfaceC84103o0, interfaceC53449i1, (C21061g) obj2, (C21061g) obj3, ((Float) obj4).floatValue(), ((Float) obj5).floatValue(), (PointerInputChange) obj6, (List) obj7);
                        }
                    };
                    final InterfaceC84103o0 interfaceC84103o02 = this.f309208h;
                    final C76217c c76217c2 = this.f309206f;
                    Function1 function1 = new Function1() { // from class: uq1.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C76226l.b.C90192b.m238806x(interfaceC84103o02, c76217c2, (PointerInputChange) obj2);
                        }
                    };
                    this.f309204d = 1;
                    if (C76238x.m238844d(interfaceC45853e0, false, false, null, function6, function1, this, 5, null) == objM68194g) {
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
            public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
                return ((C90192b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(C76217c c76217c, boolean z14, Object obj, Function3<? super Float, ? super C21061g, ? super Float, Boolean> function3, Function1<? super EnumC76225k, Float> function1) {
            this.f309189d = c76217c;
            this.f309190e = z14;
            this.f309191f = obj;
            this.f309192g = function3;
            this.f309193h = function1;
        }

        /* renamed from: n */
        public static final EnumC76225k m238792n(InterfaceC53449i1<EnumC76225k> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: r */
        public static final Unit m238793r(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            semantics.mo241479b(C76216b0.m238746m(), m238792n(interfaceC53449i1));
            semantics.mo241479b(C76216b0.m238741h(), C21061g.m61887d(m238795w(interfaceC53449i12)));
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final void m238794v(InterfaceC53449i1<EnumC76225k> interfaceC53449i1, EnumC76225k enumC76225k) {
            interfaceC53449i1.setValue(enumC76225k);
        }

        /* renamed from: w */
        public static final long m238795w(InterfaceC53449i1<C21061g> interfaceC53449i1) {
            return interfaceC53449i1.getValue().getPackedValue();
        }

        /* renamed from: x */
        public static final void m238796x(InterfaceC53449i1<C21061g> interfaceC53449i1, long j14) {
            interfaceC53449i1.setValue(C21061g.m61887d(j14));
        }

        /* renamed from: y */
        public static final Unit m238797y(C76217c c76217c, InterfaceC3247z0 graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            C76216b0.m238747n(graphicsLayer, c76217c);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m238798m(modifier, interfaceC3048a, num.intValue());
        }

        /* renamed from: m */
        public final Modifier m238798m(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Object c90192b;
            Object obj;
            Object aVar;
            Object obj2;
            final InterfaceC53449i1 interfaceC53449i1;
            final InterfaceC53449i1 interfaceC53449i12;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-176531381);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-176531381, i14, -1, "com.eg.shareduicomponents.common.composable.image.zoom.zoom.<anonymous> (ZoomModifier.kt:52)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048a.mo12271u(800330822);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(EnumC76225k.f309179d, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(800334180);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(C21061g.m61887d(C21061g.INSTANCE.m61908c()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048a.mo12262r();
            boolean z14 = this.f309190e || (this.f309189d.getLimitPan() && !this.f309189d.getRotatable());
            Modifier modifierM12844b = Modifier.INSTANCE;
            Object obj3 = this.f309191f;
            interfaceC3048a.mo12271u(800348171);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f309189d) | interfaceC3048a.mo12268t(this.f309192g) | interfaceC3048a.mo12203Q(coroutineScope);
            C76217c c76217c = this.f309189d;
            Function3<Float, C21061g, Float, Boolean> function3 = this.f309192g;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                obj = obj3;
                c90192b = new C90192b(c76217c, function3, coroutineScope, interfaceC53449i14, null);
                interfaceC3048a.mo12187I(c90192b);
            } else {
                obj = obj3;
                c90192b = objMo12199O4;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM144485d = C45869m0.m144485d(modifierM12844b, obj, (Function2) c90192b);
            Object obj4 = this.f309191f;
            interfaceC3048a.mo12271u(800396687);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f309189d) | interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(this.f309193h);
            C76217c c76217c2 = this.f309189d;
            Function1<EnumC76225k, Float> function1 = this.f309193h;
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion.m12453a()) {
                obj2 = obj4;
                interfaceC53449i1 = interfaceC53449i13;
                interfaceC53449i12 = interfaceC53449i14;
                aVar = new a(c76217c2, coroutineScope, function1, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(aVar);
            } else {
                interfaceC53449i1 = interfaceC53449i13;
                interfaceC53449i12 = interfaceC53449i14;
                obj2 = obj4;
                aVar = objMo12199O5;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM144485d2 = C45869m0.m144485d(modifierM12844b, obj2, (Function2) aVar);
            interfaceC3048a.mo12271u(800418962);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f309189d);
            final C76217c c76217c3 = this.f309189d;
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: uq1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return C76226l.b.m238797y(c76217c3, (InterfaceC3247z0) obj5);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM13758a = C3244y0.m13758a(modifierM12844b, (Function1) objMo12199O6);
            interfaceC3048a.mo12271u(800422464);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: uq1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return C76226l.b.m238793r(interfaceC53449i1, interfaceC53449i12, (InterfaceC77038w) obj5);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM12844b, false, (Function1) objMo12199O7, 1, null);
            if (z14) {
                modifierM12844b = C3080h.m12844b(modifierM12844b);
            }
            Modifier modifierThen = composed.then(modifierM12844b.then(modifierM144485d2).then(modifierM144485d).then(modifierM13758a).then(modifierM241498f));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m238785a(@NotNull Modifier modifier, Object obj, boolean z14, @NotNull C76217c enhancedZoomState, @NotNull Function3<? super Float, ? super C21061g, ? super Float, Boolean> enabled, @NotNull Function1<? super EnumC76225k, Float> zoomOnDoubleTap) {
        Object obj2;
        boolean z15;
        C76217c c76217c;
        Function3<? super Float, ? super C21061g, ? super Float, Boolean> function3;
        Function1<? super EnumC76225k, Float> function1;
        Function1 function1M15202a;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(enhancedZoomState, "enhancedZoomState");
        Intrinsics.checkNotNullParameter(enabled, "enabled");
        Intrinsics.checkNotNullParameter(zoomOnDoubleTap, "zoomOnDoubleTap");
        if (C3513p1.m15203b()) {
            obj2 = obj;
            z15 = z14;
            c76217c = enhancedZoomState;
            function3 = enabled;
            function1 = zoomOnDoubleTap;
            function1M15202a = new a(obj2, z15, c76217c, function3, function1);
        } else {
            obj2 = obj;
            z15 = z14;
            c76217c = enhancedZoomState;
            function3 = enabled;
            function1 = zoomOnDoubleTap;
            function1M15202a = C3513p1.m15202a();
        }
        Function1<? super EnumC76225k, Float> function12 = function1;
        return C3093f.m12879b(modifier, function1M15202a, new b(c76217c, z15, obj2, function3, function12));
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m238786b(Modifier modifier, Object obj, boolean z14, C76217c c76217c, Function3 function3, Function1 function1, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            obj = Unit.f159932a;
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            function3 = C76216b0.m238742i();
        }
        if ((i14 & 16) != 0) {
            function1 = C76216b0.m238744k(c76217c);
        }
        return m238785a(modifier, obj, z14, c76217c, function3, function1);
    }
}
