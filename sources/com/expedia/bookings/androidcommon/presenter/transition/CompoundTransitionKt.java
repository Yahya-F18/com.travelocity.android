package com.expedia.bookings.androidcommon.presenter.transition;

import com.expedia.bookings.androidcommon.presenter.transition.CompoundTransitionKt;
import com.expedia.bookings.androidcommon.presenter.transition.TransitionPortion;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompoundTransition.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001f\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u001f\u0010\u0006\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m122960d2 = {"startComparator", "Ljava/util/Comparator;", "Lcom/expedia/bookings/androidcommon/presenter/transition/TransitionPortion;", "kotlin.jvm.PlatformType", "getStartComparator", "()Ljava/util/Comparator;", "endComparator", "getEndComparator", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CompoundTransitionKt {

    @NotNull
    private static final Comparator<TransitionPortion> startComparator = new Comparator() { // from class: k63.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return CompoundTransitionKt.startComparator$lambda$0((TransitionPortion) obj, (TransitionPortion) obj2);
        }
    };

    @NotNull
    private static final Comparator<TransitionPortion> endComparator = new Comparator() { // from class: k63.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return CompoundTransitionKt.endComparator$lambda$1((TransitionPortion) obj, (TransitionPortion) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final int endComparator$lambda$1(TransitionPortion value1, TransitionPortion value2) {
        Intrinsics.checkNotNullParameter(value1, "value1");
        Intrinsics.checkNotNullParameter(value2, "value2");
        return Float.compare(value1.getEndPercent(), value2.getEndPercent());
    }

    @NotNull
    public static final Comparator<TransitionPortion> getEndComparator() {
        return endComparator;
    }

    @NotNull
    public static final Comparator<TransitionPortion> getStartComparator() {
        return startComparator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int startComparator$lambda$0(TransitionPortion value1, TransitionPortion value2) {
        Intrinsics.checkNotNullParameter(value1, "value1");
        Intrinsics.checkNotNullParameter(value2, "value2");
        return Float.compare(value1.getStartPercent(), value2.getStartPercent());
    }
}
