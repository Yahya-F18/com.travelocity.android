package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.CreditCardConfirmIdentityRequestCodeInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79562y;
import p734xb.C81921a6;
import p734xb.C82412z5;
import qa.InterfaceC62145g;
import re.CreditCardApplicationFormError;
import re.CreditCardConfirmIdentityRequestCodeResponse;

/* compiled from: CreditCardConfirmIdentityRequestCodeMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+(%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lwb/y;", "Lma/q0;", "Lwb/y$c;", "Lmd0/u40;", "context", "Lmd0/s80;", "input", "<init>", "(Lmd0/u40;Lmd0/s80;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/s80;", "()Lmd0/s80;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.y, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardConfirmIdentityRequestCodeMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325759d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreditCardConfirmIdentityRequestCodeInput input;

    /* compiled from: CreditCardConfirmIdentityRequestCodeMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/y$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.y$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249375a() {
            return "mutation CreditCardConfirmIdentityRequestCode($context: ContextInput!, $input: CreditCardConfirmIdentityRequestCodeInput!) { creditCardConfirmIdentityRequestCode(context: $context, requestCodeInput: $input) { __typename ...creditCardApplicationFormError ...creditCardConfirmIdentityRequestCodeResponse } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment creditCardApplicationFormError on CreditCardApplicationFormError { errorBanner { __typename ...uiBanner } fieldErrors { errorMessage fieldIdentifier } }  fragment creditCardConfirmIdentityRequestCodeResponse on CreditCardConfirmIdentityRequestCodeResponse { nextScreen }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardConfirmIdentityRequestCodeMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/y$b;", "", "", "__typename", "Lre/gl;", "creditCardApplicationFormError", "Lre/cn;", "creditCardConfirmIdentityRequestCodeResponse", "<init>", "(Ljava/lang/String;Lre/gl;Lre/cn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/gl;", "()Lre/gl;", "Lre/cn;", "()Lre/cn;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.y$b, reason: from toString */
    public static final /* data */ class CreditCardConfirmIdentityRequestCode {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationFormError creditCardApplicationFormError;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CreditCardConfirmIdentityRequestCodeResponse creditCardConfirmIdentityRequestCodeResponse;

        public CreditCardConfirmIdentityRequestCode(@NotNull String __typename, CreditCardApplicationFormError creditCardApplicationFormError, CreditCardConfirmIdentityRequestCodeResponse creditCardConfirmIdentityRequestCodeResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.creditCardApplicationFormError = creditCardApplicationFormError;
            this.creditCardConfirmIdentityRequestCodeResponse = creditCardConfirmIdentityRequestCodeResponse;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormError getCreditCardApplicationFormError() {
            return this.creditCardApplicationFormError;
        }

        /* renamed from: b, reason: from getter */
        public final CreditCardConfirmIdentityRequestCodeResponse getCreditCardConfirmIdentityRequestCodeResponse() {
            return this.creditCardConfirmIdentityRequestCodeResponse;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreditCardConfirmIdentityRequestCode)) {
                return false;
            }
            CreditCardConfirmIdentityRequestCode creditCardConfirmIdentityRequestCode = (CreditCardConfirmIdentityRequestCode) other;
            return Intrinsics.m123810e(this.__typename, creditCardConfirmIdentityRequestCode.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormError, creditCardConfirmIdentityRequestCode.creditCardApplicationFormError) && Intrinsics.m123810e(this.creditCardConfirmIdentityRequestCodeResponse, creditCardConfirmIdentityRequestCode.creditCardConfirmIdentityRequestCodeResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CreditCardApplicationFormError creditCardApplicationFormError = this.creditCardApplicationFormError;
            int iHashCode2 = (iHashCode + (creditCardApplicationFormError == null ? 0 : creditCardApplicationFormError.hashCode())) * 31;
            CreditCardConfirmIdentityRequestCodeResponse creditCardConfirmIdentityRequestCodeResponse = this.creditCardConfirmIdentityRequestCodeResponse;
            return iHashCode2 + (creditCardConfirmIdentityRequestCodeResponse != null ? creditCardConfirmIdentityRequestCodeResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CreditCardConfirmIdentityRequestCode(__typename=" + this.__typename + ", creditCardApplicationFormError=" + this.creditCardApplicationFormError + ", creditCardConfirmIdentityRequestCodeResponse=" + this.creditCardConfirmIdentityRequestCodeResponse + ")";
        }
    }

    /* compiled from: CreditCardConfirmIdentityRequestCodeMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/y$c;", "Lma/q0$a;", "Lwb/y$b;", "creditCardConfirmIdentityRequestCode", "<init>", "(Lwb/y$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/y$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/y$b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.y$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardConfirmIdentityRequestCode creditCardConfirmIdentityRequestCode;

        public Data(@NotNull CreditCardConfirmIdentityRequestCode creditCardConfirmIdentityRequestCode) {
            Intrinsics.checkNotNullParameter(creditCardConfirmIdentityRequestCode, "creditCardConfirmIdentityRequestCode");
            this.creditCardConfirmIdentityRequestCode = creditCardConfirmIdentityRequestCode;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardConfirmIdentityRequestCode getCreditCardConfirmIdentityRequestCode() {
            return this.creditCardConfirmIdentityRequestCode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardConfirmIdentityRequestCode, ((Data) other).creditCardConfirmIdentityRequestCode);
        }

        public int hashCode() {
            return this.creditCardConfirmIdentityRequestCode.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardConfirmIdentityRequestCode=" + this.creditCardConfirmIdentityRequestCode + ")";
        }
    }

    public CreditCardConfirmIdentityRequestCodeMutation(@NotNull ContextInput context, @NotNull CreditCardConfirmIdentityRequestCodeInput input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        this.context = context;
        this.input = input;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82412z5.f340147a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CreditCardConfirmIdentityRequestCodeInput getInput() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249375a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardConfirmIdentityRequestCodeMutation)) {
            return false;
        }
        CreditCardConfirmIdentityRequestCodeMutation creditCardConfirmIdentityRequestCodeMutation = (CreditCardConfirmIdentityRequestCodeMutation) other;
        return Intrinsics.m123810e(this.context, creditCardConfirmIdentityRequestCodeMutation.context) && Intrinsics.m123810e(this.input, creditCardConfirmIdentityRequestCodeMutation.input);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d3a1c77ad22c0793df6943d22075530542bc3aafc75050d69f5fc9b0a0f37d5b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardConfirmIdentityRequestCode";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79562y.f328355a.m250738a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C81921a6.f338804a.m259425a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardConfirmIdentityRequestCodeMutation(context=" + this.context + ", input=" + this.input + ")";
    }
}
