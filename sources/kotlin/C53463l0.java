package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Stack.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\rR\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\n¨\u0006\u001e"}, m122960d2 = {"Ln0/l0;", "", "<init>", "()V", "", "value", "", "j", "(I)V", "i", "()I", "default", "h", "(I)I", "e", "g", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "[I", "slots", "b", "I", "tos", "size", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.l0 */
/* loaded from: classes.dex */
public final class C53463l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] slots = new int[10];

    /* renamed from: b, reason: from kotlin metadata */
    public int tos;

    /* renamed from: a */
    public final void m167477a() {
        this.tos = 0;
    }

    /* renamed from: b, reason: from getter */
    public final int getTos() {
        return this.tos;
    }

    /* renamed from: c */
    public final int m167479c(int value) {
        int i14 = this.tos;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.slots[i15] == value) {
                return i15;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public final boolean m167480d() {
        return this.tos == 0;
    }

    /* renamed from: e */
    public final int m167481e() {
        return this.slots[this.tos - 1];
    }

    /* renamed from: f */
    public final int m167482f(int index) {
        return this.slots[index];
    }

    /* renamed from: g */
    public final int m167483g() {
        return this.slots[this.tos - 2];
    }

    /* renamed from: h */
    public final int m167484h(int i14) {
        return this.tos > 0 ? m167481e() : i14;
    }

    /* renamed from: i */
    public final int m167485i() {
        int[] iArr = this.slots;
        int i14 = this.tos - 1;
        this.tos = i14;
        return iArr[i14];
    }

    /* renamed from: j */
    public final void m167486j(int value) {
        int i14 = this.tos;
        int[] iArr = this.slots;
        if (i14 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.slots = iArrCopyOf;
        }
        int[] iArr2 = this.slots;
        int i15 = this.tos;
        this.tos = i15 + 1;
        iArr2[i15] = value;
    }
}
