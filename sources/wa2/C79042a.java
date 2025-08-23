package wa2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.EnumC49272mm;
import org.jetbrains.annotations.NotNull;
import tz2.C74577i;
import tz2.ContextInputConfiguration;

/* compiled from: PreviewableContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", C20314k.a.f69542n, "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/u40;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wa2.a */
/* loaded from: classes19.dex */
public final class C79042a {
    @NotNull
    /* renamed from: a */
    public static final ContextInput m248123a(@NotNull String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new C74577i(new ContextInputConfiguration("Preview", "Preview", "Preview", 0, EnumC49272mm.f195809g, null, null, null, null, locale, null, null, null, 7648, null)).contextInput();
    }

    /* renamed from: b */
    public static /* synthetic */ ContextInput m248124b(String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "en_US";
        }
        return m248123a(str);
    }
}
