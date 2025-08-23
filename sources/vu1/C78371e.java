package vu1;

import bt1.InterfaceC7001a;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.pa0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PillarPageAnalyticsEventUtils.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010*\f\b\u0000\u0010\u0011\"\u00020\f2\u00020\f¨\u0006\u0012"}, m122960d2 = {"Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "Lvu1/w0;", "origin", "Lbt1/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/pa0;Lvu1/w0;)Lbt1/a$b;", "Lke/s3;", "uiLinkAction", "Lbt1/a;", "b", "(Lke/s3;)Lbt1/a;", "", "Lcom/eg/shareduicomponents/creditcard/presentation/composables/pillarpage/common/ReferrerId;", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lbt1/a;", "ReferrerId", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu1.e */
/* loaded from: classes18.dex */
public final class C78371e {

    /* compiled from: PillarPageAnalyticsEventUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f321027a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f321028b;

        static {
            int[] iArr = new int[EnumC78408w0.values().length];
            try {
                iArr[EnumC78408w0.f321183e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78408w0.f321182d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC78408w0.f321184f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f321027a = iArr;
            int[] iArr2 = new int[pa0.values().length];
            try {
                iArr2[pa0.f197603g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[pa0.f197604h.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f321028b = iArr2;
        }
    }

    /* renamed from: a */
    public static final InterfaceC7001a.CheckNowSelected m246140a(@NotNull pa0 creditCardType, @NotNull EnumC78408w0 origin) {
        String str;
        Intrinsics.checkNotNullParameter(creditCardType, "creditCardType");
        Intrinsics.checkNotNullParameter(origin, "origin");
        int i14 = a.f321027a[origin.ordinal()];
        if (i14 == 1) {
            str = "compare table";
        } else if (i14 == 2) {
            str = "top of page";
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "details section";
        }
        int i15 = a.f321028b[creditCardType.ordinal()];
        if (i15 == 1) {
            return new InterfaceC7001a.CheckNowSelected(str, "fees 99pa");
        }
        if (i15 != 2) {
            return null;
        }
        return new InterfaceC7001a.CheckNowSelected(str, "no fees");
    }

    /* renamed from: b */
    public static final InterfaceC7001a m246141b(@NotNull UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        return m246142c(uiLinkAction.getAnalytics().getClientSideAnalytics().getReferrerId());
    }

    /* renamed from: c */
    public static final InterfaceC7001a m246142c(@NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        if (StringsKt.m130301U(referrerId, "WellsFargo.Selected", false, 2, null)) {
            return InterfaceC7001a.j.f36571a;
        }
        if (StringsKt.m130301U(referrerId, "NoAnnualFees", false, 2, null)) {
            return new InterfaceC7001a.InfoSelected("no fees");
        }
        if (StringsKt.m130301U(referrerId, "$99AnnualFees", false, 2, null)) {
            return new InterfaceC7001a.InfoSelected("fees 99pa");
        }
        if (StringsKt.m130301U(referrerId, "ImportantCreditTerms", false, 2, null) || StringsKt.m130301U(referrerId, "OKT&C", false, 2, null)) {
            return InterfaceC7001a.i.f36570a;
        }
        if (StringsKt.m130301U(referrerId, "BenefitsTerms", false, 2, null)) {
            return InterfaceC7001a.a.f36562a;
        }
        if (StringsKt.m130301U(referrerId, "NoFees.Disclosure", false, 2, null)) {
            return new InterfaceC7001a.DisclosureSelected("no fees");
        }
        if (StringsKt.m130301U(referrerId, "Fees99pa.Disclosure", false, 2, null)) {
            return new InterfaceC7001a.DisclosureSelected("fees 99pa");
        }
        if (StringsKt.m130301U(referrerId, "NoFees.ShowMore", false, 2, null)) {
            return new InterfaceC7001a.ShowMoreSelected("no fees");
        }
        if (StringsKt.m130301U(referrerId, "Fees99pa.ShowMore", false, 2, null)) {
            return new InterfaceC7001a.ShowMoreSelected("fees 99pa");
        }
        return null;
    }
}
