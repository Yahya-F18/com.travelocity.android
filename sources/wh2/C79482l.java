package wh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import ig2.C34337j7;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.UpgradeNudgeRoomFragment;
import sy.LodgingCategorizedUnit;
import sy.PropertyUnitCategorization;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import wh2.AbstractC79485o;

/* compiled from: UpgradeNudgeManager.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lwh2/l;", "", "Loy/bg;", "data", "<init>", "(Loy/bg;)V", "Lsy/np;", "propertyUnit", "Ltz2/v;", "tracking", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/np;Ltz2/v;)V", "Lvj0/d;", "signalProvider", "d", "(Lvj0/d;)V", "Loy/bg;", "b", "()Loy/bg;", "Lig2/j7;", "Lig2/j7;", "_ratePlanViewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "isEnabled", "()Lig2/j7;", "ratePlanViewModel", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wh2.l */
/* loaded from: classes19.dex */
public final class C79482l {

    /* renamed from: a, reason: from kotlin metadata */
    public final UpgradeNudgeRoomFragment data;

    /* renamed from: b, reason: from kotlin metadata */
    public C34337j7 _ratePlanViewModel;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isEnabled;

    public C79482l(UpgradeNudgeRoomFragment upgradeNudgeRoomFragment) {
        this.data = upgradeNudgeRoomFragment;
        if (upgradeNudgeRoomFragment != null) {
            this.isEnabled = true;
        }
    }

    /* renamed from: a */
    public final void m250635a(@NotNull PropertyUnitCategorization propertyUnit, @NotNull InterfaceC74590v tracking) {
        Object next;
        LodgingCategorizedUnit lodgingCategorizedUnit;
        Intrinsics.checkNotNullParameter(propertyUnit, "propertyUnit");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (this.data != null) {
            List<PropertyUnitCategorization.CategorizedListing> listM221089b = propertyUnit.m221089b();
            C34337j7 c34337j7 = null;
            if (listM221089b != null) {
                Iterator<T> it = listM221089b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String nudgeRoomId = this.data.getNudgeRoomId();
                    LodgingCategorizedUnit lodgingCategorizedUnit2 = ((PropertyUnitCategorization.CategorizedListing) next).getLodgingCategorizedUnit();
                    if (Intrinsics.m123810e(nudgeRoomId, lodgingCategorizedUnit2 != null ? lodgingCategorizedUnit2.getUnitId() : null)) {
                        break;
                    }
                }
                PropertyUnitCategorization.CategorizedListing categorizedListing = (PropertyUnitCategorization.CategorizedListing) next;
                if (categorizedListing != null && (lodgingCategorizedUnit = categorizedListing.getLodgingCategorizedUnit()) != null) {
                    c34337j7 = new C34337j7(lodgingCategorizedUnit, tracking);
                    c34337j7.m102190E(PriceSummaryData.INSTANCE.m36791a(propertyUnit));
                }
            }
            this._ratePlanViewModel = c34337j7;
        }
    }

    /* renamed from: b, reason: from getter */
    public final UpgradeNudgeRoomFragment getData() {
        return this.data;
    }

    /* renamed from: c, reason: from getter */
    public final C34337j7 get_ratePlanViewModel() {
        return this._ratePlanViewModel;
    }

    /* renamed from: d */
    public final void m250638d(@NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        if (this.isEnabled) {
            signalProvider.publish(new AbstractC79485o.OpenRoomDetails(Unit.f159932a, true));
        }
    }
}
