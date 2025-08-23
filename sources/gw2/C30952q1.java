package gw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Set;
import kotlin.Metadata;
import rb0.ManageExternalItemsEntryPointManageItemsAction;
import rb0.ManageItemsSubmitButton;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;

/* compiled from: ManageItemsSheetViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "d", "(Ljava/util/Set;Ljava/lang/String;)V", "Lrb0/v0$c;", "", "isDisabled", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrb0/v0$c;Z)Lrb0/v0$c;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw2.q1 */
/* loaded from: classes2.dex */
public final class C30952q1 {
    /* renamed from: c */
    public static final ManageExternalItemsEntryPointManageItemsAction.SubmitButton m92274c(ManageExternalItemsEntryPointManageItemsAction.SubmitButton submitButton, boolean z14) {
        ManageItemsSubmitButton manageItemsSubmitButton = submitButton.getManageItemsSubmitButton();
        ManageItemsSubmitButton.Button button = manageItemsSubmitButton.getButton();
        ManageItemsSubmitButton.Button button2 = manageItemsSubmitButton.getButton();
        return ManageExternalItemsEntryPointManageItemsAction.SubmitButton.m199106b(submitButton, null, ManageItemsSubmitButton.m198973b(manageItemsSubmitButton, ManageItemsSubmitButton.Button.m198978b(button, null, TripsUIPrimaryButton.m223694b(button2.getTripsUIPrimaryButton(), null, TripsUIButton.m223676b(button2.getTripsUIPrimaryButton().getTripsUIButton(), null, z14, null, null, null, null, 61, null), 1, null), 1, null), null, null, 6, null), 1, null);
    }

    /* renamed from: d */
    public static final void m92275d(Set<String> set, String str) {
        if (set.contains(str)) {
            set.remove(str);
        } else {
            set.add(str);
        }
    }
}
