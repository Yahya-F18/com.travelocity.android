package gk2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.oz0;
import md0.qz0;
import md0.uh1;
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p699wb.PackageDetailsPrimersQuery;
import re.EgdsHeadingFragment;
import re.IconFragment;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: PackageDetailsPageExt.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007¨\u0006\r"}, m122960d2 = {"Lgk2/a;", "", "<init>", "()V", "Lwb/r0$m;", "Loj2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwb/r0$m;)Loj2/i;", "Lke/s3;", "Llq/p1;", "b", "(Lke/s3;)Llq/p1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gk2.a */
/* loaded from: classes2.dex */
public final class C30310a {

    /* renamed from: a */
    @NotNull
    public static final C30310a f113355a = new C30310a();

    /* renamed from: a */
    public final PackagesError m90565a(@NotNull PackageDetailsPrimersQuery.Data data) {
        PackageDetailsPrimersQuery.OnPackageUIExternalLinkAction onPackageUIExternalLinkAction;
        PackageDetailsPrimersQuery.Button1 button;
        PackageDetailsPrimersQuery.OnPackageUIExternalLinkAction onPackageUIExternalLinkAction2;
        PackageDetailsPrimersQuery.Analytics analytics;
        Intrinsics.checkNotNullParameter(data, "<this>");
        PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess = data.getPackagePrimers().getPrebundlePackageDetailsPrimers().getOnPrebundlePackageDetailsPrimersSuccess();
        PackageDetailsPrimersQuery.CriticalModuleFailureError criticalModuleFailureError = onPrebundlePackageDetailsPrimersSuccess != null ? onPrebundlePackageDetailsPrimersSuccess.getCriticalModuleFailureError() : null;
        if (criticalModuleFailureError == null) {
            return null;
        }
        IconFragment iconFragment = criticalModuleFailureError.getOnPackageUIExternalLinkEmptyStateError().getIcon().getIconFragment();
        PackageDetailsPrimersQuery.ErrorAction errorAction = criticalModuleFailureError.getOnPackageUIExternalLinkEmptyStateError().getErrorAction();
        ClientSideAnalytics clientSideAnalytics = (errorAction == null || (onPackageUIExternalLinkAction2 = errorAction.getOnPackageUIExternalLinkAction()) == null || (analytics = onPackageUIExternalLinkAction2.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        PackageDetailsPrimersQuery.ErrorAction errorAction2 = criticalModuleFailureError.getOnPackageUIExternalLinkEmptyStateError().getErrorAction();
        PackagesErrorButton packagesErrorButton = new PackagesErrorButton((errorAction2 == null || (onPackageUIExternalLinkAction = errorAction2.getOnPackageUIExternalLinkAction()) == null || (button = onPackageUIExternalLinkAction.getButton()) == null) ? null : button.getPrimary(), new AbstractC82441k.Primary(EnumC82438h.f340253g), clientSideAnalytics, null);
        InterfaceC57818k.a aVar = InterfaceC57818k.a.f229941d;
        String text = criticalModuleFailureError.getOnPackageUIExternalLinkEmptyStateError().getPrimary().getEgdsHeadingFragment().getText();
        String str = text.length() > 0 ? text : null;
        List<PackageDetailsPrimersQuery.Secondary2> listM249054d = criticalModuleFailureError.getOnPackageUIExternalLinkEmptyStateError().m249054d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM249054d.iterator();
        while (it.hasNext()) {
            EgdsPlainText egdsPlainText = ((PackageDetailsPrimersQuery.Secondary2) it.next()).getEgdsTextWrapper().getEgdsPlainText();
            String text2 = egdsPlainText != null ? egdsPlainText.getText() : null;
            if (text2 != null) {
                arrayList.add(text2);
            }
        }
        return new PackagesError(aVar, str, arrayList, packagesErrorButton, new Icon(iconFragment.getId(), iconFragment.getDescription(), uh1.MEDIUM, iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()));
    }

    @NotNull
    /* renamed from: b */
    public final FlightsAction m90566b(@NotNull UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "<this>");
        FlightsAction.DisplayAnalytics displayAnalytics = new FlightsAction.DisplayAnalytics(uiLinkAction.getAnalytics().get__typename(), new FlightsAnalytics(uiLinkAction.getAnalytics().getClientSideAnalytics().getReferrerId(), uiLinkAction.getAnalytics().getClientSideAnalytics().getLinkName()));
        String accessibility = uiLinkAction.getAccessibility();
        List listM123527n = C41063f.m123527n();
        qz0 qz0Var = qz0.f198808y;
        oz0 oz0Var = oz0.f197378j;
        HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
        String strValueOf = String.valueOf(httpURI != null ? httpURI.getRelativePath() : null);
        String str = uiLinkAction.getResource().get__typename();
        HttpURI httpURI2 = uiLinkAction.getResource().getUri().getHttpURI();
        return new FlightsAction(displayAnalytics, accessibility, listM123527n, "", null, null, qz0Var, oz0Var, null, null, new FlightsAction.RelativeURI(strValueOf, String.valueOf(httpURI2 != null ? httpURI2.getValue() : null), str));
    }

    /* renamed from: c */
    public final PackagesError m90567c(@NotNull PackageDetailsPrimersQuery.Data data) {
        PackageDetailsPrimersQuery.Primers primers;
        List<PackageDetailsPrimersQuery.ProductContentPrimer> listM249095c;
        PackageDetailsPrimersQuery.OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer;
        PackageDetailsPrimersQuery.FallbackError fallbackError;
        EgdsHeadingFragment egdsHeadingFragment;
        PackageDetailsPrimersQuery.OnPackageUIButton onPackageUIButton;
        PackageDetailsPrimersQuery.Action1 action;
        PackageDetailsPrimersQuery.OnPackageUIButton onPackageUIButton2;
        PackageDetailsPrimersQuery.Button button;
        UiLinkAction.Analytics analytics;
        PackageDetailsPrimersQuery.OnPackageUIButton onPackageUIButton3;
        PackageDetailsPrimersQuery.Action1 action2;
        Intrinsics.checkNotNullParameter(data, "<this>");
        PackageDetailsPrimersQuery.OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess = data.getPackagePrimers().getPrebundlePackageDetailsPrimers().getOnPrebundlePackageDetailsPrimersSuccess();
        if (onPrebundlePackageDetailsPrimersSuccess != null && (primers = onPrebundlePackageDetailsPrimersSuccess.getPrimers()) != null && (listM249095c = primers.m249095c()) != null) {
            Iterator<T> it = listM249095c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    onMishopUIFlightContentPrimer = null;
                    break;
                }
                onMishopUIFlightContentPrimer = ((PackageDetailsPrimersQuery.ProductContentPrimer) it.next()).getProductContentPrimer().getOnMishopUIFlightContentPrimer();
                if (onMishopUIFlightContentPrimer != null) {
                    break;
                }
            }
            if (onMishopUIFlightContentPrimer != null && (fallbackError = onMishopUIFlightContentPrimer.getFallbackError()) != null) {
                PackageDetailsPrimersQuery.Graphic graphic = fallbackError.getOnPackageUIMessagingCard().getGraphic();
                IconFragment iconFragment = graphic != null ? graphic.getIconFragment() : null;
                PackageDetailsPrimersQuery.Action action3 = fallbackError.getOnPackageUIMessagingCard().getAction();
                UiLinkAction uiLinkAction = (action3 == null || (onPackageUIButton3 = action3.getOnPackageUIButton()) == null || (action2 = onPackageUIButton3.getAction()) == null) ? null : action2.getUiLinkAction();
                ClientSideAnalytics clientSideAnalytics = (uiLinkAction == null || (analytics = uiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
                PackageDetailsPrimersQuery.Action action4 = fallbackError.getOnPackageUIMessagingCard().getAction();
                String primary = (action4 == null || (onPackageUIButton2 = action4.getOnPackageUIButton()) == null || (button = onPackageUIButton2.getButton()) == null) ? null : button.getPrimary();
                AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                PackageDetailsPrimersQuery.Action action5 = fallbackError.getOnPackageUIMessagingCard().getAction();
                PackagesErrorButton packagesErrorButton = new PackagesErrorButton(primary, primary2, clientSideAnalytics, (action5 == null || (onPackageUIButton = action5.getOnPackageUIButton()) == null || (action = onPackageUIButton.getAction()) == null) ? null : action.getUiLinkAction());
                InterfaceC57818k.a aVar = InterfaceC57818k.a.f229941d;
                PackageDetailsPrimersQuery.Primary1 primary3 = fallbackError.getOnPackageUIMessagingCard().getPrimary();
                String text = (primary3 == null || (egdsHeadingFragment = primary3.getEgdsHeadingFragment()) == null) ? null : egdsHeadingFragment.getText();
                String str = (text == null || text.length() <= 0) ? null : text;
                List<PackageDetailsPrimersQuery.Secondary1> listM249060d = fallbackError.getOnPackageUIMessagingCard().m249060d();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it4 = listM249060d.iterator();
                while (it4.hasNext()) {
                    EgdsPlainText egdsPlainText = ((PackageDetailsPrimersQuery.Secondary1) it4.next()).getEgdsTextWrapper().getEgdsPlainText();
                    String text2 = egdsPlainText != null ? egdsPlainText.getText() : null;
                    if (text2 != null) {
                        arrayList.add(text2);
                    }
                }
                return new PackagesError(aVar, str, arrayList, packagesErrorButton, iconFragment != null ? new Icon(iconFragment.getId(), iconFragment.getDescription(), uh1.MEDIUM, iconFragment.getToken(), iconFragment.getTheme(), iconFragment.getTitle(), iconFragment.getSpotLight()) : null);
            }
        }
        return null;
    }
}
