package cg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultAppVersionProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\u0007\u0010\u0005¨\u0006\r"}, m122960d2 = {"Lcg0/e;", "Lcg0/b;", "", "initialVersion", "<init>", "(Ljava/lang/String;)V", "Ljava/util/concurrent/atomic/AtomicReference;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "value", "getVersion", "()Ljava/lang/String;", "version", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cg0.e */
/* loaded from: classes17.dex */
public final class C8156e implements InterfaceC8153b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<String> value;

    public C8156e(@NotNull String initialVersion) {
        Intrinsics.checkNotNullParameter(initialVersion, "initialVersion");
        this.value = new AtomicReference<>(initialVersion);
    }

    @Override // cg0.InterfaceC8153b
    /* renamed from: a */
    public void mo33466a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value.set(value);
    }

    @Override // cg0.InterfaceC8153b
    @NotNull
    public String getVersion() {
        String str = this.value.get();
        Intrinsics.checkNotNullExpressionValue(str, "value.get()");
        return str;
    }
}
