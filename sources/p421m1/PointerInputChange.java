package p421m1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: PointerEvent.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014Bw\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJz\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0086\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b+\u0010*R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b5\u0010*R\u001d\u0010\r\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b8\u00100R\u001d\u0010\u0011\u001a\u00020\u00108\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b/\u00109\u001a\u0004\b:\u0010;R\u001d\u0010\u0012\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b<\u0010*R$\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b7\u0010=\u0012\u0004\b>\u0010\u001cR(\u0010\u0018\u001a\u00020\u00068\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b8\u0010(\u001a\u0004\b6\u0010*\"\u0004\b@\u0010AR*\u0010H\u001a\u00020B2\u0006\u0010C\u001a\u00020B8\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010D\u0012\u0004\bG\u0010\u001c\u001a\u0004\bE\u0010FR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158GX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010\u001c\u001a\u0004\b1\u0010IR\u0017\u0010M\u001a\u00020\b8F¢\u0006\f\u0012\u0004\bL\u0010\u001c\u001a\u0004\bK\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, m122960d2 = {"Lm1/x;", "", "Lm1/w;", "id", "", "uptimeMillis", "Ld1/g;", "position", "", "pressed", "", "pressure", "previousUptimeMillis", "previousPosition", "previousPressed", "isInitiallyConsumed", "Lm1/i0;", "type", "scrollDelta", "<init>", "(JJJZFJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Lm1/e;", "historical", "originalEventPosition", "(JJJZFJJZZILjava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "currentTime", "currentPosition", "currentPressed", "previousTime", "b", "(JJJZJJZILjava/util/List;J)Lm1/x;", "d", "(JJJZFJJZILjava/util/List;J)Lm1/x;", "", "toString", "()Ljava/lang/String;", "J", PhoneLaunchActivity.TAG, "()J", "o", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Z", "i", "()Z", "e", "F", "j", "()F", "getPreviousUptimeMillis", "g", "k", "l", "I", "n", "()I", "m", "Ljava/util/List;", "get_historical$annotations", "_historical", "setOriginalEventPosition-k-4lQ0M$ui_release", "(J)V", "Lm1/d;", "<set-?>", "Lm1/d;", "getConsumed", "()Lm1/d;", "getConsumed$annotations", "consumed", "()Ljava/util/List;", "getHistorical$annotations", "p", "isConsumed$annotations", "isConsumed", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.x, reason: from toString */
/* loaded from: classes.dex */
public final class PointerInputChange {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long uptimeMillis;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long position;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean pressed;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float pressure;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long previousUptimeMillis;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final long previousPosition;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean previousPressed;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int type;

    /* renamed from: j, reason: from kotlin metadata */
    public final long scrollDelta;

    /* renamed from: k, reason: from kotlin metadata */
    public List<HistoricalChange> _historical;

    /* renamed from: l, reason: from kotlin metadata */
    public long originalEventPosition;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public C45850d consumed;

    public /* synthetic */ PointerInputChange(long j14, long j15, long j16, boolean z14, float f14, long j17, long j18, boolean z15, boolean z16, int i14, long j19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, z14, f14, j17, j18, z15, z16, i14, j19);
    }

    /* renamed from: c */
    public static /* synthetic */ PointerInputChange m144569c(PointerInputChange pointerInputChange, long j14, long j15, long j16, boolean z14, long j17, long j18, boolean z15, int i14, List list, long j19, int i15, Object obj) {
        long j24;
        long j25 = (i15 & 1) != 0 ? pointerInputChange.id : j14;
        long j26 = (i15 & 2) != 0 ? pointerInputChange.uptimeMillis : j15;
        long j27 = (i15 & 4) != 0 ? pointerInputChange.position : j16;
        boolean z16 = (i15 & 8) != 0 ? pointerInputChange.pressed : z14;
        long j28 = (i15 & 16) != 0 ? pointerInputChange.previousUptimeMillis : j17;
        long j29 = (i15 & 32) != 0 ? pointerInputChange.previousPosition : j18;
        boolean z17 = (i15 & 64) != 0 ? pointerInputChange.previousPressed : z15;
        int i16 = (i15 & 128) != 0 ? pointerInputChange.type : i14;
        if ((i15 & 512) != 0) {
            j24 = pointerInputChange.scrollDelta;
            j25 = j25;
        } else {
            j24 = j19;
        }
        return pointerInputChange.m144571b(j25, j26, j27, z16, j28, j29, z17, i16, list, j24);
    }

    /* renamed from: a */
    public final void m144570a() {
        this.consumed.m144401c(true);
        this.consumed.m144402d(true);
    }

    @NotNull
    /* renamed from: b */
    public final PointerInputChange m144571b(long id4, long currentTime, long currentPosition, boolean currentPressed, long previousTime, long previousPosition, boolean previousPressed, int type, @NotNull List<HistoricalChange> historical, long scrollDelta) {
        return m144572d(id4, currentTime, currentPosition, currentPressed, this.pressure, previousTime, previousPosition, previousPressed, type, historical, scrollDelta);
    }

    @NotNull
    /* renamed from: d */
    public final PointerInputChange m144572d(long id4, long currentTime, long currentPosition, boolean currentPressed, float pressure, long previousTime, long previousPosition, boolean previousPressed, int type, @NotNull List<HistoricalChange> historical, long scrollDelta) {
        PointerInputChange pointerInputChange = new PointerInputChange(id4, currentTime, currentPosition, currentPressed, pressure, previousTime, previousPosition, previousPressed, false, type, historical, scrollDelta, this.originalEventPosition, null);
        pointerInputChange.consumed = this.consumed;
        return pointerInputChange;
    }

    @NotNull
    /* renamed from: e */
    public final List<HistoricalChange> m144573e() {
        List<HistoricalChange> list = this._historical;
        return list == null ? C41063f.m123527n() : list;
    }

    /* renamed from: f, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: g, reason: from getter */
    public final long getOriginalEventPosition() {
        return this.originalEventPosition;
    }

    /* renamed from: h, reason: from getter */
    public final long getPosition() {
        return this.position;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getPressed() {
        return this.pressed;
    }

    /* renamed from: j, reason: from getter */
    public final float getPressure() {
        return this.pressure;
    }

    /* renamed from: k, reason: from getter */
    public final long getPreviousPosition() {
        return this.previousPosition;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getPreviousPressed() {
        return this.previousPressed;
    }

    /* renamed from: m, reason: from getter */
    public final long getScrollDelta() {
        return this.scrollDelta;
    }

    /* renamed from: n, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: o, reason: from getter */
    public final long getUptimeMillis() {
        return this.uptimeMillis;
    }

    /* renamed from: p */
    public final boolean m144584p() {
        return this.consumed.getDownChange() || this.consumed.getPositionChange();
    }

    @NotNull
    public String toString() {
        return "PointerInputChange(id=" + ((Object) C45882w.m144567f(this.id)) + ", uptimeMillis=" + this.uptimeMillis + ", position=" + ((Object) C21061g.m61903t(this.position)) + ", pressed=" + this.pressed + ", pressure=" + this.pressure + ", previousUptimeMillis=" + this.previousUptimeMillis + ", previousPosition=" + ((Object) C21061g.m61903t(this.previousPosition)) + ", previousPressed=" + this.previousPressed + ", isConsumed=" + m144584p() + ", type=" + ((Object) C45861i0.m144449i(this.type)) + ", historical=" + m144573e() + ",scrollDelta=" + ((Object) C21061g.m61903t(this.scrollDelta)) + ')';
    }

    public /* synthetic */ PointerInputChange(long j14, long j15, long j16, boolean z14, float f14, long j17, long j18, boolean z15, boolean z16, int i14, List list, long j19, long j24, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, z14, f14, j17, j18, z15, z16, i14, (List<HistoricalChange>) list, j19, j24);
    }

    public PointerInputChange(long j14, long j15, long j16, boolean z14, float f14, long j17, long j18, boolean z15, boolean z16, int i14, long j19) {
        this.id = j14;
        this.uptimeMillis = j15;
        this.position = j16;
        this.pressed = z14;
        this.pressure = f14;
        this.previousUptimeMillis = j17;
        this.previousPosition = j18;
        this.previousPressed = z15;
        this.type = i14;
        this.scrollDelta = j19;
        this.originalEventPosition = C21061g.INSTANCE.m61908c();
        this.consumed = new C45850d(z16, z16);
    }

    public /* synthetic */ PointerInputChange(long j14, long j15, long j16, boolean z14, float f14, long j17, long j18, boolean z15, boolean z16, int i14, long j19, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, z14, f14, j17, j18, z15, z16, (i15 & 512) != 0 ? C45861i0.INSTANCE.m144453d() : i14, (i15 & 1024) != 0 ? C21061g.INSTANCE.m61908c() : j19, null);
    }

    public PointerInputChange(long j14, long j15, long j16, boolean z14, float f14, long j17, long j18, boolean z15, boolean z16, int i14, List<HistoricalChange> list, long j19, long j24) {
        this(j14, j15, j16, z14, f14, j17, j18, z15, z16, i14, j19, null);
        this._historical = list;
        this.originalEventPosition = j24;
    }
}
