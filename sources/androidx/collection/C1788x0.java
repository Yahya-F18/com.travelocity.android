package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScatterMap.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a%\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0011\u001a\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0015\u0010\u0011\"\u0014\u0010\u0017\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016\"\"\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00190\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001a*\f\b\u0000\u0010\u001d\"\u00020\u001c2\u00020\u001c*\f\b\u0000\u0010\u001e\"\u00020\u001c2\u00020\u001c*\f\b\u0000\u0010\u001f\"\u00020\u001c2\u00020\u001c¨\u0006 "}, m122960d2 = {"K", "V", "Landroidx/collection/n0;", "d", "()Landroidx/collection/n0;", "", Key.METADATA, "", "capacity", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([JI)V", "start", "end", "b", "([JII)I", "e", "(I)I", "n", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "[J", "EmptyGroup", "", "", "Landroidx/collection/n0;", "EmptyScatterMap", "", "Bitmask", "Group", "StaticBitmask", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.x0 */
/* loaded from: classes.dex */
public final class C1788x0 {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final long[] f8623a = {-9187201950435737345L, -1};

    /* renamed from: b */
    @NotNull
    public static final C1768n0 f8624b = new C1768n0(0);

    /* renamed from: a */
    public static final void m6274a(@NotNull long[] metadata, int i14) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        int i15 = (i14 + 7) >> 3;
        for (int i16 = 0; i16 < i15; i16++) {
            long j14 = metadata[i16] & (-9187201950435737472L);
            metadata[i16] = (-72340172838076674L) & ((~j14) + (j14 >>> 7));
        }
        int iM123249c0 = ArraysKt___ArraysKt.m123249c0(metadata);
        int i17 = iM123249c0 - 1;
        metadata[i17] = (metadata[i17] & 72057594037927935L) | (-72057594037927936L);
        metadata[iM123249c0] = metadata[0];
    }

    /* renamed from: b */
    public static final int m6275b(@NotNull long[] metadata, int i14, int i15) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        while (i14 < i15) {
            if (((metadata[i14 >> 3] >> ((i14 & 7) << 3)) & 255) == 128) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m6276c(int i14) {
        if (i14 == 7) {
            return 6;
        }
        return i14 - (i14 / 8);
    }

    @NotNull
    /* renamed from: d */
    public static final <K, V> C1768n0<K, V> m6277d() {
        return new C1768n0<>(0, 1, null);
    }

    /* renamed from: e */
    public static final int m6278e(int i14) {
        if (i14 == 0) {
            return 6;
        }
        return (i14 * 2) + 1;
    }

    /* renamed from: f */
    public static final int m6279f(int i14) {
        if (i14 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i14);
        }
        return 0;
    }

    /* renamed from: g */
    public static final int m6280g(int i14) {
        if (i14 == 7) {
            return 8;
        }
        return i14 + ((i14 - 1) / 7);
    }
}
