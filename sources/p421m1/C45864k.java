package p421m1;

import androidx.collection.C1764l0;
import androidx.collection.C1789y;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: HitPathTracker.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0003J%\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f8\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lm1/k;", "", "<init>", "()V", "Landroidx/collection/y;", "Lm1/x;", "changes", "Landroidx/compose/ui/layout/w;", "parentCoordinates", "Lm1/g;", "internalPointerEvent", "", "isInBounds", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/collection/y;Landroidx/compose/ui/layout/w;Lm1/g;Z)Z", PhoneLaunchActivity.TAG, "e", "(Lm1/g;)Z", "", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "pointerIdValue", "Landroidx/collection/l0;", "Lm1/j;", "hitNodes", "i", "(JLandroidx/collection/l0;)V", "h", "b", "(Lm1/g;)V", "Lp0/b;", "Lp0/b;", "g", "()Lp0/b;", "children", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m1.k */
/* loaded from: classes.dex */
public class C45864k {

    /* renamed from: b */
    public static final int f184201b = C59138b.f235149g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<Node> children = new C59138b<>(new Node[16], 0);

    /* renamed from: a */
    public boolean mo144455a(@NotNull C1789y<PointerInputChange> changes, @NotNull InterfaceC3348w parentCoordinates, @NotNull C45856g internalPointerEvent, boolean isInBounds) {
        C59138b<Node> c59138b = this.children;
        int size = c59138b.getSize();
        if (size <= 0) {
            return false;
        }
        Node[] c45862jArrM185078p = c59138b.m185078p();
        int i14 = 0;
        boolean z14 = false;
        do {
            z14 = c45862jArrM185078p[i14].mo144455a(changes, parentCoordinates, internalPointerEvent, isInBounds) || z14;
            i14++;
        } while (i14 < size);
        return z14;
    }

    /* renamed from: b */
    public void mo144456b(@NotNull C45856g internalPointerEvent) {
        int size = this.children.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (this.children.m185078p()[size].getPointerIds().m167745g()) {
                this.children.m185087y(size);
            }
        }
    }

    /* renamed from: c */
    public final void m144466c() {
        this.children.m185073k();
    }

    /* renamed from: d */
    public void mo144457d() {
        C59138b<Node> c59138b = this.children;
        int size = c59138b.getSize();
        if (size > 0) {
            Node[] c45862jArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                c45862jArrM185078p[i14].mo144457d();
                i14++;
            } while (i14 < size);
        }
    }

    /* renamed from: e */
    public boolean mo144458e(@NotNull C45856g internalPointerEvent) {
        C59138b<Node> c59138b = this.children;
        int size = c59138b.getSize();
        boolean z14 = false;
        if (size > 0) {
            Node[] c45862jArrM185078p = c59138b.m185078p();
            int i14 = 0;
            boolean z15 = false;
            do {
                z15 = c45862jArrM185078p[i14].mo144458e(internalPointerEvent) || z15;
                i14++;
            } while (i14 < size);
            z14 = z15;
        }
        mo144456b(internalPointerEvent);
        return z14;
    }

    /* renamed from: f */
    public boolean mo144459f(@NotNull C1789y<PointerInputChange> changes, @NotNull InterfaceC3348w parentCoordinates, @NotNull C45856g internalPointerEvent, boolean isInBounds) {
        C59138b<Node> c59138b = this.children;
        int size = c59138b.getSize();
        if (size <= 0) {
            return false;
        }
        Node[] c45862jArrM185078p = c59138b.m185078p();
        int i14 = 0;
        boolean z14 = false;
        do {
            z14 = c45862jArrM185078p[i14].mo144459f(changes, parentCoordinates, internalPointerEvent, isInBounds) || z14;
            i14++;
        } while (i14 < size);
        return z14;
    }

    @NotNull
    /* renamed from: g */
    public final C59138b<Node> m144467g() {
        return this.children;
    }

    /* renamed from: h */
    public final void m144468h() {
        int i14 = 0;
        while (i14 < this.children.getSize()) {
            Node c45862j = this.children.m185078p()[i14];
            if (c45862j.getPointerInputFilter().getIsAttached()) {
                i14++;
                c45862j.m144468h();
            } else {
                c45862j.mo144457d();
                this.children.m185087y(i14);
            }
        }
    }

    /* renamed from: i */
    public void mo144460i(long pointerIdValue, @NotNull C1764l0<Node> hitNodes) {
        C59138b<Node> c59138b = this.children;
        int size = c59138b.getSize();
        if (size > 0) {
            Node[] c45862jArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                c45862jArrM185078p[i14].mo144460i(pointerIdValue, hitNodes);
                i14++;
            } while (i14 < size);
        }
    }
}
