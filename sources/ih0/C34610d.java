package ih0;

import android.content.Context;
import android.view.MotionEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46085s;

/* compiled from: GesturesDetectorWrapper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lih0/d;", "", "Lih0/e;", "gestureListener", "Lm3/s;", "defaultGesturesDetector", "<init>", "(Lih0/e;Lm3/s;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Lih0/e;)V", "Landroid/view/MotionEvent;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/MotionEvent;)V", "Lih0/e;", "b", "Lm3/s;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ih0.d */
/* loaded from: classes17.dex */
public final class C34610d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C34611e gestureListener;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C46085s defaultGesturesDetector;

    public C34610d(@NotNull C34611e gestureListener, @NotNull C46085s defaultGesturesDetector) {
        Intrinsics.checkNotNullParameter(gestureListener, "gestureListener");
        Intrinsics.checkNotNullParameter(defaultGesturesDetector, "defaultGesturesDetector");
        this.gestureListener = gestureListener;
        this.defaultGesturesDetector = defaultGesturesDetector;
    }

    /* renamed from: a */
    public final void m103108a(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.defaultGesturesDetector.m145441a(event) && event.getActionMasked() == 1) {
            this.gestureListener.m103118j(event);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C34610d(@NotNull Context context, @NotNull C34611e gestureListener) {
        this(gestureListener, new C46085s(context, gestureListener));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gestureListener, "gestureListener");
    }
}
