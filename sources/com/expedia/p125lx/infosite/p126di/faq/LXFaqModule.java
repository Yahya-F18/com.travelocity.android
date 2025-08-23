package com.expedia.p125lx.infosite.p126di.faq;

import androidx.view.C4095g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sh1.C68728a;
import sk.ActivityFaqQuery;
import th1.C72571d;
import th1.InterfaceC72570c;
import th1.LXFaqDataModel;
import vh1.C77779b;

/* compiled from: LXFaqModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/faq/LXFaqModule;", "", "Lsh1/a;", "lxFaqMapper", "Lr72/b;", "Lsk/b$c;", "Lth1/a;", "bindLXFaqMapper", "(Lsh1/a;)Lr72/b;", "Lvh1/b;", "lxFaqViewModelFactory", "Landroidx/lifecycle/g1$c;", "bindLXFaqViewModelFactory", "(Lvh1/b;)Landroidx/lifecycle/g1$c;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXFaqModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXFaqModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/faq/LXFaqModule$Companion;", "", "<init>", "()V", "Lth1/c;", "lxFaqRepository", "Lth1/d;", "provideLXFaqUseCase", "(Lth1/c;)Lth1/d;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C72571d provideLXFaqUseCase(@NotNull InterfaceC72570c lxFaqRepository) {
            Intrinsics.checkNotNullParameter(lxFaqRepository, "lxFaqRepository");
            return new C72571d(lxFaqRepository);
        }
    }

    @NotNull
    InterfaceC63813b<ActivityFaqQuery.Data, LXFaqDataModel> bindLXFaqMapper(@NotNull C68728a lxFaqMapper);

    @NotNull
    C4095g1.c bindLXFaqViewModelFactory(@NotNull C77779b lxFaqViewModelFactory);
}
