package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;

/* compiled from: Brush.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u00020\u00048\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0012\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/graphics/b0;", "", "<init>", "()V", "Ld1/m;", "size", "Landroidx/compose/ui/graphics/j1;", "p", "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLandroidx/compose/ui/graphics/j1;F)V", "J", "getIntrinsicSize-NH-jbRc", "()J", "intrinsicSize", "b", "Landroidx/compose/ui/graphics/b2;", "Landroidx/compose/ui/graphics/SolidColor;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC3154b0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final long intrinsicSize;

    /* compiled from: Brush.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u000f\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\\\u0010\u0019\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ>\u0010\u001d\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0018J\\\u0010\u001e\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001aJ*\u0010 \u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u001f\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/graphics/b0$a;", "", "<init>", "()V", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/Color;", "colorStops", "Ld1/g;", "start", "end", "Landroidx/compose/ui/graphics/k2;", "tileMode", "Landroidx/compose/ui/graphics/b0;", PhoneLaunchActivity.TAG, "([Lkotlin/Pair;JJI)Landroidx/compose/ui/graphics/b0;", "", "colors", "e", "(Ljava/util/List;JJI)Landroidx/compose/ui/graphics/b0;", "startX", "endX", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;FFI)Landroidx/compose/ui/graphics/b0;", "b", "([Lkotlin/Pair;FFI)Landroidx/compose/ui/graphics/b0;", "startY", "endY", "k", "l", "center", "i", "(Ljava/util/List;J)Landroidx/compose/ui/graphics/b0;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.graphics.b0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ AbstractC3154b0 m13216c(Companion companion, List list, float f14, float f15, int i14, int i15, Object obj) {
            if ((i15 & 2) != 0) {
                f14 = 0.0f;
            }
            if ((i15 & 4) != 0) {
                f15 = Float.POSITIVE_INFINITY;
            }
            if ((i15 & 8) != 0) {
                i14 = C3192k2.INSTANCE.m13460a();
            }
            return companion.m13223a(list, f14, f15, i14);
        }

        /* renamed from: d */
        public static /* synthetic */ AbstractC3154b0 m13217d(Companion companion, Pair[] pairArr, float f14, float f15, int i14, int i15, Object obj) {
            if ((i15 & 2) != 0) {
                f14 = 0.0f;
            }
            if ((i15 & 4) != 0) {
                f15 = Float.POSITIVE_INFINITY;
            }
            if ((i15 & 8) != 0) {
                i14 = C3192k2.INSTANCE.m13460a();
            }
            return companion.m13224b(pairArr, f14, f15, i14);
        }

        /* renamed from: g */
        public static /* synthetic */ AbstractC3154b0 m13218g(Companion companion, List list, long j14, long j15, int i14, int i15, Object obj) {
            if ((i15 & 2) != 0) {
                j14 = C21061g.INSTANCE.m61908c();
            }
            long j16 = j14;
            if ((i15 & 4) != 0) {
                j15 = C21061g.INSTANCE.m61906a();
            }
            long j17 = j15;
            if ((i15 & 8) != 0) {
                i14 = C3192k2.INSTANCE.m13460a();
            }
            return companion.m13225e(list, j16, j17, i14);
        }

        /* renamed from: h */
        public static /* synthetic */ AbstractC3154b0 m13219h(Companion companion, Pair[] pairArr, long j14, long j15, int i14, int i15, Object obj) {
            if ((i15 & 2) != 0) {
                j14 = C21061g.INSTANCE.m61908c();
            }
            long j16 = j14;
            if ((i15 & 4) != 0) {
                j15 = C21061g.INSTANCE.m61906a();
            }
            long j17 = j15;
            if ((i15 & 8) != 0) {
                i14 = C3192k2.INSTANCE.m13460a();
            }
            return companion.m13226f(pairArr, j16, j17, i14);
        }

        /* renamed from: j */
        public static /* synthetic */ AbstractC3154b0 m13220j(Companion companion, List list, long j14, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                j14 = C21061g.INSTANCE.m61907b();
            }
            return companion.m13227i(list, j14);
        }

        /* renamed from: m */
        public static /* synthetic */ AbstractC3154b0 m13221m(Companion companion, List list, float f14, float f15, int i14, int i15, Object obj) {
            if ((i15 & 2) != 0) {
                f14 = 0.0f;
            }
            if ((i15 & 4) != 0) {
                f15 = Float.POSITIVE_INFINITY;
            }
            if ((i15 & 8) != 0) {
                i14 = C3192k2.INSTANCE.m13460a();
            }
            return companion.m13228k(list, f14, f15, i14);
        }

        /* renamed from: n */
        public static /* synthetic */ AbstractC3154b0 m13222n(Companion companion, Pair[] pairArr, float f14, float f15, int i14, int i15, Object obj) {
            if ((i15 & 2) != 0) {
                f14 = 0.0f;
            }
            if ((i15 & 4) != 0) {
                f15 = Float.POSITIVE_INFINITY;
            }
            if ((i15 & 8) != 0) {
                i14 = C3192k2.INSTANCE.m13460a();
            }
            return companion.m13229l(pairArr, f14, f15, i14);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC3154b0 m13223a(@NotNull List<Color> colors, float startX, float endX, int tileMode) {
            return m13225e(colors, C21062h.m61909a(startX, 0.0f), C21062h.m61909a(endX, 0.0f), tileMode);
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC3154b0 m13224b(@NotNull Pair<Float, Color>[] colorStops, float startX, float endX, int tileMode) {
            return m13226f((Pair[]) Arrays.copyOf(colorStops, colorStops.length), C21062h.m61909a(startX, 0.0f), C21062h.m61909a(endX, 0.0f), tileMode);
        }

        @NotNull
        /* renamed from: e */
        public final AbstractC3154b0 m13225e(@NotNull List<Color> colors, long start, long end, int tileMode) {
            return new LinearGradient(colors, null, start, end, tileMode, null);
        }

        @NotNull
        /* renamed from: f */
        public final AbstractC3154b0 m13226f(@NotNull Pair<Float, Color>[] colorStops, long start, long end, int tileMode) {
            ArrayList arrayList = new ArrayList(colorStops.length);
            for (Pair<Float, Color> pair : colorStops) {
                arrayList.add(Color.m13116j(pair.m122971f().getValue()));
            }
            ArrayList arrayList2 = new ArrayList(colorStops.length);
            for (Pair<Float, Color> pair2 : colorStops) {
                arrayList2.add(Float.valueOf(pair2.m122970e().floatValue()));
            }
            return new LinearGradient(arrayList, arrayList2, start, end, tileMode, null);
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC3154b0 m13227i(@NotNull List<Color> colors, long center) {
            return new C3188j2(center, colors, null, null);
        }

        @NotNull
        /* renamed from: k */
        public final AbstractC3154b0 m13228k(@NotNull List<Color> colors, float startY, float endY, int tileMode) {
            return m13225e(colors, C21062h.m61909a(0.0f, startY), C21062h.m61909a(0.0f, endY), tileMode);
        }

        @NotNull
        /* renamed from: l */
        public final AbstractC3154b0 m13229l(@NotNull Pair<Float, Color>[] colorStops, float startY, float endY, int tileMode) {
            return m13226f((Pair[]) Arrays.copyOf(colorStops, colorStops.length), C21062h.m61909a(0.0f, startY), C21062h.m61909a(0.0f, endY), tileMode);
        }

        public Companion() {
        }
    }

    public /* synthetic */ AbstractC3154b0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract void mo13141a(long size, @NotNull InterfaceC3187j1 p14, float alpha);

    public AbstractC3154b0() {
        this.intrinsicSize = C21067m.INSTANCE.m61974a();
    }
}
