package p421m1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: InternalPointerInput.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0080\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u001d\u0010\b\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\u000e\u001a\u00020\r8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b0\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b \u0010+R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u001d\u0010\u0013\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b1\u0010#R\u001d\u0010\u0014\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b)\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Lm1/a0;", "", "Lm1/w;", "id", "", "uptime", "Ld1/g;", "positionOnScreen", "position", "", "down", "", "pressure", "Lm1/i0;", "type", "activeHover", "", "Lm1/e;", "historical", "scrollDelta", "originalEventPosition", "<init>", "(JJJJZFIZLjava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "d", "()J", "b", "k", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", PhoneLaunchActivity.TAG, "e", "Z", "()Z", "F", "h", "()F", "I", "j", "i", "Ljava/util/List;", "()Ljava/util/List;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.a0, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class PointerInputEventData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long uptime;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long positionOnScreen;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long position;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean down;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float pressure;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int type;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean activeHover;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<HistoricalChange> historical;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final long scrollDelta;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final long originalEventPosition;

    public /* synthetic */ PointerInputEventData(long j14, long j15, long j16, long j17, boolean z14, float f14, int i14, boolean z15, List list, long j18, long j19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, z14, f14, i14, z15, list, j18, j19);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getActiveHover() {
        return this.activeHover;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getDown() {
        return this.down;
    }

    @NotNull
    /* renamed from: c */
    public final List<HistoricalChange> m144376c() {
        return this.historical;
    }

    /* renamed from: d, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: e, reason: from getter */
    public final long getOriginalEventPosition() {
        return this.originalEventPosition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointerInputEventData)) {
            return false;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) other;
        return C45882w.m144565d(this.id, pointerInputEventData.id) && this.uptime == pointerInputEventData.uptime && C21061g.m61893j(this.positionOnScreen, pointerInputEventData.positionOnScreen) && C21061g.m61893j(this.position, pointerInputEventData.position) && this.down == pointerInputEventData.down && Float.compare(this.pressure, pointerInputEventData.pressure) == 0 && C45861i0.m144447g(this.type, pointerInputEventData.type) && this.activeHover == pointerInputEventData.activeHover && Intrinsics.m123810e(this.historical, pointerInputEventData.historical) && C21061g.m61893j(this.scrollDelta, pointerInputEventData.scrollDelta) && C21061g.m61893j(this.originalEventPosition, pointerInputEventData.originalEventPosition);
    }

    /* renamed from: f, reason: from getter */
    public final long getPosition() {
        return this.position;
    }

    /* renamed from: g, reason: from getter */
    public final long getPositionOnScreen() {
        return this.positionOnScreen;
    }

    /* renamed from: h, reason: from getter */
    public final float getPressure() {
        return this.pressure;
    }

    public int hashCode() {
        return (((((((((((((((((((C45882w.m144566e(this.id) * 31) + Long.hashCode(this.uptime)) * 31) + C21061g.m61898o(this.positionOnScreen)) * 31) + C21061g.m61898o(this.position)) * 31) + Boolean.hashCode(this.down)) * 31) + Float.hashCode(this.pressure)) * 31) + C45861i0.m144448h(this.type)) * 31) + Boolean.hashCode(this.activeHover)) * 31) + this.historical.hashCode()) * 31) + C21061g.m61898o(this.scrollDelta)) * 31) + C21061g.m61898o(this.originalEventPosition);
    }

    /* renamed from: i, reason: from getter */
    public final long getScrollDelta() {
        return this.scrollDelta;
    }

    /* renamed from: j, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: k, reason: from getter */
    public final long getUptime() {
        return this.uptime;
    }

    @NotNull
    public String toString() {
        return "PointerInputEventData(id=" + ((Object) C45882w.m144567f(this.id)) + ", uptime=" + this.uptime + ", positionOnScreen=" + ((Object) C21061g.m61903t(this.positionOnScreen)) + ", position=" + ((Object) C21061g.m61903t(this.position)) + ", down=" + this.down + ", pressure=" + this.pressure + ", type=" + ((Object) C45861i0.m144449i(this.type)) + ", activeHover=" + this.activeHover + ", historical=" + this.historical + ", scrollDelta=" + ((Object) C21061g.m61903t(this.scrollDelta)) + ", originalEventPosition=" + ((Object) C21061g.m61903t(this.originalEventPosition)) + ')';
    }

    public PointerInputEventData(long j14, long j15, long j16, long j17, boolean z14, float f14, int i14, boolean z15, List<HistoricalChange> list, long j18, long j19) {
        this.id = j14;
        this.uptime = j15;
        this.positionOnScreen = j16;
        this.position = j17;
        this.down = z14;
        this.pressure = f14;
        this.type = i14;
        this.activeHover = z15;
        this.historical = list;
        this.scrollDelta = j18;
        this.originalEventPosition = j19;
    }
}
