package p650uq;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.EnumC50792ty;
import nd0.C54462n4;
import org.jetbrains.annotations.NotNull;
import p650uq.FlightsOneClickFareUpgradeCardLoadedFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsOneClickFareUpgradeCardLoadedFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luq/p;", "Lma/a;", "Luq/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luq/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luq/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.p */
/* loaded from: classes14.dex */
public final class C76179p implements InterfaceC46460a<FlightsOneClickFareUpgradeCardLoadedFragment> {

    /* renamed from: a */
    @NotNull
    public static final C76179p f308938a = new C76179p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "selectedFareSection", "journeyInfoSection", "upgradeFareSection", "cardStatus", "fareScrollIndex");

    /* renamed from: c */
    public static final int f308940c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsOneClickFareUpgradeCardLoadedFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.SelectedFareSection selectedFareSection = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.JourneyInfoSection journeyInfoSection = null;
        FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection upgradeFareSection = null;
        EnumC50792ty enumC50792ty = null;
        Integer numFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                selectedFareSection = (FlightsOneClickFareUpgradeCardLoadedFragment.SelectedFareSection) C46463b.m146338b(C46463b.m146340d(C76191t.f309003a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                journeyInfoSection = (FlightsOneClickFareUpgradeCardLoadedFragment.JourneyInfoSection) C46463b.m146338b(C46463b.m146339c(C76182q.f308947a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                upgradeFareSection = (FlightsOneClickFareUpgradeCardLoadedFragment.UpgradeFareSection) C46463b.m146338b(C46463b.m146340d(C76203x.f309039a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                enumC50792ty = (EnumC50792ty) C46463b.m146338b(C54462n4.f216862a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new FlightsOneClickFareUpgradeCardLoadedFragment(strFromJson, selectedFareSection, journeyInfoSection, upgradeFareSection, enumC50792ty, numFromJson);
                }
                numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsOneClickFareUpgradeCardLoadedFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("selectedFareSection");
        C46463b.m146338b(C46463b.m146340d(C76191t.f309003a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSelectedFareSection());
        writer.mo193593r0("journeyInfoSection");
        C46463b.m146338b(C46463b.m146339c(C76182q.f308947a, true)).toJson(writer, customScalarAdapters, value.getJourneyInfoSection());
        writer.mo193593r0("upgradeFareSection");
        C46463b.m146338b(C46463b.m146340d(C76203x.f309039a, false, 1, null)).toJson(writer, customScalarAdapters, value.getUpgradeFareSection());
        writer.mo193593r0("cardStatus");
        C46463b.m146338b(C54462n4.f216862a).toJson(writer, customScalarAdapters, value.getCardStatus());
        writer.mo193593r0("fareScrollIndex");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getFareScrollIndex());
    }
}
