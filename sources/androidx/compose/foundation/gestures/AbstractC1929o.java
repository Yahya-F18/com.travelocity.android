package androidx.compose.foundation.gestures;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: Draggable.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Landroidx/compose/foundation/gestures/o$a;", "Landroidx/compose/foundation/gestures/o$b;", "Landroidx/compose/foundation/gestures/o$c;", "Landroidx/compose/foundation/gestures/o$d;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.o */
/* loaded from: classes.dex */
public abstract class AbstractC1929o {

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o$a;", "Landroidx/compose/foundation/gestures/o;", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.o$a */
    public static final class a extends AbstractC1929o {

        /* renamed from: a */
        @NotNull
        public static final a f9468a = new a();

        public a() {
            super(null);
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o$b;", "Landroidx/compose/foundation/gestures/o;", "Ld1/g;", "delta", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.o$b */
    public static final class b extends AbstractC1929o {

        /* renamed from: a, reason: from kotlin metadata */
        public final long delta;

        public /* synthetic */ b(long j14, DefaultConstructorMarker defaultConstructorMarker) {
            this(j14);
        }

        /* renamed from: a, reason: from getter */
        public final long getDelta() {
            return this.delta;
        }

        public b(long j14) {
            super(null);
            this.delta = j14;
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o$c;", "Landroidx/compose/foundation/gestures/o;", "Ld1/g;", "startPoint", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.o$c */
    public static final class c extends AbstractC1929o {

        /* renamed from: a, reason: from kotlin metadata */
        public final long startPoint;

        public /* synthetic */ c(long j14, DefaultConstructorMarker defaultConstructorMarker) {
            this(j14);
        }

        /* renamed from: a, reason: from getter */
        public final long getStartPoint() {
            return this.startPoint;
        }

        public c(long j14) {
            super(null);
            this.startPoint = j14;
        }
    }

    /* compiled from: Draggable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o$d;", "Landroidx/compose/foundation/gestures/o;", "Ll2/y;", "velocity", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.o$d */
    public static final class d extends AbstractC1929o {

        /* renamed from: a, reason: from kotlin metadata */
        public final long velocity;

        public /* synthetic */ d(long j14, DefaultConstructorMarker defaultConstructorMarker) {
            this(j14);
        }

        /* renamed from: a, reason: from getter */
        public final long getVelocity() {
            return this.velocity;
        }

        public d(long j14) {
            super(null);
            this.velocity = j14;
        }
    }

    public /* synthetic */ AbstractC1929o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC1929o() {
    }
}
