package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42776y;
import xv3.InterfaceC84103o0;

/* compiled from: Draggable2D.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\"J\u0010\f\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0000¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"/\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00070\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"J\u0010\u0014\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0000¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b\"/\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, m122960d2 = {"Lkotlin/Function3;", "Lxv3/o0;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function3;", "NoOpOnDragStarted", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "NoOpOnDragStart", "Ll2/y;", "velocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "NoOpOnDragStopped", "d", "NoOpOnDragStop", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.s */
/* loaded from: classes.dex */
public final class C1937s {

    /* renamed from: a */
    @NotNull
    public static final Function3<InterfaceC84103o0, C21061g, Continuation<? super Unit>, Object> f9743a = new b(null);

    /* renamed from: b */
    @NotNull
    public static final Function1<C21061g, Unit> f9744b = a.f9747d;

    /* renamed from: c */
    @NotNull
    public static final Function3<InterfaceC84103o0, C42776y, Continuation<? super Unit>, Object> f9745c = new d(null);

    /* renamed from: d */
    @NotNull
    public static final Function1<C42776y, Unit> f9746d = c.f9749d;

    /* compiled from: Draggable2D.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Ld1/g;", "it", "", "<anonymous>", "(Lxv3/o0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStarted$1", m123675f = "Draggable2D.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.s$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC84103o0, C21061g, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9748d;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, C21061g c21061g, Continuation<? super Unit> continuation) {
            return m7079m(interfaceC84103o0, c21061g.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9748d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final Object m7079m(@NotNull InterfaceC84103o0 interfaceC84103o0, long j14, Continuation<? super Unit> continuation) {
            return new b(continuation).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable2D.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Ll2/y;", "it", "", "<anonymous>", "(Lxv3/o0;Ll2/y;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStopped$1", m123675f = "Draggable2D.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.s$d */
    public static final class d extends SuspendLambda implements Function3<InterfaceC84103o0, C42776y, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9750d;

        public d(Continuation<? super d> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, C42776y c42776y, Continuation<? super Unit> continuation) {
            return m7081m(interfaceC84103o0, c42776y.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9750d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final Object m7081m(@NotNull InterfaceC84103o0 interfaceC84103o0, long j14, Continuation<? super Unit> continuation) {
            return new d(continuation).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Draggable2D.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.s$a */
    public static final class a extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public static final a f9747d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m7078a(c21061g.getPackedValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7078a(long j14) {
        }
    }

    /* compiled from: Draggable2D.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/y;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.s$c */
    public static final class c extends Lambda implements Function1<C42776y, Unit> {

        /* renamed from: d */
        public static final c f9749d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42776y c42776y) {
            m7080a(c42776y.getPackedValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7080a(long j14) {
        }
    }
}
