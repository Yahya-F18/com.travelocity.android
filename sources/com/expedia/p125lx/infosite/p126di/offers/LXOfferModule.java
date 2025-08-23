package com.expedia.p125lx.infosite.p126di.offers;

import androidx.view.C4095g1;
import bi1.C6598b;
import bi1.C6599c;
import ci1.C8235k;
import ci1.InterfaceC8234j;
import ci1.LXOfferComponentResult;
import ci1.Offers;
import gi1.C30152b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.AndroidActivityDetailsActivityOffersComponentQuery;
import sk.OfferDetailsLazyQuery;

/* compiled from: LXOfferModule.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/offers/LXOfferModule;", "", "Lbi1/b;", "lxOfferMapper", "Lr72/b;", "Lsk/j$c;", "Lci1/h;", "bindLXOfferMapper", "(Lbi1/b;)Lr72/b;", "Lbi1/c;", "Lsk/k$c;", "Lci1/p;", "bindOfferLazyQueryMapper", "(Lbi1/c;)Lr72/b;", "Lgi1/b;", "factory", "Landroidx/lifecycle/g1$c;", "bindViewModelFactory", "(Lgi1/b;)Landroidx/lifecycle/g1$c;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXOfferModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LXOfferModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/lx/infosite/di/offers/LXOfferModule$Companion;", "", "<init>", "()V", "Lci1/j;", "lxOfferRepository", "Lci1/k;", "providesLXOfferUseCase", "(Lci1/j;)Lci1/k;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final C8235k providesLXOfferUseCase(@NotNull InterfaceC8234j lxOfferRepository) {
            Intrinsics.checkNotNullParameter(lxOfferRepository, "lxOfferRepository");
            return new C8235k(lxOfferRepository);
        }
    }

    @NotNull
    InterfaceC63813b<AndroidActivityDetailsActivityOffersComponentQuery.Data, LXOfferComponentResult> bindLXOfferMapper(@NotNull C6598b lxOfferMapper);

    @NotNull
    InterfaceC63813b<OfferDetailsLazyQuery.Data, Offers> bindOfferLazyQueryMapper(@NotNull C6599c lxOfferMapper);

    @NotNull
    C4095g1.c bindViewModelFactory(@NotNull C30152b factory);
}
