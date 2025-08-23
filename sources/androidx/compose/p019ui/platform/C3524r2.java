package androidx.compose.p019ui.platform;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59268g1;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: TestTag.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/platform/r2;", "Landroidx/compose/ui/Modifier$a;", "Lp1/g1;", "", "tag", "<init>", "(Ljava/lang/String;)V", "Lv1/w;", "", "applySemantics", "(Lv1/w;)V", "d", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "H1", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.r2 */
/* loaded from: classes.dex */
public final class C3524r2 extends Modifier.AbstractC3066a implements InterfaceC59268g1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String tag;

    public C3524r2(@NotNull String str) {
        this.tag = str;
    }

    /* renamed from: H1 */
    public final void m15216H1(@NotNull String str) {
        this.tag = str;
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        C77035t.m241666u0(interfaceC77038w, this.tag);
    }
}
