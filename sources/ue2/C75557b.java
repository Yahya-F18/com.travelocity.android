package ue2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainerHeaderFragment;
import sy.LodgingPlainDialog;

/* compiled from: ContainerHeadingData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Luv/h;", "Lue2/a;", "d", "(Luv/h;)Lue2/a;", "Lge/g4;", "b", "(Lge/g4;)Lue2/a;", "Luv/h$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luv/h$b;)Lue2/a;", "Lsy/k7;", "Lue2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/k7;)Lue2/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ue2.b */
/* loaded from: classes19.dex */
public final class C75557b {
    @NotNull
    /* renamed from: a */
    public static final DisclaimerData m236786a(@NotNull LodgingPlainDialog lodgingPlainDialog) {
        UiPrimaryButton uiPrimaryButton;
        Intrinsics.checkNotNullParameter(lodgingPlainDialog, "<this>");
        String title = lodgingPlainDialog.getTitle();
        List<String> listM220605a = lodgingPlainDialog.m220605a();
        LodgingPlainDialog.PrimaryUIButton primaryUIButton = lodgingPlainDialog.getPrimaryUIButton();
        return new DisclaimerData(title, listM220605a, (primaryUIButton == null || (uiPrimaryButton = primaryUIButton.getUiPrimaryButton()) == null) ? null : uiPrimaryButton.getPrimary(), lodgingPlainDialog.getTrigger().getLodgingDialogTriggerMessage().getClientSideAnalytics());
    }

    /* renamed from: b */
    public static final ContainerHeadingData m236787b(EgdsHeading egdsHeading) {
        return new ContainerHeadingData(egdsHeading.getText(), null, null);
    }

    /* renamed from: c */
    public static final ContainerHeadingData m236788c(ShoppingListingContainerHeaderFragment.OnShoppingListingHeader onShoppingListingHeader) {
        LodgingPlainDialog lodgingPlainDialog;
        String title = onShoppingListingHeader.getTitle();
        String subTitle = onShoppingListingHeader.getSubTitle();
        ShoppingListingContainerHeaderFragment.Disclaimer disclaimer = onShoppingListingHeader.getDisclaimer();
        return new ContainerHeadingData(title, subTitle, (disclaimer == null || (lodgingPlainDialog = disclaimer.getLodgingPlainDialog()) == null) ? null : m236786a(lodgingPlainDialog));
    }

    /* renamed from: d */
    public static final ContainerHeadingData m236789d(@NotNull ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment) {
        ContainerHeadingData containerHeadingDataM236787b;
        Intrinsics.checkNotNullParameter(shoppingListingContainerHeaderFragment, "<this>");
        EgdsHeading egdsHeading = shoppingListingContainerHeaderFragment.getEgdsHeading();
        if (egdsHeading != null && (containerHeadingDataM236787b = m236787b(egdsHeading)) != null) {
            return containerHeadingDataM236787b;
        }
        ShoppingListingContainerHeaderFragment.OnShoppingListingHeader onShoppingListingHeader = shoppingListingContainerHeaderFragment.getOnShoppingListingHeader();
        if (onShoppingListingHeader != null) {
            return m236788c(onShoppingListingHeader);
        }
        return null;
    }
}
