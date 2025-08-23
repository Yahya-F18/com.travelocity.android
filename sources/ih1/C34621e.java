package ih1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import jh1.DetailClickAction;
import jh1.DetailLinkData;
import jh1.DialogData;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kv2.C42206a;
import md0.ActivityDateRangeInput;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityAnchoredMessageFragment;
import p707wk.ActivityDateRangeFragment;
import p707wk.ActivityEGDSFullScreenDialog;
import p707wk.ActivityOpenDetailsModalClickAction;
import p707wk.EGDSDialogToolbarFragment;

/* compiled from: LXUDPDetailMapperExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwk/k;", "Ljh1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwk/k;)Ljh1/b;", "Lwk/k$a;", "Ljh1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwk/k$a;)Ljh1/a;", "Ljh1/c;", "b", "(Lwk/k$a;)Ljh1/c;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih1.e */
/* loaded from: classes18.dex */
public final class C34621e {
    @NotNull
    /* renamed from: a */
    public static final DetailClickAction m103155a(@NotNull ActivityAnchoredMessageFragment.ClickAction clickAction) {
        ActivityOpenDetailsModalClickAction.DateRange dateRange;
        ActivityDateRangeFragment activityDateRangeFragment;
        Intrinsics.checkNotNullParameter(clickAction, "<this>");
        ActivityOpenDetailsModalClickAction activityOpenDetailsModalClickAction = clickAction.getActivityOpenDetailsModalClickAction();
        ActivityDateRangeInput activityDateRangeInput = null;
        String activityId = activityOpenDetailsModalClickAction != null ? activityOpenDetailsModalClickAction.getActivityId() : null;
        ActivityOpenDetailsModalClickAction activityOpenDetailsModalClickAction2 = clickAction.getActivityOpenDetailsModalClickAction();
        if (activityOpenDetailsModalClickAction2 != null && (dateRange = activityOpenDetailsModalClickAction2.getDateRange()) != null && (activityDateRangeFragment = dateRange.getActivityDateRangeFragment()) != null) {
            activityDateRangeInput = new ActivityDateRangeInput(C42206a.m132930a(activityDateRangeFragment.getEndDate().getDate()), C42206a.m132930a(activityDateRangeFragment.getStartDate().getDate()));
        }
        return new DetailClickAction(activityId, activityDateRangeInput, m103156b(clickAction), clickAction.getClientSideAnalytics().getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: b */
    public static final DialogData m103156b(@NotNull ActivityAnchoredMessageFragment.ClickAction clickAction) {
        ActivityEGDSFullScreenDialog.CloseAnalytics closeAnalytics;
        ActivityEGDSFullScreenDialog.Toolbar toolbar;
        EGDSDialogToolbarFragment eGDSDialogToolbarFragment;
        ActivityEGDSFullScreenDialog.Toolbar toolbar2;
        EGDSDialogToolbarFragment eGDSDialogToolbarFragment2;
        EGDSDialogToolbarFragment.SubTitle subTitle;
        EgdsPlainText egdsPlainText;
        ActivityEGDSFullScreenDialog.Toolbar toolbar3;
        EGDSDialogToolbarFragment eGDSDialogToolbarFragment3;
        ActivityOpenDetailsModalClickAction.Dialog dialog;
        Intrinsics.checkNotNullParameter(clickAction, "<this>");
        ActivityOpenDetailsModalClickAction activityOpenDetailsModalClickAction = clickAction.getActivityOpenDetailsModalClickAction();
        ClientSideAnalytics clientSideAnalytics = null;
        ActivityEGDSFullScreenDialog activityEGDSFullScreenDialog = (activityOpenDetailsModalClickAction == null || (dialog = activityOpenDetailsModalClickAction.getDialog()) == null) ? null : dialog.getActivityEGDSFullScreenDialog();
        String title = (activityEGDSFullScreenDialog == null || (toolbar3 = activityEGDSFullScreenDialog.getToolbar()) == null || (eGDSDialogToolbarFragment3 = toolbar3.getEGDSDialogToolbarFragment()) == null) ? null : eGDSDialogToolbarFragment3.getTitle();
        String text = (activityEGDSFullScreenDialog == null || (toolbar2 = activityEGDSFullScreenDialog.getToolbar()) == null || (eGDSDialogToolbarFragment2 = toolbar2.getEGDSDialogToolbarFragment()) == null || (subTitle = eGDSDialogToolbarFragment2.getSubTitle()) == null || (egdsPlainText = subTitle.getEgdsPlainText()) == null) ? null : egdsPlainText.getText();
        String closeText = (activityEGDSFullScreenDialog == null || (toolbar = activityEGDSFullScreenDialog.getToolbar()) == null || (eGDSDialogToolbarFragment = toolbar.getEGDSDialogToolbarFragment()) == null) ? null : eGDSDialogToolbarFragment.getCloseText();
        if (activityEGDSFullScreenDialog != null && (closeAnalytics = activityEGDSFullScreenDialog.getCloseAnalytics()) != null) {
            clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
        }
        return new DialogData(title, text, closeText, clientSideAnalytics, clickAction.getClientSideAnalytics().getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: c */
    public static final DetailLinkData m103157c(@NotNull ActivityAnchoredMessageFragment activityAnchoredMessageFragment) {
        Intrinsics.checkNotNullParameter(activityAnchoredMessageFragment, "<this>");
        String text = activityAnchoredMessageFragment.getText();
        ActivityAnchoredMessageFragment.Icon icon = activityAnchoredMessageFragment.getIcon();
        Icon icon2 = icon != null ? icon.getIcon() : null;
        ActivityAnchoredMessageFragment.ClickAction clickAction = activityAnchoredMessageFragment.getClickAction();
        return new DetailLinkData(activityAnchoredMessageFragment.getAccessibilityText(), text, icon2, clickAction != null ? m103155a(clickAction) : null);
    }
}
