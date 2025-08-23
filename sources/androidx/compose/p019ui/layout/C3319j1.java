package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: MeasureScope.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/layout/j1;", "Landroidx/compose/ui/layout/c1$a;", "", "parentWidth", "Ll2/t;", "parentLayoutDirection", "<init>", "(ILl2/t;)V", "b", "I", PhoneLaunchActivity.TAG, "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/t;", "e", "()Ll2/t;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.j1 */
/* loaded from: classes.dex */
public final class C3319j1 extends AbstractC3298c1.a {

    /* renamed from: b, reason: from kotlin metadata */
    public final int parentWidth;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC42771t parentLayoutDirection;

    public C3319j1(int i14, @NotNull EnumC42771t enumC42771t) {
        this.parentWidth = i14;
        this.parentLayoutDirection = enumC42771t;
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    @NotNull
    /* renamed from: e, reason: from getter */
    public EnumC42771t getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    /* renamed from: f, reason: from getter */
    public int getParentWidth() {
        return this.parentWidth;
    }
}
