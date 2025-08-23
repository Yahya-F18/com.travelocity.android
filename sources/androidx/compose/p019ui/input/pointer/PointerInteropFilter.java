package androidx.compose.p019ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.AbstractC45851d0;
import p421m1.C45856g;
import p421m1.C45857g0;
import p421m1.C45867l0;
import p421m1.C45868m;
import p421m1.C45870n;
import p421m1.EnumC45872o;
import p421m1.PointerInputChange;

/* compiled from: PointerInteropFilter.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR.\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/input/pointer/PointerInteropFilter;", "Landroidx/compose/ui/input/pointer/PointerInputModifier;", "<init>", "()V", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "onTouchEvent", "Lkotlin/jvm/functions/Function1;", "getOnTouchEvent", "()Lkotlin/jvm/functions/Function1;", "setOnTouchEvent", "(Lkotlin/jvm/functions/Function1;)V", "Lm1/l0;", "value", "requestDisallowInterceptTouchEvent", "Lm1/l0;", "getRequestDisallowInterceptTouchEvent", "()Lm1/l0;", "setRequestDisallowInterceptTouchEvent", "(Lm1/l0;)V", "disallowIntercept", "Z", "getDisallowIntercept$ui_release", "()Z", "setDisallowIntercept$ui_release", "(Z)V", "Lm1/d0;", "pointerInputFilter", "Lm1/d0;", "getPointerInputFilter", "()Lm1/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class PointerInteropFilter implements PointerInputModifier {
    public static final int $stable = 0;
    private boolean disallowIntercept;
    public Function1<? super MotionEvent, Boolean> onTouchEvent;

    @NotNull
    private final AbstractC45851d0 pointerInputFilter = new C3268b();
    private C45867l0 requestDisallowInterceptTouchEvent;

    /* compiled from: PointerInteropFilter.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/input/pointer/PointerInteropFilter$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.input.pointer.PointerInteropFilter$a */
    public enum EnumC3267a {
        Unknown,
        Dispatching,
        NotDispatching
    }

    /* compiled from: PointerInteropFilter.android.kt */
    @Metadata(m122959d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"androidx/compose/ui/input/pointer/PointerInteropFilter$b", "Lm1/d0;", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "", "e", "(Lm1/m;Lm1/o;J)V", "d", "()V", "i", "h", "(Lm1/m;)V", "Landroidx/compose/ui/input/pointer/PointerInteropFilter$a;", "b", "Landroidx/compose/ui/input/pointer/PointerInteropFilter$a;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "shareWithSiblings", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.input.pointer.PointerInteropFilter$b */
    public static final class C3268b extends AbstractC45851d0 {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public EnumC3267a state = EnumC3267a.Unknown;

        /* compiled from: PointerInteropFilter.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/MotionEvent;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.input.pointer.PointerInteropFilter$b$a */
        public static final class a extends Lambda implements Function1<MotionEvent, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PointerInteropFilter f18696d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PointerInteropFilter pointerInteropFilter) {
                super(1);
                this.f18696d = pointerInteropFilter;
            }

            /* renamed from: a */
            public final void m13878a(@NotNull MotionEvent motionEvent) {
                this.f18696d.getOnTouchEvent().invoke(motionEvent);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                m13878a(motionEvent);
                return Unit.f159932a;
            }
        }

        /* compiled from: PointerInteropFilter.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/MotionEvent;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.input.pointer.PointerInteropFilter$b$b */
        public static final class b extends Lambda implements Function1<MotionEvent, Unit> {

            /* renamed from: e */
            public final /* synthetic */ PointerInteropFilter f18698e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PointerInteropFilter pointerInteropFilter) {
                super(1);
                this.f18698e = pointerInteropFilter;
            }

            /* renamed from: a */
            public final void m13879a(@NotNull MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    this.f18698e.getOnTouchEvent().invoke(motionEvent);
                } else {
                    C3268b.this.state = this.f18698e.getOnTouchEvent().invoke(motionEvent).booleanValue() ? EnumC3267a.Dispatching : EnumC3267a.NotDispatching;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                m13879a(motionEvent);
                return Unit.f159932a;
            }
        }

        /* compiled from: PointerInteropFilter.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/MotionEvent;", "motionEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/MotionEvent;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.input.pointer.PointerInteropFilter$b$c */
        public static final class c extends Lambda implements Function1<MotionEvent, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PointerInteropFilter f18699d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(PointerInteropFilter pointerInteropFilter) {
                super(1);
                this.f18699d = pointerInteropFilter;
            }

            /* renamed from: a */
            public final void m13880a(@NotNull MotionEvent motionEvent) {
                this.f18699d.getOnTouchEvent().invoke(motionEvent);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                m13880a(motionEvent);
                return Unit.f159932a;
            }
        }

        public C3268b() {
        }

        @Override // p421m1.AbstractC45851d0
        /* renamed from: c */
        public boolean mo13873c() {
            return true;
        }

        @Override // p421m1.AbstractC45851d0
        /* renamed from: d */
        public void mo13874d() {
            if (this.state == EnumC3267a.Dispatching) {
                C45857g0.m144422a(SystemClock.uptimeMillis(), new c(PointerInteropFilter.this));
                m13877i();
            }
        }

        @Override // p421m1.AbstractC45851d0
        /* renamed from: e */
        public void mo13875e(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
            boolean z14;
            List<PointerInputChange> listM144477c = pointerEvent.m144477c();
            if (PointerInteropFilter.this.getDisallowIntercept()) {
                z14 = true;
                break;
            }
            int size = listM144477c.size();
            for (int i14 = 0; i14 < size; i14++) {
                PointerInputChange pointerInputChange = listM144477c.get(i14);
                if (C45870n.m144488b(pointerInputChange) || C45870n.m144490d(pointerInputChange)) {
                    z14 = true;
                    break;
                }
            }
            z14 = false;
            if (this.state != EnumC3267a.NotDispatching) {
                if (pass == EnumC45872o.Initial && z14) {
                    m13876h(pointerEvent);
                }
                if (pass == EnumC45872o.Final && !z14) {
                    m13876h(pointerEvent);
                }
            }
            if (pass == EnumC45872o.Final) {
                int size2 = listM144477c.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    if (!C45870n.m144490d(listM144477c.get(i15))) {
                        return;
                    }
                }
                m13877i();
            }
        }

        /* renamed from: h */
        public final void m13876h(C45868m pointerEvent) {
            List<PointerInputChange> listM144477c = pointerEvent.m144477c();
            int size = listM144477c.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (listM144477c.get(i14).m144584p()) {
                    if (this.state == EnumC3267a.Dispatching) {
                        InterfaceC3348w layoutCoordinates = getLayoutCoordinates();
                        if (layoutCoordinates == null) {
                            throw new IllegalStateException("layoutCoordinates not set");
                        }
                        C45857g0.m144423b(pointerEvent, layoutCoordinates.mo14056l0(C21061g.INSTANCE.m61908c()), new a(PointerInteropFilter.this));
                    }
                    this.state = EnumC3267a.NotDispatching;
                    return;
                }
            }
            InterfaceC3348w layoutCoordinates2 = getLayoutCoordinates();
            if (layoutCoordinates2 == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            C45857g0.m144424c(pointerEvent, layoutCoordinates2.mo14056l0(C21061g.INSTANCE.m61908c()), new b(PointerInteropFilter.this));
            if (this.state == EnumC3267a.Dispatching) {
                int size2 = listM144477c.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    listM144477c.get(i15).m144570a();
                }
                C45856g internalPointerEvent = pointerEvent.getInternalPointerEvent();
                if (internalPointerEvent == null) {
                    return;
                }
                internalPointerEvent.m144421e(!PointerInteropFilter.this.getDisallowIntercept());
            }
        }

        /* renamed from: i */
        public final void m13877i() {
            this.state = EnumC3267a.Unknown;
            PointerInteropFilter.this.setDisallowIntercept$ui_release(false);
        }
    }

    /* renamed from: getDisallowIntercept$ui_release, reason: from getter */
    public final boolean getDisallowIntercept() {
        return this.disallowIntercept;
    }

    @NotNull
    public final Function1<MotionEvent, Boolean> getOnTouchEvent() {
        Function1 function1 = this.onTouchEvent;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.m123828w("onTouchEvent");
        return null;
    }

    @Override // androidx.compose.p019ui.input.pointer.PointerInputModifier
    @NotNull
    public AbstractC45851d0 getPointerInputFilter() {
        return this.pointerInputFilter;
    }

    public final C45867l0 getRequestDisallowInterceptTouchEvent() {
        return this.requestDisallowInterceptTouchEvent;
    }

    public final void setDisallowIntercept$ui_release(boolean z14) {
        this.disallowIntercept = z14;
    }

    public final void setOnTouchEvent(@NotNull Function1<? super MotionEvent, Boolean> function1) {
        this.onTouchEvent = function1;
    }

    public final void setRequestDisallowInterceptTouchEvent(C45867l0 c45867l0) {
        C45867l0 c45867l02 = this.requestDisallowInterceptTouchEvent;
        if (c45867l02 != null) {
            c45867l02.m144474g(null);
        }
        this.requestDisallowInterceptTouchEvent = c45867l0;
        if (c45867l0 == null) {
            return;
        }
        c45867l0.m144474g(this);
    }

    @Override // androidx.compose.p019ui.input.pointer.PointerInputModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}
