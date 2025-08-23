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
import md0.CreditCardConfirmIdentitySendCodeInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79564z;
import p734xb.C81961c6;
import p734xb.C81981d6;
import qa.InterfaceC62145g;
import re.CreditCardApplicationFormError;
import re.CreditCardConfirmIdentitySendCodeResponse;

/* compiled from: CreditCardConfirmIdentitySendCodeMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+(%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lwb/z;", "Lma/q0;", "Lwb/z$c;", "Lmd0/u40;", "context", "Lmd0/v80;", "creditCardConfirmIdentitySendCodeInput", "<init>", "(Lmd0/u40;Lmd0/v80;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/v80;", "()Lmd0/v80;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.z, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardConfirmIdentitySendCodeMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325777d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreditCardConfirmIdentitySendCodeInput creditCardConfirmIdentitySendCodeInput;

    /* compiled from: CreditCardConfirmIdentitySendCodeMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/z$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.z$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249391a() {
            return "mutation CreditCardConfirmIdentitySendCode($context: ContextInput!, $creditCardConfirmIdentitySendCodeInput: CreditCardConfirmIdentitySendCodeInput!) { creditCardConfirmIdentitySendCode(context: $context, input: $creditCardConfirmIdentitySendCodeInput) { __typename ...creditCardConfirmIdentitySendCodeResponse ...creditCardApplicationFormError } }  fragment creditCardConfirmIdentitySendCodeResponse on CreditCardConfirmIdentitySendCodeResponse { nextScreen applicationFormPrefillInfo { __typename ... on GraphQLPair { key value } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment creditCardApplicationFormError on CreditCardApplicationFormError { errorBanner { __typename ...uiBanner } fieldErrors { errorMessage fieldIdentifier } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardConfirmIdentitySendCodeMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/z$b;", "", "", "__typename", "Lre/en;", "creditCardConfirmIdentitySendCodeResponse", "Lre/gl;", "creditCardApplicationFormError", "<init>", "(Ljava/lang/String;Lre/en;Lre/gl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/en;", "()Lre/en;", "Lre/gl;", "()Lre/gl;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.z$b, reason: from toString */
    public static final /* data */ class CreditCardConfirmIdentitySendCode {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CreditCardConfirmIdentitySendCodeResponse creditCardConfirmIdentitySendCodeResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationFormError creditCardApplicationFormError;

        public CreditCardConfirmIdentitySendCode(@NotNull String __typename, CreditCardConfirmIdentitySendCodeResponse creditCardConfirmIdentitySendCodeResponse, CreditCardApplicationFormError creditCardApplicationFormError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.creditCardConfirmIdentitySendCodeResponse = creditCardConfirmIdentitySendCodeResponse;
            this.creditCardApplicationFormError = creditCardApplicationFormError;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormError getCreditCardApplicationFormError() {
            return this.creditCardApplicationFormError;
        }

        /* renamed from: b, reason: from getter */
        public final CreditCardConfirmIdentitySendCodeResponse getCreditCardConfirmIdentitySendCodeResponse() {
            return this.creditCardConfirmIdentitySendCodeResponse;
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
            if (!(other instanceof CreditCardConfirmIdentitySendCode)) {
                return false;
            }
            CreditCardConfirmIdentitySendCode creditCardConfirmIdentitySendCode = (CreditCardConfirmIdentitySendCode) other;
            return Intrinsics.m123810e(this.__typename, creditCardConfirmIdentitySendCode.__typename) && Intrinsics.m123810e(this.creditCardConfirmIdentitySendCodeResponse, creditCardConfirmIdentitySendCode.creditCardConfirmIdentitySendCodeResponse) && Intrinsics.m123810e(this.creditCardApplicationFormError, creditCardConfirmIdentitySendCode.creditCardApplicationFormError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CreditCardConfirmIdentitySendCodeResponse creditCardConfirmIdentitySendCodeResponse = this.creditCardConfirmIdentitySendCodeResponse;
            int iHashCode2 = (iHashCode + (creditCardConfirmIdentitySendCodeResponse == null ? 0 : creditCardConfirmIdentitySendCodeResponse.hashCode())) * 31;
            CreditCardApplicationFormError creditCardApplicationFormError = this.creditCardApplicationFormError;
            return iHashCode2 + (creditCardApplicationFormError != null ? creditCardApplicationFormError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CreditCardConfirmIdentitySendCode(__typename=" + this.__typename + ", creditCardConfirmIdentitySendCodeResponse=" + this.creditCardConfirmIdentitySendCodeResponse + ", creditCardApplicationFormError=" + this.creditCardApplicationFormError + ")";
        }
    }

    /* compiled from: CreditCardConfirmIdentitySendCodeMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/z$c;", "Lma/q0$a;", "Lwb/z$b;", "creditCardConfirmIdentitySendCode", "<init>", "(Lwb/z$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/z$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/z$b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.z$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardConfirmIdentitySendCode creditCardConfirmIdentitySendCode;

        public Data(@NotNull CreditCardConfirmIdentitySendCode creditCardConfirmIdentitySendCode) {
            Intrinsics.checkNotNullParameter(creditCardConfirmIdentitySendCode, "creditCardConfirmIdentitySendCode");
            this.creditCardConfirmIdentitySendCode = creditCardConfirmIdentitySendCode;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardConfirmIdentitySendCode getCreditCardConfirmIdentitySendCode() {
            return this.creditCardConfirmIdentitySendCode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardConfirmIdentitySendCode, ((Data) other).creditCardConfirmIdentitySendCode);
        }

        public int hashCode() {
            return this.creditCardConfirmIdentitySendCode.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardConfirmIdentitySendCode=" + this.creditCardConfirmIdentitySendCode + ")";
        }
    }

    public CreditCardConfirmIdentitySendCodeMutation(@NotNull ContextInput context, @NotNull CreditCardConfirmIdentitySendCodeInput creditCardConfirmIdentitySendCodeInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creditCardConfirmIdentitySendCodeInput, "creditCardConfirmIdentitySendCodeInput");
        this.context = context;
        this.creditCardConfirmIdentitySendCodeInput = creditCardConfirmIdentitySendCodeInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C81961c6.f338918a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CreditCardConfirmIdentitySendCodeInput getCreditCardConfirmIdentitySendCodeInput() {
        return this.creditCardConfirmIdentitySendCodeInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249391a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardConfirmIdentitySendCodeMutation)) {
            return false;
        }
        CreditCardConfirmIdentitySendCodeMutation creditCardConfirmIdentitySendCodeMutation = (CreditCardConfirmIdentitySendCodeMutation) other;
        return Intrinsics.m123810e(this.context, creditCardConfirmIdentitySendCodeMutation.context) && Intrinsics.m123810e(this.creditCardConfirmIdentitySendCodeInput, creditCardConfirmIdentitySendCodeMutation.creditCardConfirmIdentitySendCodeInput);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.creditCardConfirmIdentitySendCodeInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1ae96549c37d494cd002e2b9cfbbccf1cff75be5b3bd3c2a0e75a93d7106d663";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardConfirmIdentitySendCode";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79564z.f328365a.m250740a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C81981d6.f338970a.m259538a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardConfirmIdentitySendCodeMutation(context=" + this.context + ", creditCardConfirmIdentitySendCodeInput=" + this.creditCardConfirmIdentitySendCodeInput + ")";
    }
}
