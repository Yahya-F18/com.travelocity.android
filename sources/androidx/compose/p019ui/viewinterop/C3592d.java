package androidx.compose.p019ui.viewinterop;

import android.view.View;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: AndroidViewHolder.android.kt */
@Metadata(m122959d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u0010\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Landroid/view/View;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PhoneLaunchActivity.TAG, "(Landroid/view/View;Landroidx/compose/ui/node/LayoutNode;)V", "", "", "g", "(I)F", "h", "(F)F", "type", "Landroidx/compose/ui/input/nestedscroll/f;", "i", "(I)I", "androidx/compose/ui/viewinterop/d$a", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/viewinterop/d$a;", "NoOpScrollConnection", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.viewinterop.d */
/* loaded from: classes.dex */
public final class C3592d {

    /* renamed from: a */
    @NotNull
    public static final a f20002a = new a();

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"androidx/compose/ui/viewinterop/d$a", "Landroidx/compose/ui/input/nestedscroll/a;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.d$a */
    public static final class a implements InterfaceC3261a {
    }

    /* renamed from: f */
    public static final void m15448f(View view, LayoutNode layoutNode) {
        long jM14161f = C3350x.m14161f(layoutNode.mo13975H());
        int iRound = Math.round(C21061g.m61896m(jM14161f));
        int iRound2 = Math.round(C21061g.m61897n(jM14161f));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }

    /* renamed from: g */
    public static final float m15449g(int i14) {
        return i14 * (-1);
    }

    /* renamed from: h */
    public static final float m15450h(float f14) {
        return f14 * (-1.0f);
    }

    /* renamed from: i */
    public static final int m15451i(int i14) {
        return i14 == 0 ? C3266f.INSTANCE.m13870d() : C3266f.INSTANCE.m13869c();
    }
}
