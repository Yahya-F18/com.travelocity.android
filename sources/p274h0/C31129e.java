package p274h0;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.nestedscroll.C3263c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* compiled from: PullRefresh.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001as\u0010\u0012\u001a\u00020\u0000*\u00020\u00002!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u000721\u0010\u0011\u001a-\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lh0/g;", "state", "", "enabled", "b", "(Landroidx/compose/ui/Modifier;Lh0/g;Z)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pullDelta", "onPull", "Lkotlin/Function2;", "flingVelocity", "Lkotlin/coroutines/Continuation;", "", "onRelease", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Z)Landroidx/compose/ui/Modifier;", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h0.e */
/* loaded from: classes.dex */
public final class C31129e {

    /* compiled from: PullRefresh.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.e$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {
        public a(Object obj) {
            super(1, obj, C31131g.class, "onPull", "onPull$material_release(F)F", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m92835r(f14.floatValue());
        }

        @NotNull
        /* renamed from: r */
        public final Float m92835r(float f14) {
            return Float.valueOf(((C31131g) this.receiver).m92853q(f14));
        }
    }

    /* compiled from: PullRefresh.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.e$b */
    public /* synthetic */ class b extends AdaptedFunctionReference implements Function2<Float, Continuation<? super Float>, Object>, SuspendFunction {
        public b(Object obj) {
            super(2, obj, C31131g.class, "onRelease", "onRelease$material_release(F)F", 4);
        }

        /* renamed from: a */
        public final Object m92836a(float f14, @NotNull Continuation<? super Float> continuation) {
            return C31129e.m92834e((C31131g) this.receiver, f14, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Float f14, Continuation<? super Float> continuation) {
            return m92836a(f14.floatValue(), continuation);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m92831b(@NotNull Modifier modifier, @NotNull C31131g c31131g, boolean z14) {
        return m92832c(modifier, new a(c31131g), new b(c31131g), z14);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m92832c(@NotNull Modifier modifier, @NotNull Function1<? super Float, Float> function1, @NotNull Function2<? super Float, ? super Continuation<? super Float>, ? extends Object> function2, boolean z14) {
        return C3263c.m13850b(modifier, new C31130f(function1, function2, z14), null, 2, null);
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m92833d(Modifier modifier, C31131g c31131g, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return m92831b(modifier, c31131g, z14);
    }

    /* renamed from: e */
    public static final /* synthetic */ Object m92834e(C31131g c31131g, float f14, Continuation continuation) {
        return Boxing.m123671c(c31131g.m92854r(f14));
    }
}
