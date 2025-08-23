package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p608t2.C71363b;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B!\b\u0000\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000eR$\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R-\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR-\u0010!\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0014\"\u0004\b\u001f\u0010\u0016R$\u0010#\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u000f\u0010\u001b\"\u0004\b\"\u0010\u001d\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m122960d2 = {"Landroidx/constraintlayout/compose/z;", "Landroidx/constraintlayout/compose/y$a;", "Landroidx/constraintlayout/compose/y$d;", "Landroidx/constraintlayout/compose/y$c;", "Landroidx/constraintlayout/compose/y;", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/n0;", "Lt2/b;", "Landroidx/constraintlayout/compose/SolverDimension;", "baseDimension", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "state", "g", "(Landroidx/constraintlayout/compose/n0;)Lt2/b;", "b", "Lkotlin/jvm/functions/Function1;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/h;", "()Ll2/h;", PhoneLaunchActivity.TAG, "(Ll2/h;)V", "min", "", "d", "Ljava/lang/Object;", "()Ljava/lang/Object;", "setMinSymbol", "(Ljava/lang/Object;)V", "minSymbol", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "max", "setMaxSymbol", "maxSymbol", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.z */
/* loaded from: classes.dex */
public final class C3692z implements InterfaceC3691y.a, InterfaceC3691y.d, InterfaceC3691y.c, InterfaceC3691y {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3677n0, C71363b> baseDimension;

    /* renamed from: c, reason: from kotlin metadata */
    public C42759h min;

    /* renamed from: d, reason: from kotlin metadata */
    public Object minSymbol;

    /* renamed from: e, reason: from kotlin metadata */
    public C42759h max;

    /* renamed from: f, reason: from kotlin metadata */
    public Object maxSymbol;

    /* JADX WARN: Multi-variable type inference failed */
    public C3692z(@NotNull Function1<? super C3677n0, ? extends C71363b> baseDimension) {
        Intrinsics.checkNotNullParameter(baseDimension, "baseDimension");
        this.baseDimension = baseDimension;
    }

    /* renamed from: a, reason: from getter */
    public final C42759h getMax() {
        return this.max;
    }

    /* renamed from: b, reason: from getter */
    public final Object getMaxSymbol() {
        return this.maxSymbol;
    }

    /* renamed from: c, reason: from getter */
    public final C42759h getMin() {
        return this.min;
    }

    /* renamed from: d, reason: from getter */
    public final Object getMinSymbol() {
        return this.minSymbol;
    }

    /* renamed from: e */
    public final void m15801e(C42759h c42759h) {
        this.max = c42759h;
    }

    /* renamed from: f */
    public final void m15802f(C42759h c42759h) {
        this.min = c42759h;
    }

    @NotNull
    /* renamed from: g */
    public final C71363b m15803g(@NotNull C3677n0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C71363b c71363bInvoke = this.baseDimension.invoke(state);
        if (getMinSymbol() != null) {
            c71363bInvoke.m223224o(getMinSymbol());
        } else if (getMin() != null) {
            C42759h min = getMin();
            Intrinsics.m123812g(min);
            c71363bInvoke.m223223n(state.mo15737d(min));
        }
        if (getMaxSymbol() != null) {
            c71363bInvoke.m223222m(getMaxSymbol());
            return c71363bInvoke;
        }
        if (getMax() != null) {
            C42759h max = getMax();
            Intrinsics.m123812g(max);
            c71363bInvoke.m223221l(state.mo15737d(max));
        }
        return c71363bInvoke;
    }
}
