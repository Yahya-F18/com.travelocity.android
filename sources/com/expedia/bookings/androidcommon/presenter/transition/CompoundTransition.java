package com.expedia.bookings.androidcommon.presenter.transition;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.utils.MathKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41067j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompoundTransition.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0002+,BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J%\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\u001d\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u001fJ;\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010%\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0000¢\u0006\u0002\b'J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010)\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/transition/CompoundTransition;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter$Transition;", "startState", "", "endState", "interpolator", "Landroid/view/animation/Interpolator;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "parts", "", "Lcom/expedia/bookings/androidcommon/presenter/transition/TransitionPortion;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/animation/Interpolator;I[Lcom/expedia/bookings/androidcommon/presenter/transition/TransitionPortion;)V", "startOrder", "", "endOrder", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "currentStartIndex", "currentEndIndex", "startInnerTransition", "", "transitionPart", "forward", "", "startInnerTransition$AndroidCommon_release", "updateInnerTransition", "percentComplete", "", "updateInnerTransition$AndroidCommon_release", "endInnerTransition", "endInnerTransition$AndroidCommon_release", "consumeUntil", "Lcom/expedia/bookings/androidcommon/presenter/transition/CompoundTransition$ConsumableTransitions;", "percent", "list", "", "startIndex", "compareStart", "consumeUntil$AndroidCommon_release", "startTransition", "updateTransition", "endTransition", "EmptyCompoundTransitionException", "ConsumableTransitions", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class CompoundTransition extends Presenter.Transition {
    public static final int $stable = 8;

    @NotNull
    private final List<TransitionPortion> active;
    private int currentEndIndex;
    private int currentStartIndex;

    @NotNull
    private final List<TransitionPortion> endOrder;

    @NotNull
    private final List<TransitionPortion> startOrder;

    /* compiled from: CompoundTransition.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/transition/CompoundTransition$ConsumableTransitions;", "", "newIndex", "", "transitions", "", "Lcom/expedia/bookings/androidcommon/presenter/transition/TransitionPortion;", "<init>", "(ILjava/util/List;)V", "getNewIndex", "()I", "getTransitions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ConsumableTransitions {
        public static final int $stable = 8;
        private final int newIndex;

        @NotNull
        private final List<TransitionPortion> transitions;

        public ConsumableTransitions(int i14, @NotNull List<TransitionPortion> transitions) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            this.newIndex = i14;
            this.transitions = transitions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ConsumableTransitions copy$default(ConsumableTransitions consumableTransitions, int i14, List list, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = consumableTransitions.newIndex;
            }
            if ((i15 & 2) != 0) {
                list = consumableTransitions.transitions;
            }
            return consumableTransitions.copy(i14, list);
        }

        /* renamed from: component1, reason: from getter */
        public final int getNewIndex() {
            return this.newIndex;
        }

        @NotNull
        public final List<TransitionPortion> component2() {
            return this.transitions;
        }

        @NotNull
        public final ConsumableTransitions copy(int newIndex, @NotNull List<TransitionPortion> transitions) {
            Intrinsics.checkNotNullParameter(transitions, "transitions");
            return new ConsumableTransitions(newIndex, transitions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConsumableTransitions)) {
                return false;
            }
            ConsumableTransitions consumableTransitions = (ConsumableTransitions) other;
            return this.newIndex == consumableTransitions.newIndex && Intrinsics.m123810e(this.transitions, consumableTransitions.transitions);
        }

        public final int getNewIndex() {
            return this.newIndex;
        }

        @NotNull
        public final List<TransitionPortion> getTransitions() {
            return this.transitions;
        }

        public int hashCode() {
            return (Integer.hashCode(this.newIndex) * 31) + this.transitions.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConsumableTransitions(newIndex=" + this.newIndex + ", transitions=" + this.transitions + ")";
        }
    }

    /* compiled from: CompoundTransition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/presenter/transition/CompoundTransition$EmptyCompoundTransitionException;", "", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class EmptyCompoundTransitionException extends Throwable {
        public static final int $stable = 0;

        public EmptyCompoundTransitionException() {
            super("CompoundTransition must be instantiated with at least 1 TransitionPortion.", null);
        }
    }

    public /* synthetic */ CompoundTransition(String str, String str2, Interpolator interpolator, int i14, TransitionPortion[] transitionPortionArr, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : str, (i15 & 2) != 0 ? null : str2, (i15 & 4) != 0 ? new LinearInterpolator() : interpolator, (i15 & 8) != 0 ? 300 : i14, transitionPortionArr);
    }

    @NotNull
    public final ConsumableTransitions consumeUntil$AndroidCommon_release(float percent, @NotNull List<TransitionPortion> list, int startIndex, boolean forward, boolean compareStart) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        if (!forward) {
            while (startIndex >= 0) {
                TransitionPortion transitionPortion = list.get(startIndex);
                if ((compareStart ? transitionPortion.getStartPercent() : transitionPortion.getEndPercent()) < percent) {
                    break;
                }
                arrayList.add(list.get(startIndex));
                startIndex--;
            }
        } else {
            while (startIndex < list.size()) {
                TransitionPortion transitionPortion2 = list.get(startIndex);
                if ((compareStart ? transitionPortion2.getStartPercent() : transitionPortion2.getEndPercent()) > percent) {
                    break;
                }
                arrayList.add(list.get(startIndex));
                startIndex++;
            }
        }
        return new ConsumableTransitions(startIndex, arrayList);
    }

    public final void endInnerTransition$AndroidCommon_release(@NotNull TransitionPortion transitionPart, boolean forward) {
        Intrinsics.checkNotNullParameter(transitionPart, "transitionPart");
        this.active.remove(transitionPart);
        transitionPart.getTransition().endTransition(forward);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
    public void endTransition(boolean forward) {
        if (forward) {
            Iterator<T> it = consumeUntil$AndroidCommon_release(1.0f, this.endOrder, this.currentEndIndex, forward, false).getTransitions().iterator();
            while (it.hasNext()) {
                endInnerTransition$AndroidCommon_release((TransitionPortion) it.next(), forward);
            }
        } else {
            Iterator<T> it4 = consumeUntil$AndroidCommon_release(1.0f, this.startOrder, this.currentStartIndex, forward, true).getTransitions().iterator();
            while (it4.hasNext()) {
                endInnerTransition$AndroidCommon_release((TransitionPortion) it4.next(), forward);
            }
        }
    }

    public final void startInnerTransition$AndroidCommon_release(@NotNull TransitionPortion transitionPart, boolean forward) {
        Intrinsics.checkNotNullParameter(transitionPart, "transitionPart");
        transitionPart.getTransition().startTransition(forward);
        this.active.add(transitionPart);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
    public void startTransition(boolean forward) {
        if (forward) {
            this.currentStartIndex = 0;
            this.currentEndIndex = 0;
            ConsumableTransitions consumableTransitionsConsumeUntil$AndroidCommon_release = consumeUntil$AndroidCommon_release(0.0f, this.startOrder, 0, forward, true);
            int newIndex = consumableTransitionsConsumeUntil$AndroidCommon_release.getNewIndex();
            List<TransitionPortion> listComponent2 = consumableTransitionsConsumeUntil$AndroidCommon_release.component2();
            this.currentStartIndex = newIndex;
            Iterator<T> it = listComponent2.iterator();
            while (it.hasNext()) {
                startInnerTransition$AndroidCommon_release((TransitionPortion) it.next(), forward);
            }
            return;
        }
        this.currentStartIndex = C41063f.m123529p(this.startOrder);
        int iM123529p = C41063f.m123529p(this.endOrder);
        this.currentEndIndex = iM123529p;
        ConsumableTransitions consumableTransitionsConsumeUntil$AndroidCommon_release2 = consumeUntil$AndroidCommon_release(1.0f, this.endOrder, iM123529p, forward, false);
        int newIndex2 = consumableTransitionsConsumeUntil$AndroidCommon_release2.getNewIndex();
        List<TransitionPortion> listComponent22 = consumableTransitionsConsumeUntil$AndroidCommon_release2.component2();
        this.currentEndIndex = newIndex2;
        Iterator<T> it4 = listComponent22.iterator();
        while (it4.hasNext()) {
            startInnerTransition$AndroidCommon_release((TransitionPortion) it4.next(), forward);
        }
    }

    public final void updateInnerTransition$AndroidCommon_release(@NotNull TransitionPortion transitionPart, boolean forward, float percentComplete) {
        Intrinsics.checkNotNullParameter(transitionPart, "transitionPart");
        float fScaleValueToRange = MathKt.scaleValueToRange(transitionPart.getStartPercent(), transitionPart.getEndPercent(), 0.0f, 1.0f, percentComplete);
        if (forward) {
            transitionPart.getTransition().updateTransition(fScaleValueToRange, forward);
        } else {
            transitionPart.getTransition().updateTransition(1.0f - fScaleValueToRange, forward);
        }
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter.Transition
    public void updateTransition(float percentComplete, boolean forward) {
        if (forward) {
            ConsumableTransitions consumableTransitionsConsumeUntil$AndroidCommon_release = consumeUntil$AndroidCommon_release(percentComplete, this.endOrder, this.currentEndIndex, forward, false);
            int newIndex = consumableTransitionsConsumeUntil$AndroidCommon_release.getNewIndex();
            List<TransitionPortion> listComponent2 = consumableTransitionsConsumeUntil$AndroidCommon_release.component2();
            this.currentEndIndex = newIndex;
            Iterator<T> it = listComponent2.iterator();
            while (it.hasNext()) {
                endInnerTransition$AndroidCommon_release((TransitionPortion) it.next(), forward);
            }
            ConsumableTransitions consumableTransitionsConsumeUntil$AndroidCommon_release2 = consumeUntil$AndroidCommon_release(percentComplete, this.startOrder, this.currentStartIndex, forward, true);
            int newIndex2 = consumableTransitionsConsumeUntil$AndroidCommon_release2.getNewIndex();
            List<TransitionPortion> listComponent22 = consumableTransitionsConsumeUntil$AndroidCommon_release2.component2();
            this.currentStartIndex = newIndex2;
            Iterator<T> it4 = listComponent22.iterator();
            while (it4.hasNext()) {
                startInnerTransition$AndroidCommon_release((TransitionPortion) it4.next(), forward);
            }
            Iterator<T> it5 = this.active.iterator();
            while (it5.hasNext()) {
                updateInnerTransition$AndroidCommon_release((TransitionPortion) it5.next(), forward, percentComplete);
            }
            return;
        }
        float f14 = 1.0f - percentComplete;
        ConsumableTransitions consumableTransitionsConsumeUntil$AndroidCommon_release3 = consumeUntil$AndroidCommon_release(f14, this.startOrder, this.currentStartIndex, forward, true);
        int newIndex3 = consumableTransitionsConsumeUntil$AndroidCommon_release3.getNewIndex();
        List<TransitionPortion> listComponent23 = consumableTransitionsConsumeUntil$AndroidCommon_release3.component2();
        this.currentStartIndex = newIndex3;
        Iterator<T> it6 = listComponent23.iterator();
        while (it6.hasNext()) {
            endInnerTransition$AndroidCommon_release((TransitionPortion) it6.next(), forward);
        }
        ConsumableTransitions consumableTransitionsConsumeUntil$AndroidCommon_release4 = consumeUntil$AndroidCommon_release(f14, this.endOrder, this.currentEndIndex, forward, false);
        int newIndex4 = consumableTransitionsConsumeUntil$AndroidCommon_release4.getNewIndex();
        List<TransitionPortion> listComponent24 = consumableTransitionsConsumeUntil$AndroidCommon_release4.component2();
        this.currentEndIndex = newIndex4;
        Iterator<T> it7 = listComponent24.iterator();
        while (it7.hasNext()) {
            startInnerTransition$AndroidCommon_release((TransitionPortion) it7.next(), forward);
        }
        Iterator<T> it8 = this.active.iterator();
        while (it8.hasNext()) {
            updateInnerTransition$AndroidCommon_release((TransitionPortion) it8.next(), forward, f14);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompoundTransition(String str, String str2, @NotNull Interpolator interpolator, int i14, @NotNull TransitionPortion... parts) throws EmptyCompoundTransitionException {
        super(str, str2, interpolator, i14);
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.startOrder = new ArrayList();
        this.endOrder = new ArrayList();
        this.active = new LinkedList();
        if (parts.length != 0) {
            for (TransitionPortion transitionPortion : parts) {
                this.startOrder.add(transitionPortion);
                this.endOrder.add(transitionPortion);
            }
            C41067j.m123543D(this.startOrder, CompoundTransitionKt.getStartComparator());
            C41067j.m123543D(this.endOrder, CompoundTransitionKt.getEndComparator());
            return;
        }
        throw new EmptyCompoundTransitionException();
    }
}
