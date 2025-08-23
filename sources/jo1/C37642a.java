package jo1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io1.InterfaceC35186a;
import jm1.AbstractC37283w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.UpdatePaymentMethodMutationRequestInput;
import ni.UpdatePaymentMethodMutation;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: SubmitPaymentFormUseCase.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n0\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ljo1/a;", "Ljm1/w;", "Lmd0/cz4;", "Lni/d$b;", "Lio1/a;", "repository", "<init>", "(Lio1/a;)V", "input", "Law3/i;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/cz4;)Law3/i;", "Lio1/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo1.a */
/* loaded from: classes18.dex */
public final class C37642a extends AbstractC37283w<UpdatePaymentMethodMutationRequestInput, UpdatePaymentMethodMutation.Data> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35186a repository;

    public C37642a(@NotNull InterfaceC35186a repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<AbstractC76863d<UpdatePaymentMethodMutation.Data>> m112677a(@NotNull UpdatePaymentMethodMutationRequestInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.repository.mo91015b(input);
    }
}
