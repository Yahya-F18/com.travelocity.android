package androidx.compose.foundation.text.input;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p164d0.C21029d;
import p164d0.C21030e;
import p164d0.C21031f;
import p760y0.AbstractC84454k;

/* compiled from: TextUndoManager.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0014B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R/\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0010R\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\"\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#"}, m122960d2 = {"Landroidx/compose/foundation/text/input/d;", "", "Ld0/d;", "initialStagingUndo", "Ld0/f;", "undoManager", "<init>", "(Ld0/d;Ld0/f;)V", "Landroidx/compose/foundation/text/input/TextFieldState;", "state", "", "k", "(Landroidx/compose/foundation/text/input/TextFieldState;)V", "i", "op", "h", "(Ld0/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld0/f;", "<set-?>", "b", "Ln0/i1;", "g", "()Ld0/d;", "j", "stagingUndo", "", PhoneLaunchActivity.TAG, "()Z", "canUndo", "e", "canRedo", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.d */
/* loaded from: classes.dex */
public final class C2403d {

    /* renamed from: d */
    public static final int f12447d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C21031f<C21029d> undoManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 stagingUndo;

    /* JADX WARN: Multi-variable type inference failed */
    public C2403d() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public final void m9086c() {
        m9093j(null);
        this.undoManager.m61640d();
    }

    /* renamed from: d */
    public final void m9087d() {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            C21029d c21029dM9090g = m9090g();
            if (c21029dM9090g != null) {
                this.undoManager.m61644h(c21029dM9090g);
            }
            m9093j(null);
        } finally {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        }
    }

    /* renamed from: e */
    public final boolean m9088e() {
        return this.undoManager.m61641e() && m9090g() == null;
    }

    /* renamed from: f */
    public final boolean m9089f() {
        return this.undoManager.m61642f() || m9090g() != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final C21029d m9090g() {
        return (C21029d) this.stagingUndo.getValue();
    }

    /* renamed from: h */
    public final void m9091h(@NotNull C21029d op4) {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            C21029d c21029dM9090g = m9090g();
            if (c21029dM9090g == null) {
                m9093j(op4);
                return;
            }
            C21029d c21029dM9100b = C2404e.m9100b(c21029dM9090g, op4);
            if (c21029dM9100b != null) {
                m9093j(c21029dM9100b);
            } else {
                m9087d();
                m9093j(op4);
            }
        } finally {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        }
    }

    /* renamed from: i */
    public final void m9092i(@NotNull TextFieldState state) {
        if (m9088e()) {
            C21030e.m61635a(state, this.undoManager.m61645i());
        }
    }

    /* renamed from: j */
    public final void m9093j(C21029d c21029d) {
        this.stagingUndo.setValue(c21029d);
    }

    /* renamed from: k */
    public final void m9094k(@NotNull TextFieldState state) {
        if (m9089f()) {
            m9087d();
            C21030e.m61636b(state, this.undoManager.m61646j());
        }
    }

    public C2403d(C21029d c21029d, @NotNull C21031f<C21029d> c21031f) {
        this.undoManager = c21031f;
        this.stagingUndo = C53513x2.m167685f(c21029d, null, 2, null);
    }

    public /* synthetic */ C2403d(C21029d c21029d, C21031f c21031f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c21029d, (i14 & 2) != 0 ? new C21031f(null, null, 100, 3, null) : c21031f);
    }
}
