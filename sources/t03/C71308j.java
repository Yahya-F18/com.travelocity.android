package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81276c1;
import x03.IdentityClientInfoInput;

/* compiled from: ULClientInfoConfig.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lt03/i;", "Lma/w0;", "Lx03/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/i;)Lma/w0;", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.j */
/* loaded from: classes3.dex */
public final class C71308j {
    @NotNull
    /* renamed from: a */
    public static final AbstractC46506w0<IdentityClientInfoInput> m222992a(@NotNull InterfaceC71307i interfaceC71307i) {
        Intrinsics.checkNotNullParameter(interfaceC71307i, "<this>");
        return AbstractC46506w0.INSTANCE.m146519c(new IdentityClientInfoInput(interfaceC71307i.getApplicationName(), interfaceC71307i.getApplicationVersion(), EnumC81276c1.f335633g, "ANDROID", interfaceC71307i.getDeviceType(), null, 32, null));
    }
}
