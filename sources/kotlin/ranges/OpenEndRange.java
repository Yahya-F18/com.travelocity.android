package kotlin.ranges;

import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Range.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m122960d2 = {"Lkotlin/ranges/OpenEndRange;", "", "T", "", "value", "", "b", "(Ljava/lang/Comparable;)Z", "getStart", "()Ljava/lang/Comparable;", "start", "n", "endExclusive", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@WasExperimental
/* loaded from: classes11.dex */
public interface OpenEndRange<T extends Comparable<? super T>> {

    /* compiled from: Range.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m123948a(@NotNull OpenEndRange<T> openEndRange, @NotNull T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value.compareTo(openEndRange.getStart()) >= 0 && value.compareTo(openEndRange.mo123924n()) < 0;
        }

        /* renamed from: b */
        public static <T extends Comparable<? super T>> boolean m123949b(@NotNull OpenEndRange<T> openEndRange) {
            return openEndRange.getStart().compareTo(openEndRange.mo123924n()) >= 0;
        }
    }

    /* renamed from: b */
    boolean mo123922b(@NotNull T value);

    @NotNull
    T getStart();

    @NotNull
    /* renamed from: n */
    T mo123924n();
}
