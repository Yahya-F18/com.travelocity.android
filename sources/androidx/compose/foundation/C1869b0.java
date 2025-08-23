package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3136r;
import androidx.compose.p019ui.focus.InterfaceC3139u;
import androidx.compose.p019ui.platform.C3448c1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p395l1.C42628a;
import p395l1.InterfaceC42629b;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;

/* compiled from: Focusable.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/b0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/e;", "Landroidx/compose/ui/focus/u;", "<init>", "()V", "Landroidx/compose/ui/focus/r;", "focusProperties", "", "h1", "(Landroidx/compose/ui/focus/r;)V", "", "d", "Z", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", "Ll1/b;", "H1", "()Ll1/b;", "inputModeManager", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.b0 */
/* loaded from: classes.dex */
public final class C1869b0 extends Modifier.AbstractC3066a implements InterfaceC59260e, InterfaceC3139u {

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: H1 */
    private final InterfaceC42629b m6732H1() {
        return (InterfaceC42629b) C59263f.m185257a(this, C3448c1.m14931l());
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3139u
    /* renamed from: h1 */
    public void mo6733h1(@NotNull InterfaceC3136r focusProperties) {
        focusProperties.mo13073r(!C42628a.m134308f(m6732H1().mo134314a(), C42628a.INSTANCE.m134313b()));
    }
}
