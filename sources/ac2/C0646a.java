package ac2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p655uw.OneKeyBurnSwitch;
import sy.PropertyUnitCategorization;

/* compiled from: OneKeyBurnSwitchData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/np$x;", "Luw/k;", "d", "(Lsy/np$x;)Luw/k;", "Lsy/np$c0;", "onIcon", "Luw/k$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/np$c0;)Luw/k$b;", "Lsy/np$d0;", "onMark", "Luw/k$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/np$d0;)Luw/k$c;", "Lsy/np$r;", "tracking", "Luw/k$a;", "b", "(Lsy/np$r;)Luw/k$a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac2.a */
/* loaded from: classes19.dex */
public final class C0646a {
    /* renamed from: a */
    public static final OneKeyBurnSwitch.OnIcon m2044a(PropertyUnitCategorization.OnIcon onIcon) {
        if (onIcon != null) {
            return new OneKeyBurnSwitch.OnIcon("", onIcon.getIcon());
        }
        return null;
    }

    /* renamed from: b */
    public static final OneKeyBurnSwitch.ImpressionTracking m2045b(PropertyUnitCategorization.ImpressionTracking impressionTracking) {
        if (impressionTracking != null) {
            return new OneKeyBurnSwitch.ImpressionTracking("", impressionTracking.getClientSideAnalytics());
        }
        return null;
    }

    /* renamed from: c */
    public static final OneKeyBurnSwitch.OnMark m2046c(PropertyUnitCategorization.OnMark onMark) {
        if (onMark != null) {
            return new OneKeyBurnSwitch.OnMark(onMark.getDescription(), onMark.getToken());
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final OneKeyBurnSwitch m2047d(@NotNull PropertyUnitCategorization.LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch) {
        Intrinsics.checkNotNullParameter(lodgingOneKeyBurnSwitch, "<this>");
        OneKeyBurnSwitch.Switch r04 = new OneKeyBurnSwitch.Switch("", lodgingOneKeyBurnSwitch.getSwitch().getEgdsStandardSwitch());
        PropertyUnitCategorization.SwitchGraphic switchGraphic = lodgingOneKeyBurnSwitch.getSwitchGraphic();
        OneKeyBurnSwitch.OnIcon onIconM2044a = m2044a(switchGraphic != null ? switchGraphic.getOnIcon() : null);
        PropertyUnitCategorization.SwitchGraphic switchGraphic2 = lodgingOneKeyBurnSwitch.getSwitchGraphic();
        return new OneKeyBurnSwitch(new OneKeyBurnSwitch.SwitchGraphic("", onIconM2044a, m2046c(switchGraphic2 != null ? switchGraphic2.getOnMark() : null)), r04, m2045b(lodgingOneKeyBurnSwitch.getImpressionTracking()));
    }
}
