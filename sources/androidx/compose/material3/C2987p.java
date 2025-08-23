package androidx.compose.material3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p394l0.EnumC42542c;
import p394l0.EnumC42553n;
import p394l0.EnumC42562w;
import p396l2.C42759h;

/* compiled from: ExpressiveNavigationBar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007\"\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007\"\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0007\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018\"\u0014\u0010\u001f\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018\"\u0014\u0010!\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0018\"\u0014\u0010#\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0007\"\u001a\u0010'\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u0007\u001a\u0004\b%\u0010&\"\u001a\u0010*\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010\u0007\u001a\u0004\b)\u0010&\"\u001a\u0010-\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010&\"\u001a\u00100\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010\u0007\u001a\u0004\b/\u0010&\"\u001a\u00103\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u0010&\"\u001a\u00106\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010\u0007\u001a\u0004\b5\u0010&\"\u001a\u00109\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010\u0007\u001a\u0004\b8\u0010&¨\u0006:"}, m122960d2 = {"", "itemsCount", "barWidth", "b", "(II)I", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "IconSize", "TopIconItemActiveIndicatorWidth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "TopIconItemActiveIndicatorHeight", "d", "StartIconItemActiveIndicatorHeight", "Ll0/w;", "e", "Ll0/w;", "LabelTextFont", "Ll0/n;", PhoneLaunchActivity.TAG, "Ll0/n;", "ActiveIndicatorShape", "Ll0/c;", "g", "Ll0/c;", "ActiveIconColor", "h", "ActiveLabelTextColor", "i", "ActiveIndicatorColor", "j", "InactiveIconColor", "k", "InactiveLabelTextColor", "l", "NavigationBarHeight", "m", "getTopIconItemVerticalPadding", "()F", "TopIconItemVerticalPadding", "n", "getTopIconIndicatorVerticalPadding", "TopIconIndicatorVerticalPadding", "o", "getTopIconIndicatorHorizontalPadding", "TopIconIndicatorHorizontalPadding", "p", "getStartIconIndicatorVerticalPadding", "StartIconIndicatorVerticalPadding", "q", "getTopIconIndicatorToLabelPadding", "TopIconIndicatorToLabelPadding", "r", "getStartIconIndicatorHorizontalPadding", "StartIconIndicatorHorizontalPadding", "s", "getStartIconToLabelPadding", "StartIconToLabelPadding", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.p */
/* loaded from: classes.dex */
public final class C2987p {

    /* renamed from: a */
    public static final float f17262a;

    /* renamed from: b */
    public static final float f17263b;

    /* renamed from: c */
    public static final float f17264c;

    /* renamed from: d */
    public static final float f17265d;

    /* renamed from: e */
    @NotNull
    public static final EnumC42562w f17266e;

    /* renamed from: f */
    @NotNull
    public static final EnumC42553n f17267f;

    /* renamed from: g */
    @NotNull
    public static final EnumC42542c f17268g;

    /* renamed from: h */
    @NotNull
    public static final EnumC42542c f17269h;

    /* renamed from: i */
    @NotNull
    public static final EnumC42542c f17270i;

    /* renamed from: j */
    @NotNull
    public static final EnumC42542c f17271j;

    /* renamed from: k */
    @NotNull
    public static final EnumC42542c f17272k;

    /* renamed from: l */
    public static final float f17273l;

    /* renamed from: m */
    public static final float f17274m;

    /* renamed from: n */
    public static final float f17275n;

    /* renamed from: o */
    public static final float f17276o;

    /* renamed from: p */
    public static final float f17277p;

    /* renamed from: q */
    public static final float f17278q;

    /* renamed from: r */
    public static final float f17279r;

    /* renamed from: s */
    public static final float f17280s;

    static {
        float fM134762p = C42759h.m134762p((float) 24.0d);
        f17262a = fM134762p;
        float fM134762p2 = C42759h.m134762p(56);
        f17263b = fM134762p2;
        float fM134762p3 = C42759h.m134762p(32);
        f17264c = fM134762p3;
        float fM134762p4 = C42759h.m134762p(40);
        f17265d = fM134762p4;
        f17266e = EnumC42562w.LabelMedium;
        f17267f = EnumC42553n.CornerFull;
        EnumC42542c enumC42542c = EnumC42542c.Secondary;
        f17268g = enumC42542c;
        f17269h = enumC42542c;
        f17270i = EnumC42542c.SecondaryContainer;
        EnumC42542c enumC42542c2 = EnumC42542c.OnSurfaceVariant;
        f17271j = enumC42542c2;
        f17272k = enumC42542c2;
        f17273l = C42759h.m134762p(64);
        f17274m = C42759h.m134762p(6);
        float f14 = 2;
        f17275n = C42759h.m134762p(C42759h.m134762p(fM134762p3 - fM134762p) / f14);
        f17276o = C42759h.m134762p(C42759h.m134762p(fM134762p2 - fM134762p) / f14);
        f17277p = C42759h.m134762p(C42759h.m134762p(fM134762p4 - fM134762p) / f14);
        float f15 = 4;
        f17278q = C42759h.m134762p(f15);
        f17279r = C42759h.m134762p(16);
        f17280s = C42759h.m134762p(f15);
    }

    /* renamed from: b */
    public static final int m11999b(int i14, int i15) {
        if (i14 > 6) {
            return 0;
        }
        return C38171b.m114355d((((100 - ((i14 + 3) * 10)) / 2.0f) / 100) * i15);
    }
}
