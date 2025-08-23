package androidx.compose.p019ui.graphics;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PathEffect.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/graphics/m1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.m1 */
/* loaded from: classes.dex */
public interface InterfaceC3199m1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f18190a;

    /* compiled from: PathEffect.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/graphics/m1$a;", "", "<init>", "()V", "", "intervals", "", "phase", "Landroidx/compose/ui/graphics/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([FF)Landroidx/compose/ui/graphics/m1;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.m1$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f18190a = new Companion();

        /* renamed from: b */
        public static /* synthetic */ InterfaceC3199m1 m13492b(Companion companion, float[] fArr, float f14, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                f14 = 0.0f;
            }
            return companion.m13493a(fArr, f14);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3199m1 m13493a(@NotNull float[] intervals, float phase) {
            return C3201n.m13496a(intervals, phase);
        }
    }
}
