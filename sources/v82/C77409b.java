package v82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonceGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lv82/b;", "", "Lv82/f;", "randomByteGenerator", "Lv82/a;", "byteEncoder", "<init>", "(Lv82/f;Lv82/a;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "Lv82/f;", "b", "Lv82/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v82.b */
/* loaded from: classes19.dex */
public final class C77409b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C77413f randomByteGenerator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C77408a byteEncoder;

    public C77409b(@NotNull C77413f randomByteGenerator, @NotNull C77408a byteEncoder) {
        Intrinsics.checkNotNullParameter(randomByteGenerator, "randomByteGenerator");
        Intrinsics.checkNotNullParameter(byteEncoder, "byteEncoder");
        this.randomByteGenerator = randomByteGenerator;
        this.byteEncoder = byteEncoder;
    }

    @NotNull
    /* renamed from: a */
    public final String m242854a() {
        return this.byteEncoder.m242853a(this.randomByteGenerator.m242865a(32));
    }
}
