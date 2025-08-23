package a03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import uz2.InterfaceC76873n;
import vz2.AbstractC78634e;

/* compiled from: SharedUIViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"La03/p;", "La03/o;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "Lma/y0$a;", "D", "Lvz2/e;", "batching", "", "allowPartialSuccess", "enableAutoPersistedQueries", "La03/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvz2/e;ZZ)La03/n;", "Luz2/n;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a03.p */
/* loaded from: classes2.dex */
public final class C0089p implements InterfaceC0088o {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    public C0089p(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
    }

    @Override // a03.InterfaceC0088o
    @NotNull
    /* renamed from: a */
    public <D extends InterfaceC46510y0.a> InterfaceC0087n<D> mo245a(@NotNull AbstractC78634e batching, boolean allowPartialSuccess, boolean enableAutoPersistedQueries) {
        Intrinsics.checkNotNullParameter(batching, "batching");
        return new C0091r(this.sharedUIRepo, batching, allowPartialSuccess, enableAutoPersistedQueries);
    }
}
