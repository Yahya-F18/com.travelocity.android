package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.BrandLogoLockup;

/* compiled from: MarkTokenProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lb82/d0;", "Lb82/c0;", "", "Ldw/n$a;", "markTokens", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.d0 */
/* loaded from: classes19.dex */
public final class C6187d0 implements InterfaceC6185c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<BrandLogoLockup.MarkToken> markTokens;

    public C6187d0(@NotNull List<BrandLogoLockup.MarkToken> markTokens) {
        Intrinsics.checkNotNullParameter(markTokens, "markTokens");
        this.markTokens = markTokens;
    }

    @Override // b82.InterfaceC6185c0
    @NotNull
    /* renamed from: a */
    public List<BrandLogoLockup.MarkToken> mo27354a() {
        return this.markTokens;
    }
}
