package uk2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;
import re.MishopUIBannerFragment;

/* compiled from: PriceChangeBannerData.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lre/v20$a;", "Lke/h3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/v20$a;)Lke/h3;", "Lre/kx;", "Lke/h3$b;", "b", "(Lre/kx;)Lke/h3$b;", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uk2.a */
/* loaded from: classes2.dex */
public final class C75881a {
    @NotNull
    /* renamed from: a */
    public static final UiBanner m237872a(@NotNull MishopUIBannerFragment.Banner banner) {
        IconFragment iconFragment;
        Intrinsics.checkNotNullParameter(banner, "<this>");
        List listM123527n = C41063f.m123527n();
        String heading = banner.getHeading();
        MishopUIBannerFragment.Icon icon = banner.getIcon();
        return new UiBanner(listM123527n, null, heading, null, (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : m237873b(iconFragment), banner.getMessage(), null);
    }

    /* renamed from: b */
    public static final UiBanner.Icon m237873b(IconFragment iconFragment) {
        return new UiBanner.Icon("", new Icon(iconFragment.getId(), iconFragment.getDescription(), iconFragment.getSize(), iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()));
    }
}
