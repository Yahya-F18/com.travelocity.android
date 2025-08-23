package p501p1;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DepthSortedSet.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lp1/l;", "", "", "extraAssertions", "<init>", "(Z)V", "Landroidx/compose/ui/node/LayoutNode;", "node", "affectsLookahead", "e", "(Landroidx/compose/ui/node/LayoutNode;Z)Z", "d", "(Landroidx/compose/ui/node/LayoutNode;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Z)V", "i", PhoneLaunchActivity.TAG, "()Z", "g", "(Z)Z", "h", "Lp1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp1/k;", "lookaheadSet", "b", "set", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.l */
/* loaded from: classes.dex */
public final class C59281l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59278k lookaheadSet;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C59278k set;

    public C59281l(boolean z14) {
        this.lookaheadSet = new C59278k(z14);
        this.set = new C59278k(z14);
    }

    /* renamed from: c */
    public final void m185315c(@NotNull LayoutNode node, boolean affectsLookahead) {
        if (affectsLookahead) {
            this.lookaheadSet.m185295a(node);
            this.set.m185295a(node);
        } else {
            if (this.lookaheadSet.m185296b(node)) {
                return;
            }
            this.set.m185295a(node);
        }
    }

    /* renamed from: d */
    public final boolean m185316d(@NotNull LayoutNode node) {
        return this.lookaheadSet.m185296b(node) || this.set.m185296b(node);
    }

    /* renamed from: e */
    public final boolean m185317e(@NotNull LayoutNode node, boolean affectsLookahead) {
        boolean zM185296b = this.lookaheadSet.m185296b(node);
        return affectsLookahead ? zM185296b : zM185296b || this.set.m185296b(node);
    }

    /* renamed from: f */
    public final boolean m185318f() {
        return this.set.m185298d() && this.lookaheadSet.m185298d();
    }

    /* renamed from: g */
    public final boolean m185319g(boolean affectsLookahead) {
        return (affectsLookahead ? this.lookaheadSet : this.set).m185298d();
    }

    /* renamed from: h */
    public final boolean m185320h() {
        return !m185318f();
    }

    /* renamed from: i */
    public final boolean m185321i(@NotNull LayoutNode node) {
        return this.set.m185300f(node) || this.lookaheadSet.m185300f(node);
    }
}
