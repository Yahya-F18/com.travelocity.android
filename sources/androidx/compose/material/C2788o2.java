package androidx.compose.material;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0016l;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\t0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R/\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\t0\u00058\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#¨\u0006("}, m122960d2 = {"Landroidx/compose/material/o2;", "", "La0/l;", "startInteractionSource", "endInteractionSource", "Ln0/d3;", "", "rawOffsetStart", "rawOffsetEnd", "Lkotlin/Function2;", "", "", "onDrag", "<init>", "(La0/l;La0/l;Ln0/d3;Ln0/d3;Ln0/d3;)V", "draggingStart", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)La0/l;", "eventX", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)I", "posX", "La0/i;", "interaction", "Lxv3/o0;", "scope", "b", "(ZFLa0/i;Lxv3/o0;)V", "La0/l;", "getStartInteractionSource", "()La0/l;", "getEndInteractionSource", "Ln0/d3;", "getRawOffsetStart", "()Ln0/d3;", "d", "getRawOffsetEnd", "e", "getOnDrag", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.o2 */
/* loaded from: classes.dex */
public final class C2788o2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l startInteractionSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l endInteractionSource;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Float> rawOffsetStart;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Float> rawOffsetEnd;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Function2<Boolean, Float, Unit>> onDrag;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.RangeSliderLogic$captureThumb$1", m123675f = "Slider.kt", m123676l = {1076}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.o2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f15203d;

        /* renamed from: f */
        public final /* synthetic */ boolean f15205f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0013i f15206g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, InterfaceC0013i interfaceC0013i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15205f = z14;
            this.f15206g = interfaceC0013i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2788o2.this.new a(this.f15205f, this.f15206g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f15203d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0016l interfaceC0016lM11047a = C2788o2.this.m11047a(this.f15205f);
                InterfaceC0013i interfaceC0013i = this.f15206g;
                this.f15203d = 1;
                if (interfaceC0016lM11047a.mo18b(interfaceC0013i, this) == objM68194g) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public C2788o2(@NotNull InterfaceC0016l interfaceC0016l, @NotNull InterfaceC0016l interfaceC0016l2, @NotNull InterfaceC53426d3<Float> interfaceC53426d3, @NotNull InterfaceC53426d3<Float> interfaceC53426d32, @NotNull InterfaceC53426d3<? extends Function2<? super Boolean, ? super Float, Unit>> interfaceC53426d33) {
        this.startInteractionSource = interfaceC0016l;
        this.endInteractionSource = interfaceC0016l2;
        this.rawOffsetStart = interfaceC53426d3;
        this.rawOffsetEnd = interfaceC53426d32;
        this.onDrag = interfaceC53426d33;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC0016l m11047a(boolean draggingStart) {
        return draggingStart ? this.startInteractionSource : this.endInteractionSource;
    }

    /* renamed from: b */
    public final void m11048b(boolean draggingStart, float posX, @NotNull InterfaceC0013i interaction, @NotNull InterfaceC84103o0 scope) {
        this.onDrag.getValue().invoke(Boolean.valueOf(draggingStart), Float.valueOf(posX - (draggingStart ? this.rawOffsetStart : this.rawOffsetEnd).getValue().floatValue()));
        C84086k.m264625d(scope, null, null, new a(draggingStart, interaction, null), 3, null);
    }

    /* renamed from: c */
    public final int m11049c(float eventX) {
        return Float.compare(Math.abs(this.rawOffsetStart.getValue().floatValue() - eventX), Math.abs(this.rawOffsetEnd.getValue().floatValue() - eventX));
    }
}
