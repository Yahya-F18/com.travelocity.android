package zg3;

import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh3.EnumC27294b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import uj0.InterfaceC75805c;

/* compiled from: MerchandisingEgPlatfortUrlInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR,\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lzg3/a;", "Luj0/c;", "Lzg3/b;", "args", "<init>", "(Lzg3/b;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "path", "", "Lkotlin/Pair;", "b", "Ljava/util/List;", "()Ljava/util/List;", "queryParams", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zg3.a */
/* loaded from: classes6.dex */
public final class C87333a implements InterfaceC75805c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String path;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Pair<String, String>> queryParams;

    public C87333a(@NotNull MerchandisingNavigationArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.path = (GenericExtensionKt.isNotNull(args.getCampaignName()) ? EnumC27294b.f100330f : EnumC27294b.f100329e).getPath();
        String campaignName = args.getCampaignName();
        this.queryParams = (campaignName == null || !(StringsKt.m130339n0(campaignName) ^ true)) ? C41063f.m123527n() : C41062e.m123518e(new Pair("campaign", args.getCampaignName()));
    }

    @Override // uj0.InterfaceC75805c
    @NotNull
    /* renamed from: a */
    public List<Pair<String, String>> mo237462a() {
        return this.queryParams;
    }

    @NotNull
    /* renamed from: b */
    public String m274304b() {
        return InterfaceC75805c.a.m237463a(this);
    }

    @Override // uj0.InterfaceC75805c
    @NotNull
    public String getPath() {
        return this.path;
    }
}
