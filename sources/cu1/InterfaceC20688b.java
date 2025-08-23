package cu1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.GraphQLPairInput;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import re.CreditCardCheckPrequalificationResponse;

/* compiled from: CreditCardApplicationNavigationEvent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcu1/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "g", "Lcu1/b$a;", "Lcu1/b$b;", "Lcu1/b$c;", "Lcu1/b$d;", "Lcu1/b$e;", "Lcu1/b$f;", "Lcu1/b$g;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cu1.b */
/* loaded from: classes18.dex */
public interface InterfaceC20688b {

    /* compiled from: CreditCardApplicationNavigationEvent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcu1/b$a;", "Lcu1/b;", "", "Lmd0/df1;", "prefillInfo", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cu1.b$a, reason: from toString */
    public static final /* data */ class NavigateToApplicationFormScreen implements InterfaceC20688b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<GraphQLPairInput> prefillInfo;

        /* JADX WARN: Multi-variable type inference failed */
        public NavigateToApplicationFormScreen() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a */
        public final List<GraphQLPairInput> m60618a() {
            return this.prefillInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToApplicationFormScreen) && Intrinsics.m123810e(this.prefillInfo, ((NavigateToApplicationFormScreen) other).prefillInfo);
        }

        public int hashCode() {
            List<GraphQLPairInput> list = this.prefillInfo;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToApplicationFormScreen(prefillInfo=" + this.prefillInfo + ")";
        }

        public NavigateToApplicationFormScreen(List<GraphQLPairInput> list) {
            this.prefillInfo = list;
        }

        public /* synthetic */ NavigateToApplicationFormScreen(List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : list);
        }
    }

    /* compiled from: CreditCardApplicationNavigationEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcu1/b$c;", "Lcu1/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cu1.b$c */
    public static final /* data */ class c implements InterfaceC20688b {

        /* renamed from: a */
        @NotNull
        public static final c f71365a = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -154275287;
        }

        @NotNull
        public String toString() {
            return "NavigateToErrorScreen";
        }
    }

    /* compiled from: CreditCardApplicationNavigationEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcu1/b$d;", "Lcu1/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cu1.b$d */
    public static final /* data */ class d implements InterfaceC20688b {

        /* renamed from: a */
        @NotNull
        public static final d f71366a = new d();

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -2134106634;
        }

        @NotNull
        public String toString() {
            return "NavigateToHomeScreen";
        }
    }

    /* compiled from: CreditCardApplicationNavigationEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcu1/b$e;", "Lcu1/b;", "", "applicantFirstName", "Lre/ym$a;", "Lcom/eg/shareduicomponents/creditcard/models/actions/CreditCardCheckPrequalificationData;", "prequalificationData", "<init>", "(Ljava/lang/String;Lre/ym$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getApplicantFirstName", "b", "Lre/ym$a;", "getPrequalificationData", "()Lre/ym$a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cu1.b$e, reason: from toString */
    public static final /* data */ class NavigateToOfferScreen implements InterfaceC20688b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String applicantFirstName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CreditCardCheckPrequalificationResponse.Data prequalificationData;

        public NavigateToOfferScreen(@NotNull String applicantFirstName, CreditCardCheckPrequalificationResponse.Data data) {
            Intrinsics.checkNotNullParameter(applicantFirstName, "applicantFirstName");
            this.applicantFirstName = applicantFirstName;
            this.prequalificationData = data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToOfferScreen)) {
                return false;
            }
            NavigateToOfferScreen navigateToOfferScreen = (NavigateToOfferScreen) other;
            return Intrinsics.m123810e(this.applicantFirstName, navigateToOfferScreen.applicantFirstName) && Intrinsics.m123810e(this.prequalificationData, navigateToOfferScreen.prequalificationData);
        }

        public int hashCode() {
            int iHashCode = this.applicantFirstName.hashCode() * 31;
            CreditCardCheckPrequalificationResponse.Data data = this.prequalificationData;
            return iHashCode + (data == null ? 0 : data.hashCode());
        }

        @NotNull
        public String toString() {
            return "NavigateToOfferScreen(applicantFirstName=" + this.applicantFirstName + ", prequalificationData=" + this.prequalificationData + ")";
        }
    }

    /* compiled from: CreditCardApplicationNavigationEvent.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcu1/b$f;", "Lcu1/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cu1.b$f */
    public static final /* data */ class f implements InterfaceC20688b {

        /* renamed from: a */
        @NotNull
        public static final f f71369a = new f();

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 1337791630;
        }

        @NotNull
        public String toString() {
            return "NavigateToPreviousScreen";
        }
    }

    /* compiled from: CreditCardApplicationNavigationEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcu1/b$g;", "Lcu1/b;", "Lke/s3;", "link", "<init>", "(Lke/s3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/s3;", "()Lke/s3;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cu1.b$g, reason: from toString */
    public static final /* data */ class NavigateToWebView implements InterfaceC20688b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiLinkAction link;

        public NavigateToWebView(@NotNull UiLinkAction link) {
            Intrinsics.checkNotNullParameter(link, "link");
            this.link = link;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getLink() {
            return this.link;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToWebView) && Intrinsics.m123810e(this.link, ((NavigateToWebView) other).link);
        }

        public int hashCode() {
            return this.link.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToWebView(link=" + this.link + ")";
        }
    }

    /* compiled from: CreditCardApplicationNavigationEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lcu1/b$b;", "Lcu1/b;", "", "phoneNumber", "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "<init>", "(Ljava/lang/String;Lmd0/pa0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/pa0;", "getCreditCardType", "()Lmd0/pa0;", "getCreditCardType$annotations", "()V", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cu1.b$b, reason: from toString */
    public static final /* data */ class NavigateToConfirmIdentityScreen implements InterfaceC20688b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String phoneNumber;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final pa0 creditCardType;

        public NavigateToConfirmIdentityScreen(@NotNull String phoneNumber, @NotNull pa0 creditCardType) {
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            Intrinsics.checkNotNullParameter(creditCardType, "creditCardType");
            this.phoneNumber = phoneNumber;
            this.creditCardType = creditCardType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToConfirmIdentityScreen)) {
                return false;
            }
            NavigateToConfirmIdentityScreen navigateToConfirmIdentityScreen = (NavigateToConfirmIdentityScreen) other;
            return Intrinsics.m123810e(this.phoneNumber, navigateToConfirmIdentityScreen.phoneNumber) && this.creditCardType == navigateToConfirmIdentityScreen.creditCardType;
        }

        public int hashCode() {
            return (this.phoneNumber.hashCode() * 31) + this.creditCardType.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToConfirmIdentityScreen(phoneNumber=" + this.phoneNumber + ", creditCardType=" + this.creditCardType + ")";
        }

        public /* synthetic */ NavigateToConfirmIdentityScreen(String str, pa0 pa0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? pa0.f197605i : pa0Var);
        }
    }
}
