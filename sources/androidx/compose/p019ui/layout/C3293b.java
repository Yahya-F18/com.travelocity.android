package androidx.compose.p019ui.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AlignmentLine.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/layout/a;", "", "position1", "position2", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/a;II)I", "Landroidx/compose/ui/layout/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/q;", "()Landroidx/compose/ui/layout/q;", "FirstBaseline", "b", "LastBaseline", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.b */
/* loaded from: classes.dex */
public final class C3293b {

    /* renamed from: a */
    @NotNull
    public static final C3336q f18775a = new C3336q(a.f18777d);

    /* renamed from: b */
    @NotNull
    public static final C3336q f18776b = new C3336q(b.f18778d);

    /* compiled from: AlignmentLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.b$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* renamed from: d */
        public static final a f18777d = new a();

        public a() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return m13972r(num.intValue(), num2.intValue());
        }

        @NotNull
        /* renamed from: r */
        public final Integer m13972r(int i14, int i15) {
            return Integer.valueOf(Math.min(i14, i15));
        }
    }

    /* compiled from: AlignmentLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.b$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* renamed from: d */
        public static final b f18778d = new b();

        public b() {
            super(2, MathKt.class, "max", "max(II)I", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return m13973r(num.intValue(), num2.intValue());
        }

        @NotNull
        /* renamed from: r */
        public final Integer m13973r(int i14, int i15) {
            return Integer.valueOf(Math.max(i14, i15));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C3336q m13969a() {
        return f18775a;
    }

    @NotNull
    /* renamed from: b */
    public static final C3336q m13970b() {
        return f18776b;
    }

    /* renamed from: c */
    public static final int m13971c(@NotNull AbstractC3290a abstractC3290a, int i14, int i15) {
        return abstractC3290a.m13967a().invoke(Integer.valueOf(i14), Integer.valueOf(i15)).intValue();
    }
}
