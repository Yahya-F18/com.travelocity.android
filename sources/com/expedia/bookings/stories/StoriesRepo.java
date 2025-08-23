package com.expedia.bookings.stories;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesRepo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesRepo;", "", "", "animationComplete", "()V", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/stories/StoriesCarousel;", "getStoriesFlow", "()Law3/i;", "storiesFlow", "Law3/s0;", "", "Lcom/expedia/bookings/stories/Story;", "getStories", "()Law3/s0;", "stories", "", "getAnimationShown", "animationShown", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface StoriesRepo {
    void animationComplete();

    Object fetch(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5625s0<Boolean> getAnimationShown();

    @NotNull
    InterfaceC5625s0<List<Story>> getStories();

    @NotNull
    InterfaceC5604i<EGResult<StoriesCarousel>> getStoriesFlow();
}
