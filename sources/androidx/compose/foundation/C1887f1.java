package androidx.compose.foundation;

import android.widget.Magnifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42770s;

/* compiled from: PlatformMagnifier.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001a\u0010\u0010\u001a\u00020\r8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/f1;", "Landroidx/compose/foundation/d1;", "Landroid/widget/Magnifier;", "magnifier", "<init>", "(Landroid/widget/Magnifier;)V", "", "d", "()V", "dismiss", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/widget/Magnifier;", "()Landroid/widget/Magnifier;", "Ll2/r;", "b", "()J", "size", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.f1 */
/* loaded from: classes.dex */
public class C1887f1 implements InterfaceC1876d1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Magnifier magnifier;

    public C1887f1(@NotNull Magnifier magnifier) {
        this.magnifier = magnifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Magnifier getMagnifier() {
        return this.magnifier;
    }

    @Override // androidx.compose.foundation.InterfaceC1876d1
    /* renamed from: b */
    public long mo6744b() {
        return C42770s.m134851a(this.magnifier.getWidth(), this.magnifier.getHeight());
    }

    @Override // androidx.compose.foundation.InterfaceC1876d1
    /* renamed from: d */
    public void mo6746d() {
        this.magnifier.update();
    }

    @Override // androidx.compose.foundation.InterfaceC1876d1
    public void dismiss() {
        this.magnifier.dismiss();
    }
}
