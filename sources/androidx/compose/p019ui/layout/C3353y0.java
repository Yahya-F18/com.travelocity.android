package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p396l2.C42770s;
import p501p1.InterfaceC59306w;

/* compiled from: OnRemeasuredModifier.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/layout/y0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/w;", "Lkotlin/Function1;", "Ll2/r;", "", "onSizeChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "H1", "size", "onRemeasured-ozmzZPI", "(J)V", "onRemeasured", "d", "Lkotlin/jvm/functions/Function1;", "", "e", "Z", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", PhoneLaunchActivity.TAG, "J", "previousSize", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.y0 */
/* loaded from: classes.dex */
public final class C3353y0 extends Modifier.AbstractC3066a implements InterfaceC59306w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C42769r, Unit> onSizeChanged;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate = true;

    /* renamed from: f, reason: from kotlin metadata */
    public long previousSize = C42770s.m134851a(Integer.MIN_VALUE, Integer.MIN_VALUE);

    public C3353y0(@NotNull Function1<? super C42769r, Unit> function1) {
        this.onSizeChanged = function1;
    }

    /* renamed from: H1 */
    public final void m14166H1(@NotNull Function1<? super C42769r, Unit> onSizeChanged) {
        this.onSizeChanged = onSizeChanged;
        this.previousSize = C42770s.m134851a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // p501p1.InterfaceC59306w
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo279716onRemeasuredozmzZPI(long size) {
        if (C42769r.m134844e(this.previousSize, size)) {
            return;
        }
        this.onSizeChanged.invoke(C42769r.m134841b(size));
        this.previousSize = size;
    }
}
