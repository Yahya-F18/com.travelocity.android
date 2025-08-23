package com.expedia.cars.components;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.search.CarSearchResultsEvent;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p579rl.C65668f;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarDialogConfidenceMessage;
import tl.CarRecommendation;
import tl.CarRecommendationCard;
import tl.CarsDialog;

/* compiled from: DynamicTitleComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lrl/f$a0;", "carSummary", "", "isRecommendationEnabled", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "onClick", "DynamicTitleComponent", "(Lrl/f$a0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DynamicTitleComponentKt {
    /* JADX WARN: Removed duplicated region for block: B:172:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DynamicTitleComponent(@org.jetbrains.annotations.NotNull final p579rl.C65668f.Summary r43, boolean r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.search.CarSearchResultsEvent, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.DynamicTitleComponentKt.DynamicTitleComponent(rl.f$a0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: DynamicTitleComponent$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5$lambda$4 */
    public static final Unit m42349xc6ce9d65(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = carActionableItem.getAction().getCarAction().getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: DynamicTitleComponent$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6 */
    public static final Unit m42350xaf617fa5(Function1 function1, CarActionableItem carActionableItem) {
        CarAction carAction = carActionableItem.getAction().getCarAction();
        CarActionableItem.Url url = carActionableItem.getUrl();
        function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, url != null ? url.getValue() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: DynamicTitleComponent$lambda$14$lambda$13$lambda$12$lambda$11$lambda$3$lambda$2$lambda$1 */
    public static final Unit m42351x1a3d3f2b(C65668f.Summary summary, boolean z14, CarDialogConfidenceMessage carDialogConfidenceMessage, Function1 function1) {
        C65668f.CarRecommendation carRecommendation;
        CarRecommendation carRecommendation2;
        List<CarRecommendation.CarRecommendationsCard> listM230478b;
        CarRecommendation.CarRecommendationsCard carRecommendationsCard;
        CarRecommendationCard carRecommendationCard;
        CarRecommendationCard.OnLimitedResultMessageOnRecommendationCard onLimitedResultMessageOnRecommendationCard;
        CarRecommendationCard.RecommendationDialog recommendationDialog;
        List<C65668f.CarRecommendation> listM205706a = summary.m205706a();
        CarsDialog carsDialog = (listM205706a == null || (carRecommendation = (C65668f.CarRecommendation) CollectionsKt.firstOrNull(listM205706a)) == null || (carRecommendation2 = carRecommendation.getCarRecommendation()) == null || (listM230478b = carRecommendation2.m230478b()) == null || (carRecommendationsCard = (CarRecommendation.CarRecommendationsCard) CollectionsKt.firstOrNull(listM230478b)) == null || (carRecommendationCard = carRecommendationsCard.getCarRecommendationCard()) == null || (onLimitedResultMessageOnRecommendationCard = carRecommendationCard.getOnLimitedResultMessageOnRecommendationCard()) == null || (recommendationDialog = onLimitedResultMessageOnRecommendationCard.getRecommendationDialog()) == null) ? null : recommendationDialog.getCarsDialog();
        if (!z14 || carsDialog == null) {
            CarDialogConfidenceMessage.DialogContent dialogContent = carDialogConfidenceMessage.getDialogContent();
            carsDialog = dialogContent != null ? dialogContent.getCarsDialog() : null;
        }
        CarDialogConfidenceMessage.OpenDialogAction openDialogAction = carDialogConfidenceMessage.getOpenDialogAction();
        CarAction carAction = openDialogAction != null ? openDialogAction.getCarAction() : null;
        if (carAction != null && carsDialog != null) {
            function1.invoke(new CarSearchResultsEvent.HandleAction(carAction, carsDialog));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DynamicTitleComponent$lambda$15(C65668f.Summary summary, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DynamicTitleComponent(summary, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
