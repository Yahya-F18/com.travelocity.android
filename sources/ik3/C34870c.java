package ik3;

import androidx.compose.animation.C1851z0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import zr3.AbstractC88492h;
import zr3.C88485a;
import zr3.C88488d;
import zr3.C88489e;
import zr3.C88490f;

/* compiled from: Pager.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0085\u0001\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2<\u0010\u0014\u001a8\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000f0\rH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019R,\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u001b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001c\u0010\u001dRV\u0010%\u001a8\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000f0\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b$\u0010\u0003\u001a\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006&"}, m122960d2 = {"Lik3/c;", "", "<init>", "()V", "Lik3/f;", "state", "Lv/z;", "", "decayAnimationSpec", "Lv/i;", "snapAnimationSpec", "Ll2/h;", "endContentPadding", "Lkotlin/Function3;", "Lzr3/h;", "", "Lkotlin/ParameterName;", "name", "startIndex", "targetIndex", "snapIndex", "Landroidx/compose/foundation/gestures/z;", "b", "(Lik3/f;Lv/z;Lv/i;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)Landroidx/compose/foundation/gestures/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lik3/f;Lv/z;Lv/i;FLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/gestures/z;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getSinglePageFlingDistance", "()Lkotlin/jvm/functions/Function1;", "getSinglePageFlingDistance$annotations", "singlePageFlingDistance", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function3;", "getSinglePageSnapIndex", "()Lkotlin/jvm/functions/Function3;", "getSinglePageSnapIndex$annotations", "singlePageSnapIndex", "pager_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ik3.c */
/* loaded from: classes10.dex */
public final class C34870c {

    /* renamed from: a */
    @NotNull
    public static final C34870c f132853a = new C34870c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Function1<AbstractC88492h, Float> singlePageFlingDistance = a.f132856d;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Function3<AbstractC88492h, Integer, Integer, Integer> singlePageSnapIndex = b.f132857d;

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzr3/h;", "layoutInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.c$a */
    public static final class a extends Lambda implements Function1<AbstractC88492h, Float> {

        /* renamed from: d */
        public static final a f132856d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(@NotNull AbstractC88492h layoutInfo) {
            Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
            return Float.valueOf(layoutInfo.mo278327f() - layoutInfo.getStartScrollOffset());
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lzr3/h;", "layoutInfo", "", "startIndex", "targetIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.c$b */
    public static final class b extends Lambda implements Function3<AbstractC88492h, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final b f132857d = new b();

        public b() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m104301a(@NotNull AbstractC88492h layoutInfo, int i14, int i15) {
            Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
            return Integer.valueOf(C41123b.m123979q(C41123b.m123979q(i15, i14 - 1, i14 + 1), 0, layoutInfo.mo278329h() - 1));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(AbstractC88492h abstractC88492h, Integer num, Integer num2) {
            return m104301a(abstractC88492h, num.intValue(), num2.intValue());
        }
    }

    @Deprecated
    @NotNull
    /* renamed from: a */
    public final InterfaceC1951z m104298a(@NotNull PagerState state, InterfaceC76970z<Float> interfaceC76970z, InterfaceC76910i<Float> interfaceC76910i, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12197N(132228799);
        InterfaceC76970z<Float> interfaceC76970zM6638b = (i15 & 2) != 0 ? C1851z0.m6638b(interfaceC3048a, 0) : interfaceC76970z;
        InterfaceC76910i<Float> interfaceC76910iM278365c = (i15 & 4) != 0 ? C88490f.f366331a.m278365c() : interfaceC76910i;
        float fM134762p = (i15 & 8) != 0 ? C42759h.m134762p(0) : f14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(132228799, i14, -1, "com.google.accompanist.pager.PagerDefaults.flingBehavior (Pager.kt:220)");
        }
        InterfaceC1951z interfaceC1951zM104299b = m104299b(state, interfaceC76970zM6638b, interfaceC76910iM278365c, fM134762p, singlePageSnapIndex, interfaceC3048a, (i14 & 14) | 576 | (i14 & 7168) | ((i14 << 3) & 458752), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return interfaceC1951zM104299b;
    }

    @Deprecated
    @NotNull
    /* renamed from: b */
    public final InterfaceC1951z m104299b(@NotNull PagerState state, InterfaceC76970z<Float> interfaceC76970z, InterfaceC76910i<Float> interfaceC76910i, float f14, @NotNull Function3<? super AbstractC88492h, ? super Integer, ? super Integer, Integer> snapIndex, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(snapIndex, "snapIndex");
        interfaceC3048a.mo12197N(-776119664);
        if ((i15 & 2) != 0) {
            interfaceC76970z = C1851z0.m6638b(interfaceC3048a, 0);
        }
        InterfaceC76970z<Float> interfaceC76970z2 = interfaceC76970z;
        if ((i15 & 4) != 0) {
            interfaceC76910i = C88490f.f366331a.m278365c();
        }
        InterfaceC76910i<Float> interfaceC76910i2 = interfaceC76910i;
        if ((i15 & 8) != 0) {
            f14 = C42759h.m134762p(0);
        }
        float f15 = f14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-776119664, i14, -1, "com.google.accompanist.pager.PagerDefaults.flingBehavior (Pager.kt:181)");
        }
        C88489e c88489eM278320c = C88485a.m278320c(state.getLazyListState(), C88488d.f366290a.m278340b(), f15, interfaceC76970z2, interfaceC76910i2, snapIndex, interfaceC3048a, ((i14 >> 3) & 896) | 36864 | ((i14 << 3) & 458752), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c88489eM278320c;
    }
}
