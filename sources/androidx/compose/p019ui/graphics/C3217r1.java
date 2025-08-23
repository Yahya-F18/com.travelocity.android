package androidx.compose.p019ui.graphics;

import android.graphics.Rect;
import android.graphics.RectF;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.C42767p;

/* compiled from: RectHelper.android.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ld1/i;", "Landroid/graphics/Rect;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/i;)Landroid/graphics/Rect;", "Landroid/graphics/RectF;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld1/i;)Landroid/graphics/RectF;", "e", "(Landroid/graphics/Rect;)Ld1/i;", PhoneLaunchActivity.TAG, "(Landroid/graphics/RectF;)Ld1/i;", "Ll2/p;", "b", "(Ll2/p;)Landroid/graphics/Rect;", "d", "(Landroid/graphics/Rect;)Ll2/p;", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.r1 */
/* loaded from: classes.dex */
public final class C3217r1 {
    @Deprecated
    @NotNull
    /* renamed from: a */
    public static final Rect m13551a(@NotNull C21063i c21063i) {
        return new Rect((int) c21063i.m61930o(), (int) c21063i.m61933r(), (int) c21063i.m61931p(), (int) c21063i.m61924i());
    }

    @NotNull
    /* renamed from: b */
    public static final Rect m13552b(@NotNull C42767p c42767p) {
        return new Rect(c42767p.getLeft(), c42767p.getTop(), c42767p.getRight(), c42767p.getBottom());
    }

    @NotNull
    /* renamed from: c */
    public static final RectF m13553c(@NotNull C21063i c21063i) {
        return new RectF(c21063i.m61930o(), c21063i.m61933r(), c21063i.m61931p(), c21063i.m61924i());
    }

    @NotNull
    /* renamed from: d */
    public static final C42767p m13554d(@NotNull Rect rect) {
        return new C42767p(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NotNull
    /* renamed from: e */
    public static final C21063i m13555e(@NotNull Rect rect) {
        return new C21063i(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NotNull
    /* renamed from: f */
    public static final C21063i m13556f(@NotNull RectF rectF) {
        return new C21063i(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
