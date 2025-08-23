package p421m1;

import androidx.collection.C1789y;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointerInputEventProcessor.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lm1/y;", "", "<init>", "()V", "Lm1/z;", "pointerInputEvent", "Lm1/j0;", "positionCalculator", "Lm1/g;", "b", "(Lm1/z;Lm1/j0;)Lm1/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/y;", "Lm1/y$a;", "Landroidx/collection/y;", "previousPointerInputData", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m1.y */
/* loaded from: classes.dex */
public final class C45884y {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1789y<a> previousPointerInputData = new C1789y<>(0, 1, null);

    /* compiled from: PointerInputEventProcessor.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Lm1/y$a;", "", "", "uptime", "Ld1/g;", "positionOnScreen", "", "down", "Lm1/i0;", "type", "<init>", "(JJZILkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "b", "Z", "()Z", "d", "I", "getType-T8wyACA", "()I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m1.y$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final long uptime;

        /* renamed from: b, reason: from kotlin metadata */
        public final long positionOnScreen;

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean down;

        /* renamed from: d, reason: from kotlin metadata */
        public final int type;

        public /* synthetic */ a(long j14, long j15, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(j14, j15, z14, i14);
        }

        /* renamed from: a, reason: from getter */
        public final boolean getDown() {
            return this.down;
        }

        /* renamed from: b, reason: from getter */
        public final long getPositionOnScreen() {
            return this.positionOnScreen;
        }

        /* renamed from: c, reason: from getter */
        public final long getUptime() {
            return this.uptime;
        }

        public a(long j14, long j15, boolean z14, int i14) {
            this.uptime = j14;
            this.positionOnScreen = j15;
            this.down = z14;
            this.type = i14;
        }
    }

    /* renamed from: a */
    public final void m144585a() {
        this.previousPointerInputData.m6281a();
    }

    @NotNull
    /* renamed from: b */
    public final C45856g m144586b(@NotNull C45885z pointerInputEvent, @NotNull InterfaceC45863j0 positionCalculator) {
        long uptime;
        boolean down;
        long jMo14779r;
        C1789y c1789y = new C1789y(pointerInputEvent.m144591b().size());
        List<PointerInputEventData> listM144591b = pointerInputEvent.m144591b();
        int size = listM144591b.size();
        for (int i14 = 0; i14 < size; i14++) {
            PointerInputEventData pointerInputEventData = listM144591b.get(i14);
            a aVarM6284e = this.previousPointerInputData.m6284e(pointerInputEventData.getId());
            if (aVarM6284e == null) {
                down = false;
                uptime = pointerInputEventData.getUptime();
                jMo14779r = pointerInputEventData.getPosition();
            } else {
                uptime = aVarM6284e.getUptime();
                down = aVarM6284e.getDown();
                jMo14779r = positionCalculator.mo14779r(aVarM6284e.getPositionOnScreen());
            }
            c1789y.m6288i(pointerInputEventData.getId(), new PointerInputChange(pointerInputEventData.getId(), pointerInputEventData.getUptime(), pointerInputEventData.getPosition(), pointerInputEventData.getDown(), pointerInputEventData.getPressure(), uptime, jMo14779r, down, false, pointerInputEventData.getType(), pointerInputEventData.m144376c(), pointerInputEventData.getScrollDelta(), pointerInputEventData.getOriginalEventPosition(), null));
            if (pointerInputEventData.getDown()) {
                this.previousPointerInputData.m6288i(pointerInputEventData.getId(), new a(pointerInputEventData.getUptime(), pointerInputEventData.getPositionOnScreen(), pointerInputEventData.getDown(), pointerInputEventData.getType(), null));
            } else {
                this.previousPointerInputData.m6289j(pointerInputEventData.getId());
            }
        }
        return new C45856g(c1789y, pointerInputEvent);
    }
}
