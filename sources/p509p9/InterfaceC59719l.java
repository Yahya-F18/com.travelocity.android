package p509p9;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p509p9.AbstractC59710c;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: ViewSizeResolver.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0013\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ)\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006 À\u0006\u0003"}, m122960d2 = {"Lp9/l;", "Landroid/view/View;", "T", "Lp9/j;", "Lp9/i;", "size", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSize", "()Lp9/i;", "Lp9/c;", "getWidth", "()Lp9/c;", "getHeight", "", "paramSize", "viewSize", "paddingSize", PhoneLaunchActivity.TAG, "(III)Lp9/c;", "Landroid/view/ViewTreeObserver;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "victim", "", "b", "(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "getView", "()Landroid/view/View;", "view", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "subtractPadding", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p9.l */
/* loaded from: classes12.dex */
public interface InterfaceC59719l<T extends View> extends InterfaceC59717j {

    /* compiled from: ViewSizeResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, m122960d2 = {"<anonymous>", "", "T", "Landroid/view/View;", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p9.l$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC59719l<T> f237231d;

        /* renamed from: e */
        public final /* synthetic */ ViewTreeObserver f237232e;

        /* renamed from: f */
        public final /* synthetic */ b f237233f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC59719l<T> interfaceC59719l, ViewTreeObserver viewTreeObserver, b bVar) {
            super(1);
            this.f237231d = interfaceC59719l;
            this.f237232e = viewTreeObserver;
            this.f237233f = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            this.f237231d.m186686b(this.f237232e, this.f237233f);
        }
    }

    /* compiled from: ViewSizeResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"p9/l$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "d", "Z", "isResumed", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p9.l$b */
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: d, reason: from kotlin metadata */
        public boolean isResumed;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC59719l<T> f237235e;

        /* renamed from: f */
        public final /* synthetic */ ViewTreeObserver f237236f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84098n<Size> f237237g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC59719l<T> interfaceC59719l, ViewTreeObserver viewTreeObserver, InterfaceC84098n<? super Size> interfaceC84098n) {
            this.f237235e = interfaceC59719l;
            this.f237236f = viewTreeObserver;
            this.f237237g = interfaceC84098n;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            Size size = this.f237235e.getSize();
            if (size != null) {
                this.f237235e.m186686b(this.f237236f, this);
                if (!this.isResumed) {
                    this.isResumed = true;
                    this.f237237g.resumeWith(Result.m122974b(size));
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    static /* synthetic */ Object m186683a(InterfaceC59719l<T> interfaceC59719l, Continuation<? super Size> continuation) {
        Size size = interfaceC59719l.getSize();
        if (size != null) {
            return size;
        }
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        ViewTreeObserver viewTreeObserver = interfaceC59719l.getView().getViewTreeObserver();
        b bVar = new b(interfaceC59719l, viewTreeObserver, c84106p);
        viewTreeObserver.addOnPreDrawListener(bVar);
        c84106p.mo106807O(new a(interfaceC59719l, viewTreeObserver, bVar));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    /* renamed from: b */
    default void m186686b(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    /* renamed from: c */
    default boolean mo186676c() {
        return true;
    }

    /* renamed from: f */
    default AbstractC59710c m186687f(int paramSize, int viewSize, int paddingSize) {
        if (paramSize == -2) {
            return AbstractC59710c.b.f237215a;
        }
        int i14 = paramSize - paddingSize;
        if (i14 > 0) {
            return C59708a.m186672a(i14);
        }
        int i15 = viewSize - paddingSize;
        if (i15 > 0) {
            return C59708a.m186672a(i15);
        }
        return null;
    }

    default AbstractC59710c getHeight() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m186687f(layoutParams != null ? layoutParams.height : -1, getView().getHeight(), mo186676c() ? getView().getPaddingTop() + getView().getPaddingBottom() : 0);
    }

    default Size getSize() {
        AbstractC59710c height;
        AbstractC59710c width = getWidth();
        if (width == null || (height = getHeight()) == null) {
            return null;
        }
        return new Size(width, height);
    }

    @NotNull
    T getView();

    default AbstractC59710c getWidth() {
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        return m186687f(layoutParams != null ? layoutParams.width : -1, getView().getWidth(), mo186676c() ? getView().getPaddingLeft() + getView().getPaddingRight() : 0);
    }

    @Override // p509p9.InterfaceC59717j
    default Object size(@NotNull Continuation<? super Size> continuation) {
        return m186683a(this, continuation);
    }
}
