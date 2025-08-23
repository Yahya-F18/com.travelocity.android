package xg3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh3.EnumC27298f;
import fh3.PageMetaData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import zg3.C87333a;
import zg3.MerchandisingNavigationArgs;

/* compiled from: MerchandisingURLMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lxg3/b;", "", "<init>", "()V", "Lzg3/b;", "args", "Lfh3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzg3/b;)Lfh3/c;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xg3.b */
/* loaded from: classes6.dex */
public final class C82923b {

    /* compiled from: MerchandisingURLMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xg3.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f342243a;

        static {
            int[] iArr = new int[EnumC27298f.values().length];
            try {
                iArr[EnumC27298f.f100350f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC27298f.f100352h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC27298f.f100353i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC27298f.f100349e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC27298f.f100351g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f342243a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public final PageMetaData m261769a(@NotNull MerchandisingNavigationArgs args) {
        EnumC27298f next;
        Intrinsics.checkNotNullParameter(args, "args");
        String deeplinkURL = args.getDeeplinkURL();
        String campaignName = args.getCampaignName();
        String strM274304b = new C87333a(args).m274304b();
        if (StringsKt.m130339n0(deeplinkURL)) {
            return new PageMetaData("page.Lp.B.NearbyHolidays", "merchandising/nearby-holidays", null, 4, null);
        }
        Iterator<EnumC27298f> it = EnumC27298f.m81166b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (StringsKt.m130297S(deeplinkURL, next.getValue(), true)) {
                break;
            }
        }
        EnumC27298f enumC27298f = next;
        int i14 = enumC27298f == null ? -1 : a.f342243a[enumC27298f.ordinal()];
        if (i14 == 1) {
            return new PageMetaData("page.Lp.B.NearbyHolidays", "merchandising/nearby-holidays", null, 4, null);
        }
        String str = "page.global-merch.flex.global.deals";
        if (i14 == 2) {
            return new PageMetaData("page.global-merch.flex.global.deals", "merchandising/lp-b-deals", strM274304b);
        }
        if (i14 != 3) {
            return i14 != 4 ? i14 != 5 ? new PageMetaData(null, null, null, 7, null) : new PageMetaData("page.Global-Merch.Flex.govip", "merchandising/go-vip", null, 4, null) : new PageMetaData("page.Global-Merch.Flex.Global.LMD", "merchandising/lastminutedeals", null, 4, null);
        }
        if (campaignName != null && !StringsKt.m130339n0(campaignName)) {
            str = "page.global-merch.flex.global.deals." + campaignName;
        }
        return new PageMetaData(str, "merchandising/deals", strM274304b);
    }
}
