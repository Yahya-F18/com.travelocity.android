package p421m1;

import androidx.collection.C1756h0;
import androidx.collection.C1764l0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HitPathTracker.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0016J%\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u001a\u0010$\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m122960d2 = {"Lm1/f;", "", "Landroidx/compose/ui/layout/w;", "rootCoordinates", "<init>", "(Landroidx/compose/ui/layout/w;)V", "Lm1/w;", "pointerId", "", "Landroidx/compose/ui/Modifier$a;", "pointerInputNodes", "", "prunePointerIdsAndChangesNotInNodesList", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLjava/util/List;Z)V", "Lm1/g;", "internalPointerEvent", "isInBounds", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/g;Z)Z", "b", "()V", "d", "e", "", "Landroidx/collection/l0;", "Lm1/j;", "hitNodes", PhoneLaunchActivity.TAG, "(JLandroidx/collection/l0;)V", "Landroidx/compose/ui/layout/w;", "Lm1/k;", "Lm1/k;", "getRoot$ui_release", "()Lm1/k;", "root", "Landroidx/collection/h0;", "Landroidx/collection/h0;", "hitPointerIdsAndNodes", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m1.f */
/* loaded from: classes.dex */
public final class C45854f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3348w rootCoordinates;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C45864k root = new C45864k();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C1756h0<C1764l0<Node>> hitPointerIdsAndNodes = new C1756h0<>(10);

    public C45854f(@NotNull InterfaceC3348w interfaceC3348w) {
        this.rootCoordinates = interfaceC3348w;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m144409a(long r18, @org.jetbrains.annotations.NotNull java.util.List<? extends androidx.compose.p019ui.Modifier.AbstractC3066a> r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p421m1.C45854f.m144409a(long, java.util.List, boolean):void");
    }

    /* renamed from: b */
    public final void m144410b() {
        this.root.m144466c();
    }

    /* renamed from: c */
    public final boolean m144411c(@NotNull C45856g internalPointerEvent, boolean isInBounds) {
        if (this.root.mo144455a(internalPointerEvent.m144418b(), this.rootCoordinates, internalPointerEvent, isInBounds)) {
            return this.root.mo144458e(internalPointerEvent) || this.root.mo144459f(internalPointerEvent.m144418b(), this.rootCoordinates, internalPointerEvent, isInBounds);
        }
        return false;
    }

    /* renamed from: d */
    public final void m144412d() {
        this.root.mo144457d();
        m144410b();
    }

    /* renamed from: e */
    public final void m144413e() {
        this.root.m144468h();
    }

    /* renamed from: f */
    public final void m144414f(long pointerId, C1764l0<Node> hitNodes) {
        this.root.mo144460i(pointerId, hitNodes);
    }
}
