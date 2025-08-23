package p479oj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p479oj.LoyaltyRewardsActivityItems;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyRewardsActivityItemsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loj/f1;", "Lma/a;", "Loj/v0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loj/v0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loj/v0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.f1 */
/* loaded from: classes13.dex */
public final class C57637f1 implements InterfaceC46460a<LoyaltyRewardsActivityItems> {

    /* renamed from: a */
    @NotNull
    public static final C57637f1 f229139a = new C57637f1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("records", "showMorePeek", "initialVisibleItems", "showMoreAnalytics", "showLessAnalytics");

    /* renamed from: c */
    public static final int f229141c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyRewardsActivityItems fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        LoyaltyRewardsActivityItems.ShowMorePeek showMorePeek = null;
        Integer numFromJson = null;
        LoyaltyRewardsActivityItems.ShowMoreAnalytics showMoreAnalytics = null;
        LoyaltyRewardsActivityItems.ShowLessAnalytics showLessAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C57703n1.f229408a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                showMorePeek = (LoyaltyRewardsActivityItems.ShowMorePeek) C46463b.m146338b(C46463b.m146339c(C57735r1.f229533a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                showMoreAnalytics = (LoyaltyRewardsActivityItems.ShowMoreAnalytics) C46463b.m146338b(C46463b.m146340d(C57727q1.f229505a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                showLessAnalytics = (LoyaltyRewardsActivityItems.ShowLessAnalytics) C46463b.m146338b(C46463b.m146340d(C57719p1.f229472a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new LoyaltyRewardsActivityItems(listFromJson, showMorePeek, numFromJson, showMoreAnalytics, showLessAnalytics);
        }
        C46471f.m146418a(reader, "records");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyRewardsActivityItems value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("records");
        C46463b.m146337a(C46463b.m146340d(C57703n1.f229408a, false, 1, null)).toJson(writer, customScalarAdapters, value.m180659b());
        writer.mo193593r0("showMorePeek");
        C46463b.m146338b(C46463b.m146339c(C57735r1.f229533a, true)).toJson(writer, customScalarAdapters, value.getShowMorePeek());
        writer.mo193593r0("initialVisibleItems");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getInitialVisibleItems());
        writer.mo193593r0("showMoreAnalytics");
        C46463b.m146338b(C46463b.m146340d(C57727q1.f229505a, false, 1, null)).toJson(writer, customScalarAdapters, value.getShowMoreAnalytics());
        writer.mo193593r0("showLessAnalytics");
        C46463b.m146338b(C46463b.m146340d(C57719p1.f229472a, false, 1, null)).toJson(writer, customScalarAdapters, value.getShowLessAnalytics());
    }
}
