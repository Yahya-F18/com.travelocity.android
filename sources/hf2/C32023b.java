package hf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fe3.EnumC27057c;
import kotlin.Metadata;
import md0.o12;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingMessageThemeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lmd0/o12;", "theme", "Lfe3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/o12;Lmd0/o12;)Lfe3/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf2.b */
/* loaded from: classes19.dex */
public final class C32023b {

    /* compiled from: LodgingMessageThemeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf2.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f120342a;

        static {
            int[] iArr = new int[o12.values().length];
            try {
                iArr[o12.f196745g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o12.f196747i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f120342a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC27057c m94818a(o12 o12Var, o12 o12Var2) {
        int i14 = o12Var2 == null ? -1 : a.f120342a[o12Var2.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC27057c.f99202d : EnumC27057c.f99203e : EnumC27057c.f99204f;
    }
}
