package k23;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ProgressBar;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProgressBarAnimation.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lk23/b;", "Landroid/view/animation/Animation;", "Landroid/widget/ProgressBar;", "progressBar", "", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "<init>", "(Landroid/widget/ProgressBar;FF)V", "interpolatedTime", "Landroid/view/animation/Transformation;", "transformation", "", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "d", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "setProgressBar", "(Landroid/widget/ProgressBar;)V", "e", "F", "getFrom", "()F", "setFrom", "(F)V", PhoneLaunchActivity.TAG, "getTo", "setTo", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k23.b */
/* loaded from: classes3.dex */
public final class C38629b extends Animation {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public ProgressBar progressBar;

    /* renamed from: e, reason: from kotlin metadata */
    public float from;

    /* renamed from: f, reason: from kotlin metadata */
    public float to;

    public C38629b(@NotNull ProgressBar progressBar, float f14, float f15) {
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        this.progressBar = progressBar;
        this.from = f14;
        this.to = f15;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float interpolatedTime, Transformation transformation) {
        super.applyTransformation(interpolatedTime, transformation);
        float f14 = this.from;
        this.progressBar.setProgress((int) (f14 + ((this.to - f14) * interpolatedTime)));
    }
}
