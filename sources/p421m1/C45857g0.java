package p421m1;

import android.view.MotionEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: PointerInteropUtils.android.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a2\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a2\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a-\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a:\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Lm1/m;", "Ld1/g;", "offset", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/m;JLkotlin/jvm/functions/Function1;)V", "b", "", "nowMillis", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLkotlin/jvm/functions/Function1;)V", "", "cancel", "d", "(Lm1/m;JLkotlin/jvm/functions/Function1;Z)V", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.g0 */
/* loaded from: classes.dex */
public final class C45857g0 {
    /* renamed from: a */
    public static final void m144422a(long j14, @NotNull Function1<? super MotionEvent, Unit> function1) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j14, j14, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(0);
        function1.invoke(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* renamed from: b */
    public static final void m144423b(@NotNull C45868m c45868m, long j14, @NotNull Function1<? super MotionEvent, Unit> function1) {
        m144425d(c45868m, j14, function1, true);
    }

    /* renamed from: c */
    public static final void m144424c(@NotNull C45868m c45868m, long j14, @NotNull Function1<? super MotionEvent, Unit> function1) {
        m144425d(c45868m, j14, function1, false);
    }

    /* renamed from: d */
    public static final void m144425d(C45868m c45868m, long j14, Function1<? super MotionEvent, Unit> function1, boolean z14) {
        MotionEvent motionEventM144479e = c45868m.m144479e();
        if (motionEventM144479e == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEventM144479e.getAction();
        if (z14) {
            motionEventM144479e.setAction(3);
        }
        motionEventM144479e.offsetLocation(-C21061g.m61896m(j14), -C21061g.m61897n(j14));
        function1.invoke(motionEventM144479e);
        motionEventM144479e.offsetLocation(C21061g.m61896m(j14), C21061g.m61897n(j14));
        motionEventM144479e.setAction(action);
    }
}
