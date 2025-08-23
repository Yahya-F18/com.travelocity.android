package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* compiled from: Animatable.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a+\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007\"\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000b\"\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000f\"\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013¨\u0006\u001d"}, m122960d2 = {"", "initialValue", "visibilityThreshold", "Lv/a;", "Lv/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)Lv/a;", "Lv/m;", "positiveInfinityBounds1D", "Lv/n;", "b", "Lv/n;", "positiveInfinityBounds2D", "Lv/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/o;", "positiveInfinityBounds3D", "Lv/p;", "d", "Lv/p;", "positiveInfinityBounds4D", "e", "negativeInfinityBounds1D", PhoneLaunchActivity.TAG, "negativeInfinityBounds2D", "g", "negativeInfinityBounds3D", "h", "negativeInfinityBounds4D", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.b */
/* loaded from: classes.dex */
public final class C76882b {

    /* renamed from: a */
    @NotNull
    public static final C76926m f312073a = C76946r.m241081a(Float.POSITIVE_INFINITY);

    /* renamed from: b */
    @NotNull
    public static final C76930n f312074b = C76946r.m241082b(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: c */
    @NotNull
    public static final C76934o f312075c = C76946r.m241083c(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d */
    @NotNull
    public static final C76938p f312076d = C76946r.m241084d(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: e */
    @NotNull
    public static final C76926m f312077e = C76946r.m241081a(Float.NEGATIVE_INFINITY);

    /* renamed from: f */
    @NotNull
    public static final C76930n f312078f = C76946r.m241082b(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: g */
    @NotNull
    public static final C76934o f312079g = C76946r.m241083c(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: h */
    @NotNull
    public static final C76938p f312080h = C76946r.m241084d(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    @NotNull
    /* renamed from: a */
    public static final C76878a<Float, C76926m> m240841a(float f14, float f15) {
        return new C76878a<>(Float.valueOf(f14), C76885b2.m240862e(FloatCompanionObject.f160314a), Float.valueOf(f15), null, 8, null);
    }

    /* renamed from: b */
    public static /* synthetic */ C76878a m240842b(float f14, float f15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f15 = 0.01f;
        }
        return m240841a(f14, f15);
    }
}
