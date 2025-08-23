package n42;

import aw3.InterfaceC5604i;
import c32.AbstractC7476k;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import m42.PriceDropProtectionToggleCard;
import md0.FlightsDetailCriteriaInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: PriceDropProtectionUseCase.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00030\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ln42/b;", "Lc32/k;", "Lmd0/x21;", "Law3/i;", "Luz2/d;", "Lm42/c;", "Ln42/a;", "priceDropProtectionRepository", "<init>", "(Ln42/a;)V", "input", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/x21;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln42/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n42.b */
/* loaded from: classes19.dex */
public final class C53681b extends AbstractC7476k<FlightsDetailCriteriaInput, InterfaceC5604i<? extends AbstractC76863d<? extends PriceDropProtectionToggleCard>>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53680a priceDropProtectionRepository;

    public C53681b(@NotNull InterfaceC53680a priceDropProtectionRepository) {
        Intrinsics.checkNotNullParameter(priceDropProtectionRepository, "priceDropProtectionRepository");
        this.priceDropProtectionRepository = priceDropProtectionRepository;
    }

    /* renamed from: a */
    public Object m168354a(FlightsDetailCriteriaInput flightsDetailCriteriaInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<PriceDropProtectionToggleCard>>> continuation) {
        if (flightsDetailCriteriaInput != null) {
            return this.priceDropProtectionRepository.mo145615a(flightsDetailCriteriaInput, continuation);
        }
        throw new IllegalArgumentException("Price Match Promise input data cannot be null");
    }
}
