package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULongArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lrw3/l3;", "Lrw3/l2;", "Lkotlin/ULongArray;", "bufferWithData", "<init>", "([JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "requiredCapacity", "", "b", "(I)V", "Lkotlin/ULong;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "(J)V", PhoneLaunchActivity.TAG, "()[J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[J", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@ExperimentalUnsignedTypes
/* renamed from: rw3.l3 */
/* loaded from: classes11.dex */
public final class C66247l3 extends AbstractC66246l2<ULongArray> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public long[] buffer;

    /* renamed from: b, reason: from kotlin metadata */
    public int position;

    public /* synthetic */ C66247l3(long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr);
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ULongArray mo207563a() {
        return ULongArray.m123047b(m207776f());
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: b */
    public void mo207564b(int requiredCapacity) {
        if (ULongArray.m123054u(this.buffer) < requiredCapacity) {
            long[] jArr = this.buffer;
            long[] jArrCopyOf = Arrays.copyOf(jArr, C41123b.m123969g(requiredCapacity, ULongArray.m123054u(jArr) * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.buffer = ULongArray.m123049k(jArrCopyOf);
        }
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: d, reason: from getter */
    public int getPosition() {
        return this.position;
    }

    /* renamed from: e */
    public final void m207775e(long c14) {
        AbstractC66246l2.m207774c(this, 0, 1, null);
        long[] jArr = this.buffer;
        int position = getPosition();
        this.position = position + 1;
        ULongArray.m123045A(jArr, position, c14);
    }

    @NotNull
    /* renamed from: f */
    public long[] m207776f() {
        long[] jArrCopyOf = Arrays.copyOf(this.buffer, getPosition());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return ULongArray.m123049k(jArrCopyOf);
    }

    public C66247l3(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = ULongArray.m123054u(bufferWithData);
        mo207564b(10);
    }
}
