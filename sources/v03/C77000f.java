package v03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import t03.C71308j;
import t03.InterfaceC71307i;
import x03.IdentityClientInfoInput;

/* compiled from: ClientInfoInputProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lv03/f;", "Lv03/e;", "Lt03/i;", "configuration", "<init>", "(Lt03/i;)V", "Lma/w0;", "Lx03/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/w0;", "Lt03/i;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.f */
/* loaded from: classes3.dex */
public final class C77000f implements InterfaceC76999e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71307i configuration;

    public C77000f(@NotNull InterfaceC71307i configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
    }

    @Override // v03.InterfaceC76999e
    @NotNull
    /* renamed from: a */
    public AbstractC46506w0<IdentityClientInfoInput> mo241379a() {
        return C71308j.m222992a(this.configuration);
    }
}
