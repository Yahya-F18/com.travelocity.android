package com.expedia.cars.components.mockData;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.ImportantInfo;
import com.expedia.cars.data.details.ImportantInfoItem;
import com.expedia.cars.data.details.Url;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.ArrayList;
import java.util.List;
import ke.UITertiaryButton;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import p813zj.DirectFeedbackCallToAction;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarAnalytics;
import tl.CarPhrase;

/* compiled from: CarDetailsMock.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lzj/w;", "getTertiaryButton", "()Lzj/w;", "Lcom/expedia/cars/data/details/ImportantInfo;", "mockImportantInfo", "()Lcom/expedia/cars/data/details/ImportantInfo;", "Lcom/expedia/cars/data/details/ImportantInfoItem;", "mockImportantInfoItem", "()Lcom/expedia/cars/data/details/ImportantInfoItem;", "Lcom/expedia/cars/data/details/CarActionableItem;", "mockRulesAndRestrictions", "()Lcom/expedia/cars/data/details/CarActionableItem;", "", "token", "Lcom/expedia/cars/data/details/Icon;", "mockDetailIcon", "(Ljava/lang/String;)Lcom/expedia/cars/data/details/Icon;", "Lcom/expedia/cars/data/details/Action;", "mockAction", "()Lcom/expedia/cars/data/details/Action;", PillElement.JSON_PROPERTY_LABEL, "Lmd0/bv;", "action", "actionLabel", "", "Lrl/f$p;", "mockRewardsPointsData", "(Ljava/lang/String;Lmd0/bv;Ljava/lang/String;)Ljava/util/List;", "", "withIcon", "Ltl/y3;", "mockActionableItemCarPhrase", "(Lmd0/bv;Ljava/lang/String;Z)Ltl/y3;", "id", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "mockIcon", "(Ljava/lang/String;Ljava/lang/String;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarDetailsMockKt {
    @NotNull
    public static final DirectFeedbackCallToAction getTertiaryButton() {
        return new DirectFeedbackCallToAction("00000000-0000-0000-0000-000000000000", false, new DirectFeedbackCallToAction.CallToAction(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, null, null, new UITertiaryButton(null, false, null, "Tertiary Button", null), null, null), new DirectFeedbackCallToAction.PostSubmitDisplay(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, null, null, new UITertiaryButton(null, true, null, "Report the listing", null), null, null, null), C41063f.m123527n(), null);
    }

    @NotNull
    public static final Action mockAction() {
        return new Action(null, EnumC47048bv.f188796A, new CarAnalytics("", "", ""));
    }

    private static final CarPhrase mockActionableItemCarPhrase(EnumC47048bv enumC47048bv, String str, boolean z14) {
        return new CarPhrase("CarPhrase", null, null, null, new CarPhrase.OnCarActionableItem("CarActionableItem", new CarActionableItem(null, new CarActionableItem.Action("CarAction", new CarAction(enumC47048bv, null, null)), str, z14 ? new CarActionableItem.Icon("", mockIcon("info", "info")) : null, null)), null, null, null);
    }

    public static /* synthetic */ CarPhrase mockActionableItemCarPhrase$default(EnumC47048bv enumC47048bv, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return mockActionableItemCarPhrase(enumC47048bv, str, z14);
    }

    @NotNull
    public static final Icon mockDetailIcon(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new Icon("", token, token, null, null);
    }

    @NotNull
    public static final com.bex.graphqlmodels.egds.fragment.Icon mockIcon(@NotNull String id4, @NotNull String token) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(token, "token");
        return new com.bex.graphqlmodels.egds.fragment.Icon(id4, "icon description", null, token, null, null, null);
    }

    @NotNull
    public static final ImportantInfo mockImportantInfo() {
        return new ImportantInfo(C41062e.m123518e(mockImportantInfoItem()), C41063f.m123527n(), mockRulesAndRestrictions(), "Important Rules");
    }

    @NotNull
    public static final ImportantInfoItem mockImportantInfoItem() {
        return new ImportantInfoItem(new CarAnalytics("", "", ""), C41062e.m123518e("description"), "Cancellation and no-show policy", "This is a subtext");
    }

    @NotNull
    public static final List<C65668f.LoyaltyInfo> mockRewardsPointsData(@NotNull String label, @NotNull EnumC47048bv action, @NotNull String actionLabel) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(actionLabel, "actionLabel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C65668f.LoyaltyInfo("CarPhraseText", new CarPhrase("CarPhrase", new CarPhrase.OnCarPhraseText(label), null, null, null, null, null, null)));
        arrayList.add(new C65668f.LoyaltyInfo("CarActionableItem", mockActionableItemCarPhrase$default(action, actionLabel, false, 4, null)));
        return arrayList;
    }

    public static /* synthetic */ List mockRewardsPointsData$default(String str, EnumC47048bv enumC47048bv, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "You have $58.00 in Expedia points.";
        }
        if ((i14 & 2) != 0) {
            enumC47048bv = EnumC47048bv.f188818g;
        }
        if ((i14 & 4) != 0) {
            str2 = "Apply points";
        }
        return mockRewardsPointsData(str, enumC47048bv, str2);
    }

    private static final com.expedia.cars.data.details.CarActionableItem mockRulesAndRestrictions() {
        return new com.expedia.cars.data.details.CarActionableItem(mockAction(), mockDetailIcon(""), null, "Rules and Regulations", new Url("", ""));
    }
}
