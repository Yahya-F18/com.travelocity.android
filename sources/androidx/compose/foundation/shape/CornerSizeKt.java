package androidx.compose.foundation.shape;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: CornerSize.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0019\u0010\t\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\" \u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"Ll2/h;", "size", "Landroidx/compose/foundation/shape/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)Landroidx/compose/foundation/shape/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "percent", "b", "(I)Landroidx/compose/foundation/shape/b;", "Landroidx/compose/foundation/shape/b;", "d", "()Landroidx/compose/foundation/shape/b;", "getZeroCornerSize$annotations", "()V", "ZeroCornerSize", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class CornerSizeKt {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC2326b f11733a = new InterfaceC2326b() { // from class: androidx.compose.foundation.shape.CornerSizeKt$ZeroCornerSize$1
        @Override // androidx.compose.foundation.shape.InterfaceC2326b
        /* renamed from: a */
        public float mo8707a(long shapeSize, @NotNull InterfaceC42755d density) {
            return 0.0f;
        }

        @NotNull
        public String toString() {
            return "ZeroCornerSize";
        }
    };

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2326b m8703a(float f14) {
        return new CornerSize(f14);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC2326b m8704b(int i14) {
        return new CornerSize(i14);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC2326b m8705c(float f14) {
        return new CornerSize(f14, null);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC2326b m8706d() {
        return f11733a;
    }
}
