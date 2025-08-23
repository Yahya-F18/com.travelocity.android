package com.expedia.p125lx.infosite.p126di.reviews;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qi1.C62438b;
import qi1.C62439c;
import r72.InterfaceC63813b;
import ri1.C65478d;
import ri1.InterfaceC65477c;
import ri1.LXReviewsHeaderData;
import ri1.LXReviewsListData;
import sk.ActivityReviewSummaryQuery;
import sk.ActivityReviewsCommentQuery;

/* compiled from: LXReviewsModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/reviews/LXReviewsModule;", "", "Lqi1/b;", "lxReviewsSummaryMapper", "Lr72/b;", "Lsk/g$c;", "Lri1/a;", "bindLXReviewsSummaryMapper", "(Lqi1/b;)Lr72/b;", "Lqi1/c;", "lxReviewsListMapper", "Lsk/h$d;", "Lri1/b;", "bindLXReviewsListMapper", "(Lqi1/c;)Lr72/b;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXReviewsModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXReviewsModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/reviews/LXReviewsModule$Companion;", "", "<init>", "()V", "Lri1/c;", "lxReviewsRepository", "Lri1/d;", "providesLXReviewsUseCase", "(Lri1/c;)Lri1/d;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C65478d providesLXReviewsUseCase(@NotNull InterfaceC65477c lxReviewsRepository) {
            Intrinsics.checkNotNullParameter(lxReviewsRepository, "lxReviewsRepository");
            return new C65478d(lxReviewsRepository);
        }
    }

    @NotNull
    InterfaceC63813b<ActivityReviewsCommentQuery.Data, LXReviewsListData> bindLXReviewsListMapper(@NotNull C62439c lxReviewsListMapper);

    @NotNull
    InterfaceC63813b<ActivityReviewSummaryQuery.Data, LXReviewsHeaderData> bindLXReviewsSummaryMapper(@NotNull C62438b lxReviewsSummaryMapper);
}
