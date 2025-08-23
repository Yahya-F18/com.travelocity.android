package androidx.compose.p019ui.focus;

import kotlin.Metadata;

/* compiled from: FocusManager.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/focus/m;", "", "", "force", "", "p", "(Z)V", "Landroidx/compose/ui/focus/e;", "focusDirection", "i", "(I)Z", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.m */
/* loaded from: classes.dex */
public interface InterfaceC3127m {
    /* renamed from: e */
    static /* synthetic */ void m13023e(InterfaceC3127m interfaceC3127m, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearFocus");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        interfaceC3127m.mo12901p(z14);
    }

    /* renamed from: i */
    boolean mo12894i(int focusDirection);

    /* renamed from: p */
    void mo12901p(boolean force);
}
