package b82;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenericErrorProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lb82/s;", "Lb82/r;", "<init>", "()V", "Law3/s0;", "Lb82/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", "", "isGenericError", "", "b", "(Z)V", "Law3/e0;", "Law3/e0;", "genericErrorStateFlow", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.s */
/* loaded from: classes19.dex */
public final class C6216s implements InterfaceC6214r {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<GenericError> genericErrorStateFlow = C5629u0.m25784a(new GenericError(false, 0, 2, null));

    @Override // b82.InterfaceC6214r
    @NotNull
    /* renamed from: a */
    public InterfaceC5625s0<GenericError> mo27427a() {
        return C5608k.m25678b(this.genericErrorStateFlow);
    }

    @Override // b82.InterfaceC6214r
    /* renamed from: b */
    public void mo27428b(boolean isGenericError) {
        this.genericErrorStateFlow.setValue(new GenericError(isGenericError, this.genericErrorStateFlow.getValue().getRetryCount() + 1));
    }
}
