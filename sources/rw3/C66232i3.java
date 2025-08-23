package rw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.UIntArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimitiveArraysSerializers.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068\u0010@RX\u0090\u000e¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lrw3/i3;", "Lrw3/l2;", "Lkotlin/UIntArray;", "bufferWithData", "<init>", "([ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "requiredCapacity", "", "b", "(I)V", "Lkotlin/UInt;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "()[I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[I", "buffer", "value", "I", "d", "()I", "position", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@ExperimentalUnsignedTypes
/* renamed from: rw3.i3 */
/* loaded from: classes11.dex */
public final class C66232i3 extends AbstractC66246l2<UIntArray> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] buffer;

    /* renamed from: b, reason: from kotlin metadata */
    public int position;

    public /* synthetic */ C66232i3(int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr);
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: a */
    public /* bridge */ /* synthetic */ UIntArray mo207563a() {
        return UIntArray.m123023b(m207735f());
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: b */
    public void mo207564b(int requiredCapacity) {
        if (UIntArray.m123030u(this.buffer) < requiredCapacity) {
            int[] iArr = this.buffer;
            int[] iArrCopyOf = Arrays.copyOf(iArr, C41123b.m123969g(requiredCapacity, UIntArray.m123030u(iArr) * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.buffer = UIntArray.m123025k(iArrCopyOf);
        }
    }

    @Override // rw3.AbstractC66246l2
    /* renamed from: d, reason: from getter */
    public int getPosition() {
        return this.position;
    }

    /* renamed from: e */
    public final void m207734e(int c14) {
        AbstractC66246l2.m207774c(this, 0, 1, null);
        int[] iArr = this.buffer;
        int position = getPosition();
        this.position = position + 1;
        UIntArray.m123021A(iArr, position, c14);
    }

    @NotNull
    /* renamed from: f */
    public int[] m207735f() {
        int[] iArrCopyOf = Arrays.copyOf(this.buffer, getPosition());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return UIntArray.m123025k(iArrCopyOf);
    }

    public C66232i3(int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.buffer = bufferWithData;
        this.position = UIntArray.m123030u(bufferWithData);
        mo207564b(10);
    }
}
