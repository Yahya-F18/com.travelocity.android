package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.UShortArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lrw3/o3;", "Lrw3/l2;", "Lkotlin/UShortArray;", "bufferWithData", "<init>", "([SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "requiredCapacity", "", "b", "(I)V", "Lkotlin/UShort;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "(S)V", PhoneLaunchActivity.TAG, "()[S", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[S", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@ExperimentalUnsignedTypes
/* renamed from: rw3.o3 */
/* loaded from: classes11.dex */
public final class C66262o3 extends AbstractC66246l2<UShortArray> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public short[] buffer;

    /* renamed from: b, reason: from kotlin metadata */
    public int position;

    public /* synthetic */ C66262o3(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: a */
    public /* bridge */ /* synthetic */ UShortArray mo207563a() {
        return UShortArray.m123070b(m207803f());
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: b */
    public void mo207564b(int requiredCapacity) {
        if (UShortArray.m123077u(this.buffer) < requiredCapacity) {
            short[] sArr = this.buffer;
            short[] sArrCopyOf = Arrays.copyOf(sArr, C41123b.m123969g(requiredCapacity, UShortArray.m123077u(sArr) * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.buffer = UShortArray.m123072k(sArrCopyOf);
        }
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: d, reason: from getter */
    public int getPosition() {
        return this.position;
    }

    /* renamed from: e */
    public final void m207802e(short c14) {
        AbstractC66246l2.m207774c(this, 0, 1, null);
        short[] sArr = this.buffer;
        int position = getPosition();
        this.position = position + 1;
        UShortArray.m123068A(sArr, position, c14);
    }

    @NotNull
    /* renamed from: f */
    public short[] m207803f() {
        short[] sArrCopyOf = Arrays.copyOf(this.buffer, getPosition());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return UShortArray.m123072k(sArrCopyOf);
    }

    public C66262o3(short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = UShortArray.m123077u(bufferWithData);
        mo207564b(10);
    }
}
