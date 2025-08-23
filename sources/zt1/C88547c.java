package zt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kt1.C41792c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ObfuscatedInputVisualTransformation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lzt1/c;", "Lzt1/a;", "", "mask", "<init>", "(Ljava/lang/String;)V", "original", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zt1.c */
/* loaded from: classes18.dex */
public final class C88547c extends AbstractC88545a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String mask;

    public C88547c(@NotNull String mask) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        this.mask = mask;
    }

    @Override // zt1.AbstractC88545a
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getMask() {
        return this.mask;
    }

    @Override // zt1.AbstractC88545a
    @NotNull
    /* renamed from: f */
    public String mo278429f(@NotNull String original) {
        Intrinsics.checkNotNullParameter(original, "original");
        return C41792c.m131615g(original, getMask());
    }
}
