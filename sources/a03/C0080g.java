package a03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46494q0;
import org.jetbrains.annotations.NotNull;
import uz2.InterfaceC76873n;

/* compiled from: SharedUIViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"La03/g;", "La03/f;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "La03/e;", "Lma/q0$a;", "create", "()La03/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/n;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a03.g */
/* loaded from: classes2.dex */
public final class C0080g implements InterfaceC0079f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    public C0080g(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
    }

    @Override // a03.InterfaceC0079f
    @NotNull
    public InterfaceC0078e<? extends InterfaceC46494q0.a> create() {
        return new C0082i(this.sharedUIRepo);
    }
}
