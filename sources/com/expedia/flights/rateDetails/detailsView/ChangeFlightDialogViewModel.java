package com.expedia.flights.rateDetails.detailsView;

import com.expedia.android.design.component.dialog.ContentType;
import com.expedia.android.design.component.dialog.DialogButton;
import com.expedia.android.design.component.dialog.DialogButtonOrientation;
import com.expedia.android.design.component.dialog.DialogButtonStructure;
import com.expedia.android.design.component.dialog.DialogButtonStyle;
import com.expedia.android.design.component.dialog.DialogContent;
import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ChangeFlightDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\nR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightDialogViewModel;", "Lcom/expedia/android/design/component/dialog/UDSDialogViewModel;", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "changeFlightManager", "<init>", "(ILcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;)V", "I", "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlightManager;", "Lvt3/b;", "", "dismissSubject", "Lvt3/b;", "getDismissSubject", "()Lvt3/b;", "", "imageUrl", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "", "Lcom/expedia/android/design/component/dialog/DialogContent;", "getDialogContent", "()Ljava/util/List;", "dialogContent", "Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "getButtonStructure", "()Lcom/expedia/android/design/component/dialog/DialogButtonStructure;", "buttonStructure", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChangeFlightDialogViewModel implements UDSDialogViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ChangeFlightManager changeFlightManager;

    @NotNull
    private final C78332b<Unit> dismissSubject;
    private final String imageUrl;
    private final int legNumber;

    public ChangeFlightDialogViewModel(int i14, @NotNull ChangeFlightManager changeFlightManager) {
        Intrinsics.checkNotNullParameter(changeFlightManager, "changeFlightManager");
        this.legNumber = i14;
        this.changeFlightManager = changeFlightManager;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dismissSubject = c78332bM246056c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_buttonStructure_$lambda$0(ChangeFlightDialogViewModel changeFlightDialogViewModel) {
        changeFlightDialogViewModel.changeFlightManager.handlePrimaryButtonClick(changeFlightDialogViewModel.legNumber);
        C78332b<Unit> dismissSubject = changeFlightDialogViewModel.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_buttonStructure_$lambda$1(ChangeFlightDialogViewModel changeFlightDialogViewModel) {
        changeFlightDialogViewModel.changeFlightManager.handleSecondaryButtonClick(changeFlightDialogViewModel.legNumber);
        C78332b<Unit> dismissSubject = changeFlightDialogViewModel.getDismissSubject();
        Unit unit = Unit.f159932a;
        dismissSubject.onNext(unit);
        return unit;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public DialogButtonStructure getButtonStructure() {
        return new DialogButtonStructure(DialogButtonOrientation.VERTICAL, C41063f.m123530q(new DialogButton(DialogButtonStyle.PRIMARY, String.valueOf(this.changeFlightManager.getPrimaryButtonText(this.legNumber)), null, new Function0() { // from class: com.expedia.flights.rateDetails.detailsView.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChangeFlightDialogViewModel._get_buttonStructure_$lambda$0(this.f52055d);
            }
        }, 4, null), new DialogButton(DialogButtonStyle.TERTIARY, String.valueOf(this.changeFlightManager.getSecondaryButtonText(this.legNumber)), null, new Function0() { // from class: com.expedia.flights.rateDetails.detailsView.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChangeFlightDialogViewModel._get_buttonStructure_$lambda$1(this.f52056d);
            }
        }, 4, null)));
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public List<DialogContent> getDialogContent() {
        return C41062e.m123518e(new DialogContent(ContentType.PLAIN, String.valueOf(this.changeFlightManager.getBodyText(this.legNumber)), false, 4, null));
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    @NotNull
    public C78332b<Unit> getDismissSubject() {
        return this.dismissSubject;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // com.expedia.android.design.component.dialog.UDSDialogViewModel
    public void onDialogCancelled() {
        UDSDialogViewModel.DefaultImpls.onDialogCancelled(this);
    }
}
