package nr2;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.EnumC32850q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qz0.EnumC63456e;
import qz0.Event;
import qz0.Experience;
import qz0.FilterDialogOpened;
import qz0.Identifiers;
import tz2.InterfaceC74590v;

/* compiled from: SortAndFilterClickstreamExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ltz2/v;", "Lqz0/e;", "pageProductLine", "", "pageName", "", "b", "(Ltz2/v;Lqz0/e;Ljava/lang/String;)V", "Lhr2/q0;", "lob", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhr2/q0;)Lqz0/e;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nr2.b */
/* loaded from: classes2.dex */
public final class C55921b {

    /* compiled from: SortAndFilterClickstreamExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nr2.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f221893a;

        static {
            int[] iArr = new int[EnumC32850q0.values().length];
            try {
                iArr[EnumC32850q0.f123733d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC32850q0.f123734e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC32850q0.f123735f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC32850q0.f123736g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f221893a = iArr;
        }
    }

    /* renamed from: a */
    public static final EnumC63456e m174484a(@NotNull EnumC32850q0 lob) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        int i14 = a.f221893a[lob.ordinal()];
        if (i14 == 1) {
            return EnumC63456e.f253215d;
        }
        if (i14 == 2) {
            return EnumC63456e.f253216e;
        }
        if (i14 == 3) {
            return EnumC63456e.f253217f;
        }
        if (i14 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public static final void m174485b(@NotNull InterfaceC74590v interfaceC74590v, EnumC63456e enumC63456e, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, FilterDialogOpened.INSTANCE.m197584a(new Event("Interaction", "search_filter", "filter_dialog.opened", null, null, null, null, null, 248, null), new Identifiers(null, null, 3, null), new Experience(pageName, null, enumC63456e, null, null, 26, null)).m197583a(), null, 2, null);
    }

    /* renamed from: c */
    public static /* synthetic */ void m174486c(InterfaceC74590v interfaceC74590v, EnumC63456e enumC63456e, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC63456e = null;
        }
        if ((i14 & 2) != 0) {
            str = ClickstreamConstants.SEARCH_RESULTS_PAGE;
        }
        m174485b(interfaceC74590v, enumC63456e, str);
    }
}
