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
import md0.CreditCardRemoteValidationInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79543p;
import p734xb.C82257r3;
import p734xb.C82296t3;
import qa.InterfaceC62145g;
import re.CreditCardInfoBox;

/* compiled from: CreditCardApplicationBonusEligibilityCheckMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+(,%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Lwb/p;", "Lma/q0;", "Lwb/p$c;", "Lmd0/u40;", "context", "Lmd0/z90;", "eligibility", "<init>", "(Lmd0/u40;Lmd0/z90;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/z90;", "()Lmd0/z90;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.p, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreditCardApplicationBonusEligibilityCheckMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325285d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreditCardRemoteValidationInput eligibility;

    /* compiled from: CreditCardApplicationBonusEligibilityCheckMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/p$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248920a() {
            return "mutation CreditCardApplicationBonusEligibilityCheck($context: ContextInput!, $eligibility: CreditCardRemoteValidationInput!) { creditCardApplicationBonusEligibilityCheck(context: $context, eligibility: $eligibility) { infoBox { __typename ...creditCardInfoBox } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment creditCardInfoBox on CreditCardInfoBox { text icon { __typename ...icon } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreditCardApplicationBonusEligibilityCheckMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/p$b;", "", "Lwb/p$d;", "infoBox", "<init>", "(Lwb/p$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/p$d;", "()Lwb/p$d;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p$b, reason: from toString */
    public static final /* data */ class CreditCardApplicationBonusEligibilityCheck {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final InfoBox infoBox;

        public CreditCardApplicationBonusEligibilityCheck(InfoBox infoBox) {
            this.infoBox = infoBox;
        }

        /* renamed from: a, reason: from getter */
        public final InfoBox getInfoBox() {
            return this.infoBox;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreditCardApplicationBonusEligibilityCheck) && Intrinsics.m123810e(this.infoBox, ((CreditCardApplicationBonusEligibilityCheck) other).infoBox);
        }

        public int hashCode() {
            InfoBox infoBox = this.infoBox;
            if (infoBox == null) {
                return 0;
            }
            return infoBox.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreditCardApplicationBonusEligibilityCheck(infoBox=" + this.infoBox + ")";
        }
    }

    /* compiled from: CreditCardApplicationBonusEligibilityCheckMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/p$c;", "Lma/q0$a;", "Lwb/p$b;", "creditCardApplicationBonusEligibilityCheck", "<init>", "(Lwb/p$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/p$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/p$b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardApplicationBonusEligibilityCheck creditCardApplicationBonusEligibilityCheck;

        public Data(@NotNull CreditCardApplicationBonusEligibilityCheck creditCardApplicationBonusEligibilityCheck) {
            Intrinsics.checkNotNullParameter(creditCardApplicationBonusEligibilityCheck, "creditCardApplicationBonusEligibilityCheck");
            this.creditCardApplicationBonusEligibilityCheck = creditCardApplicationBonusEligibilityCheck;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardApplicationBonusEligibilityCheck getCreditCardApplicationBonusEligibilityCheck() {
            return this.creditCardApplicationBonusEligibilityCheck;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.creditCardApplicationBonusEligibilityCheck, ((Data) other).creditCardApplicationBonusEligibilityCheck);
        }

        public int hashCode() {
            return this.creditCardApplicationBonusEligibilityCheck.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(creditCardApplicationBonusEligibilityCheck=" + this.creditCardApplicationBonusEligibilityCheck + ")";
        }
    }

    /* compiled from: CreditCardApplicationBonusEligibilityCheckMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/p$d;", "", "", "__typename", "Lre/vo;", "creditCardInfoBox", "<init>", "(Ljava/lang/String;Lre/vo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/vo;", "()Lre/vo;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.p$d, reason: from toString */
    public static final /* data */ class InfoBox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardInfoBox creditCardInfoBox;

        public InfoBox(@NotNull String __typename, @NotNull CreditCardInfoBox creditCardInfoBox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardInfoBox, "creditCardInfoBox");
            this.__typename = __typename;
            this.creditCardInfoBox = creditCardInfoBox;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardInfoBox getCreditCardInfoBox() {
            return this.creditCardInfoBox;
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
            if (!(other instanceof InfoBox)) {
                return false;
            }
            InfoBox infoBox = (InfoBox) other;
            return Intrinsics.m123810e(this.__typename, infoBox.__typename) && Intrinsics.m123810e(this.creditCardInfoBox, infoBox.creditCardInfoBox);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardInfoBox.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfoBox(__typename=" + this.__typename + ", creditCardInfoBox=" + this.creditCardInfoBox + ")";
        }
    }

    public CreditCardApplicationBonusEligibilityCheckMutation(@NotNull ContextInput context, @NotNull CreditCardRemoteValidationInput eligibility) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eligibility, "eligibility");
        this.context = context;
        this.eligibility = eligibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82257r3.f339724a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CreditCardRemoteValidationInput getEligibility() {
        return this.eligibility;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248920a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationBonusEligibilityCheckMutation)) {
            return false;
        }
        CreditCardApplicationBonusEligibilityCheckMutation creditCardApplicationBonusEligibilityCheckMutation = (CreditCardApplicationBonusEligibilityCheckMutation) other;
        return Intrinsics.m123810e(this.context, creditCardApplicationBonusEligibilityCheckMutation.context) && Intrinsics.m123810e(this.eligibility, creditCardApplicationBonusEligibilityCheckMutation.eligibility);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.eligibility.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "0f4d1c4bc7e1e4da3a16f2d0848905264d921a512ac2fed16eac7d2e83ebd1e6";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreditCardApplicationBonusEligibilityCheck";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79543p.f328140a.m250719a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82296t3.f339825a.m260123a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationBonusEligibilityCheckMutation(context=" + this.context + ", eligibility=" + this.eligibility + ")";
    }
}
