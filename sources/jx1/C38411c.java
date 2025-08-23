package jx1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gx1.InterfaceC31003a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealsSearchFormUseCase.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n0\t2\u0006\u0010\b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ljx1/c;", "", "Lyw1/d;", "Ljx1/b;", "Lgx1/a;", "repository", "<init>", "(Lgx1/a;)V", "input", "Law3/i;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyw1/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgx1/a;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jx1.c */
/* loaded from: classes18.dex */
public final class C38411c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC31003a repository;

    public C38411c(@NotNull InterfaceC31003a repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* renamed from: a */
    public Object m114912a(@NotNull DealDiscoveryResultInput dealDiscoveryResultInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<DealsSearchFormData>>> continuation) {
        return this.repository.mo92423a(dealDiscoveryResultInput, continuation);
    }
}
