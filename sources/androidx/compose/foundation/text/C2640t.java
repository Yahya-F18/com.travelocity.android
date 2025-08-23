package androidx.compose.foundation.text;

import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;

/* compiled from: KeyboardActionRunner.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/text/t;", "Landroidx/compose/foundation/text/u;", "Landroidx/compose/ui/platform/p2;", "keyboardController", "<init>", "(Landroidx/compose/ui/platform/p2;)V", "Ld2/r;", "imeAction", "", "d", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/platform/p2;", "Landroidx/compose/foundation/text/v;", "b", "Landroidx/compose/foundation/text/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/foundation/text/v;", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/v;)V", "keyboardActions", "Landroidx/compose/ui/focus/m;", "Landroidx/compose/ui/focus/m;", "()Landroidx/compose/ui/focus/m;", "e", "(Landroidx/compose/ui/focus/m;)V", "focusManager", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.t */
/* loaded from: classes.dex */
public final class C2640t implements InterfaceC2642u {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC3514p2 keyboardController;

    /* renamed from: b, reason: from kotlin metadata */
    public C2644v keyboardActions;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC3127m focusManager;

    public C2640t(InterfaceC3514p2 interfaceC3514p2) {
        this.keyboardController = interfaceC3514p2;
    }

    /* renamed from: a */
    public void m10398a(int imeAction) {
        C21173r.Companion companion = C21173r.INSTANCE;
        if (C21173r.m62148m(imeAction, companion.m62155d())) {
            m10399b().mo12894i(C3111e.INSTANCE.m12961e());
            return;
        }
        if (C21173r.m62148m(imeAction, companion.m62157f())) {
            m10399b().mo12894i(C3111e.INSTANCE.m12962f());
            return;
        }
        if (!C21173r.m62148m(imeAction, companion.m62153b())) {
            if (C21173r.m62148m(imeAction, companion.m62154c()) ? true : C21173r.m62148m(imeAction, companion.m62158g()) ? true : C21173r.m62148m(imeAction, companion.m62159h()) ? true : C21173r.m62148m(imeAction, companion.m62152a())) {
                return;
            }
            C21173r.m62148m(imeAction, companion.m62156e());
        } else {
            InterfaceC3514p2 interfaceC3514p2 = this.keyboardController;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14995b();
            }
        }
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC3127m m10399b() {
        InterfaceC3127m interfaceC3127m = this.focusManager;
        if (interfaceC3127m != null) {
            return interfaceC3127m;
        }
        Intrinsics.m123828w("focusManager");
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final C2644v m10400c() {
        C2644v c2644v = this.keyboardActions;
        if (c2644v != null) {
            return c2644v;
        }
        Intrinsics.m123828w("keyboardActions");
        return null;
    }

    /* renamed from: d */
    public final void m10401d(int imeAction) {
        Function1<InterfaceC2642u, Unit> function1M10426g;
        C21173r.Companion companion = C21173r.INSTANCE;
        Unit unit = null;
        if (C21173r.m62148m(imeAction, companion.m62153b())) {
            function1M10426g = m10400c().m10421b();
        } else if (C21173r.m62148m(imeAction, companion.m62154c())) {
            function1M10426g = m10400c().m10422c();
        } else if (C21173r.m62148m(imeAction, companion.m62155d())) {
            function1M10426g = m10400c().m10423d();
        } else if (C21173r.m62148m(imeAction, companion.m62157f())) {
            function1M10426g = m10400c().m10424e();
        } else if (C21173r.m62148m(imeAction, companion.m62158g())) {
            function1M10426g = m10400c().m10425f();
        } else if (C21173r.m62148m(imeAction, companion.m62159h())) {
            function1M10426g = m10400c().m10426g();
        } else {
            if (!(C21173r.m62148m(imeAction, companion.m62152a()) ? true : C21173r.m62148m(imeAction, companion.m62156e()))) {
                throw new IllegalStateException("invalid ImeAction");
            }
            function1M10426g = null;
        }
        if (function1M10426g != null) {
            function1M10426g.invoke(this);
            unit = Unit.f159932a;
        }
        if (unit == null) {
            m10398a(imeAction);
        }
    }

    /* renamed from: e */
    public final void m10402e(@NotNull InterfaceC3127m interfaceC3127m) {
        this.focusManager = interfaceC3127m;
    }

    /* renamed from: f */
    public final void m10403f(@NotNull C2644v c2644v) {
        this.keyboardActions = c2644v;
    }
}
