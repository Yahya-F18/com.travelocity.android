package p501p1;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: OnPositionedDispatcher.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R \u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lp1/v0;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Landroidx/compose/ui/node/LayoutNode;", "node", "", "d", "(Landroidx/compose/ui/node/LayoutNode;)V", PhoneLaunchActivity.TAG, "rootNode", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "layoutNode", "b", "Lp0/b;", "Lp0/b;", "layoutNodes", "", "[Landroidx/compose/ui/node/LayoutNode;", "cachedNodes", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.v0 */
/* loaded from: classes.dex */
public final class C59305v0 {

    /* renamed from: d */
    public static final int f235626d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<LayoutNode> layoutNodes = new C59138b<>(new LayoutNode[16], 0);

    /* renamed from: b, reason: from kotlin metadata */
    public LayoutNode[] cachedNodes;

    /* renamed from: a */
    public final void m185466a() {
        this.layoutNodes.m185065D(Companion.C90037a.f235629d);
        int size = this.layoutNodes.getSize();
        LayoutNode[] layoutNodeArr = this.cachedNodes;
        if (layoutNodeArr == null || layoutNodeArr.length < size) {
            layoutNodeArr = new LayoutNode[Math.max(16, this.layoutNodes.getSize())];
        }
        this.cachedNodes = null;
        for (int i14 = 0; i14 < size; i14++) {
            layoutNodeArr[i14] = this.layoutNodes.m185078p()[i14];
        }
        this.layoutNodes.m185073k();
        while (true) {
            size--;
            if (-1 >= size) {
                this.cachedNodes = layoutNodeArr;
                return;
            }
            LayoutNode layoutNode = layoutNodeArr[size];
            Intrinsics.m123812g(layoutNode);
            if (layoutNode.getNeedsOnPositionedDispatch()) {
                m185467b(layoutNode);
            }
        }
    }

    /* renamed from: b */
    public final void m185467b(LayoutNode layoutNode) {
        layoutNode.m14319y();
        int i14 = 0;
        layoutNode.m14221H1(false);
        C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
        int size = c59138bM14320y0.getSize();
        if (size > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            do {
                m185467b(layoutNodeArrM185078p[i14]);
                i14++;
            } while (i14 < size);
        }
    }

    /* renamed from: c */
    public final boolean m185468c() {
        return this.layoutNodes.m185082t();
    }

    /* renamed from: d */
    public final void m185469d(@NotNull LayoutNode node) {
        this.layoutNodes.m185067c(node);
        node.m14221H1(true);
    }

    /* renamed from: e */
    public final void m185470e(@NotNull LayoutNode rootNode) {
        this.layoutNodes.m185073k();
        this.layoutNodes.m185067c(rootNode);
        rootNode.m14221H1(true);
    }

    /* renamed from: f */
    public final void m185471f(@NotNull LayoutNode node) {
        this.layoutNodes.m185085w(node);
    }
}
