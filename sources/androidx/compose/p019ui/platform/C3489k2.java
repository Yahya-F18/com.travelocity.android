package androidx.compose.p019ui.platform;

import androidx.compose.p019ui.semantics.ScrollAxisRange;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59309x0;

/* compiled from: SemanticsUtils.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b\u0015\u0010 R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\u0011\u0010\u001f\"\u0004\b!\u0010 R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Landroidx/compose/ui/platform/k2;", "Lp1/x0;", "", "semanticsNodeId", "", "allScopes", "", "oldXValue", "oldYValue", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "horizontalScrollAxisRange", "verticalScrollAxisRange", "<init>", "(ILjava/util/List;Ljava/lang/Float;Ljava/lang/Float;Landroidx/compose/ui/semantics/ScrollAxisRange;Landroidx/compose/ui/semantics/ScrollAxisRange;)V", "d", "I", "()I", "e", "Ljava/util/List;", "getAllScopes", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ljava/lang/Float;", "b", "()Ljava/lang/Float;", "g", "(Ljava/lang/Float;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Landroidx/compose/ui/semantics/ScrollAxisRange;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/semantics/ScrollAxisRange;", "(Landroidx/compose/ui/semantics/ScrollAxisRange;)V", "i", "", "d0", "()Z", "isValidOwnerScope", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.k2 */
/* loaded from: classes.dex */
public final class C3489k2 implements InterfaceC59309x0 {

    /* renamed from: d, reason: from kotlin metadata */
    public final int semanticsNodeId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<C3489k2> allScopes;

    /* renamed from: f, reason: from kotlin metadata */
    public Float oldXValue;

    /* renamed from: g, reason: from kotlin metadata */
    public Float oldYValue;

    /* renamed from: h, reason: from kotlin metadata */
    public ScrollAxisRange horizontalScrollAxisRange;

    /* renamed from: i, reason: from kotlin metadata */
    public ScrollAxisRange verticalScrollAxisRange;

    public C3489k2(int i14, @NotNull List<C3489k2> list, Float f14, Float f15, ScrollAxisRange scrollAxisRange, ScrollAxisRange scrollAxisRange2) {
        this.semanticsNodeId = i14;
        this.allScopes = list;
        this.oldXValue = f14;
        this.oldYValue = f15;
        this.horizontalScrollAxisRange = scrollAxisRange;
        this.verticalScrollAxisRange = scrollAxisRange2;
    }

    /* renamed from: a, reason: from getter */
    public final ScrollAxisRange getHorizontalScrollAxisRange() {
        return this.horizontalScrollAxisRange;
    }

    /* renamed from: b, reason: from getter */
    public final Float getOldXValue() {
        return this.oldXValue;
    }

    /* renamed from: c, reason: from getter */
    public final Float getOldYValue() {
        return this.oldYValue;
    }

    /* renamed from: d, reason: from getter */
    public final int getSemanticsNodeId() {
        return this.semanticsNodeId;
    }

    @Override // p501p1.InterfaceC59309x0
    /* renamed from: d0 */
    public boolean mo14271d0() {
        return this.allScopes.contains(this);
    }

    /* renamed from: e, reason: from getter */
    public final ScrollAxisRange getVerticalScrollAxisRange() {
        return this.verticalScrollAxisRange;
    }

    /* renamed from: f */
    public final void m15116f(ScrollAxisRange scrollAxisRange) {
        this.horizontalScrollAxisRange = scrollAxisRange;
    }

    /* renamed from: g */
    public final void m15117g(Float f14) {
        this.oldXValue = f14;
    }

    /* renamed from: h */
    public final void m15118h(Float f14) {
        this.oldYValue = f14;
    }

    /* renamed from: i */
    public final void m15119i(ScrollAxisRange scrollAxisRange) {
        this.verticalScrollAxisRange = scrollAxisRange;
    }
}
