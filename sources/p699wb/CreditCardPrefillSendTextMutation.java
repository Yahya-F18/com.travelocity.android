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
import md0.CreditCardPrefillSendTextInput;
import md0.ja0;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79508d0;
import p734xb.C81962c7;
import p734xb.C81982d7;
import qa.InterfaceC62145g;

/* compiled from: CreditCardPrefillSendTextMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,+(%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Lwb/d0;", "Lma/q0;", "Lwb/d0$d;", "Lmd0/u40;", "context", "Lmd0/v90;", "input", "<init>", "(Lmd0/u40;Lmd0/v90;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/v90;", "()Lmd0/v90;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.d0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardPrefillSendTextMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f324615d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreditCardPrefillSendTextInput input;

    /* compiled from: CreditCardPrefillSendTextMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/d0$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248284a() {
            return "mutation CreditCardPrefillSendText($context: ContextInput!, $input: CreditCardPrefillSendTextInput!) { creditCardPrefillSendText(context: $context, input: $input) { creditCardApplicationFormError { __typename ...creditCardApplicationFormError } nextScreen } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment creditCardApplicationFormError on CreditCardApplicationFormError { errorBanner { __typename ...uiBanner } fieldErrors { errorMessage fieldIdentifier } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardPrefillSendTextMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/d0$b;", "", "", "__typename", "Lre/gl;", "creditCardApplicationFormError", "<init>", "(Ljava/lang/String;Lre/gl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/gl;", "()Lre/gl;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d0$b, reason: from toString */
    public static final /* data */ class CreditCardApplicationFormError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final re.CreditCardApplicationFormError creditCardApplicationFormError;

        public CreditCardApplicationFormError(@NotNull String __typename, @NotNull re.CreditCardApplicationFormError creditCardApplicationFormError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardApplicationFormError, "creditCardApplicationFormError");
            this.__typename = __typename;
            this.creditCardApplicationFormError = creditCardApplicationFormError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final re.CreditCardApplicationFormError getCreditCardApplicationFormError() {
            return this.creditCardApplicationFormError;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreditCardApplicationFormError)) {
                return false;
            }
            CreditCardApplicationFormError creditCardApplicationFormError = (CreditCardApplicationFormError) other;
            return Intrinsics.m123810e(this.__typename, creditCardApplicationFormError.__typename) && Intrinsics.m123810e(this.creditCardApplicationFormError, creditCardApplicationFormError.creditCardApplicationFormError);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardApplicationFormError.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreditCardApplicationFormError(__typename=" + this.__typename + ", creditCardApplicationFormError=" + this.creditCardApplicationFormError + ")";
        }
    }

    /* compiled from: CreditCardPrefillSendTextMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwb/d0$c;", "", "Lwb/d0$b;", "creditCardApplicationFormError", "Lmd0/ja0;", "nextScreen", "<init>", "(Lwb/d0$b;Lmd0/ja0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/d0$b;", "()Lwb/d0$b;", "b", "Lmd0/ja0;", "()Lmd0/ja0;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d0$c, reason: from toString */
    public static final /* data */ class CreditCardPrefillSendText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CreditCardApplicationFormError creditCardApplicationFormError;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ja0 nextScreen;

        public CreditCardPrefillSendText(CreditCardApplicationFormError creditCardApplicationFormError, ja0 ja0Var) {
            this.creditCardApplicationFormError = creditCardApplicationFormError;
            this.nextScreen = ja0Var;
        }

        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationFormError getCreditCardApplicationFormError() {
            return this.creditCardApplicationFormError;
        }

        /* renamed from: b, reason: from getter */
        public final ja0 getNextScreen() {
            return this.nextScreen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreditCardPrefillSendText)) {
                return false;
            }
            CreditCardPrefillSendText creditCardPrefillSendText = (CreditCardPrefillSendText) other;
            return Intrinsics.m123810e(this.creditCardApplicationFormError, creditCardPrefillSendText.creditCardApplicationFormError) && this.nextScreen == creditCardPrefillSendText.nextScreen;
        }

        public int hashCode() {
            CreditCardApplicationFormError creditCardApplicationFormError = this.creditCardApplicationFormError;
            int iHashCode = (creditCardApplicationFormError == null ? 0 : creditCardApplicationFormError.hashCode()) * 31;
            ja0 ja0Var = this.nextScreen;
            return iHashCode + (ja0Var != null ? ja0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CreditCardPrefillSendText(creditCardApplicationFormError=" + this.creditCardApplicationFormError + ", nextScreen=" + this.nextScreen + ")";
        }
    }

    /* compiled from: CreditCardPrefillSendTextMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/d0$d;", "Lma/q0$a;", "Lwb/d0$c;", "creditCardPrefillSendText", "<init>", "(Lwb/d0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/d0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/d0$c;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.d0$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardPrefillSendText creditCardPrefillSendText;

        public Data(@NotNull CreditCardPrefillSendText creditCardPrefillSendText) {
            Intrinsics.checkNotNullParameter(creditCardPrefillSendText, "creditCardPrefillSendText");
            this.creditCardPrefillSendText = creditCardPrefillSendText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardPrefillSendText getCreditCardPrefillSendText() {
            return this.creditCardPrefillSendText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardPrefillSendText, ((Data) other).creditCardPrefillSendText);
        }

        public int hashCode() {
            return this.creditCardPrefillSendText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardPrefillSendText=" + this.creditCardPrefillSendText + ")";
        }
    }

    public CreditCardPrefillSendTextMutation(@NotNull ContextInput context, @NotNull CreditCardPrefillSendTextInput input) {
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
        return C46463b.m146340d(C81962c7.f338921a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CreditCardPrefillSendTextInput getInput() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248284a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardPrefillSendTextMutation)) {
            return false;
        }
        CreditCardPrefillSendTextMutation creditCardPrefillSendTextMutation = (CreditCardPrefillSendTextMutation) other;
        return Intrinsics.m123810e(this.context, creditCardPrefillSendTextMutation.context) && Intrinsics.m123810e(this.input, creditCardPrefillSendTextMutation.input);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.input.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f9fcc85a983c7e3d6109fee7e2c404bc02f96836f154008fd32d94a0bf7928cb";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardPrefillSendText";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79508d0.f327858a.m250684a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C81982d7.f338971a.m259539a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardPrefillSendTextMutation(context=" + this.context + ", input=" + this.input + ")";
    }
}
