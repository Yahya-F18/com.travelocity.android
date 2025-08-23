package ec0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ec0.TripsLoyaltyOverviewMoreInfoDialog;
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

/* compiled from: TripsLoyaltyOverviewMoreInfoDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lec0/d;", "Lma/a;", "Lec0/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lec0/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lec0/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ec0.d */
/* loaded from: classes16.dex */
public final class C24495d implements InterfaceC46460a<TripsLoyaltyOverviewMoreInfoDialog> {

    /* renamed from: a */
    @NotNull
    public static final C24495d f87227a = new C24495d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "primary", "secondaries", "viewRewardsActivityAction");

    /* renamed from: c */
    public static final int f87229c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsLoyaltyOverviewMoreInfoDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsLoyaltyOverviewMoreInfoDialog.Analytics analytics = null;
        TripsLoyaltyOverviewMoreInfoDialog.CloseButton closeButton = null;
        String strFromJson = null;
        List list = null;
        TripsLoyaltyOverviewMoreInfoDialog.ViewRewardsActivityAction viewRewardsActivityAction = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (TripsLoyaltyOverviewMoreInfoDialog.Analytics) C46463b.m146339c(C24487b.f87185a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                closeButton = (TripsLoyaltyOverviewMoreInfoDialog.CloseButton) C46463b.m146339c(C24491c.f87209a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                viewRewardsActivityAction = (TripsLoyaltyOverviewMoreInfoDialog.ViewRewardsActivityAction) C46463b.m146339c(C24499e.f87239a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (closeButton == null) {
            C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (viewRewardsActivityAction != null) {
            return new TripsLoyaltyOverviewMoreInfoDialog(analytics, closeButton, strFromJson, list, viewRewardsActivityAction);
        }
        C46471f.m146418a(reader, "viewRewardsActivityAction");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsLoyaltyOverviewMoreInfoDialog value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C24487b.f87185a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146339c(C24491c.f87209a, true).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m72314d());
        writer.mo193593r0("viewRewardsActivityAction");
        C46463b.m146339c(C24499e.f87239a, true).toJson(writer, customScalarAdapters, value.getViewRewardsActivityAction());
    }
}
