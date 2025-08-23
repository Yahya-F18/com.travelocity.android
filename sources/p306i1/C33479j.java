package p306i1;

import androidx.compose.p019ui.graphics.BlendModeColorFilter;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3203n1;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: Vector.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u0002*\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0017\u0010\u0016\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012\"\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0018\u0010\u0012\"\u0017\u0010\u001d\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\n\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "other", "", "e", "(JJ)Z", "Landroidx/compose/ui/graphics/j0;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/graphics/j0;)Z", "", "Li1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "EmptyPath", "Landroidx/compose/ui/graphics/h2;", "b", "I", "()I", "DefaultStrokeLineCap", "Landroidx/compose/ui/graphics/i2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "DefaultStrokeLineJoin", "Landroidx/compose/ui/graphics/w;", "getDefaultTintBlendMode", "DefaultTintBlendMode", "J", "getDefaultTintColor", "()J", "DefaultTintColor", "Landroidx/compose/ui/graphics/n1;", "DefaultFillType", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i1.j */
/* loaded from: classes.dex */
public final class C33479j {

    /* renamed from: a */
    @NotNull
    public static final List<AbstractC33474e> f126451a = C41063f.m123527n();

    /* renamed from: b */
    public static final int f126452b = C3180h2.INSTANCE.m13359a();

    /* renamed from: c */
    public static final int f126453c = C3184i2.INSTANCE.m13388b();

    /* renamed from: d */
    public static final int f126454d = C3237w.INSTANCE.m13751z();

    /* renamed from: e */
    public static final long f126455e = Color.INSTANCE.m13137g();

    /* renamed from: f */
    public static final int f126456f = C3203n1.INSTANCE.m13504b();

    /* renamed from: a */
    public static final int m99340a() {
        return f126456f;
    }

    /* renamed from: b */
    public static final int m99341b() {
        return f126452b;
    }

    /* renamed from: c */
    public static final int m99342c() {
        return f126453c;
    }

    @NotNull
    /* renamed from: d */
    public static final List<AbstractC33474e> m99343d() {
        return f126451a;
    }

    /* renamed from: e */
    public static final boolean m99344e(long j14, long j15) {
        return Color.m13127u(j14) == Color.m13127u(j15) && Color.m13126t(j14) == Color.m13126t(j15) && Color.m13124r(j14) == Color.m13124r(j15);
    }

    /* renamed from: f */
    public static final boolean m99345f(C3186j0 c3186j0) {
        if (!(c3186j0 instanceof BlendModeColorFilter)) {
            return c3186j0 == null;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) c3186j0;
        int blendMode = blendModeColorFilter.getBlendMode();
        C3237w.Companion companion = C3237w.INSTANCE;
        return C3237w.m13694E(blendMode, companion.m13751z()) || C3237w.m13694E(blendModeColorFilter.getBlendMode(), companion.m13724B());
    }
}
