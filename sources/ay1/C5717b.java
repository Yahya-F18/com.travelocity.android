package ay1;

import aw3.InterfaceC5604i;
import by1.DealsTrackingToggleActionInput;
import by1.DealsTrackingToggleData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ey1.InterfaceC26105a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import yx1.InterfaceC86332a;

/* compiled from: DealsTrackingToggleDisableUseCase.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n0\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lay1/b;", "Ley1/a;", "Lby1/a;", "Lby1/c;", "Lyx1/a;", "repository", "<init>", "(Lyx1/a;)V", "input", "Law3/i;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lby1/a;)Law3/i;", "Lyx1/a;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ay1.b */
/* loaded from: classes18.dex */
public final class C5717b implements InterfaceC26105a<DealsTrackingToggleActionInput, DealsTrackingToggleData> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC86332a repository;

    public C5717b(@NotNull InterfaceC86332a repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    @Override // ey1.InterfaceC26105a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC5604i<AbstractC76863d<DealsTrackingToggleData>> invoke(@NotNull DealsTrackingToggleActionInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.repository.mo270973d(input);
    }
}
