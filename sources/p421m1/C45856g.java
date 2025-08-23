package p421m1;

import android.view.MotionEvent;
import androidx.collection.C1789y;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: InternalPointerEvent.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Lm1/g;", "", "Landroidx/collection/y;", "Lm1/x;", "changes", "Lm1/z;", "pointerInputEvent", "<init>", "(Landroidx/collection/y;Lm1/z;)V", "Lm1/w;", "pointerId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Z", "Landroidx/collection/y;", "b", "()Landroidx/collection/y;", "Lm1/z;", "getPointerInputEvent", "()Lm1/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "()Z", "e", "(Z)V", "suppressMovementConsumption", "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "motionEvent", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m1.g */
/* loaded from: classes.dex */
public final class C45856g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1789y<PointerInputChange> changes;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C45885z pointerInputEvent;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean suppressMovementConsumption;

    public C45856g(@NotNull C1789y<PointerInputChange> c1789y, @NotNull C45885z c45885z) {
        this.changes = c1789y;
        this.pointerInputEvent = c45885z;
    }

    /* renamed from: a */
    public final boolean m144417a(long pointerId) {
        PointerInputEventData pointerInputEventData;
        List<PointerInputEventData> listM144591b = this.pointerInputEvent.m144591b();
        int size = listM144591b.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                pointerInputEventData = null;
                break;
            }
            pointerInputEventData = listM144591b.get(i14);
            if (C45882w.m144565d(pointerInputEventData.getId(), pointerId)) {
                break;
            }
            i14++;
        }
        PointerInputEventData pointerInputEventData2 = pointerInputEventData;
        if (pointerInputEventData2 != null) {
            return pointerInputEventData2.getActiveHover();
        }
        return false;
    }

    @NotNull
    /* renamed from: b */
    public final C1789y<PointerInputChange> m144418b() {
        return this.changes;
    }

    @NotNull
    /* renamed from: c */
    public final MotionEvent m144419c() {
        return this.pointerInputEvent.getMotionEvent();
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSuppressMovementConsumption() {
        return this.suppressMovementConsumption;
    }

    /* renamed from: e */
    public final void m144421e(boolean z14) {
        this.suppressMovementConsumption = z14;
    }
}
