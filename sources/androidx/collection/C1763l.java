package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntIntPair.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000f\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006\u001a"}, m122960d2 = {"Landroidx/collection/l;", "", "", "first", "second", "b", "(II)J", "", "packedValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)J", "", "h", "(J)Ljava/lang/String;", "g", "(J)I", "other", "", "d", "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getPackedValue$annotations", "()V", "e", PhoneLaunchActivity.TAG, "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.collection.l */
/* loaded from: classes.dex */
public final class C1763l {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    public final long packedValue;

    public /* synthetic */ C1763l(long j14) {
        this.packedValue = j14;
    }

    /* renamed from: a */
    public static final /* synthetic */ C1763l m6135a(long j14) {
        return new C1763l(j14);
    }

    /* renamed from: b */
    public static long m6136b(int i14, int i15) {
        return m6137c((i15 & 4294967295L) | (i14 << 32));
    }

    /* renamed from: d */
    public static boolean m6138d(long j14, Object obj) {
        return (obj instanceof C1763l) && j14 == ((C1763l) obj).getPackedValue();
    }

    /* renamed from: e */
    public static final int m6139e(long j14) {
        return (int) (j14 >> 32);
    }

    /* renamed from: f */
    public static final int m6140f(long j14) {
        return (int) (j14 & 4294967295L);
    }

    /* renamed from: g */
    public static int m6141g(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: h */
    public static String m6142h(long j14) {
        return '(' + m6139e(j14) + ", " + m6140f(j14) + ')';
    }

    public boolean equals(Object obj) {
        return m6138d(this.packedValue, obj);
    }

    public int hashCode() {
        return m6141g(this.packedValue);
    }

    /* renamed from: i, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    @NotNull
    public String toString() {
        return m6142h(this.packedValue);
    }

    /* renamed from: c */
    public static long m6137c(long j14) {
        return j14;
    }
}
