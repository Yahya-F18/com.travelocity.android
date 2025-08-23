package kotlin.random;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformRandom.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lkotlin/random/AbstractPlatformRandom;", "Lkotlin/random/Random;", "<init>", "()V", "", "bitCount", "b", "(I)I", "d", "()I", "until", "e", "", "g", "()J", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "Ljava/util/Random;", "h", "()Ljava/util/Random;", "impl", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class AbstractPlatformRandom extends Random {
    @Override // kotlin.random.Random
    /* renamed from: b */
    public int mo123905b(int bitCount) {
        return RandomKt.m123918e(mo123910h().nextInt(), bitCount);
    }

    @Override // kotlin.random.Random
    /* renamed from: c */
    public float mo123906c() {
        return mo123910h().nextFloat();
    }

    @Override // kotlin.random.Random
    /* renamed from: d */
    public int mo123907d() {
        return mo123910h().nextInt();
    }

    @Override // kotlin.random.Random
    /* renamed from: e */
    public int mo123908e(int until) {
        return mo123910h().nextInt(until);
    }

    @Override // kotlin.random.Random
    /* renamed from: g */
    public long mo123909g() {
        return mo123910h().nextLong();
    }

    @NotNull
    /* renamed from: h */
    public abstract java.util.Random mo123910h();
}
