package ju1;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import gu1.RadioGroupResult;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ju1.InterfaceC38155l;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import lt1.C45278k;
import mu1.AbstractC53213g;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60961d;

/* compiled from: RadioGroupFieldState.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010\t\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010!R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b)\u0010?R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006D"}, m122960d2 = {"Lju1/k;", "Lju1/l;", "Lmu1/g;", "", "id", "", "initialValue", "Lgu1/b;", "result", PillElement.JSON_PROPERTY_LABEL, "", "required", "Ln0/i1;", "errorMessage", "", "Lju1/j;", OTUXParamsKeys.OT_UX_BUTTONS, "Lpt1/d;", "fieldValidationHandler", "<init>", "(Ljava/lang/String;ILgu1/b;Ljava/lang/String;ZLn0/i1;Ljava/util/List;Lpt1/d;)V", "newValue", "C", "(I)Z", "q", "()Ljava/lang/String;", "", "D", "(I)V", "resetState", "()V", "getValue", Defaults.ABLY_VERSION_PARAM, "()Z", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "I", "A", "()Ljava/lang/Integer;", "e", "Lgu1/b;", "B", "()Lgu1/b;", PhoneLaunchActivity.TAG, "getLabel", "g", "Z", "getRequired", "h", "Ln0/i1;", "getErrorMessage", "()Ln0/i1;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "Lpt1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpt1/d;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ju1.k, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RadioGroupFieldState extends AbstractC53213g implements InterfaceC38155l {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int initialValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final RadioGroupResult result;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> errorMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RadioButtonAttributes> buttons;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC60961d fieldValidationHandler;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RadioGroupFieldState(String str, int i14, RadioGroupResult radioGroupResult, String str2, boolean z14, InterfaceC53449i1 interfaceC53449i1, List list, InterfaceC60961d interfaceC60961d, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        int i16 = (i15 & 2) != 0 ? -1 : i14;
        this(str, i16, (i15 & 4) != 0 ? new RadioGroupResult(C53513x2.m167685f(Integer.valueOf(i16), null, 2, null)) : radioGroupResult, (i15 & 8) != 0 ? C45278k.m142997a(StringCompanionObject.f160334a) : str2, (i15 & 16) != 0 ? true : z14, (i15 & 32) != 0 ? C53513x2.m167685f(C45278k.m142997a(StringCompanionObject.f160334a), null, 2, null) : interfaceC53449i1, (i15 & 64) != 0 ? C41063f.m123527n() : list, interfaceC60961d);
    }

    @NotNull
    /* renamed from: A */
    public Integer m114315A() {
        return Integer.valueOf(this.initialValue);
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    /* renamed from: B, reason: from getter */
    public RadioGroupResult getResult() {
        return this.result;
    }

    /* renamed from: C */
    public final boolean m114317C(int newValue) {
        return newValue < mo114319c().size() && newValue > m114315A().intValue();
    }

    /* renamed from: D */
    public void m114318D(int newValue) {
        if (m114317C(newValue)) {
            getResult().m91636a().setValue(Integer.valueOf(newValue));
            m166936s();
        }
    }

    @Override // mu1.InterfaceC53211e
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC60961d getFieldValidationHandler() {
        return this.fieldValidationHandler;
    }

    @Override // lu1.InterfaceC45404c
    @NotNull
    /* renamed from: c */
    public List<RadioButtonAttributes> mo114319c() {
        return this.buttons;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioGroupFieldState)) {
            return false;
        }
        RadioGroupFieldState radioGroupFieldState = (RadioGroupFieldState) other;
        return Intrinsics.m123810e(this.id, radioGroupFieldState.id) && this.initialValue == radioGroupFieldState.initialValue && Intrinsics.m123810e(this.result, radioGroupFieldState.result) && Intrinsics.m123810e(this.label, radioGroupFieldState.label) && this.required == radioGroupFieldState.required && Intrinsics.m123810e(this.errorMessage, radioGroupFieldState.errorMessage) && Intrinsics.m123810e(this.buttons, radioGroupFieldState.buttons) && Intrinsics.m123810e(this.fieldValidationHandler, radioGroupFieldState.fieldValidationHandler);
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: f */
    public /* bridge */ /* synthetic */ void mo114284f(Integer num) {
        m114318D(num.intValue());
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    public InterfaceC53449i1<String> getErrorMessage() {
        return this.errorMessage;
    }

    @Override // ku1.InterfaceC42177a
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // ku1.InterfaceC42180d
    @NotNull
    public String getValue() {
        return !mo114285v() ? mo114321q() : C45278k.m142997a(StringCompanionObject.f160334a);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.initialValue)) * 31) + this.result.hashCode()) * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + this.errorMessage.hashCode()) * 31) + this.buttons.hashCode()) * 31) + this.fieldValidationHandler.hashCode();
    }

    @Override // lu1.InterfaceC45404c
    @NotNull
    /* renamed from: l */
    public List<EGDSRadioButtonAttributes> mo114320l() {
        return InterfaceC38155l.a.m114322a(this);
    }

    @Override // lu1.InterfaceC45404c
    @NotNull
    /* renamed from: q */
    public String mo114321q() {
        return mo114319c().get(getResult().m91636a().getValue().intValue()).getValue();
    }

    @Override // ku1.InterfaceC42178b
    public void resetState() {
        getResult().m91636a().setValue(m114315A());
    }

    @NotNull
    public String toString() {
        return "RadioGroupFieldState(id=" + this.id + ", initialValue=" + this.initialValue + ", result=" + this.result + ", label=" + this.label + ", required=" + this.required + ", errorMessage=" + this.errorMessage + ", buttons=" + this.buttons + ", fieldValidationHandler=" + this.fieldValidationHandler + ")";
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: v */
    public boolean mo114285v() {
        return getResult().m91636a().getValue().intValue() == m114315A().intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioGroupFieldState(@NotNull String id4, int i14, @NotNull RadioGroupResult result, @NotNull String label, boolean z14, @NotNull InterfaceC53449i1<String> errorMessage, @NotNull List<RadioButtonAttributes> buttons, @NotNull InterfaceC60961d fieldValidationHandler) {
        super(errorMessage);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(fieldValidationHandler, "fieldValidationHandler");
        this.id = id4;
        this.initialValue = i14;
        this.result = result;
        this.label = label;
        this.required = z14;
        this.errorMessage = errorMessage;
        this.buttons = buttons;
        this.fieldValidationHandler = fieldValidationHandler;
    }
}
