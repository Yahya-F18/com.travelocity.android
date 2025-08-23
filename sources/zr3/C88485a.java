package zr3;

import androidx.compose.animation.C1851z0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: LazyList.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a±\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u000028\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2>\b\u0002\u0010\u0013\u001a8\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\t0\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aÁ\u0001\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u000028\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2>\b\u0002\u0010\u0013\u001a8\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\t0\u0010H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001aQ\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u000028\b\u0002\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lkotlin/Function2;", "Lzr3/h;", "Lkotlin/ParameterName;", "name", "layoutInfo", "Lzr3/i;", "item", "", "snapOffsetForItem", "Lv/z;", "", "decayAnimationSpec", "Lv/i;", "springAnimationSpec", "Lkotlin/Function3;", "startIndex", "targetIndex", "snapIndex", "Lzr3/e;", "b", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;Lv/z;Lv/i;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)Lzr3/e;", "Ll2/h;", "endContentPadding", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;FLv/z;Lv/i;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)Lzr3/e;", "Lzr3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)Lzr3/b;", "lib_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: zr3.a */
/* loaded from: classes11.dex */
public final class C88485a {
    @NotNull
    /* renamed from: a */
    public static final C88486b m278318a(@NotNull LazyListState lazyListState, Function2<? super AbstractC88492h, ? super SnapperLayoutItemInfo, Integer> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        interfaceC3048a.mo12197N(-1015087902);
        if ((i15 & 2) != 0) {
            function2 = C88488d.f366290a.m278339a();
        }
        interfaceC3048a.mo12197N(511388516);
        boolean zMo12268t = interfaceC3048a.mo12268t(lazyListState) | interfaceC3048a.mo12268t(function2);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C88486b(lazyListState, function2);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C88486b c88486b = (C88486b) objMo12199O;
        interfaceC3048a.mo12221Z();
        return c88486b;
    }

    @NotNull
    /* renamed from: b */
    public static final C88489e m278319b(@NotNull LazyListState lazyListState, Function2<? super AbstractC88492h, ? super SnapperLayoutItemInfo, Integer> function2, InterfaceC76970z<Float> interfaceC76970z, InterfaceC76910i<Float> interfaceC76910i, Function3<? super AbstractC88492h, ? super Integer, ? super Integer, Integer> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        interfaceC3048a.mo12197N(340674139);
        Function2<? super AbstractC88492h, ? super SnapperLayoutItemInfo, Integer> function2M278339a = (i15 & 2) != 0 ? C88488d.f366290a.m278339a() : function2;
        InterfaceC76970z<Float> interfaceC76970zM6638b = (i15 & 4) != 0 ? C1851z0.m6638b(interfaceC3048a, 0) : interfaceC76970z;
        InterfaceC76910i<Float> interfaceC76910iM278365c = (i15 & 8) != 0 ? C88490f.f366331a.m278365c() : interfaceC76910i;
        InterfaceC76970z<Float> interfaceC76970z2 = interfaceC76970zM6638b;
        C88489e c88489eM278368a = C88491g.m278368a(m278318a(lazyListState, function2M278339a, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0), interfaceC76970z2, interfaceC76910iM278365c, (i15 & 16) != 0 ? C88490f.f366331a.m278364b() : function3, interfaceC3048a, ((i14 >> 3) & 7168) | 576, 0);
        interfaceC3048a.mo12221Z();
        return c88489eM278368a;
    }

    @Deprecated
    @NotNull
    /* renamed from: c */
    public static final C88489e m278320c(@NotNull LazyListState lazyListState, Function2<? super AbstractC88492h, ? super SnapperLayoutItemInfo, Integer> function2, float f14, InterfaceC76970z<Float> interfaceC76970z, InterfaceC76910i<Float> interfaceC76910i, Function3<? super AbstractC88492h, ? super Integer, ? super Integer, Integer> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        interfaceC3048a.mo12197N(-1780164387);
        if ((i15 & 2) != 0) {
            function2 = C88488d.f366290a.m278339a();
        }
        if ((i15 & 4) != 0) {
            C42759h.m134762p(0);
        }
        if ((i15 & 8) != 0) {
            interfaceC76970z = C1851z0.m6638b(interfaceC3048a, 0);
        }
        InterfaceC76970z<Float> interfaceC76970z2 = interfaceC76970z;
        if ((i15 & 16) != 0) {
            interfaceC76910i = C88490f.f366331a.m278365c();
        }
        InterfaceC76910i<Float> interfaceC76910i2 = interfaceC76910i;
        if ((i15 & 32) != 0) {
            function3 = C88490f.f366331a.m278364b();
        }
        C88489e c88489eM278368a = C88491g.m278368a(m278318a(lazyListState, function2, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0), interfaceC76970z2, interfaceC76910i2, function3, interfaceC3048a, ((i14 >> 6) & 7168) | 576, 0);
        interfaceC3048a.mo12221Z();
        return c88489eM278368a;
    }
}
