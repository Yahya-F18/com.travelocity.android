package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BringIntoViewSpec.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h;", "", "", "offset", "size", "containerSize", "b", "(FFF)F", "Lv/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv/i;", "scrollAnimationSpec", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.h */
/* loaded from: classes.dex */
public interface InterfaceC1915h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f9321a;

    /* compiled from: BringIntoViewSpec.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h$a;", "", "<init>", "()V", "", "offset", "size", "containerSize", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFF)F", "Lv/i;", "b", "Lv/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv/i;", "DefaultScrollAnimationSpec", "Landroidx/compose/foundation/gestures/h;", "Landroidx/compose/foundation/gestures/h;", "()Landroidx/compose/foundation/gestures/h;", "DefaultBringIntoViewSpec", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.h$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f9321a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC76910i<Float> DefaultScrollAnimationSpec = C76914j.m240972l(0.0f, 0.0f, null, 7, null);

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC1915h DefaultBringIntoViewSpec = new C89074a();

        /* compiled from: BringIntoViewSpec.kt */
        @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"androidx/compose/foundation/gestures/h$a$a", "Landroidx/compose/foundation/gestures/h;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.gestures.h$a$a, reason: collision with other inner class name */
        public static final class C89074a implements InterfaceC1915h {
        }

        /* renamed from: a */
        public final float m6885a(float offset, float size, float containerSize) {
            float f14 = size + offset;
            if (offset >= 0.0f && f14 <= containerSize) {
                return 0.0f;
            }
            if (offset < 0.0f && f14 > containerSize) {
                return 0.0f;
            }
            float f15 = f14 - containerSize;
            return Math.abs(offset) < Math.abs(f15) ? offset : f15;
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC1915h m6886b() {
            return DefaultBringIntoViewSpec;
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC76910i<Float> m6887c() {
            return DefaultScrollAnimationSpec;
        }
    }

    @NotNull
    /* renamed from: a */
    default InterfaceC76910i<Float> mo6883a() {
        return INSTANCE.m6887c();
    }

    /* renamed from: b */
    default float mo6884b(float offset, float size, float containerSize) {
        return INSTANCE.m6885a(offset, size, containerSize);
    }
}
