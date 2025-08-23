package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: Transformable.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/gestures/u0;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/gestures/u0$a;", "Landroidx/compose/foundation/gestures/u0$b;", "Landroidx/compose/foundation/gestures/u0$c;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.u0 */
/* loaded from: classes.dex */
public abstract class AbstractC1942u0 {

    /* compiled from: Transformable.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/gestures/u0$a;", "Landroidx/compose/foundation/gestures/u0;", "", "zoomChange", "Ld1/g;", "panChange", "rotationChange", "<init>", "(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "b", "J", "()J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.u0$a */
    public static final class a extends AbstractC1942u0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final float zoomChange;

        /* renamed from: b, reason: from kotlin metadata */
        public final long panChange;

        /* renamed from: c, reason: from kotlin metadata */
        public final float rotationChange;

        public /* synthetic */ a(float f14, long j14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
            this(f14, j14, f15);
        }

        /* renamed from: a, reason: from getter */
        public final long getPanChange() {
            return this.panChange;
        }

        /* renamed from: b, reason: from getter */
        public final float getRotationChange() {
            return this.rotationChange;
        }

        /* renamed from: c, reason: from getter */
        public final float getZoomChange() {
            return this.zoomChange;
        }

        public a(float f14, long j14, float f15) {
            super(null);
            this.zoomChange = f14;
            this.panChange = j14;
            this.rotationChange = f15;
        }
    }

    /* compiled from: Transformable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/foundation/gestures/u0$b;", "Landroidx/compose/foundation/gestures/u0;", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.u0$b */
    public static final class b extends AbstractC1942u0 {

        /* renamed from: a */
        @NotNull
        public static final b f9778a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: Transformable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/foundation/gestures/u0$c;", "Landroidx/compose/foundation/gestures/u0;", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.u0$c */
    public static final class c extends AbstractC1942u0 {

        /* renamed from: a */
        @NotNull
        public static final c f9779a = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC1942u0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC1942u0() {
    }
}
