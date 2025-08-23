package com.expedia.p125lx.searchresults.p127di;

import androidx.view.C4095g1;
import dj1.C22119d;
import ej1.C24952a;
import fj1.ActivitySearchResult;
import fj1.C27351k;
import fj1.InterfaceC27350j;
import hj1.C32226q0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.ActivityNewSearchResultsQuery;

/* compiled from: LXSearchResultModule.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/lx/searchresults/di/LXSearchResultModule;", "", "Ldj1/d;", "repositoryImpl", "Lfj1/j;", "bindLXSearchResultRepository", "(Ldj1/d;)Lfj1/j;", "Lej1/a;", "lxOfferMapper", "Lr72/b;", "Lsk/d$g;", "Lfj1/f;", "bindLXSearchResultMapper", "(Lej1/a;)Lr72/b;", "Lhj1/q0;", "factory", "Landroidx/lifecycle/g1$c;", "bindViewModelFactory", "(Lhj1/q0;)Landroidx/lifecycle/g1$c;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LXSearchResultModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXSearchResultModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/searchresults/di/LXSearchResultModule$Companion;", "", "<init>", "()V", "Lfj1/j;", "lxSearchResultRepository", "Lfj1/k;", "providesLXOfferUseCase", "(Lfj1/j;)Lfj1/k;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C27351k providesLXOfferUseCase(@NotNull InterfaceC27350j lxSearchResultRepository) {
            Intrinsics.checkNotNullParameter(lxSearchResultRepository, "lxSearchResultRepository");
            return new C27351k(lxSearchResultRepository);
        }
    }

    @NotNull
    InterfaceC63813b<ActivityNewSearchResultsQuery.Data, ActivitySearchResult> bindLXSearchResultMapper(@NotNull C24952a lxOfferMapper);

    @NotNull
    InterfaceC27350j bindLXSearchResultRepository(@NotNull C22119d repositoryImpl);

    @NotNull
    C4095g1.c bindViewModelFactory(@NotNull C32226q0 factory);
}
