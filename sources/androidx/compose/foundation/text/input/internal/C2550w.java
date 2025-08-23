package androidx.compose.foundation.text.input.internal;

import android.view.View;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposeInputMethodManager.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0013\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/w;", "Landroidx/compose/foundation/text/input/internal/t;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "d", "()V", PhoneLaunchActivity.TAG, "e", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.w */
/* loaded from: classes.dex */
public class C2550w extends C2538t {
    public C2550w(@NotNull View view) {
        super(view);
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2495r, androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: d */
    public void mo9586d() {
        m9609h().startStylusHandwriting(getView());
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2495r, androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: e */
    public void mo9587e() {
        m9609h().acceptStylusHandwritingDelegation(getView());
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2495r, androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: f */
    public void mo9588f() {
        m9609h().prepareStylusHandwritingDelegation(getView());
    }
}
