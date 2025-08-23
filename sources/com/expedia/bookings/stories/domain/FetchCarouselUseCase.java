package com.expedia.bookings.stories.domain;

import com.expedia.bookings.stories.StoriesRepo;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FetchCarouselUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086B¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/stories/domain/FetchCarouselUseCase;", "", "repo", "Lcom/expedia/bookings/stories/StoriesRepo;", "<init>", "(Lcom/expedia/bookings/stories/StoriesRepo;)V", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FetchCarouselUseCase {
    public static final int $stable = 8;

    @NotNull
    private final StoriesRepo repo;

    public FetchCarouselUseCase(@NotNull StoriesRepo repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
    }

    public final Object invoke(@NotNull Continuation<? super Unit> continuation) {
        Object objFetch = this.repo.fetch(continuation);
        return objFetch == C23268a.m68194g() ? objFetch : Unit.f159932a;
    }
}
