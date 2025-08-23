package androidx.compose.p019ui.graphics;

import android.graphics.Path;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidPath.android.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/graphics/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/graphics/l1;", "Landroid/graphics/Path;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/Path;)Landroidx/compose/ui/graphics/l1;", "", GrowthMobileProviderImpl.MESSAGE, "", "d", "(Ljava/lang/String;)V", "Landroidx/compose/ui/graphics/l1$b;", "Landroid/graphics/Path$Direction;", "e", "(Landroidx/compose/ui/graphics/l1$b;)Landroid/graphics/Path$Direction;", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.q */
/* loaded from: classes.dex */
public final class C3213q {

    /* compiled from: AndroidPath.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.q$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18214a;

        static {
            int[] iArr = new int[InterfaceC3195l1.b.values().length];
            try {
                iArr[InterfaceC3195l1.b.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC3195l1.b.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18214a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final InterfaceC3195l1 m13537a() {
        return new C3193l(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC3195l1 m13539c(@NotNull Path path) {
        return new C3193l(path);
    }

    /* renamed from: d */
    public static final void m13540d(@NotNull String str) {
        throw new IllegalStateException(str);
    }

    /* renamed from: e */
    public static final Path.Direction m13541e(InterfaceC3195l1.b bVar) {
        int i14 = a.f18214a[bVar.ordinal()];
        if (i14 == 1) {
            return Path.Direction.CCW;
        }
        if (i14 == 2) {
            return Path.Direction.CW;
        }
        throw new NoWhenBranchMatchedException();
    }
}
