package tv2;

import java.util.Collection;
import java.util.Set;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: TripsEGSignalProcessing.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a9\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u00002\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u000e²\u0006,\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b\"\u0012\b\u0000\u0010\u0007\u0018\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00018\nX\u008a\u0084\u0002²\u0006,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b\"\u0012\b\u0000\u0010\u0007\u0018\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00018\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "Lvj0/c;", "startingSignals", "terminalSignals", "", "g", "(Ljava/util/Collection;Ljava/util/Collection;)V", "S", "Lkotlin/Function1;", "", "currentStartingPredicate", "currentTerminalPredicate", "", "currentlyInProgress", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tv2.m0 */
/* loaded from: classes2.dex */
public final class C74251m0 {
    /* renamed from: d */
    public static final /* synthetic */ Function1 m233996d(InterfaceC53426d3 interfaceC53426d3) {
        return (Function1) interfaceC53426d3.getValue();
    }

    /* renamed from: e */
    public static final /* synthetic */ Function1 m233997e(InterfaceC53426d3 interfaceC53426d3) {
        return (Function1) interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final int m233998f(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: g */
    public static final void m233999g(@NotNull Collection<? extends InterfaceC77834c<?, ?>> startingSignals, @NotNull Collection<? extends InterfaceC77834c<?, ?>> terminalSignals) {
        Intrinsics.checkNotNullParameter(startingSignals, "startingSignals");
        Intrinsics.checkNotNullParameter(terminalSignals, "terminalSignals");
        Set setV1 = CollectionsKt.m123362v1(startingSignals);
        Set setV12 = CollectionsKt.m123362v1(terminalSignals);
        Set setA0 = CollectionsKt.m123296A0(setV1, setV12);
        if (setV1.size() != startingSignals.size()) {
            throw new IllegalArgumentException(("It seems there are non-unique startingSignals: " + CollectionsKt.m123315R0(startingSignals, setV1)).toString());
        }
        if (setV12.size() != terminalSignals.size()) {
            throw new IllegalArgumentException(("It seems there are non-unique terminalSignals: " + CollectionsKt.m123315R0(terminalSignals, setV12)).toString());
        }
        if (setA0.isEmpty()) {
            return;
        }
        throw new IllegalArgumentException(("It seems there are non-unique startingSignals and terminalSignals: " + setA0).toString());
    }
}
