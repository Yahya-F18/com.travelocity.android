package com.expedia.hotels.searchresults.splitview;

import android.annotation.SuppressLint;
import androidx.compose.foundation.gestures.C1945w;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material3.C2942g1;
import androidx.compose.material3.C2948i1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.input.nestedscroll.C3263c;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import java.util.Map;
import java.util.Set;
import ju3.C38171b;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BottomSheetScaffoldExtended.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÎ\u0001\u0010\u001d\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\r2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\"\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001a9\u0010(\u001a\u00020\u001e2\b\b\u0002\u0010%\u001a\u00020$2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00140\u00002\b\b\u0002\u0010'\u001a\u00020\u0014H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0080\u0001\u00104\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0003¢\u0006\u0004\b2\u00103\u001a\u0093\u0001\u0010>\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u00020\u00002!\u0010:\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020,0\u00122\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0003¢\u0006\u0004\b<\u0010=\u001ax\u0010E\u001a\b\u0012\u0004\u0012\u00020$0D2\u0006\u0010*\u001a\u00020\u001e26\u0010B\u001a2\u0012\u0013\u0012\u00110$¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(@\u0012\u0013\u0012\u00110,¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(A\u0012\u0004\u0012\u00020\u00020?2!\u0010C\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(@\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\bE\u0010F\u001aO\u0010O\u001a\u00020\u0005\"\u0004\b\u0000\u0010G*\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000H2\u0006\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020\u00142\b\b\u0002\u0010L\u001a\u00020\u00142\n\b\u0002\u0010N\u001a\u0004\u0018\u00010MH\u0001¢\u0006\u0004\bO\u0010P¨\u0006Q"}, m122960d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/q;", "", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/hotels/searchresults/splitview/BottomSheetScaffoldState;", "scaffoldState", "Ll2/h;", "sheetPeekHeight", "Landroidx/compose/ui/graphics/f2;", "sheetShape", "Landroidx/compose/ui/graphics/Color;", "sheetContainerColor", "sheetContentColor", "sheetTonalElevation", "sheetShadowElevation", "Lkotlin/Function0;", "sheetDragHandle", "", "sheetSwipeEnabled", "topBar", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/f1;", "content", "BottomSheetScaffoldExtended-1i1QKKc", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lcom/expedia/hotels/searchresults/splitview/BottomSheetScaffoldState;FLandroidx/compose/ui/graphics/f2;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "BottomSheetScaffoldExtended", "Lcom/expedia/hotels/searchresults/splitview/SheetState;", "bottomSheetState", "Landroidx/compose/material3/g1;", "snackbarHostState", "rememberBottomSheetScaffoldState", "(Lcom/expedia/hotels/searchresults/splitview/SheetState;Landroidx/compose/material3/g1;Landroidx/compose/runtime/a;II)Lcom/expedia/hotels/searchresults/splitview/BottomSheetScaffoldState;", "Lcom/expedia/hotels/searchresults/splitview/SheetValue;", "initialValue", "confirmValueChange", "skipHiddenState", "rememberStandardBottomSheetState", "(Lcom/expedia/hotels/searchresults/splitview/SheetValue;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)Lcom/expedia/hotels/searchresults/splitview/SheetState;", "state", "peekHeight", "", "layoutHeight", "shape", "tonalElevation", "shadowElevation", "dragHandle", "StandardBottomSheet-8oydGBM", "(Lcom/expedia/hotels/searchresults/splitview/SheetState;FZFLandroidx/compose/ui/graphics/f2;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "StandardBottomSheet", "Lkotlin/ParameterName;", "name", "innerPadding", "body", "", "bottomSheet", "sheetOffset", "BottomSheetScaffoldLayout-VXrfqko", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;FLkotlin/jvm/functions/Function0;JJLandroidx/compose/runtime/a;I)V", "BottomSheetScaffoldLayout", "Lkotlin/Function2;", "target", "velocity", "animateTo", "snapTo", "Lcom/expedia/hotels/searchresults/splitview/AnchorChangeHandler;", "BottomSheetScaffoldAnchorChangeHandler", "(Lcom/expedia/hotels/searchresults/splitview/SheetState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lcom/expedia/hotels/searchresults/splitview/AnchorChangeHandler;", "T", "Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "enabled", "reverseDirection", "La0/l;", "interactionSource", "swipeableV2", "(Landroidx/compose/ui/Modifier;Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;Landroidx/compose/foundation/gestures/c0;ZZLa0/l;)Landroidx/compose/ui/Modifier;", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BottomSheetScaffoldExtendedKt {

    /* compiled from: BottomSheetScaffoldExtended.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SheetValue.values().length];
            try {
                iArr[SheetValue.PartiallyExpanded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SheetValue.Expanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SheetValue.Hidden.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SheetValue.HalfExpanded.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: BottomSheetScaffoldExtended.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "", "velocity", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$swipeableV2$1", m123675f = "BottomSheetScaffoldExtended.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$swipeableV2$1 */
    public static final class C157631 extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {
        final /* synthetic */ SwipeableV2State<T> $state;
        /* synthetic */ float F$0;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: BottomSheetScaffoldExtended.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$swipeableV2$1$1", m123675f = "BottomSheetScaffoldExtended.kt", m123676l = {371}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$swipeableV2$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ SwipeableV2State<T> $state;
            final /* synthetic */ float $velocity;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SwipeableV2State<T> swipeableV2State, float f14, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$state = swipeableV2State;
                this.$velocity = f14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$state, this.$velocity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    SwipeableV2State<T> swipeableV2State = this.$state;
                    float f14 = this.$velocity;
                    this.label = 1;
                    if (swipeableV2State.settle(f14, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157631(SwipeableV2State<T> swipeableV2State, Continuation<? super C157631> continuation) {
            super(3, continuation);
            this.$state = swipeableV2State;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
            return invoke(interfaceC84103o0, f14.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d((InterfaceC84103o0) this.L$0, null, null, new AnonymousClass1(this.$state, this.F$0, null), 3, null);
            return Unit.f159932a;
        }

        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
            C157631 c157631 = new C157631(this.$state, continuation);
            c157631.L$0 = interfaceC84103o0;
            c157631.F$0 = f14;
            return c157631.invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    public static final AnchorChangeHandler<SheetValue> BottomSheetScaffoldAnchorChangeHandler(@NotNull final SheetState state, @NotNull final Function2<? super SheetValue, ? super Float, Unit> animateTo, @NotNull final Function1<? super SheetValue, Unit> snapTo) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(animateTo, "animateTo");
        Intrinsics.checkNotNullParameter(snapTo, "snapTo");
        return new AnchorChangeHandler() { // from class: com.expedia.hotels.searchresults.splitview.h
            @Override // com.expedia.hotels.searchresults.splitview.AnchorChangeHandler
            public final void onAnchorsChanged(Object obj, Map map, Map map2) {
                BottomSheetScaffoldExtendedKt.BottomSheetScaffoldAnchorChangeHandler$lambda$22(state, animateTo, snapTo, (SheetValue) obj, map, map2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BottomSheetScaffoldAnchorChangeHandler$lambda$22(com.expedia.hotels.searchresults.splitview.SheetState r1, kotlin.jvm.functions.Function2 r2, kotlin.jvm.functions.Function1 r3, com.expedia.hotels.searchresults.splitview.SheetValue r4, java.util.Map r5, java.util.Map r6) {
        /*
            java.lang.String r0 = "previousTarget"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "previousAnchors"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "newAnchors"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r5 = r5.get(r4)
            java.lang.Float r5 = (java.lang.Float) r5
            int[] r0 = com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L3e
            r0 = 2
            if (r4 == r0) goto L32
            r0 = 3
            if (r4 == r0) goto L3e
            r0 = 4
            if (r4 != r0) goto L2c
            com.expedia.hotels.searchresults.splitview.SheetValue r4 = com.expedia.hotels.searchresults.splitview.SheetValue.HalfExpanded
            goto L40
        L2c:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L32:
            com.expedia.hotels.searchresults.splitview.SheetValue r4 = com.expedia.hotels.searchresults.splitview.SheetValue.Expanded
            boolean r0 = r6.containsKey(r4)
            if (r0 == 0) goto L3b
            goto L40
        L3b:
            com.expedia.hotels.searchresults.splitview.SheetValue r4 = com.expedia.hotels.searchresults.splitview.SheetValue.PartiallyExpanded
            goto L40
        L3e:
            com.expedia.hotels.searchresults.splitview.SheetValue r4 = com.expedia.hotels.searchresults.splitview.SheetValue.PartiallyExpanded
        L40:
            java.lang.Object r6 = kotlin.collections.C41077t.m123591k(r6, r4)
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123806a(r6, r5)
            if (r5 != 0) goto L6d
            com.expedia.hotels.searchresults.splitview.SwipeableV2State r5 = r1.getSwipeableState$hotels_release()
            boolean r5 = r5.isAnimationRunning()
            if (r5 == 0) goto L6a
            com.expedia.hotels.searchresults.splitview.SwipeableV2State r1 = r1.getSwipeableState$hotels_release()
            float r1 = r1.getLastVelocity()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2.invoke(r4, r1)
            return
        L6a:
            r3.invoke(r4)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt.BottomSheetScaffoldAnchorChangeHandler$lambda$22(com.expedia.hotels.searchresults.splitview.SheetState, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, com.expedia.hotels.searchresults.splitview.SheetValue, java.util.Map, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011e  */
    /* renamed from: BottomSheetScaffoldExtended-1i1QKKc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m280002BottomSheetScaffoldExtended1i1QKKc(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.p019ui.Modifier r32, com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldState r33, float r34, androidx.compose.p019ui.graphics.InterfaceC3172f2 r35, long r36, long r38, float r40, float r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, boolean r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, long r45, long r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt.m280002BottomSheetScaffoldExtended1i1QKKc(kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldState, float, androidx.compose.ui.graphics.f2, long, long, float, float, kotlin.jvm.functions.Function2, boolean, kotlin.jvm.functions.Function2, long, long, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float BottomSheetScaffoldExtended_1i1QKKc$lambda$1$lambda$0(BottomSheetScaffoldState bottomSheetScaffoldState) {
        return bottomSheetScaffoldState.getBottomSheetState().requireOffset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetScaffoldExtended_1i1QKKc$lambda$2(Function3 function3, Modifier modifier, BottomSheetScaffoldState bottomSheetScaffoldState, float f14, InterfaceC3172f2 interfaceC3172f2, long j14, long j15, float f15, float f16, Function2 function2, boolean z14, Function2 function22, long j16, long j17, Function3 function32, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m280002BottomSheetScaffoldExtended1i1QKKc(function3, modifier, bottomSheetScaffoldState, f14, interfaceC3172f2, j14, j15, f15, f16, function2, z14, function22, j16, j17, function32, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: BottomSheetScaffoldLayout-VXrfqko, reason: not valid java name */
    private static final void m280003BottomSheetScaffoldLayoutVXrfqko(final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function32, final float f14, final Function0<Float> function0, final long j14, final long j15, InterfaceC3048a interfaceC3048a, final int i14) {
        Modifier modifier2;
        int i15;
        Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function33;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-897079958);
        if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function33 = function3;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function33) ? 256 : 128;
        } else {
            function33 = function3;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j15) ? 8388608 : 4194304;
        }
        if ((i15 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-897079958, i15, -1, "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldLayout (BottomSheetScaffoldExtended.kt:294)");
            }
            interfaceC3048aMo12172C.mo12271u(-1914753029);
            boolean z14 = ((i15 & 7168) == 2048) | ((458752 & i15) == 131072) | ((i15 & 112) == 32) | ((i15 & 14) == 4) | ((3670016 & i15) == 1048576) | ((29360128 & i15) == 8388608) | ((i15 & 896) == 256) | ((i15 & 57344) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final Modifier modifier3 = modifier2;
                final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function34 = function33;
                Function2 function22 = new Function2() { // from class: com.expedia.hotels.searchresults.splitview.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldExtendedKt.BottomSheetScaffoldLayout_VXrfqko$lambda$20$lambda$19(function0, function2, function32, modifier3, j14, j15, function34, f14, (InterfaceC3328m1) obj, (C42753b) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function22);
                objMo12199O = function22;
            }
            interfaceC3048aMo12172C.mo12262r();
            C3322k1.m14099a(null, (Function2) objMo12199O, interfaceC3048aMo12172C, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.splitview.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetScaffoldExtendedKt.BottomSheetScaffoldLayout_VXrfqko$lambda$21(modifier, function2, function3, function32, f14, function0, j14, j15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3324l0 BottomSheetScaffoldLayout_VXrfqko$lambda$20$lambda$19(Function0 function0, final Function2 function2, final Function3 function3, final Modifier modifier, final long j14, final long j15, final Function3 function32, final float f14, InterfaceC3328m1 SubcomposeLayout, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
        int iM134727l = C42753b.m134727l(c42753b.getValue());
        final int iM134726k = C42753b.m134726k(c42753b.getValue());
        long jM134719d = C42753b.m134719d(c42753b.getValue(), 0, 0, 0, 0, 10, null);
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = SubcomposeLayout.mo13950C0(BottomSheetScaffoldLayoutSlot.Sheet, C76975c.m241306c(-34191922, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$BottomSheetScaffoldLayout$1$1$sheetPlaceable$1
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
                    C3049b.m12472S(-34191922, i14, -1, "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffoldExtended.kt:301)");
                }
                function3.invoke(Integer.valueOf(iM134726k), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        })).get(0).mo14089Y0(jM134719d);
        final int iM114355d = C38171b.m114355d(((Number) function0.invoke()).floatValue());
        final int iMax = Integer.max(0, (iM134727l - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2);
        AbstractC3298c1 abstractC3298c1Mo14089Y02 = function2 != null ? SubcomposeLayout.mo13950C0(BottomSheetScaffoldLayoutSlot.TopBar, C76975c.m241306c(1606248490, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$BottomSheetScaffoldLayout$1$1$topBarPlaceable$1$1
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
                    C3049b.m12472S(1606248490, i14, -1, "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffoldExtended.kt:307)");
                }
                function2.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        })).get(0).mo14089Y0(jM134719d) : null;
        int i14 = abstractC3298c1Mo14089Y02 != null ? abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
        long jM134719d2 = C42753b.m134719d(jM134719d, 0, 0, 0, iM134726k - i14, 7, null);
        InterfaceC3318j0 interfaceC3318j0 = (InterfaceC3318j0) CollectionsKt.firstOrNull(SubcomposeLayout.mo13950C0(BottomSheetScaffoldLayoutSlot.Body, C76975c.m241306c(26461011, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$BottomSheetScaffoldLayout$1$1$bodyPlaceable$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(26461011, i15, -1, "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffoldExtended.kt:314)");
                }
                Modifier modifier2 = modifier;
                long j16 = j14;
                long j17 = j15;
                final Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> function33 = function32;
                final float f15 = f14;
                C2948i1.m11785a(modifier2, null, j16, j17, 0.0f, 0.0f, null, C76975c.m241308e(1598541550, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$BottomSheetScaffoldLayout$1$1$bodyPlaceable$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1598541550, i16, -1, "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffoldExtended.kt:318)");
                        }
                        function33.invoke(C1998d1.m7342e(0.0f, 0.0f, 0.0f, f15, 7, null), interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 12582912, 114);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        })));
        final AbstractC3298c1 abstractC3298c1 = abstractC3298c1Mo14089Y02;
        final int i15 = i14;
        final AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j0 != null ? interfaceC3318j0.mo14089Y0(jM134719d2) : null;
        return InterfaceC3327m0.m14130T0(SubcomposeLayout, iM134727l, iM134726k, null, new Function1() { // from class: com.expedia.hotels.searchresults.splitview.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BottomSheetScaffoldExtendedKt.BottomSheetScaffoldLayout_VXrfqko$lambda$20$lambda$19$lambda$18(abstractC3298c1Mo14089Y03, i15, abstractC3298c1, abstractC3298c1Mo14089Y0, iMax, iM114355d, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetScaffoldLayout_VXrfqko$lambda$20$lambda$19$lambda$18(AbstractC3298c1 abstractC3298c1, int i14, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, int i15, int i16, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        if (abstractC3298c1 != null) {
            AbstractC3298c1.a.m14006m(layout, abstractC3298c1, 0, i14, 0.0f, 4, null);
        }
        if (abstractC3298c12 != null) {
            AbstractC3298c1.a.m14006m(layout, abstractC3298c12, 0, 0, 0.0f, 4, null);
        }
        AbstractC3298c1.a.m14006m(layout, abstractC3298c13, i15, i16, 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetScaffoldLayout_VXrfqko$lambda$21(Modifier modifier, Function2 function2, Function3 function3, Function3 function32, float f14, Function0 function0, long j14, long j15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m280003BottomSheetScaffoldLayoutVXrfqko(modifier, function2, function3, function32, f14, function0, j14, j15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: StandardBottomSheet-8oydGBM, reason: not valid java name */
    public static final void m280004StandardBottomSheet8oydGBM(final SheetState sheetState, final float f14, final boolean z14, final float f15, final InterfaceC3172f2 interfaceC3172f2, final long j14, final long j15, final float f16, final float f17, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        float f18;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1319683429);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(sheetState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC3172f2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12286z(j14) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12286z(j15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            f18 = f16;
            i16 |= interfaceC3048aMo12172C.mo12277w(f18) ? 8388608 : 4194304;
        } else {
            f18 = f16;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f17) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1319683429, i16, i17, "com.expedia.hotels.searchresults.splitview.StandardBottomSheet (BottomSheetScaffoldExtended.kt:173)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final float fMo6765w1 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(f14);
            EnumC1906c0 enumC1906c0 = EnumC1906c0.Vertical;
            interfaceC3048aMo12172C.mo12271u(2110921299);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(sheetState) | interfaceC3048aMo12172C.mo12268t(coroutineScope);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = BottomSheetScaffoldAnchorChangeHandler(sheetState, new Function2() { // from class: com.expedia.hotels.searchresults.splitview.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldExtendedKt.StandardBottomSheet_8oydGBM$lambda$10$lambda$8(coroutineScope, sheetState, (SheetValue) obj, ((Float) obj2).floatValue());
                    }
                }, new Function1() { // from class: com.expedia.hotels.searchresults.splitview.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BottomSheetScaffoldExtendedKt.StandardBottomSheet_8oydGBM$lambda$10$lambda$9(coroutineScope, sheetState, (SheetValue) obj);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            AnchorChangeHandler anchorChangeHandler = (AnchorChangeHandler) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7579n = C2043r1.m7579n(C2043r1.m7573h(C2043r1.m7559C(Modifier.INSTANCE, 0.0f, C42759h.m134762p(640), 1, null), 0.0f, 1, null), f14, 0.0f, 2, null);
            SwipeableV2State<SheetValue> swipeableState$hotels_release = sheetState.getSwipeableState$hotels_release();
            interfaceC3048aMo12172C.mo12271u(2110942366);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(swipeableState$hotels_release);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(sheetState, enumC1906c0, new Function1() { // from class: com.expedia.hotels.searchresults.splitview.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BottomSheetScaffoldExtendedKt.StandardBottomSheet_8oydGBM$lambda$12$lambda$11(coroutineScope, sheetState, ((Float) obj).floatValue());
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierSwipeableV2$default = swipeableV2$default(C3263c.m13850b(modifierM7579n, (InterfaceC3261a) objMo12199O3, null, 2, null), sheetState.getSwipeableState$hotels_release(), enumC1906c0, z14, false, null, 24, null);
            SwipeableV2State<SheetValue> swipeableState$hotels_release2 = sheetState.getSwipeableState$hotels_release();
            Set setM123626b = C41080w.m123626b();
            if (!sheetState.getSkipHiddenState()) {
                setM123626b.add(SheetValue.Hidden);
            }
            if (!sheetState.getSkipPartiallyExpanded()) {
                setM123626b.add(SheetValue.PartiallyExpanded);
            }
            setM123626b.add(SheetValue.HalfExpanded);
            setM123626b.add(SheetValue.Expanded);
            Unit unit = Unit.f159932a;
            Set setM123625a = C41080w.m123625a(setM123626b);
            Set setM123628d = C41080w.m123628d(SheetValue.Hidden);
            interfaceC3048aMo12172C.mo12271u(2110975342);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sheetState) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12277w(fMo6765w1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function2() { // from class: com.expedia.hotels.searchresults.splitview.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetScaffoldExtendedKt.StandardBottomSheet_8oydGBM$lambda$15$lambda$14(sheetState, f15, fMo6765w1, (SheetValue) obj, (C42769r) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16 >> 9;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2948i1.m11785a(SwipableStateV2Kt.swipeAnchors(modifierSwipeableV2$default, swipeableState$hotels_release2, setM123625a, setM123628d, anchorChangeHandler, (Function2) objMo12199O4), interfaceC3172f2, j14, j15, f18, f17, null, C76975c.m241308e(532158912, true, new BottomSheetScaffoldExtendedKt$StandardBottomSheet$4(function2, sheetState, z14, coroutineScope, function3), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i18 & 112) | 12582912 | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (i18 & 458752), 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.hotels.searchresults.splitview.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetScaffoldExtendedKt.StandardBottomSheet_8oydGBM$lambda$16(sheetState, f14, z14, f15, interfaceC3172f2, j14, j15, f16, f17, function2, function3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StandardBottomSheet_8oydGBM$lambda$10$lambda$8(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState, SheetValue target, float f14) {
        Intrinsics.checkNotNullParameter(target, "target");
        C84086k.m264625d(interfaceC84103o0, null, null, new C15761xe02cd8c7(sheetState, target, f14, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StandardBottomSheet_8oydGBM$lambda$10$lambda$9(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState, SheetValue target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C84086k.m264625d(interfaceC84103o0, null, null, new C15762xe02cdc88(sheetState, target, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StandardBottomSheet_8oydGBM$lambda$12$lambda$11(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState, float f14) {
        C84086k.m264625d(interfaceC84103o0, null, null, new BottomSheetScaffoldExtendedKt$StandardBottomSheet$1$1$1(sheetState, f14, null), 3, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float StandardBottomSheet_8oydGBM$lambda$15$lambda$14(SheetState sheetState, float f14, float f15, SheetValue value, C42769r c42769r) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i14 = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        if (i14 == 1) {
            if (sheetState.getSkipPartiallyExpanded()) {
                return null;
            }
            return Float.valueOf(f14 - f15);
        }
        if (i14 == 2) {
            if (C42769r.m134845f(c42769r.getPackedValue()) == C38171b.m114355d(f15)) {
                return null;
            }
            return Float.valueOf(Math.max(0.0f, f14 - C42769r.m134845f(c42769r.getPackedValue())));
        }
        if (i14 == 3) {
            return Float.valueOf(f14);
        }
        if (i14 == 4) {
            return Float.valueOf(f14 / 2);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StandardBottomSheet_8oydGBM$lambda$16(SheetState sheetState, float f14, boolean z14, float f15, InterfaceC3172f2 interfaceC3172f2, long j14, long j15, float f16, float f17, Function2 function2, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m280004StandardBottomSheet8oydGBM(sheetState, f14, z14, f15, interfaceC3172f2, j14, j15, f16, f17, function2, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    @NotNull
    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(SheetState sheetState, C2942g1 c2942g1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(-1017936867);
        if ((i15 & 1) != 0) {
            interfaceC3048a2 = interfaceC3048a;
            sheetState = rememberStandardBottomSheetState(null, null, false, interfaceC3048a2, 0, 7);
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        if ((i15 & 2) != 0) {
            interfaceC3048a2.mo12271u(-1689046581);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2942g1();
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            c2942g1 = (C2942g1) objMo12199O;
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1017936867, i14, -1, "com.expedia.hotels.searchresults.splitview.rememberBottomSheetScaffoldState (BottomSheetScaffoldExtended.kt:134)");
        }
        interfaceC3048a2.mo12271u(-1689044049);
        boolean zMo12268t = interfaceC3048a2.mo12268t(sheetState) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a2.mo12268t(c2942g1)) || (i14 & 48) == 32);
        Object objMo12199O2 = interfaceC3048a2.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new BottomSheetScaffoldState(sheetState, c2942g1);
            interfaceC3048a2.mo12187I(objMo12199O2);
        }
        BottomSheetScaffoldState bottomSheetScaffoldState = (BottomSheetScaffoldState) objMo12199O2;
        interfaceC3048a2.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return bottomSheetScaffoldState;
    }

    @NotNull
    public static final SheetState rememberStandardBottomSheetState(SheetValue sheetValue, Function1<? super SheetValue, Boolean> function1, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1859597104);
        if ((i15 & 1) != 0) {
            sheetValue = SheetValue.HalfExpanded;
        }
        SheetValue sheetValue2 = sheetValue;
        if ((i15 & 2) != 0) {
            interfaceC3048a.mo12271u(1927545798);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(BottomSheetScaffoldExtendedKt.rememberStandardBottomSheetState$lambda$6$lambda$5((SheetValue) obj));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        Function1<? super SheetValue, Boolean> function12 = function1;
        if ((i15 & 4) != 0) {
            z14 = true;
        }
        boolean z15 = z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1859597104, i14, -1, "com.expedia.hotels.searchresults.splitview.rememberStandardBottomSheetState (BottomSheetScaffoldExtended.kt:156)");
        }
        SheetState sheetStateRememberSheetState = SheetDefaultsKt.rememberSheetState(false, function12, sheetValue2, z15, interfaceC3048a, (i14 & 112) | 6 | ((i14 << 6) & 896) | ((i14 << 3) & 7168), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sheetStateRememberSheetState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberStandardBottomSheetState$lambda$6$lambda$5(SheetValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    @SuppressLint({"ModifierFactoryUnreferencedReceiver"})
    @NotNull
    public static final <T> Modifier swipeableV2(@NotNull Modifier modifier, @NotNull SwipeableV2State<T> state, @NotNull EnumC1906c0 orientation, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        return C1945w.m7117h(modifier, state.getSwipeDraggableState(), orientation, z14, interfaceC0016l, state.isAnimationRunning(), null, new C157631(state, null), z15, 32, null);
    }

    public static /* synthetic */ Modifier swipeableV2$default(Modifier modifier, SwipeableV2State swipeableV2State, EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        boolean z16 = z14;
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        boolean z17 = z15;
        if ((i14 & 16) != 0) {
            interfaceC0016l = null;
        }
        return swipeableV2(modifier, swipeableV2State, enumC1906c0, z16, z17, interfaceC0016l);
    }
}
