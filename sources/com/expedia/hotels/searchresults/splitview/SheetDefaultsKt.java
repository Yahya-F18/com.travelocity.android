package com.expedia.hotels.searchresults.splitview;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42776y;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: SheetDefaults.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aB\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/SheetState;", "sheetState", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "velocity", "", "onFling", "Landroidx/compose/ui/input/nestedscroll/a;", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "(Lcom/expedia/hotels/searchresults/splitview/SheetState;Landroidx/compose/foundation/gestures/c0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/input/nestedscroll/a;", "", "skipPartiallyExpanded", "Lcom/expedia/hotels/searchresults/splitview/SheetValue;", "confirmValueChange", "initialValue", "skipHiddenState", "rememberSheetState", "(ZLkotlin/jvm/functions/Function1;Lcom/expedia/hotels/searchresults/splitview/SheetValue;ZLandroidx/compose/runtime/a;II)Lcom/expedia/hotels/searchresults/splitview/SheetState;", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SheetDefaultsKt {
    @NotNull
    public static final InterfaceC3261a ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(@NotNull final SheetState sheetState, @NotNull final EnumC1906c0 orientation, @NotNull final Function1<? super Float, Unit> onFling) {
        Intrinsics.checkNotNullParameter(sheetState, "sheetState");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(onFling, "onFling");
        return new InterfaceC3261a() { // from class: com.expedia.hotels.searchresults.splitview.SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection.1
            @JvmName
            private final float offsetToFloat(long j14) {
                return orientation == EnumC1906c0.Horizontal ? C21061g.m61896m(j14) : C21061g.m61897n(j14);
            }

            private final long toOffset(float f14) {
                EnumC1906c0 enumC1906c0 = orientation;
                float f15 = enumC1906c0 == EnumC1906c0.Horizontal ? f14 : 0.0f;
                if (enumC1906c0 != EnumC1906c0.Vertical) {
                    f14 = 0.0f;
                }
                return C21062h.m61909a(f15, f14);
            }

            @JvmName
            private final float velocityToFloat(long j14) {
                return orientation == EnumC1906c0.Horizontal ? C42776y.m134900h(j14) : C42776y.m134901i(j14);
            }

            @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
            /* renamed from: onPostFling-RZ2iAVY */
            public Object mo279717onPostFlingRZ2iAVY(long j14, long j15, Continuation<? super C42776y> continuation) {
                onFling.invoke(Boxing.m123671c(velocityToFloat(j15)));
                return C42776y.m134894b(j15);
            }

            @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
            /* renamed from: onPostScroll-DzOQY0M */
            public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
                return C3266f.m13866f(source, C3266f.INSTANCE.m13867a()) ? toOffset(sheetState.getSwipeableState$hotels_release().dispatchRawDelta(offsetToFloat(available))) : C21061g.INSTANCE.m61908c();
            }

            @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
            /* renamed from: onPreFling-QWom1Mo */
            public Object mo279761onPreFlingQWom1Mo(long j14, Continuation<? super C42776y> continuation) {
                float fVelocityToFloat = velocityToFloat(j14);
                float fRequireOffset = sheetState.requireOffset();
                if (fVelocityToFloat >= 0.0f || fRequireOffset <= sheetState.getSwipeableState$hotels_release().getMinOffset()) {
                    j14 = C42776y.INSTANCE.m134908a();
                } else {
                    onFling.invoke(Boxing.m123671c(fVelocityToFloat));
                }
                return C42776y.m134894b(j14);
            }

            @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
            /* renamed from: onPreScroll-OzD1aCk */
            public long mo279749onPreScrollOzD1aCk(long available, int source) {
                float fOffsetToFloat = offsetToFloat(available);
                return (fOffsetToFloat >= 0.0f || !C3266f.m13866f(source, C3266f.INSTANCE.m13867a())) ? C21061g.INSTANCE.m61908c() : toOffset(sheetState.getSwipeableState$hotels_release().dispatchRawDelta(fOffsetToFloat));
            }
        };
    }

    @NotNull
    public static final SheetState rememberSheetState(final boolean z14, final Function1<? super SheetValue, Boolean> function1, final SheetValue sheetValue, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1411077228);
        if ((i15 & 1) != 0) {
            z14 = false;
        }
        if ((i15 & 2) != 0) {
            interfaceC3048a.mo12271u(-1884996738);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SheetDefaultsKt.rememberSheetState$lambda$1$lambda$0((SheetValue) obj));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        if ((i15 & 4) != 0) {
            sheetValue = SheetValue.Hidden;
        }
        final boolean z16 = (i15 & 8) != 0 ? false : z15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1411077228, i14, -1, "com.expedia.hotels.searchresults.splitview.rememberSheetState (SheetDefaults.kt:305)");
        }
        Object[] objArr = {Boolean.valueOf(z14), function1};
        InterfaceC81233k<SheetState, SheetValue> interfaceC81233kSaver = SheetState.INSTANCE.Saver(z14, function1);
        interfaceC3048a.mo12271u(-1884985286);
        boolean z17 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12274v(z14)) || (i14 & 6) == 4) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(sheetValue)) || (i14 & 384) == 256) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function1)) || (i14 & 48) == 32) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12274v(z16)) || (i14 & 3072) == 2048);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z17 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.hotels.searchresults.splitview.a0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SheetDefaultsKt.rememberSheetState$lambda$3$lambda$2(z14, sheetValue, function1, z16);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        SheetState sheetState = (SheetState) C81225c.m256795d(objArr, interfaceC81233kSaver, null, (Function0) objMo12199O2, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sheetState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberSheetState$lambda$1$lambda$0(SheetValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SheetState rememberSheetState$lambda$3$lambda$2(boolean z14, SheetValue sheetValue, Function1 function1, boolean z15) {
        return new SheetState(z14, sheetValue, function1, z15);
    }
}
