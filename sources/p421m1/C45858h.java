package p421m1;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;

/* compiled from: MotionEventAdapter.android.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0011J/\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R \u0010(\u001a\u00020#8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010$\u0012\u0004\b'\u0010\u0003\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001d0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0016\u00100\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010/\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00062"}, m122960d2 = {"Lm1/h;", "", "<init>", "()V", "Landroid/view/MotionEvent;", "motionEvent", "Lm1/j0;", "positionCalculator", "Lm1/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/MotionEvent;Lm1/j0;)Lm1/z;", "", "pointerId", "", "e", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/MotionEvent;)V", "h", "", "g", "(Landroid/view/MotionEvent;I)Z", "motionEventPointerId", "Lm1/w;", PhoneLaunchActivity.TAG, "(I)J", "b", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "pressed", "Lm1/a0;", "d", "(Lm1/j0;Landroid/view/MotionEvent;IZ)Lm1/a0;", "", "J", "nextId", "Landroid/util/SparseLongArray;", "Landroid/util/SparseLongArray;", "getMotionEventToComposePointerIdMap$ui_release", "()Landroid/util/SparseLongArray;", "getMotionEventToComposePointerIdMap$ui_release$annotations", "motionEventToComposePointerIdMap", "Landroid/util/SparseBooleanArray;", "Landroid/util/SparseBooleanArray;", "activeHoverIds", "", "Ljava/util/List;", "pointers", "I", "previousToolType", "previousSource", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.h */
/* loaded from: classes.dex */
public final class C45858h {

    /* renamed from: a, reason: from kotlin metadata */
    public long nextId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SparseLongArray motionEventToComposePointerIdMap = new SparseLongArray();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SparseBooleanArray activeHoverIds = new SparseBooleanArray();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<PointerInputEventData> pointers = new ArrayList();

    /* renamed from: e, reason: from kotlin metadata */
    public int previousToolType = -1;

    /* renamed from: f, reason: from kotlin metadata */
    public int previousSource = -1;

    /* renamed from: a */
    public final void m144426a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.motionEventToComposePointerIdMap.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.motionEventToComposePointerIdMap;
                long j14 = this.nextId;
                this.nextId = 1 + j14;
                sparseLongArray.put(pointerId, j14);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.motionEventToComposePointerIdMap.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.motionEventToComposePointerIdMap;
            long j15 = this.nextId;
            this.nextId = 1 + j15;
            sparseLongArray2.put(pointerId2, j15);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.activeHoverIds.put(pointerId2, true);
            }
        }
    }

    /* renamed from: b */
    public final void m144427b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.previousToolType && source == this.previousSource) {
            return;
        }
        this.previousToolType = toolType;
        this.previousSource = source;
        this.activeHoverIds.clear();
        this.motionEventToComposePointerIdMap.clear();
    }

    /* renamed from: c */
    public final C45885z m144428c(@NotNull MotionEvent motionEvent, @NotNull InterfaceC45863j0 positionCalculator) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.motionEventToComposePointerIdMap.clear();
            this.activeHoverIds.clear();
            return null;
        }
        m144427b(motionEvent);
        m144426a(motionEvent);
        boolean z14 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z15 = actionMasked == 8;
        if (z14) {
            this.activeHoverIds.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        this.pointers.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i14 = 0;
        while (i14 < pointerCount) {
            this.pointers.add(m144429d(positionCalculator, motionEvent, i14, (z14 || i14 == actionIndex || (z15 && motionEvent.getButtonState() == 0)) ? false : true));
            i14++;
        }
        m144433h(motionEvent);
        return new C45885z(motionEvent.getEventTime(), this.pointers, motionEvent);
    }

    /* renamed from: d */
    public final PointerInputEventData m144429d(InterfaceC45863j0 positionCalculator, MotionEvent motionEvent, int index, boolean pressed) {
        long jM144440a;
        long jMo14779r;
        long jM144431f = m144431f(motionEvent.getPointerId(index));
        float pressure = motionEvent.getPressure(index);
        long jM61890g = C21061g.m61890g(C21062h.m61909a(motionEvent.getX(index), motionEvent.getY(index)), 0.0f, 0.0f, 3, null);
        if (index == 0) {
            jM144440a = C21062h.m61909a(motionEvent.getRawX(), motionEvent.getRawY());
            jMo14779r = positionCalculator.mo14779r(jM144440a);
        } else {
            jM144440a = C45860i.f184186a.m144440a(motionEvent, index);
            jMo14779r = positionCalculator.mo14779r(jM144440a);
        }
        long j14 = jM144440a;
        long j15 = jMo14779r;
        int toolType = motionEvent.getToolType(index);
        int iM144454e = toolType != 0 ? toolType != 1 ? toolType != 2 ? toolType != 3 ? toolType != 4 ? C45861i0.INSTANCE.m144454e() : C45861i0.INSTANCE.m144450a() : C45861i0.INSTANCE.m144451b() : C45861i0.INSTANCE.m144452c() : C45861i0.INSTANCE.m144453d() : C45861i0.INSTANCE.m144454e();
        ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
        int historySize = motionEvent.getHistorySize();
        for (int i14 = 0; i14 < historySize; i14++) {
            float historicalX = motionEvent.getHistoricalX(index, i14);
            float historicalY = motionEvent.getHistoricalY(index, i14);
            if (!Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                long jM61909a = C21062h.m61909a(historicalX, historicalY);
                arrayList.add(new HistoricalChange(motionEvent.getHistoricalEventTime(i14), jM61909a, jM61909a, null));
            }
        }
        return new PointerInputEventData(jM144431f, motionEvent.getEventTime(), j14, j15, pressed, pressure, iM144454e, this.activeHoverIds.get(motionEvent.getPointerId(index), false), arrayList, motionEvent.getActionMasked() == 8 ? C21062h.m61909a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f) : C21061g.INSTANCE.m61908c(), jM61890g, null);
    }

    /* renamed from: e */
    public final void m144430e(int pointerId) {
        this.activeHoverIds.delete(pointerId);
        this.motionEventToComposePointerIdMap.delete(pointerId);
    }

    /* renamed from: f */
    public final long m144431f(int motionEventPointerId) {
        long jValueAt;
        int iIndexOfKey = this.motionEventToComposePointerIdMap.indexOfKey(motionEventPointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = this.motionEventToComposePointerIdMap.valueAt(iIndexOfKey);
        } else {
            long j14 = this.nextId;
            this.nextId = 1 + j14;
            this.motionEventToComposePointerIdMap.put(motionEventPointerId, j14);
            jValueAt = j14;
        }
        return C45882w.m144563b(jValueAt);
    }

    /* renamed from: g */
    public final boolean m144432g(MotionEvent motionEvent, int i14) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i15 = 0; i15 < pointerCount; i15++) {
            if (motionEvent.getPointerId(i15) == i14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final void m144433h(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.activeHoverIds.get(pointerId, false)) {
                this.motionEventToComposePointerIdMap.delete(pointerId);
                this.activeHoverIds.delete(pointerId);
            }
        }
        if (this.motionEventToComposePointerIdMap.size() > motionEvent.getPointerCount()) {
            for (int size = this.motionEventToComposePointerIdMap.size() - 1; -1 < size; size--) {
                int iKeyAt = this.motionEventToComposePointerIdMap.keyAt(size);
                if (!m144432g(motionEvent, iKeyAt)) {
                    this.motionEventToComposePointerIdMap.removeAt(size);
                    this.activeHoverIds.delete(iKeyAt);
                }
            }
        }
    }
}
