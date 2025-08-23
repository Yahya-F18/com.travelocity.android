package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3295b1;
import androidx.compose.p019ui.layout.InterfaceC3292a1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import p501p1.C59263f;
import p501p1.C59301t0;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59299s0;

/* compiled from: Focusable.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0005J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/e0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/e;", "Lp1/s0;", "<init>", "()V", "", "focused", "", "I1", "(Z)V", "onReset", "P0", "Landroidx/compose/ui/layout/a1;", "H1", "()Landroidx/compose/ui/layout/a1;", "Landroidx/compose/ui/layout/a1$a;", "d", "Landroidx/compose/ui/layout/a1$a;", "pinnedHandle", "e", "Z", "isFocused", PhoneLaunchActivity.TAG, "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.e0 */
/* loaded from: classes.dex */
public final class C1883e0 extends Modifier.AbstractC3066a implements InterfaceC59260e, InterfaceC59299s0 {

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC3292a1.a pinnedHandle;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isFocused;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* compiled from: Focusable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.e0$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC3292a1> f9181d;

        /* renamed from: e */
        public final /* synthetic */ C1883e0 f9182e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<InterfaceC3292a1> objectRef, C1883e0 c1883e0) {
            super(0);
            this.f9181d = objectRef;
            this.f9182e = c1883e0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f9181d.f160328d = C59263f.m185257a(this.f9182e, C3295b1.m13976a());
        }
    }

    /* renamed from: H1 */
    public final InterfaceC3292a1 m6779H1() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C59301t0.m185447a(this, new a(objectRef, this));
        return (InterfaceC3292a1) objectRef.f160328d;
    }

    /* renamed from: I1 */
    public final void m6780I1(boolean focused) {
        if (focused) {
            InterfaceC3292a1 interfaceC3292a1M6779H1 = m6779H1();
            this.pinnedHandle = interfaceC3292a1M6779H1 != null ? interfaceC3292a1M6779H1.mo8021a() : null;
        } else {
            InterfaceC3292a1.a aVar = this.pinnedHandle;
            if (aVar != null) {
                aVar.release();
            }
            this.pinnedHandle = null;
        }
        this.isFocused = focused;
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        InterfaceC3292a1 interfaceC3292a1M6779H1 = m6779H1();
        if (this.isFocused) {
            InterfaceC3292a1.a aVar = this.pinnedHandle;
            if (aVar != null) {
                aVar.release();
            }
            this.pinnedHandle = interfaceC3292a1M6779H1 != null ? interfaceC3292a1M6779H1.mo8021a() : null;
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onReset() {
        InterfaceC3292a1.a aVar = this.pinnedHandle;
        if (aVar != null) {
            aVar.release();
        }
        this.pinnedHandle = null;
    }
}
