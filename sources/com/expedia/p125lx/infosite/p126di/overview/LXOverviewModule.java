package com.expedia.p125lx.infosite.p126di.overview;

import androidx.view.C4095g1;
import ki1.C40509a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import li1.C44041k;
import li1.InterfaceC44039i;
import li1.LXOverviewDataModel;
import mi1.C52283k;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.ActivityOverviewQuery;

/* compiled from: LXOverviewModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/overview/LXOverviewModule;", "", "Lki1/a;", "lxOverviewMapper", "Lr72/b;", "Lsk/e$e;", "Lli1/f;", "bindLXOverviewMapper", "(Lki1/a;)Lr72/b;", "Lmi1/k;", "factory", "Landroidx/lifecycle/g1$c;", "bindLXPDPOverviewViewModelFactory", "(Lmi1/k;)Landroidx/lifecycle/g1$c;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXOverviewModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXOverviewModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/overview/LXOverviewModule$Companion;", "", "<init>", "()V", "Lli1/i;", "lxOverviewRepository", "Lli1/k;", "providesLXPDPOverviewUseCase", "(Lli1/i;)Lli1/k;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C44041k providesLXPDPOverviewUseCase(@NotNull InterfaceC44039i lxOverviewRepository) {
            Intrinsics.checkNotNullParameter(lxOverviewRepository, "lxOverviewRepository");
            return new C44041k(lxOverviewRepository);
        }
    }

    @NotNull
    InterfaceC63813b<ActivityOverviewQuery.Data, LXOverviewDataModel> bindLXOverviewMapper(@NotNull C40509a lxOverviewMapper);

    @NotNull
    C4095g1.c bindLXPDPOverviewViewModelFactory(@NotNull C52283k factory);
}
