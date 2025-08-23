package com.expedia.p125lx.infosite.p126di.staticDetails;

import androidx.view.C4095g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.StaticDetailsQuery;
import xi1.C83020b;
import yi1.C85503l;
import yi1.InterfaceC85502k;
import yi1.LXStaticSection;
import zi1.C87473u;

/* compiled from: LXStaticDetailsModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/staticDetails/LXStaticDetailsModule;", "", "Lxi1/b;", "lxStaticDetailsDataMapper", "Lr72/b;", "Lsk/l$c;", "Lyi1/m;", "bindLXStaticDetailsDataMapper", "(Lxi1/b;)Lr72/b;", "Lzi1/u;", "staticDetailsVMFactory", "Landroidx/lifecycle/g1$c;", "bindLXPDPStaticDetailsVMFactory", "(Lzi1/u;)Landroidx/lifecycle/g1$c;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXStaticDetailsModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXStaticDetailsModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/staticDetails/LXStaticDetailsModule$Companion;", "", "<init>", "()V", "Lyi1/k;", "lxStaticDetailsRepository", "Lyi1/l;", "providesLXStaticDetailsUseCase", "(Lyi1/k;)Lyi1/l;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C85503l providesLXStaticDetailsUseCase(@NotNull InterfaceC85502k lxStaticDetailsRepository) {
            Intrinsics.checkNotNullParameter(lxStaticDetailsRepository, "lxStaticDetailsRepository");
            return new C85503l(lxStaticDetailsRepository);
        }
    }

    @NotNull
    C4095g1.c bindLXPDPStaticDetailsVMFactory(@NotNull C87473u staticDetailsVMFactory);

    @NotNull
    InterfaceC63813b<StaticDetailsQuery.Data, LXStaticSection> bindLXStaticDetailsDataMapper(@NotNull C83020b lxStaticDetailsDataMapper);
}
