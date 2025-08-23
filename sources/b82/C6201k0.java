package b82;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PartialErrorProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lb82/k0;", "Lb82/j0;", "<init>", "()V", "Law3/s0;", "Lb82/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", "newState", "", "b", "(Lb82/i0;)V", "Law3/e0;", "Law3/e0;", "partialErrorStateFlow", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.k0 */
/* loaded from: classes19.dex */
public final class C6201k0 implements InterfaceC6199j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PartialError> partialErrorStateFlow = C5629u0.m25784a(new PartialError(null, false, 2, null));

    @Override // b82.InterfaceC6199j0
    @NotNull
    /* renamed from: a */
    public InterfaceC5625s0<PartialError> mo27383a() {
        return C5608k.m25678b(this.partialErrorStateFlow);
    }

    @Override // b82.InterfaceC6199j0
    /* renamed from: b */
    public void mo27384b(@NotNull PartialError newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        InterfaceC5597e0<PartialError> interfaceC5597e0 = this.partialErrorStateFlow;
        interfaceC5597e0.setValue(PartialError.m27379b(interfaceC5597e0.getValue(), newState.getUiBanner(), false, 2, null));
    }
}
