package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.FontWeight;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidFontUtils.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u000f\u001a\u00020\u0000*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc2/d0;I)I", "", "isBold", "isItalic", "b", "(ZZ)I", "Lc2/d0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/d0$a;)Lc2/d0;", "AndroidBold", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.g */
/* loaded from: classes.dex */
public final class C7388g {
    @NotNull
    /* renamed from: a */
    public static final FontWeight m31087a(@NotNull FontWeight.Companion companion) {
        return companion.m31082h();
    }

    /* renamed from: b */
    public static final int m31088b(boolean z14, boolean z15) {
        if (z15 && z14) {
            return 3;
        }
        if (z14) {
            return 1;
        }
        return z15 ? 2 : 0;
    }

    /* renamed from: c */
    public static final int m31089c(@NotNull FontWeight fontWeight, int i14) {
        return m31088b(fontWeight.compareTo(m31087a(FontWeight.INSTANCE)) >= 0, C7423y.m31189f(i14, C7423y.INSTANCE.m31193a()));
    }
}
