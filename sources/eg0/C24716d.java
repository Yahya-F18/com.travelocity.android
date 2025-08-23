package eg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vq3.InterfaceC78252b;

/* compiled from: KronosTimeProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Leg0/d;", "Leg0/g;", "Lvq3/b;", "clock", "<init>", "(Lvq3/b;)V", "", "b", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvq3/b;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: eg0.d */
/* loaded from: classes17.dex */
public final class C24716d implements InterfaceC24719g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC78252b clock;

    public C24716d(@NotNull InterfaceC78252b clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
    }

    @Override // eg0.InterfaceC24719g
    /* renamed from: a */
    public long mo73367a() {
        return this.clock.mo245802c();
    }

    @Override // eg0.InterfaceC24719g
    /* renamed from: b */
    public long mo73368b() {
        return System.currentTimeMillis();
    }
}
