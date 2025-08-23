package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FloatFloatPair.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006\u000b"}, m122960d2 = {"Landroidx/collection/g;", "", "", "first", "second", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)J", "", "packedValue", "b", "(J)J", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.collection.g */
/* loaded from: classes.dex */
public final class C1753g {
    /* renamed from: a */
    public static long m6066a(float f14, float f15) {
        return m6067b((Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
    }

    /* renamed from: b */
    public static long m6067b(long j14) {
        return j14;
    }
}
