package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.LoyaltyViewRewardsLinkSection;

/* compiled from: LoyaltyViewRewardsLinkSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/q20;", "Lma/a;", "Lre/n20;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/n20;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/n20;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class q20 implements InterfaceC46460a<LoyaltyViewRewardsLinkSection> {

    /* renamed from: a */
    @NotNull
    public static final q20 f259355a = new q20();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("containerLink", "rewardsIcon", "containerLinkAnalytics", "rewardsText", "triggerIcon");

    /* renamed from: c */
    public static final int f259357c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyViewRewardsLinkSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyViewRewardsLinkSection.ContainerLink containerLink = null;
        LoyaltyViewRewardsLinkSection.RewardsIcon rewardsIcon = null;
        LoyaltyViewRewardsLinkSection.ContainerLinkAnalytics containerLinkAnalytics = null;
        String strFromJson = null;
        LoyaltyViewRewardsLinkSection.TriggerIcon triggerIcon = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                containerLink = (LoyaltyViewRewardsLinkSection.ContainerLink) C46463b.m146338b(C46463b.m146339c(o20.f258823a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                rewardsIcon = (LoyaltyViewRewardsLinkSection.RewardsIcon) C46463b.m146338b(C46463b.m146339c(r20.f259563a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                containerLinkAnalytics = (LoyaltyViewRewardsLinkSection.ContainerLinkAnalytics) C46463b.m146338b(C46463b.m146339c(p20.f259102a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                triggerIcon = (LoyaltyViewRewardsLinkSection.TriggerIcon) C46463b.m146339c(s20.f259763a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "rewardsText");
            throw new KotlinNothingValueException();
        }
        if (triggerIcon != null) {
            return new LoyaltyViewRewardsLinkSection(containerLink, rewardsIcon, containerLinkAnalytics, strFromJson, triggerIcon);
        }
        C46471f.m146418a(reader, "triggerIcon");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyViewRewardsLinkSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("containerLink");
        C46463b.m146338b(C46463b.m146339c(o20.f258823a, true)).toJson(writer, customScalarAdapters, value.getContainerLink());
        writer.mo193593r0("rewardsIcon");
        C46463b.m146338b(C46463b.m146339c(r20.f259563a, true)).toJson(writer, customScalarAdapters, value.getRewardsIcon());
        writer.mo193593r0("containerLinkAnalytics");
        C46463b.m146338b(C46463b.m146339c(p20.f259102a, true)).toJson(writer, customScalarAdapters, value.getContainerLinkAnalytics());
        writer.mo193593r0("rewardsText");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getRewardsText());
        writer.mo193593r0("triggerIcon");
        C46463b.m146339c(s20.f259763a, true).toJson(writer, customScalarAdapters, value.getTriggerIcon());
    }
}
