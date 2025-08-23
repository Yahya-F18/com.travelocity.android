package androidx.compose.p019ui.graphics;

import android.graphics.Shader;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;

/* compiled from: Brush.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/graphics/j2;", "Landroidx/compose/ui/graphics/b2;", "Ld1/g;", "center", "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "stops", "<init>", "(JLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ld1/m;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "J", PhoneLaunchActivity.TAG, "Ljava/util/List;", "g", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.j2 */
/* loaded from: classes.dex */
public final class C3188j2 extends AbstractC3156b2 {

    /* renamed from: e, reason: from kotlin metadata */
    public final long center;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<Color> colors;

    /* renamed from: g, reason: from kotlin metadata */
    public final List<Float> stops;

    public /* synthetic */ C3188j2(long j14, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, list, list2);
    }

    @Override // androidx.compose.p019ui.graphics.AbstractC3156b2
    @NotNull
    /* renamed from: b */
    public Shader mo13140b(long size) {
        long jM61909a;
        if (C21062h.m61912d(this.center)) {
            jM61909a = C21068n.m61977b(size);
        } else {
            jM61909a = C21062h.m61909a(C21061g.m61896m(this.center) == Float.POSITIVE_INFINITY ? C21067m.m61968i(size) : C21061g.m61896m(this.center), C21061g.m61897n(this.center) == Float.POSITIVE_INFINITY ? C21067m.m61966g(size) : C21061g.m61897n(this.center));
        }
        return C3160c2.m13254c(jM61909a, this.colors, this.stops);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C3188j2)) {
            return false;
        }
        C3188j2 c3188j2 = (C3188j2) other;
        return C21061g.m61893j(this.center, c3188j2.center) && Intrinsics.m123810e(this.colors, c3188j2.colors) && Intrinsics.m123810e(this.stops, c3188j2.stops);
    }

    public int hashCode() {
        int iM61898o = ((C21061g.m61898o(this.center) * 31) + this.colors.hashCode()) * 31;
        List<Float> list = this.stops;
        return iM61898o + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str;
        if (C21062h.m61911c(this.center)) {
            str = "center=" + ((Object) C21061g.m61903t(this.center)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.colors + ", stops=" + this.stops + ')';
    }

    public C3188j2(long j14, List<Color> list, List<Float> list2) {
        this.center = j14;
        this.colors = list;
        this.stops = list2;
    }
}
