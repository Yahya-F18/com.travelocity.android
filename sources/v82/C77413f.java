package v82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.security.SecureRandom;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RandomByteGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lv82/f;", "", "<init>", "()V", "", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)[B", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v82.f */
/* loaded from: classes19.dex */
public final class C77413f {
    @NotNull
    /* renamed from: a */
    public final byte[] m242865a(int size) {
        byte[] bArr = new byte[size];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }
}
