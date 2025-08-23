package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p699wb.LoyaltyAccountSummaryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyAccountSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/l9;", "Lma/a;", "Lwb/k0$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/k0$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/k0$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.l9 */
/* loaded from: classes12.dex */
public final class C82143l9 implements InterfaceC46460a<LoyaltyAccountSummaryQuery.LoyaltyAccountSummary> {

    /* renamed from: a */
    @NotNull
    public static final C82143l9 f339414a = new C82143l9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("availableValueSection", "tierBadge", "badge", "traveler", "viewRewardsLinkSection", "theme");

    /* renamed from: c */
    public static final int f339416c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyAccountSummaryQuery.LoyaltyAccountSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyAccountSummaryQuery.AvailableValueSection availableValueSection = null;
        LoyaltyAccountSummaryQuery.TierBadge tierBadge = null;
        LoyaltyAccountSummaryQuery.Badge badge = null;
        LoyaltyAccountSummaryQuery.Traveler traveler = null;
        LoyaltyAccountSummaryQuery.ViewRewardsLinkSection viewRewardsLinkSection = null;
        LoyaltyAccountSummaryQuery.Theme theme = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                availableValueSection = (LoyaltyAccountSummaryQuery.AvailableValueSection) C46463b.m146338b(C46463b.m146339c(C82084i9.f339249a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                tierBadge = (LoyaltyAccountSummaryQuery.TierBadge) C46463b.m146338b(C46463b.m146339c(C82183n9.f339526a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                badge = (LoyaltyAccountSummaryQuery.Badge) C46463b.m146338b(C46463b.m146339c(C82103j9.f339304a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                traveler = (LoyaltyAccountSummaryQuery.Traveler) C46463b.m146338b(C46463b.m146339c(C82203o9.f339582a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                viewRewardsLinkSection = (LoyaltyAccountSummaryQuery.ViewRewardsLinkSection) C46463b.m146338b(C46463b.m146339c(C82223p9.f339630a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new LoyaltyAccountSummaryQuery.LoyaltyAccountSummary(availableValueSection, tierBadge, badge, traveler, viewRewardsLinkSection, theme);
                }
                theme = (LoyaltyAccountSummaryQuery.Theme) C46463b.m146338b(C46463b.m146339c(C82163m9.f339472a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyAccountSummaryQuery.LoyaltyAccountSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("availableValueSection");
        C46463b.m146338b(C46463b.m146339c(C82084i9.f339249a, true)).toJson(writer, customScalarAdapters, value.getAvailableValueSection());
        writer.mo193593r0("tierBadge");
        C46463b.m146338b(C46463b.m146339c(C82183n9.f339526a, true)).toJson(writer, customScalarAdapters, value.getTierBadge());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C82103j9.f339304a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("traveler");
        C46463b.m146338b(C46463b.m146339c(C82203o9.f339582a, true)).toJson(writer, customScalarAdapters, value.getTraveler());
        writer.mo193593r0("viewRewardsLinkSection");
        C46463b.m146338b(C46463b.m146339c(C82223p9.f339630a, true)).toJson(writer, customScalarAdapters, value.getViewRewardsLinkSection());
        writer.mo193593r0("theme");
        C46463b.m146338b(C46463b.m146339c(C82163m9.f339472a, true)).toJson(writer, customScalarAdapters, value.getTheme());
    }
}
