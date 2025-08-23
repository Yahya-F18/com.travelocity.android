package p628u1;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import androidx.compose.p019ui.graphics.C3217r1;
import androidx.compose.p019ui.layout.C3350x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu3.C20691b;
import java.util.function.Consumer;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.C42765n;
import p396l2.C42768q;
import p500p0.C59138b;
import p628u1.ScrollCaptureCallbackC74632c;
import p659v1.C77031p;
import xv3.C84107p0;

/* compiled from: ScrollCapture.android.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lu1/k;", "Lu1/c$a;", "<init>", "()V", "Landroid/view/View;", "view", "Lv1/p;", "semanticsOwner", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Ljava/util/function/Consumer;", "Landroid/view/ScrollCaptureTarget;", "targets", "", "d", "(Landroid/view/View;Lv1/p;Lkotlin/coroutines/CoroutineContext;Ljava/util/function/Consumer;)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "<set-?>", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "e", "(Z)V", "scrollCaptureInProgress", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u1.k */
/* loaded from: classes.dex */
public final class C74640k implements ScrollCaptureCallbackC74632c.a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 scrollCaptureInProgress = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* compiled from: ScrollCapture.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: u1.k$a */
    public /* synthetic */ class a extends AdaptedFunctionReference implements Function1<ScrollCaptureCandidate, Unit> {
        public a(Object obj) {
            super(1, obj, C59138b.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        /* renamed from: a */
        public final void m234773a(@NotNull ScrollCaptureCandidate scrollCaptureCandidate) {
            ((C59138b) this.receiver).m185067c(scrollCaptureCandidate);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ScrollCaptureCandidate scrollCaptureCandidate) {
            m234773a(scrollCaptureCandidate);
            return Unit.f159932a;
        }
    }

    /* compiled from: ScrollCapture.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lu1/l;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lu1/l;)Ljava/lang/Comparable;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: u1.k$b */
    public static final class b extends Lambda implements Function1<ScrollCaptureCandidate, Comparable<?>> {

        /* renamed from: d */
        public static final b f301791d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(@NotNull ScrollCaptureCandidate scrollCaptureCandidate) {
            return Integer.valueOf(scrollCaptureCandidate.getDepth());
        }
    }

    /* compiled from: ScrollCapture.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lu1/l;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lu1/l;)Ljava/lang/Comparable;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: u1.k$c */
    public static final class c extends Lambda implements Function1<ScrollCaptureCandidate, Comparable<?>> {

        /* renamed from: d */
        public static final c f301792d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(@NotNull ScrollCaptureCandidate scrollCaptureCandidate) {
            return Integer.valueOf(scrollCaptureCandidate.getViewportBoundsInWindow().m134828f());
        }
    }

    @Override // p628u1.ScrollCaptureCallbackC74632c.a
    /* renamed from: a */
    public void mo234752a() {
        m234772e(false);
    }

    @Override // p628u1.ScrollCaptureCallbackC74632c.a
    /* renamed from: b */
    public void mo234753b() {
        m234772e(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final boolean m234770c() {
        return ((Boolean) this.scrollCaptureInProgress.getValue()).booleanValue();
    }

    /* renamed from: d */
    public final void m234771d(@NotNull View view, @NotNull C77031p semanticsOwner, @NotNull CoroutineContext coroutineContext, @NotNull Consumer<ScrollCaptureTarget> targets) {
        C59138b c59138b = new C59138b(new ScrollCaptureCandidate[16], 0);
        C74642m.m234784e(semanticsOwner.m241541a(), 0, new a(c59138b), 2, null);
        c59138b.m185065D(C20691b.m60629b(b.f301791d, c.f301792d));
        ScrollCaptureCandidate scrollCaptureCandidate = (ScrollCaptureCandidate) (c59138b.m185081s() ? null : c59138b.m185078p()[c59138b.getSize() - 1]);
        if (scrollCaptureCandidate == null) {
            return;
        }
        ScrollCaptureCallbackC74632c scrollCaptureCallbackC74632c = new ScrollCaptureCallbackC74632c(scrollCaptureCandidate.getNode(), scrollCaptureCandidate.getViewportBoundsInWindow(), C84107p0.m264714a(coroutineContext), this);
        C21063i c21063iM14157b = C3350x.m14157b(scrollCaptureCandidate.getCoordinates());
        long jM134833k = scrollCaptureCandidate.getViewportBoundsInWindow().m134833k();
        ScrollCaptureTarget scrollCaptureTargetM234769a = C74639j.m234769a(view, C3217r1.m13552b(C42768q.m134839b(c21063iM14157b)), new Point(C42765n.m134810j(jM134833k), C42765n.m134811k(jM134833k)), C74637h.m234767a(scrollCaptureCallbackC74632c));
        scrollCaptureTargetM234769a.setScrollBounds(C3217r1.m13552b(scrollCaptureCandidate.getViewportBoundsInWindow()));
        targets.accept(scrollCaptureTargetM234769a);
    }

    /* renamed from: e */
    public final void m234772e(boolean z14) {
        this.scrollCaptureInProgress.setValue(Boolean.valueOf(z14));
    }
}
