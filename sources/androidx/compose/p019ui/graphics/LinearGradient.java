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

/* compiled from: Brush.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\b\u0010!R\u001a\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\t\u0010!R\u001a\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m122960d2 = {"Landroidx/compose/ui/graphics/LinearGradient;", "Landroidx/compose/ui/graphics/b2;", "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "stops", "Ld1/g;", "start", "end", "Landroidx/compose/ui/graphics/k2;", "tileMode", "<init>", "(Ljava/util/List;Ljava/util/List;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ld1/m;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "e", "J", PhoneLaunchActivity.TAG, "I", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class LinearGradient extends AbstractC3156b2 {

    @NotNull
    private final List<Color> colors;

    /* renamed from: e, reason: from kotlin metadata */
    public final List<Float> stops;
    private final long end;

    /* renamed from: f, reason: from kotlin metadata */
    public final int tileMode;
    private final long start;

    public /* synthetic */ LinearGradient(List list, List list2, long j14, long j15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j14, j15, i14);
    }

    @Override // androidx.compose.p019ui.graphics.AbstractC3156b2
    @NotNull
    /* renamed from: b */
    public Shader mo13140b(long size) {
        return C3160c2.m13252a(C21062h.m61909a(C21061g.m61896m(this.start) == Float.POSITIVE_INFINITY ? C21067m.m61968i(size) : C21061g.m61896m(this.start), C21061g.m61897n(this.start) == Float.POSITIVE_INFINITY ? C21067m.m61966g(size) : C21061g.m61897n(this.start)), C21062h.m61909a(C21061g.m61896m(this.end) == Float.POSITIVE_INFINITY ? C21067m.m61968i(size) : C21061g.m61896m(this.end), C21061g.m61897n(this.end) == Float.POSITIVE_INFINITY ? C21067m.m61966g(size) : C21061g.m61897n(this.end)), this.colors, this.stops, this.tileMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinearGradient)) {
            return false;
        }
        LinearGradient linearGradient = (LinearGradient) other;
        return Intrinsics.m123810e(this.colors, linearGradient.colors) && Intrinsics.m123810e(this.stops, linearGradient.stops) && C21061g.m61893j(this.start, linearGradient.start) && C21061g.m61893j(this.end, linearGradient.end) && C3192k2.m13457f(this.tileMode, linearGradient.tileMode);
    }

    public int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List<Float> list = this.stops;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + C21061g.m61898o(this.start)) * 31) + C21061g.m61898o(this.end)) * 31) + C3192k2.m13458g(this.tileMode);
    }

    @NotNull
    public String toString() {
        String str;
        String str2 = "";
        if (C21062h.m61910b(this.start)) {
            str = "start=" + ((Object) C21061g.m61903t(this.start)) + ", ";
        } else {
            str = "";
        }
        if (C21062h.m61910b(this.end)) {
            str2 = "end=" + ((Object) C21061g.m61903t(this.end)) + ", ";
        }
        return "LinearGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) C3192k2.m13459h(this.tileMode)) + ')';
    }

    public LinearGradient(List<Color> list, List<Float> list2, long j14, long j15, int i14) {
        this.colors = list;
        this.stops = list2;
        this.start = j14;
        this.end = j15;
        this.tileMode = i14;
    }
}
