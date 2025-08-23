package com.expedia.p125lx.infosite.p126di.carousel;

import androidx.view.C4095g1;
import ih1.C34617a;
import jh1.C36644k;
import jh1.InterfaceC36642i;
import jh1.LXCarouselDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oh1.C57500h;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.ActivityRecommendationCarousalQuery;

/* compiled from: LXCarouselModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/carousel/LXCarouselModule;", "", "Lih1/a;", "lxPdpCarouselDataMapper", "Lr72/b;", "Lsk/f$c;", "Ljh1/g;", "bindLXCarouselDataMapper", "(Lih1/a;)Lr72/b;", "Loh1/h;", "lxCarouselViewModelFactory", "Landroidx/lifecycle/g1$c;", "bindViewModelFactory", "(Loh1/h;)Landroidx/lifecycle/g1$c;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXCarouselModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXCarouselModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/carousel/LXCarouselModule$Companion;", "", "<init>", "()V", "Ljh1/i;", "lxCarouselRepository", "Ljh1/k;", "provideLXCarouselUseCase", "(Ljh1/i;)Ljh1/k;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C36644k provideLXCarouselUseCase(@NotNull InterfaceC36642i lxCarouselRepository) {
            Intrinsics.checkNotNullParameter(lxCarouselRepository, "lxCarouselRepository");
            return new C36644k(lxCarouselRepository);
        }
    }

    @NotNull
    InterfaceC63813b<ActivityRecommendationCarousalQuery.Data, LXCarouselDataModel> bindLXCarouselDataMapper(@NotNull C34617a lxPdpCarouselDataMapper);

    @NotNull
    C4095g1.c bindViewModelFactory(@NotNull C57500h lxCarouselViewModelFactory);
}
