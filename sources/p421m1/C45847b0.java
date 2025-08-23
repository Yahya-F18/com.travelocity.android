package p421m1;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.C59296r;

/* compiled from: PointerInputEventProcessor.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m122960d2 = {"Lm1/b0;", "", "Landroidx/compose/ui/node/LayoutNode;", "root", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Lm1/z;", "pointerEvent", "Lm1/j0;", "positionCalculator", "", "isInBounds", "Lm1/k0;", "b", "(Lm1/z;Lm1/j0;Z)I", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "Lm1/f;", "Lm1/f;", "hitPathTracker", "Lm1/y;", "Lm1/y;", "pointerInputChangeEventProducer", "Lp1/r;", "d", "Lp1/r;", "hitResult", "e", "Z", "isProcessing", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m1.b0 */
/* loaded from: classes.dex */
public final class C45847b0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode root;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C45854f hitPathTracker;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C45884y pointerInputChangeEventProducer = new C45884y();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C59296r hitResult = new C59296r();

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isProcessing;

    public C45847b0(@NotNull LayoutNode layoutNode) {
        this.root = layoutNode;
        this.hitPathTracker = new C45854f(layoutNode.mo13975H());
    }

    /* renamed from: a */
    public final void m144386a() {
        this.hitPathTracker.m144410b();
    }

    /* renamed from: b */
    public final int m144387b(@NotNull C45885z pointerEvent, @NotNull InterfaceC45863j0 positionCalculator, boolean isInBounds) {
        boolean z14;
        if (this.isProcessing) {
            return C45849c0.m144398a(false, false);
        }
        boolean z15 = true;
        try {
            this.isProcessing = true;
            C45856g c45856gM144586b = this.pointerInputChangeEventProducer.m144586b(pointerEvent, positionCalculator);
            int iM6291l = c45856gM144586b.m144418b().m6291l();
            for (int i14 = 0; i14 < iM6291l; i14++) {
                PointerInputChange pointerInputChangeM6292m = c45856gM144586b.m144418b().m6292m(i14);
                if (!pointerInputChangeM6292m.getPressed() && !pointerInputChangeM6292m.getPreviousPressed()) {
                }
                z14 = false;
                break;
            }
            z14 = true;
            int iM6291l2 = c45856gM144586b.m144418b().m6291l();
            for (int i15 = 0; i15 < iM6291l2; i15++) {
                PointerInputChange pointerInputChangeM6292m2 = c45856gM144586b.m144418b().m6292m(i15);
                if (z14 || C45870n.m144488b(pointerInputChangeM6292m2)) {
                    LayoutNode.m14187A0(this.root, pointerInputChangeM6292m2.getPosition(), this.hitResult, C45861i0.m144447g(pointerInputChangeM6292m2.getType(), C45861i0.INSTANCE.m144453d()), false, 8, null);
                    if (!this.hitResult.isEmpty()) {
                        this.hitPathTracker.m144409a(pointerInputChangeM6292m2.getId(), this.hitResult, C45870n.m144488b(pointerInputChangeM6292m2));
                        this.hitResult.clear();
                    }
                }
            }
            this.hitPathTracker.m144413e();
            boolean zM144411c = this.hitPathTracker.m144411c(c45856gM144586b, isInBounds);
            if (c45856gM144586b.getSuppressMovementConsumption()) {
                z15 = false;
            } else {
                int iM6291l3 = c45856gM144586b.m144418b().m6291l();
                for (int i16 = 0; i16 < iM6291l3; i16++) {
                    PointerInputChange pointerInputChangeM6292m3 = c45856gM144586b.m144418b().m6292m(i16);
                    if (C45870n.m144497k(pointerInputChangeM6292m3) && pointerInputChangeM6292m3.m144584p()) {
                        break;
                    }
                }
                z15 = false;
            }
            int iM144398a = C45849c0.m144398a(zM144411c, z15);
            this.isProcessing = false;
            return iM144398a;
        } catch (Throwable th4) {
            this.isProcessing = false;
            throw th4;
        }
    }

    /* renamed from: c */
    public final void m144388c() {
        if (this.isProcessing) {
            return;
        }
        this.pointerInputChangeEventProducer.m144585a();
        this.hitPathTracker.m144412d();
    }
}
