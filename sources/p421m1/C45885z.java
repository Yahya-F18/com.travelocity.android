package p421m1;

import android.view.MotionEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointerInputEvent.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lm1/z;", "", "", "uptime", "", "Lm1/a0;", "pointers", "Landroid/view/MotionEvent;", "motionEvent", "<init>", "(JLjava/util/List;Landroid/view/MotionEvent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getUptime", "()J", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.z */
/* loaded from: classes.dex */
public final class C45885z {

    /* renamed from: a, reason: from kotlin metadata */
    public final long uptime;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<PointerInputEventData> pointers;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final MotionEvent motionEvent;

    public C45885z(long j14, @NotNull List<PointerInputEventData> list, @NotNull MotionEvent motionEvent) {
        this.uptime = j14;
        this.pointers = list;
        this.motionEvent = motionEvent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final MotionEvent getMotionEvent() {
        return this.motionEvent;
    }

    @NotNull
    /* renamed from: b */
    public final List<PointerInputEventData> m144591b() {
        return this.pointers;
    }
}
