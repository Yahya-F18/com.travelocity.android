package dx1;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealDiscoveryListingUiModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ldx1/b0;", "", "<init>", "()V", "Lma/w0;", "Lmd0/ge3;", "filterCriteria", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;)V", "d", "Lyw1/d;", "newInput", PhoneLaunchActivity.TAG, "(Lyw1/d;)V", "e", "b", "()Lyw1/d;", "Lyw1/d;", "defaultResultInput", "Law3/s0;", "Ldx1/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Law3/s0;", "uiState", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dx1.b0 */
/* loaded from: classes18.dex */
public abstract class AbstractC23617b0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public DealDiscoveryResultInput defaultResultInput = new DealDiscoveryResultInput(null, null, null, null, 15, null);

    /* renamed from: a */
    public abstract void mo69441a(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> filterCriteria);

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DealDiscoveryResultInput getDefaultResultInput() {
        return this.defaultResultInput;
    }

    @NotNull
    /* renamed from: c */
    public abstract InterfaceC5625s0<AbstractC23619c0> mo69442c();

    /* renamed from: d */
    public abstract void mo69443d();

    /* renamed from: e */
    public final void m69451e(@NotNull DealDiscoveryResultInput newInput) {
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        this.defaultResultInput = DealDiscoveryResultInput.m270723b(this.defaultResultInput, newInput.m270726d(), null, newInput.m270728f(), null, 10, null);
    }

    /* renamed from: f */
    public final void m69452f(@NotNull DealDiscoveryResultInput newInput) {
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        this.defaultResultInput = newInput;
    }
}
