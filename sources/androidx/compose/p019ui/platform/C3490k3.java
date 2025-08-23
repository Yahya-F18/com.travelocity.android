package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p421m1.C45859h0;
import p421m1.C45876q;

/* compiled from: WindowInfo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e8W@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/platform/k3;", "Landroidx/compose/ui/platform/j3;", "<init>", "()V", "Ln0/i1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "_isWindowFocused", "value", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "isWindowFocused", "Lm1/h0;", "getKeyboardModifiers-k7X9c1A", "()I", "b", "(I)V", "getKeyboardModifiers-k7X9c1A$annotations", "keyboardModifiers", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.k3 */
/* loaded from: classes.dex */
public final class C3490k3 implements InterfaceC3485j3 {

    /* renamed from: c */
    @NotNull
    public static final InterfaceC53449i1<C45859h0> f19616c = C53513x2.m167685f(C45859h0.m144434a(C45876q.m144531a()), null, 2, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> _isWindowFocused = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    @Override // androidx.compose.p019ui.platform.InterfaceC3485j3
    /* renamed from: a */
    public boolean mo15097a() {
        return this._isWindowFocused.getValue().booleanValue();
    }

    /* renamed from: b */
    public void m15120b(int i14) {
        f19616c.setValue(C45859h0.m144434a(i14));
    }

    /* renamed from: c */
    public void m15121c(boolean z14) {
        this._isWindowFocused.setValue(Boolean.valueOf(z14));
    }
}
