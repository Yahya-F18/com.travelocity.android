package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ljm1/s;", "Ljm1/f;", "", "moduleName", "Ljm1/t;", "payload", "<init>", "(Ljava/lang/String;Ljm1/t;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", "Ljm1/t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljm1/t;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.s */
/* loaded from: classes18.dex */
public final class C37271s extends AbstractC37224f {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String moduleName;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CheckoutReloadModuleSignalPayload payload;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37271s(@NotNull String moduleName, @NotNull CheckoutReloadModuleSignalPayload payload) {
        super(moduleName, payload, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.moduleName = moduleName;
        this.payload = payload;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Override // jm1.AbstractC37224f, vj0.InterfaceC77834c
    @NotNull
    /* renamed from: c, reason: from getter */
    public CheckoutReloadModuleSignalPayload getPayload() {
        return this.payload;
    }
}
