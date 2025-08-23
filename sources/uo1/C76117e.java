package uo1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cy1;
import org.jetbrains.annotations.NotNull;
import p735xc.CheckoutDetailsBookButtonQuery;
import p806zc.BookingDialog;
import p806zc.CheckoutDialog;
import p806zc.CheckoutExternalBookButton;
import p806zc.CheckoutPrimaryBookButton;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003*\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxc/a$c;", "", "defaultFallback", "", "Luo1/a;", "d", "(Lxc/a$c;Ljava/lang/String;)Ljava/util/List;", "Lxc/a$d;", "Luo1/b;", "e", "(Lxc/a$d;)Ljava/util/List;", "Lxc/a$g;", "defaultButton", "b", "(Lxc/a$g;Ljava/lang/String;)Luo1/a;", "Lxc/a$a;", "buttonsList", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "paymentMethodUrn", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uo1.e */
/* loaded from: classes18.dex */
public final class C76117e {
    /* renamed from: a */
    public static final List<CheckoutBookButtonData> m238283a(List<CheckoutDetailsBookButtonQuery.Button> list, @NotNull String defaultFallback) {
        String str;
        CheckoutBookButtonData checkoutBookButtonData;
        Intrinsics.checkNotNullParameter(defaultFallback, "defaultFallback");
        if (list == null) {
            return null;
        }
        List<CheckoutDetailsBookButtonQuery.Button> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (CheckoutDetailsBookButtonQuery.Button button : list2) {
            if (button.getCheckoutPrimaryBookButton() != null) {
                String primary = button.getCheckoutPrimaryBookButton().getContent().getPrimary();
                checkoutBookButtonData = new CheckoutBookButtonData(false, primary == null ? defaultFallback : primary, button.getCheckoutPrimaryBookButton().getPaymentMethod(), null, "BookButton", null, 41, null);
            } else if (button.getCheckoutExternalBookButton() != null) {
                checkoutBookButtonData = new CheckoutBookButtonData(false, button.getCheckoutExternalBookButton().getSrc().getAlt(), button.getCheckoutExternalBookButton().getPaymentMethod(), button.getCheckoutExternalBookButton().getSrc().getButtonSourceType(), "BookButton", new UrlButtonParams(button.getCheckoutExternalBookButton().getSrc().getUrl(), button.getCheckoutExternalBookButton().getSrc().getAlt()), 1, null);
            } else {
                str = defaultFallback;
                checkoutBookButtonData = new CheckoutBookButtonData(true, str, null, null, "FallbackBookButton", null, 40, null);
                arrayList.add(checkoutBookButtonData);
                defaultFallback = str;
            }
            str = defaultFallback;
            arrayList.add(checkoutBookButtonData);
            defaultFallback = str;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final CheckoutBookButtonData m238284b(CheckoutDetailsBookButtonQuery.DefaultButton defaultButton, @NotNull String defaultFallback) {
        CheckoutExternalBookButton checkoutExternalBookButton;
        CheckoutPrimaryBookButton checkoutPrimaryBookButton;
        Intrinsics.checkNotNullParameter(defaultFallback, "defaultFallback");
        CheckoutExternalBookButton.Metadata metadata = null;
        if (((defaultButton == null || (checkoutPrimaryBookButton = defaultButton.getCheckoutPrimaryBookButton()) == null) ? null : checkoutPrimaryBookButton.getContent()) != null) {
            String primary = defaultButton.getCheckoutPrimaryBookButton().getContent().getPrimary();
            return new CheckoutBookButtonData(true, primary == null ? defaultFallback : primary, defaultButton.getCheckoutPrimaryBookButton().getPaymentMethod(), null, "BookButton", null, 40, null);
        }
        if (defaultButton != null && (checkoutExternalBookButton = defaultButton.getCheckoutExternalBookButton()) != null) {
            metadata = checkoutExternalBookButton.getMetadata();
        }
        return metadata != null ? new CheckoutBookButtonData(true, defaultButton.getCheckoutExternalBookButton().getSrc().getAlt(), defaultButton.getCheckoutExternalBookButton().getPaymentMethod(), defaultButton.getCheckoutExternalBookButton().getSrc().getButtonSourceType(), "BookButton", new UrlButtonParams(defaultButton.getCheckoutExternalBookButton().getSrc().getUrl(), defaultButton.getCheckoutExternalBookButton().getSrc().getAlt())) : new CheckoutBookButtonData(true, defaultFallback, null, null, "FallbackBookButton", null, 40, null);
    }

    /* renamed from: c */
    public static final String m238285c(@NotNull String paymentMethodUrn) {
        Intrinsics.checkNotNullParameter(paymentMethodUrn, "paymentMethodUrn");
        int iHashCode = paymentMethodUrn.hashCode();
        if (iHashCode == -1460965748) {
            if (paymentMethodUrn.equals("urn:expe:taxo:payments:method:paypal")) {
                return "PayPal";
            }
            return null;
        }
        if (iHashCode == -1194940467) {
            if (paymentMethodUrn.equals("urn:expe:taxo:payments:method:loyalty")) {
                return "loyalty_burn";
            }
            return null;
        }
        if (iHashCode == 2096402260 && paymentMethodUrn.equals("urn:expe:taxo:payments:method:gift-card")) {
            return "gift_card_module";
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final List<CheckoutBookButtonData> m238286d(CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, @NotNull String defaultFallback) {
        Intrinsics.checkNotNullParameter(defaultFallback, "defaultFallback");
        ArrayList arrayList = new ArrayList();
        arrayList.add(m238284b(checkoutBookButton != null ? checkoutBookButton.getDefaultButton() : null, defaultFallback));
        List<CheckoutBookButtonData> listM238283a = m238283a(checkoutBookButton != null ? checkoutBookButton.m260438a() : null, defaultFallback);
        if (listM238283a != null) {
            arrayList.addAll(listM238283a);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public static final List<CheckoutBookingDialogData> m238287e(CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup checkoutBookingDialogGroup) {
        List<CheckoutDetailsBookButtonQuery.DialogList> listM260441b;
        CheckoutBookingDialogData checkoutBookingDialogData;
        CheckoutDialog checkoutDialog;
        CheckoutDialog.Data data;
        List<CheckoutDialog.PrimaryContent> listM273337b;
        CheckoutDialog.PrimaryContent primaryContent;
        CheckoutDialog checkoutDialog2;
        CheckoutDialog.Data data2;
        CheckoutDialog.Loader loader;
        CheckoutDialog checkoutDialog3;
        CheckoutDialog.Data data3;
        List<CheckoutDialog.PrimaryContent> listM273337b2;
        CheckoutDialog.PrimaryContent primaryContent2;
        CheckoutDetailsBookButtonQuery.DefaultDialog defaultDialog;
        List<CheckoutDetailsBookButtonQuery.Dialog> listM260447a;
        CheckoutDetailsBookButtonQuery.Dialog dialog;
        CheckoutDialog checkoutDialog4;
        CheckoutDialog.Data data4;
        List<CheckoutDialog.PrimaryContent> listM273337b3;
        CheckoutDialog.PrimaryContent primaryContent3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = null;
        if (((checkoutBookingDialogGroup == null || (defaultDialog = checkoutBookingDialogGroup.getDefaultDialog()) == null || (listM260447a = defaultDialog.m260447a()) == null || (dialog = (CheckoutDetailsBookButtonQuery.Dialog) CollectionsKt.firstOrNull(listM260447a)) == null || (checkoutDialog4 = dialog.getCheckoutDialog()) == null || (data4 = checkoutDialog4.getData()) == null || (listM273337b3 = data4.m273337b()) == null || (primaryContent3 = (CheckoutDialog.PrimaryContent) CollectionsKt.firstOrNull(listM273337b3)) == null) ? null : primaryContent3.getText()) != null) {
            CheckoutDetailsBookButtonQuery.Dialog dialog2 = (CheckoutDetailsBookButtonQuery.Dialog) CollectionsKt.firstOrNull(checkoutBookingDialogGroup.getDefaultDialog().m260447a());
            String text = (dialog2 == null || (checkoutDialog3 = dialog2.getCheckoutDialog()) == null || (data3 = checkoutDialog3.getData()) == null || (listM273337b2 = data3.m273337b()) == null || (primaryContent2 = (CheckoutDialog.PrimaryContent) CollectionsKt.firstOrNull(listM273337b2)) == null) ? null : primaryContent2.getText();
            CheckoutDetailsBookButtonQuery.Dialog dialog3 = (CheckoutDetailsBookButtonQuery.Dialog) CollectionsKt.firstOrNull(checkoutBookingDialogGroup.getDefaultDialog().m260447a());
            cy1 size = (dialog3 == null || (checkoutDialog2 = dialog3.getCheckoutDialog()) == null || (data2 = checkoutDialog2.getData()) == null || (loader = data2.getLoader()) == null) ? null : loader.getSize();
            CheckoutDetailsBookButtonQuery.Dialog dialog4 = (CheckoutDetailsBookButtonQuery.Dialog) CollectionsKt.firstOrNull(checkoutBookingDialogGroup.getDefaultDialog().m260447a());
            arrayList.add(new CheckoutBookingDialogData(true, size, text, (dialog4 == null || (checkoutDialog = dialog4.getCheckoutDialog()) == null || (data = checkoutDialog.getData()) == null || (listM273337b = data.m273337b()) == null || (primaryContent = (CheckoutDialog.PrimaryContent) CollectionsKt.firstOrNull(listM273337b)) == null) ? null : primaryContent.getAccessibility(), checkoutBookingDialogGroup.getDefaultDialog().getPaymentMethod()));
        }
        if (checkoutBookingDialogGroup != null && (listM260441b = checkoutBookingDialogGroup.m260441b()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (CheckoutDetailsBookButtonQuery.DialogList dialogList : listM260441b) {
                BookingDialog.Dialog dialog5 = (BookingDialog.Dialog) CollectionsKt.firstOrNull(dialogList.getBookingDialog().m273325a());
                if (dialog5 != null) {
                    String paymentMethod = dialogList.getBookingDialog().getPaymentMethod();
                    CheckoutDialog.PrimaryContent primaryContent4 = (CheckoutDialog.PrimaryContent) CollectionsKt.firstOrNull(dialog5.getCheckoutDialog().getData().m273337b());
                    String text2 = primaryContent4 != null ? primaryContent4.getText() : null;
                    CheckoutDialog.PrimaryContent primaryContent5 = (CheckoutDialog.PrimaryContent) CollectionsKt.firstOrNull(dialog5.getCheckoutDialog().getData().m273337b());
                    String accessibility = primaryContent5 != null ? primaryContent5.getAccessibility() : null;
                    CheckoutDialog.Loader loader2 = dialog5.getCheckoutDialog().getData().getLoader();
                    checkoutBookingDialogData = new CheckoutBookingDialogData(false, loader2 != null ? loader2.getSize() : null, text2, accessibility, paymentMethod, 1, null);
                } else {
                    checkoutBookingDialogData = null;
                }
                if (checkoutBookingDialogData != null) {
                    arrayList3.add(checkoutBookingDialogData);
                }
            }
            arrayList2 = arrayList3;
        }
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }
}
