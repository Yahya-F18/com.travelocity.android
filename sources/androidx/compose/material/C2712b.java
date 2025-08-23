package androidx.compose.material;

import androidx.compose.foundation.gestures.C1945w;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C76954t1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42753b;
import p396l2.C42769r;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\u0015\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a2\u0010\u001a\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0017\u001a\u00028\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0081@¢\u0006\u0004\b\u001a\u0010\u001b\u001aH\u0010\"\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\"\u0010!\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040 \u0012\u0006\u0012\u0004\u0018\u00010\u00000\u001fH\u0082@¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b%\u0010&\u001ay\u0010/\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2H\u0010.\u001aD\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110+¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(,\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00028\u00000-0\u001fH\u0001¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"", "T", "Lkotlin/Function1;", "Landroidx/compose/material/v0;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/compose/material/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/material/u0;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/material/c;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "enabled", "reverseDirection", "La0/l;", "interactionSource", "startDragImmediately", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/c;Landroidx/compose/foundation/gestures/c0;ZZLa0/l;Z)Landroidx/compose/ui/Modifier;", "targetValue", "", "velocity", PhoneLaunchActivity.TAG, "(Landroidx/compose/material/c;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "j", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material/v1;", "i", "()Landroidx/compose/material/v1;", "Ll2/r;", "Lkotlin/ParameterName;", "name", "size", "Ll2/b;", "constraints", "Lkotlin/Pair;", "anchors", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/c;Landroidx/compose/foundation/gestures/c0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.b */
/* loaded from: classes.dex */
public final class C2712b {

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lxv3/o0;", "", "velocity", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1", m123675f = "AnchoredDraggable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.b$a */
    public static final class a extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14093d;

        /* renamed from: e */
        public /* synthetic */ Object f14094e;

        /* renamed from: f */
        public /* synthetic */ float f14095f;

        /* renamed from: g */
        public final /* synthetic */ C2718c<T> f14096g;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1$1", m123675f = "AnchoredDraggable.kt", m123676l = {186}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material.b$a$a, reason: collision with other inner class name */
        public static final class C89160a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f14097d;

            /* renamed from: e */
            public final /* synthetic */ C2718c<T> f14098e;

            /* renamed from: f */
            public final /* synthetic */ float f14099f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89160a(C2718c<T> c2718c, float f14, Continuation<? super C89160a> continuation) {
                super(2, continuation);
                this.f14098e = c2718c;
                this.f14099f = f14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89160a(this.f14098e, this.f14099f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f14097d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2718c<T> c2718c = this.f14098e;
                    float f14 = this.f14099f;
                    this.f14097d = 1;
                    if (c2718c.m10659H(f14, this) == objM68194g) {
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
                return ((C89160a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2718c<T> c2718c, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f14096g = c2718c;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
            return invoke(interfaceC84103o0, f14.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f14093d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d((InterfaceC84103o0) this.f14094e, null, null, new C89160a(this.f14096g, this.f14095f, null), 3, null);
            return Unit.f159932a;
        }

        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f14096g, continuation);
            aVar.f14094e = interfaceC84103o0;
            aVar.f14095f = f14;
            return aVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u008a@"}, m122960d2 = {"T", "Landroidx/compose/material/a;", "Landroidx/compose/material/u0;", "anchors", "latestTarget", "", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableKt$animateTo$2", m123675f = "AnchoredDraggable.kt", m123676l = {706}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.b$b */
    public static final class b<T> extends SuspendLambda implements Function4<InterfaceC2706a, InterfaceC2819u0<T>, T, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14100d;

        /* renamed from: e */
        public /* synthetic */ Object f14101e;

        /* renamed from: f */
        public /* synthetic */ Object f14102f;

        /* renamed from: g */
        public /* synthetic */ Object f14103g;

        /* renamed from: h */
        public final /* synthetic */ C2718c<T> f14104h;

        /* renamed from: i */
        public final /* synthetic */ float f14105i;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "", "value", "velocity", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.b$b$a */
        public static final class a extends Lambda implements Function2<Float, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2706a f14106d;

            /* renamed from: e */
            public final /* synthetic */ Ref.FloatRef f14107e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2706a interfaceC2706a, Ref.FloatRef floatRef) {
                super(2);
                this.f14106d = interfaceC2706a;
                this.f14107e = floatRef;
            }

            /* renamed from: a */
            public final void m10622a(float f14, float f15) {
                this.f14106d.mo10594a(f14, f15);
                this.f14107e.f160325d = f14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                m10622a(f14.floatValue(), f15.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2718c<T> c2718c, float f14, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f14104h = c2718c;
            this.f14105i = f14;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14100d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2706a interfaceC2706a = (InterfaceC2706a) this.f14101e;
                float fMo11197e = ((InterfaceC2819u0) this.f14102f).mo11197e(this.f14103g);
                if (!Float.isNaN(fMo11197e)) {
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fM10675w = Float.isNaN(this.f14104h.m10675w()) ? 0.0f : this.f14104h.m10675w();
                    floatRef.f160325d = fM10675w;
                    float f14 = this.f14105i;
                    InterfaceC76910i<Float> interfaceC76910iM10668p = this.f14104h.m10668p();
                    a aVar = new a(interfaceC2706a, floatRef);
                    this.f14101e = null;
                    this.f14102f = null;
                    this.f14100d = 1;
                    if (C76954t1.m241105b(fM10675w, fMo11197e, f14, interfaceC76910iM10668p, aVar, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC2706a interfaceC2706a, @NotNull InterfaceC2819u0<T> interfaceC2819u0, T t14, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f14104h, this.f14105i, continuation);
            bVar.f14101e = interfaceC2706a;
            bVar.f14102f = interfaceC2819u0;
            bVar.f14103g = t14;
            return bVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableKt", m123675f = "AnchoredDraggable.kt", m123676l = {737}, m123677m = "restartable")
    /* renamed from: androidx.compose.material.b$c */
    public static final class c<I> extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f14108d;

        /* renamed from: e */
        public int f14109e;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14108d = obj;
            this.f14109e |= Integer.MIN_VALUE;
            return C2712b.m10620j(null, null, this);
        }
    }

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"I", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableKt$restartable$2", m123675f = "AnchoredDraggable.kt", m123676l = {740}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14110d;

        /* renamed from: e */
        public /* synthetic */ Object f14111e;

        /* renamed from: f */
        public final /* synthetic */ Function0<I> f14112f;

        /* renamed from: g */
        public final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f14113g;

        /* compiled from: AnchoredDraggable.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "I", "latestInputs", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.b$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<InterfaceC84046b2> f14114d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f14115e;

            /* renamed from: f */
            public final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f14116f;

            /* compiled from: AnchoredDraggable.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"I", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1$2", m123675f = "AnchoredDraggable.kt", m123676l = {746}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.b$d$a$a, reason: collision with other inner class name */
            public static final class C89161a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f14117d;

                /* renamed from: e */
                public final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f14118e;

                /* renamed from: f */
                public final /* synthetic */ I f14119f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC84103o0 f14120g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89161a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i14, InterfaceC84103o0 interfaceC84103o0, Continuation<? super C89161a> continuation) {
                    super(2, continuation);
                    this.f14118e = function2;
                    this.f14119f = i14;
                    this.f14120g = interfaceC84103o0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89161a(this.f14118e, this.f14119f, this.f14120g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f14117d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f14118e;
                        I i15 = this.f14119f;
                        this.f14117d = 1;
                        if (function2.invoke(i15, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    C84107p0.m264716c(this.f14120g, new AnchoredDragFinishedSignal());
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89161a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: AnchoredDraggable.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", m123675f = "AnchoredDraggable.kt", m123676l = {743}, m123677m = "emit")
            /* renamed from: androidx.compose.material.b$d$a$b */
            public static final class b extends ContinuationImpl {

                /* renamed from: d */
                public Object f14121d;

                /* renamed from: e */
                public Object f14122e;

                /* renamed from: f */
                public Object f14123f;

                /* renamed from: g */
                public /* synthetic */ Object f14124g;

                /* renamed from: h */
                public final /* synthetic */ a<T> f14125h;

                /* renamed from: i */
                public int f14126i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f14125h = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f14124g = obj;
                    this.f14126i |= Integer.MIN_VALUE;
                    return this.f14125h.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref.ObjectRef<InterfaceC84046b2> objectRef, InterfaceC84103o0 interfaceC84103o0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f14114d = objectRef;
                this.f14115e = interfaceC84103o0;
                this.f14116f = function2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(I r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof androidx.compose.material.C2712b.d.a.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    androidx.compose.material.b$d$a$b r0 = (androidx.compose.material.C2712b.d.a.b) r0
                    int r1 = r0.f14126i
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f14126i = r1
                    goto L18
                L13:
                    androidx.compose.material.b$d$a$b r0 = new androidx.compose.material.b$d$a$b
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f14124g
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f14126i
                    r3 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r3) goto L33
                    java.lang.Object r6 = r0.f14123f
                    xv3.b2 r6 = (xv3.InterfaceC84046b2) r6
                    java.lang.Object r7 = r0.f14122e
                    java.lang.Object r6 = r0.f14121d
                    androidx.compose.material.b$d$a r6 = (androidx.compose.material.C2712b.d.a) r6
                    kotlin.ResultKt.m122984b(r8)
                    goto L5d
                L33:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L3b:
                    kotlin.ResultKt.m122984b(r8)
                    kotlin.jvm.internal.Ref$ObjectRef<xv3.b2> r8 = r6.f14114d
                    T r8 = r8.f160328d
                    xv3.b2 r8 = (xv3.InterfaceC84046b2) r8
                    if (r8 == 0) goto L5d
                    androidx.compose.material.AnchoredDragFinishedSignal r2 = new androidx.compose.material.AnchoredDragFinishedSignal
                    r2.<init>()
                    r8.mo264434d(r2)
                    r0.f14121d = r6
                    r0.f14122e = r7
                    r0.f14123f = r8
                    r0.f14126i = r3
                    java.lang.Object r8 = r8.mo264435l0(r0)
                    if (r8 != r1) goto L5d
                    return r1
                L5d:
                    kotlin.jvm.internal.Ref$ObjectRef<xv3.b2> r8 = r6.f14114d
                    xv3.o0 r0 = r6.f14115e
                    xv3.q0 r2 = xv3.EnumC84111q0.f346806g
                    androidx.compose.material.b$d$a$a r3 = new androidx.compose.material.b$d$a$a
                    kotlin.jvm.functions.Function2<I, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r6.f14116f
                    r1 = 0
                    r3.<init>(r6, r7, r0, r1)
                    r4 = 1
                    r5 = 0
                    xv3.b2 r6 = xv3.C84078i.m264603d(r0, r1, r2, r3, r4, r5)
                    r8.f160328d = r6
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2712b.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f14112f = function0;
            this.f14113g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f14112f, this.f14113g, continuation);
            dVar.f14111e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14110d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f14111e;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(this.f14112f);
                a aVar = new a(objectRef, interfaceC84103o0, this.f14113g);
                this.f14110d = 1;
                if (interfaceC5604iM167632s.collect(aVar, this) == objM68194g) {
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

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC2819u0<T> m10611a(@NotNull Function1<? super C2824v0<T>, Unit> function1) {
        C2824v0 c2824v0 = new C2824v0();
        function1.invoke(c2824v0);
        return new MapDraggableAnchors(c2824v0.m11234b());
    }

    @NotNull
    /* renamed from: d */
    public static final <T> Modifier m10614d(@NotNull Modifier modifier, @NotNull C2718c<T> c2718c, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, boolean z16) {
        return C1945w.m7117h(modifier, c2718c.getDraggableState(), enumC1906c0, z14, interfaceC0016l, z16, null, new a(c2718c, null), z15, 32, null);
    }

    /* renamed from: e */
    public static /* synthetic */ Modifier m10615e(Modifier modifier, C2718c c2718c, EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, boolean z16, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        boolean z17 = z14;
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        boolean z18 = z15;
        if ((i14 & 16) != 0) {
            interfaceC0016l = null;
        }
        InterfaceC0016l interfaceC0016l2 = interfaceC0016l;
        if ((i14 & 32) != 0) {
            z16 = c2718c.m10678z();
        }
        return m10614d(modifier, c2718c, enumC1906c0, z17, z18, interfaceC0016l2, z16);
    }

    /* renamed from: f */
    public static final <T> Object m10616f(@NotNull C2718c<T> c2718c, T t14, float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objM10651k = C2718c.m10651k(c2718c, t14, null, new b(c2718c, f14, null), continuation, 2, null);
        return objM10651k == C23268a.m68194g() ? objM10651k : Unit.f159932a;
    }

    /* renamed from: g */
    public static /* synthetic */ Object m10617g(C2718c c2718c, Object obj, float f14, Continuation continuation, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            f14 = c2718c.m10674v();
        }
        return m10616f(c2718c, obj, f14, continuation);
    }

    @NotNull
    /* renamed from: h */
    public static final <T> Modifier m10618h(@NotNull Modifier modifier, @NotNull C2718c<T> c2718c, @NotNull EnumC1906c0 enumC1906c0, @NotNull Function2<? super C42769r, ? super C42753b, ? extends Pair<? extends InterfaceC2819u0<T>, ? extends T>> function2) {
        return modifier.then(new DraggableAnchorsElement(c2718c, function2, enumC1906c0));
    }

    /* renamed from: i */
    public static final <T> MapDraggableAnchors<T> m10619i() {
        return new MapDraggableAnchors<>(C41077t.m123590j());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <I> java.lang.Object m10620j(kotlin.jvm.functions.Function0<? extends I> r4, kotlin.jvm.functions.Function2<? super I, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.material.C2712b.c
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.material.b$c r0 = (androidx.compose.material.C2712b.c) r0
            int r1 = r0.f14109e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14109e = r1
            goto L18
        L13:
            androidx.compose.material.b$c r0 = new androidx.compose.material.b$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f14108d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f14109e
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            androidx.compose.material.b$d r6 = new androidx.compose.material.b$d     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            r0.f14109e = r3     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            java.lang.Object r4 = xv3.C84107p0.m264718e(r6, r0)     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2712b.m10620j(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
