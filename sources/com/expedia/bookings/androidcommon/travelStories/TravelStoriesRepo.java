package com.expedia.bookings.androidcommon.travelStories;

import aw3.InterfaceC5604i;
import java.util.List;
import kotlin.Metadata;
import kotlin.TravelStoryFullScreenVideoData;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p353jl.TravelStoryCarouselQuery;
import uz2.AbstractC76863d;

/* compiled from: TravelStoriesRepo.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelStories/TravelStoriesRepo;", "", "Law3/i;", "Ljl/f$d;", "getTravelStoryCarouselData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "videoId", "Luz2/d;", "", "Lv12/o0;", "getTravelStoryFullScreenData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TravelStoriesRepo {
    Object getTravelStoryCarouselData(@NotNull Continuation<? super InterfaceC5604i<TravelStoryCarouselQuery.Data>> continuation);

    Object getTravelStoryFullScreenData(@NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends List<TravelStoryFullScreenVideoData>>>> continuation);
}
