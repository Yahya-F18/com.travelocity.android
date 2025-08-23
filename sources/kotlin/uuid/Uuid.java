package kotlin.uuid;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.HexExtensionsKt;
import kotlin.uuid.Uuid;
import org.jetbrains.annotations.NotNull;

/* compiled from: Uuid.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001c2\u00060\u0001j\u0002`\u0002:\u0001\u001dB\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001e"}, m122960d2 = {"Lkotlin/uuid/Uuid;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "mostSignificantBits", "leastSignificantBits", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "J", "getMostSignificantBits", "()J", "getMostSignificantBits$annotations", "()V", "e", "getLeastSignificantBits", "getLeastSignificantBits$annotations", PhoneLaunchActivity.TAG, "Companion", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalUuidApi
/* loaded from: classes11.dex */
public final class Uuid implements Serializable {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final Uuid f164552g = new Uuid(0, 0);

    /* renamed from: h */
    @NotNull
    public static final Comparator<Uuid> f164553h = new Comparator() { // from class: wv3.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Uuid.m130531b((Uuid) obj, (Uuid) obj2);
        }
    };

    /* renamed from: d, reason: from kotlin metadata */
    public final long mostSignificantBits;

    /* renamed from: e, reason: from kotlin metadata */
    public final long leastSignificantBits;

    /* compiled from: Uuid.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lkotlin/uuid/Uuid$Companion;", "", "<init>", "()V", "", "mostSignificantBits", "leastSignificantBits", "Lkotlin/uuid/Uuid;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)Lkotlin/uuid/Uuid;", "", "uuidString", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lkotlin/uuid/Uuid;", "NIL", "Lkotlin/uuid/Uuid;", "b", "()Lkotlin/uuid/Uuid;", "", "SIZE_BITS", "I", "SIZE_BYTES", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Uuid m130533a(long mostSignificantBits, long leastSignificantBits) {
            return (mostSignificantBits == 0 && leastSignificantBits == 0) ? m130534b() : new Uuid(mostSignificantBits, leastSignificantBits);
        }

        @NotNull
        /* renamed from: b */
        public final Uuid m130534b() {
            return Uuid.f164552g;
        }

        @NotNull
        /* renamed from: c */
        public final Uuid m130535c(@NotNull String uuidString) {
            Intrinsics.checkNotNullParameter(uuidString, "uuidString");
            if (uuidString.length() != 36) {
                throw new IllegalArgumentException("Expected a 36-char string in the standard uuid format.");
            }
            long jM130199f = HexExtensionsKt.m130199f(uuidString, 0, 8, null, 4, null);
            C41411b.m130538c(uuidString, 8);
            long jM130199f2 = HexExtensionsKt.m130199f(uuidString, 9, 13, null, 4, null);
            C41411b.m130538c(uuidString, 13);
            long jM130199f3 = HexExtensionsKt.m130199f(uuidString, 14, 18, null, 4, null);
            C41411b.m130538c(uuidString, 18);
            long jM130199f4 = HexExtensionsKt.m130199f(uuidString, 19, 23, null, 4, null);
            C41411b.m130538c(uuidString, 23);
            return m130533a((jM130199f << 32) | (jM130199f2 << 16) | jM130199f3, HexExtensionsKt.m130199f(uuidString, 24, 36, null, 4, null) | (jM130199f4 << 48));
        }

        private Companion() {
        }
    }

    public Uuid(long j14, long j15) {
        this.mostSignificantBits = j14;
        this.leastSignificantBits = j15;
    }

    /* renamed from: b */
    public static final int m130531b(Uuid uuid, Uuid uuid2) {
        long j14 = uuid.mostSignificantBits;
        return j14 != uuid2.mostSignificantBits ? Long.compareUnsigned(ULong.m123039b(j14), ULong.m123039b(uuid2.mostSignificantBits)) : Long.compareUnsigned(ULong.m123039b(uuid.leastSignificantBits), ULong.m123039b(uuid2.leastSignificantBits));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) other;
        return this.mostSignificantBits == uuid.mostSignificantBits && this.leastSignificantBits == uuid.leastSignificantBits;
    }

    public int hashCode() {
        long j14 = this.mostSignificantBits ^ this.leastSignificantBits;
        return ((int) (j14 >> 32)) ^ ((int) j14);
    }

    @NotNull
    public String toString() {
        byte[] bArr = new byte[36];
        C41411b.m130539d(this.leastSignificantBits, bArr, 24, 6);
        bArr[23] = 45;
        C41411b.m130539d(this.leastSignificantBits >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        C41411b.m130539d(this.mostSignificantBits, bArr, 14, 2);
        bArr[13] = 45;
        C41411b.m130539d(this.mostSignificantBits >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        C41411b.m130539d(this.mostSignificantBits >>> 32, bArr, 0, 4);
        return C41405k.m130418w(bArr);
    }
}
