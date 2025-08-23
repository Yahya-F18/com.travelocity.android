package u03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonceGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lu03/b;", "", "Lu03/e;", "randomByteGenerator", "Lu03/a;", "byteEncoder", "<init>", "(Lu03/e;Lu03/a;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "Lu03/e;", "b", "Lu03/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: u03.b */
/* loaded from: classes3.dex */
public final class C74626b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C74629e randomByteGenerator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C74625a byteEncoder;

    public C74626b(@NotNull C74629e randomByteGenerator, @NotNull C74625a byteEncoder) {
        Intrinsics.checkNotNullParameter(randomByteGenerator, "randomByteGenerator");
        Intrinsics.checkNotNullParameter(byteEncoder, "byteEncoder");
        this.randomByteGenerator = randomByteGenerator;
        this.byteEncoder = byteEncoder;
    }

    @NotNull
    /* renamed from: a */
    public final String m234734a() {
        return this.byteEncoder.m234733a(this.randomByteGenerator.m234744a(32));
    }
}
