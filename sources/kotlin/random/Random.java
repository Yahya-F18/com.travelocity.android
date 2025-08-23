package kotlin.random;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Random.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b'\u0018\u0000 \b2\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lkotlin/random/Random;", "", "<init>", "()V", "", "bitCount", "b", "(I)I", "d", "()I", "until", "e", UrlParamsAndKeys.originKey, PhoneLaunchActivity.TAG, "(II)I", "", "g", "()J", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "Default", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class Random {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final Random f160371e = PlatformImplementationsKt.f160184a.mo123685b();

    /* compiled from: Random.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "writeReplace", "()Ljava/lang/Object;", "", "bitCount", "b", "(I)I", "d", "()I", "until", "e", UrlParamsAndKeys.originKey, PhoneLaunchActivity.TAG, "(II)I", "", "g", "()J", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "defaultRandom", "Lkotlin/random/Random;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.random.Random$Default, reason: from kotlin metadata */
    public static final class Companion extends Random implements Serializable {

        /* compiled from: Random.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkotlin/random/Random$Default$a;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "readResolve", "()Ljava/lang/Object;", "", "serialVersionUID", "J", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: kotlin.random.Random$Default$a */
        public static final class C41120a implements Serializable {

            /* renamed from: d */
            @NotNull
            public static final C41120a f160372d = new C41120a();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return Random.INSTANCE;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Object writeReplace() {
            return C41120a.f160372d;
        }

        @Override // kotlin.random.Random
        /* renamed from: b */
        public int mo123905b(int bitCount) {
            return Random.f160371e.mo123905b(bitCount);
        }

        @Override // kotlin.random.Random
        /* renamed from: c */
        public float mo123906c() {
            return Random.f160371e.mo123906c();
        }

        @Override // kotlin.random.Random
        /* renamed from: d */
        public int mo123907d() {
            return Random.f160371e.mo123907d();
        }

        @Override // kotlin.random.Random
        /* renamed from: e */
        public int mo123908e(int until) {
            return Random.f160371e.mo123908e(until);
        }

        @Override // kotlin.random.Random
        /* renamed from: f */
        public int mo123913f(int from, int until) {
            return Random.f160371e.mo123913f(from, until);
        }

        @Override // kotlin.random.Random
        /* renamed from: g */
        public long mo123909g() {
            return Random.f160371e.mo123909g();
        }

        private Companion() {
        }
    }

    /* renamed from: b */
    public abstract int mo123905b(int bitCount);

    /* renamed from: c */
    public float mo123906c() {
        return mo123905b(24) / 1.6777216E7f;
    }

    /* renamed from: d */
    public int mo123907d() {
        return mo123905b(32);
    }

    /* renamed from: e */
    public int mo123908e(int until) {
        return mo123913f(0, until);
    }

    /* renamed from: f */
    public int mo123913f(int from, int until) {
        int iMo123907d;
        int i14;
        int iMo123905b;
        RandomKt.m123915b(from, until);
        int i15 = until - from;
        if (i15 > 0 || i15 == Integer.MIN_VALUE) {
            if (((-i15) & i15) == i15) {
                iMo123905b = mo123905b(RandomKt.m123916c(i15));
            } else {
                do {
                    iMo123907d = mo123907d() >>> 1;
                    i14 = iMo123907d % i15;
                } while ((iMo123907d - i14) + (i15 - 1) < 0);
                iMo123905b = i14;
            }
            return from + iMo123905b;
        }
        while (true) {
            int iMo123907d2 = mo123907d();
            if (from <= iMo123907d2 && iMo123907d2 < until) {
                return iMo123907d2;
            }
        }
    }

    /* renamed from: g */
    public long mo123909g() {
        return (mo123907d() << 32) + mo123907d();
    }
}
