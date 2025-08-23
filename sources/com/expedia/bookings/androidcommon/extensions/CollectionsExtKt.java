package com.expedia.bookings.androidcommon.extensions;

import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionsExt.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a.\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u0002H\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006\u001a/\u0010\u0007\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u0002H\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u0001H\u0003¢\u0006\u0002\u0010\t\u001a!\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000b\"\u0004\b\u0000\u0010\u00022\b\u0010\b\u001a\u0004\u0018\u0001H\u0002¢\u0006\u0002\u0010\f¨\u0006\r"}, m122960d2 = {"addIfPresent", "", "T", "S", "", "optional", "Ljava/util/Optional;", "addIfNonNull", "item", "(Ljava/util/List;Ljava/lang/Object;)V", "sequenceOfNotNull", "Lkotlin/sequences/Sequence;", "(Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CollectionsExtKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, S extends T> void addIfNonNull(@NotNull List<T> list, S s14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (s14 != 0) {
            list.add(s14);
        }
    }

    public static final <T, S extends T> void addIfPresent(@NotNull List<T> list, @NotNull Optional<S> optional) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(optional, "optional");
        if (optional.isPresent()) {
            list.add(optional.get());
        }
    }

    @NotNull
    public static final <T> Sequence<T> sequenceOfNotNull(T t14) {
        return t14 == null ? SequencesKt__SequencesKt.m130111e() : SequencesKt__SequencesKt.m130118l(t14);
    }
}
