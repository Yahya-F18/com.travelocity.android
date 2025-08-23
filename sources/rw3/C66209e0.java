package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: ElementMarker.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\fB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lrw3/e0;", "", "Lpw3/f;", "descriptor", "Lkotlin/Function2;", "", "", "readIfAbsent", "<init>", "(Lpw3/f;Lkotlin/jvm/functions/Function2;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "d", "()I", "elementsCount", "", "e", "(I)[J", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lpw3/f;", "Lkotlin/jvm/functions/Function2;", "", "J", "lowerMarks", "[J", "highMarksArray", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.e0 */
/* loaded from: classes11.dex */
public final class C66209e0 {

    /* renamed from: f */
    @NotNull
    public static final long[] f265710f = new long[0];

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61517f descriptor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC61517f, Integer, Boolean> readIfAbsent;

    /* renamed from: c, reason: from kotlin metadata */
    public long lowerMarks;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final long[] highMarksArray;

    /* JADX WARN: Multi-variable type inference failed */
    public C66209e0(@NotNull InterfaceC61517f descriptor, @NotNull Function2<? super InterfaceC61517f, ? super Integer, Boolean> readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.descriptor = descriptor;
        this.readIfAbsent = readIfAbsent;
        int elementsCount = descriptor.getElementsCount();
        if (elementsCount <= 64) {
            this.lowerMarks = elementsCount != 64 ? (-1) << elementsCount : 0L;
            this.highMarksArray = f265710f;
        } else {
            this.lowerMarks = 0L;
            this.highMarksArray = m207675e(elementsCount);
        }
    }

    /* renamed from: a */
    public final void m207671a(int index) {
        if (index < 64) {
            this.lowerMarks |= 1 << index;
        } else {
            m207672b(index);
        }
    }

    /* renamed from: b */
    public final void m207672b(int index) {
        int i14 = (index >>> 6) - 1;
        long[] jArr = this.highMarksArray;
        jArr[i14] = jArr[i14] | (1 << (index & 63));
    }

    /* renamed from: c */
    public final int m207673c() {
        int length = this.highMarksArray.length;
        int i14 = 0;
        while (i14 < length) {
            int i15 = i14 + 1;
            int i16 = i15 * 64;
            long j14 = this.highMarksArray[i14];
            while (j14 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j14);
                j14 |= 1 << iNumberOfTrailingZeros;
                int i17 = iNumberOfTrailingZeros + i16;
                if (this.readIfAbsent.invoke(this.descriptor, Integer.valueOf(i17)).booleanValue()) {
                    this.highMarksArray[i14] = j14;
                    return i17;
                }
            }
            this.highMarksArray[i14] = j14;
            i14 = i15;
        }
        return -1;
    }

    /* renamed from: d */
    public final int m207674d() {
        int iNumberOfTrailingZeros;
        int elementsCount = this.descriptor.getElementsCount();
        do {
            long j14 = this.lowerMarks;
            if (j14 == -1) {
                if (elementsCount > 64) {
                    return m207673c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j14);
            this.lowerMarks |= 1 << iNumberOfTrailingZeros;
        } while (!this.readIfAbsent.invoke(this.descriptor, Integer.valueOf(iNumberOfTrailingZeros)).booleanValue());
        return iNumberOfTrailingZeros;
    }

    /* renamed from: e */
    public final long[] m207675e(int elementsCount) {
        long[] jArr = new long[(elementsCount - 1) >>> 6];
        if ((elementsCount & 63) != 0) {
            jArr[ArraysKt___ArraysKt.m123249c0(jArr)] = (-1) << elementsCount;
        }
        return jArr;
    }
}
