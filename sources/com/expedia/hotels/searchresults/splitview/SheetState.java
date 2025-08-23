package com.expedia.hotels.searchresults.splitview;

import com.expedia.hotels.searchresults.splitview.SheetState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: SheetDefaults.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001e\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001f\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u000e\u0010 \u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\"\u0010!\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u0015H\u0080@¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0015H\u0080@¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u0004\u0018\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\fR\u0014\u00106\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\f¨\u00069"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/SheetState;", "", "skipPartiallyExpanded", "", "initialValue", "Lcom/expedia/hotels/searchresults/splitview/SheetValue;", "confirmValueChange", "Lkotlin/Function1;", "skipHiddenState", "<init>", "(ZLcom/expedia/hotels/searchresults/splitview/SheetValue;Lkotlin/jvm/functions/Function1;Z)V", "getSkipPartiallyExpanded$hotels_release", "()Z", "getSkipHiddenState$hotels_release", "currentValue", "getCurrentValue", "()Lcom/expedia/hotels/searchresults/splitview/SheetValue;", "targetValue", "getTargetValue", "isVisible", "requireOffset", "", "hasExpandedState", "getHasExpandedState", "hasPartiallyExpandedState", "getHasPartiallyExpandedState", "expand", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "halfExpand", "partialExpand", "show", "hide", "animateTo", "velocity", "animateTo$hotels_release", "(Lcom/expedia/hotels/searchresults/splitview/SheetValue;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapTo", "snapTo$hotels_release", "(Lcom/expedia/hotels/searchresults/splitview/SheetValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settle", "settle$hotels_release", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipeableState", "Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "getSwipeableState$hotels_release", "()Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;", "setSwipeableState$hotels_release", "(Lcom/expedia/hotels/searchresults/splitview/SwipeableV2State;)V", "offset", "getOffset$hotels_release", "()Ljava/lang/Float;", "collapsed", "getCollapsed$hotels_release", "expanded", "getExpanded$hotels_release", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SheetState {
    private final boolean skipHiddenState;
    private final boolean skipPartiallyExpanded;

    @NotNull
    private SwipeableV2State<SheetValue> swipeableState;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/SheetState$Companion;", "", "<init>", "()V", "", "skipPartiallyExpanded", "Lkotlin/Function1;", "Lcom/expedia/hotels/searchresults/splitview/SheetValue;", "confirmValueChange", "Lx0/k;", "Lcom/expedia/hotels/searchresults/splitview/SheetState;", "Saver", "(ZLkotlin/jvm/functions/Function1;)Lx0/k;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SheetValue Saver$lambda$0(InterfaceC81235m Saver, SheetState it) {
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getCurrentValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SheetState Saver$lambda$1(boolean z14, Function1 function1, SheetValue savedValue) {
            Intrinsics.checkNotNullParameter(savedValue, "savedValue");
            return new SheetState(z14, savedValue, function1, false, 8, null);
        }

        @NotNull
        public final InterfaceC81233k<SheetState, SheetValue> Saver(final boolean skipPartiallyExpanded, @NotNull final Function1<? super SheetValue, Boolean> confirmValueChange) {
            Intrinsics.checkNotNullParameter(confirmValueChange, "confirmValueChange");
            return C81234l.m256829a(new Function2() { // from class: com.expedia.hotels.searchresults.splitview.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SheetState.Companion.Saver$lambda$0((InterfaceC81235m) obj, (SheetState) obj2);
                }
            }, new Function1() { // from class: com.expedia.hotels.searchresults.splitview.d0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SheetState.Companion.Saver$lambda$1(skipPartiallyExpanded, confirmValueChange, (SheetValue) obj);
                }
            });
        }

        private Companion() {
        }
    }

    public SheetState(boolean z14, @NotNull SheetValue initialValue, @NotNull Function1<? super SheetValue, Boolean> confirmValueChange, boolean z15) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(confirmValueChange, "confirmValueChange");
        this.skipPartiallyExpanded = z14;
        this.skipHiddenState = z15;
        if (z14 && initialValue == SheetValue.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z15 && initialValue == SheetValue.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.swipeableState = new SwipeableV2State<>(initialValue, SwipeableV2Defaults.INSTANCE.getAnimationSpec(), confirmValueChange, null, 0.0f, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(SheetValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public static /* synthetic */ Object animateTo$hotels_release$default(SheetState sheetState, SheetValue sheetValue, float f14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = sheetState.swipeableState.getLastVelocity();
        }
        return sheetState.animateTo$hotels_release(sheetValue, f14, continuation);
    }

    public final Object animateTo$hotels_release(@NotNull SheetValue sheetValue, float f14, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objAnimateTo = this.swipeableState.animateTo(sheetValue, f14, continuation);
        return objAnimateTo == C23268a.m68194g() ? objAnimateTo : Unit.f159932a;
    }

    public final Object expand(@NotNull Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = SwipeableV2State.animateTo$default(this.swipeableState, SheetValue.Expanded, 0.0f, continuation, 2, null);
        return objAnimateTo$default == C23268a.m68194g() ? objAnimateTo$default : Unit.f159932a;
    }

    public final boolean getCollapsed$hotels_release() {
        return C41081x.m123634j(SheetValue.Hidden, SheetValue.PartiallyExpanded).contains(getCurrentValue());
    }

    @NotNull
    public final SheetValue getCurrentValue() {
        return this.swipeableState.getCurrentValue();
    }

    public final boolean getExpanded$hotels_release() {
        return getCurrentValue() == SheetValue.Expanded;
    }

    public final boolean getHasExpandedState() {
        return this.swipeableState.hasAnchorForValue(SheetValue.Expanded);
    }

    public final boolean getHasPartiallyExpandedState() {
        return this.swipeableState.hasAnchorForValue(SheetValue.PartiallyExpanded);
    }

    public final Float getOffset$hotels_release() {
        return this.swipeableState.getOffset();
    }

    /* renamed from: getSkipHiddenState$hotels_release, reason: from getter */
    public final boolean getSkipHiddenState() {
        return this.skipHiddenState;
    }

    /* renamed from: getSkipPartiallyExpanded$hotels_release, reason: from getter */
    public final boolean getSkipPartiallyExpanded() {
        return this.skipPartiallyExpanded;
    }

    @NotNull
    public final SwipeableV2State<SheetValue> getSwipeableState$hotels_release() {
        return this.swipeableState;
    }

    @NotNull
    public final SheetValue getTargetValue() {
        return this.swipeableState.getTargetValue();
    }

    public final Object halfExpand(@NotNull Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = SwipeableV2State.animateTo$default(this.swipeableState, SheetValue.HalfExpanded, 0.0f, continuation, 2, null);
        return objAnimateTo$default == C23268a.m68194g() ? objAnimateTo$default : Unit.f159932a;
    }

    public final Object hide(@NotNull Continuation<? super Unit> continuation) {
        Object objAnimateTo$hotels_release$default = animateTo$hotels_release$default(this, SheetValue.Hidden, 0.0f, continuation, 2, null);
        return objAnimateTo$hotels_release$default == C23268a.m68194g() ? objAnimateTo$hotels_release$default : Unit.f159932a;
    }

    public final boolean isVisible() {
        return this.swipeableState.getCurrentValue() != SheetValue.Hidden;
    }

    public final Object partialExpand(@NotNull Continuation<? super Unit> continuation) {
        if (this.skipPartiallyExpanded) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object objAnimateTo$hotels_release$default = animateTo$hotels_release$default(this, SheetValue.PartiallyExpanded, 0.0f, continuation, 2, null);
        return objAnimateTo$hotels_release$default == C23268a.m68194g() ? objAnimateTo$hotels_release$default : Unit.f159932a;
    }

    public final float requireOffset() {
        return this.swipeableState.requireOffset();
    }

    public final void setSwipeableState$hotels_release(@NotNull SwipeableV2State<SheetValue> swipeableV2State) {
        Intrinsics.checkNotNullParameter(swipeableV2State, "<set-?>");
        this.swipeableState = swipeableV2State;
    }

    public final Object settle$hotels_release(float f14, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object obj = this.swipeableState.settle(f14, continuation);
        return obj == C23268a.m68194g() ? obj : Unit.f159932a;
    }

    public final Object show(@NotNull Continuation<? super Unit> continuation) {
        Object objAnimateTo$hotels_release$default = animateTo$hotels_release$default(this, getHasPartiallyExpandedState() ? SheetValue.PartiallyExpanded : SheetValue.Expanded, 0.0f, continuation, 2, null);
        return objAnimateTo$hotels_release$default == C23268a.m68194g() ? objAnimateTo$hotels_release$default : Unit.f159932a;
    }

    public final Object snapTo$hotels_release(@NotNull SheetValue sheetValue, @NotNull Continuation<? super Unit> continuation) {
        Object objSnapTo = this.swipeableState.snapTo(sheetValue, continuation);
        return objSnapTo == C23268a.m68194g() ? objSnapTo : Unit.f159932a;
    }

    public /* synthetic */ SheetState(boolean z14, SheetValue sheetValue, Function1 function1, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? SheetValue.Hidden : sheetValue, (i14 & 4) != 0 ? new Function1() { // from class: com.expedia.hotels.searchresults.splitview.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SheetState._init_$lambda$0((SheetValue) obj));
            }
        } : function1, (i14 & 8) != 0 ? false : z15);
    }
}
