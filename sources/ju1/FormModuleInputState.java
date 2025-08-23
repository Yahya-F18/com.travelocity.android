package ju1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ku1.InterfaceC42177a;
import ku1.InterfaceC42178b;
import org.jetbrains.annotations.NotNull;
import re.CreditCardApplicationFormModuleInput;

/* compiled from: FormModuleInputState.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R(\u0010*\u001a\u0004\u0018\u00010\u00072\b\u0010'\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010(\"\u0004\b$\u0010)¨\u0006+"}, m122960d2 = {"Lju1/f;", "Lku1/a;", "Lku1/b;", "", "id", "inputField", "Ln0/i1;", "Lre/vl$a;", "infoBox", "Lre/vl$c;", "link", "<init>", "(Ljava/lang/String;Lku1/a;Ln0/i1;Lre/vl$c;)V", "", "resetState", "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "b", "Lku1/a;", "()Lku1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "getInfoBox", "()Ln0/i1;", "d", "Lre/vl$c;", "()Lre/vl$c;", "value", "()Lre/vl$a;", "(Lre/vl$a;)V", "infoBoxValue", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ju1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class FormModuleInputState implements InterfaceC42177a, InterfaceC42178b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC42177a inputField;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<CreditCardApplicationFormModuleInput.InfoBox> infoBox;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CreditCardApplicationFormModuleInput.Link link;

    public FormModuleInputState(@NotNull String id4, @NotNull InterfaceC42177a inputField, @NotNull InterfaceC53449i1<CreditCardApplicationFormModuleInput.InfoBox> infoBox, CreditCardApplicationFormModuleInput.Link link) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(inputField, "inputField");
        Intrinsics.checkNotNullParameter(infoBox, "infoBox");
        this.id = id4;
        this.inputField = inputField;
        this.infoBox = infoBox;
        this.link = link;
    }

    /* renamed from: a */
    public final CreditCardApplicationFormModuleInput.InfoBox m114303a() {
        return this.infoBox.getValue();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC42177a getInputField() {
        return this.inputField;
    }

    /* renamed from: c, reason: from getter */
    public final CreditCardApplicationFormModuleInput.Link getLink() {
        return this.link;
    }

    /* renamed from: d */
    public final void m114306d(CreditCardApplicationFormModuleInput.InfoBox infoBox) {
        this.infoBox.setValue(infoBox);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormModuleInputState)) {
            return false;
        }
        FormModuleInputState formModuleInputState = (FormModuleInputState) other;
        return Intrinsics.m123810e(this.id, formModuleInputState.id) && Intrinsics.m123810e(this.inputField, formModuleInputState.inputField) && Intrinsics.m123810e(this.infoBox, formModuleInputState.infoBox) && Intrinsics.m123810e(this.link, formModuleInputState.link);
    }

    @Override // ku1.InterfaceC42177a
    @NotNull
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.inputField.hashCode()) * 31) + this.infoBox.hashCode()) * 31;
        CreditCardApplicationFormModuleInput.Link link = this.link;
        return iHashCode + (link == null ? 0 : link.hashCode());
    }

    @Override // ku1.InterfaceC42178b
    public void resetState() {
        InterfaceC42177a interfaceC42177a = this.inputField;
        if (interfaceC42177a instanceof InterfaceC42178b) {
            ((InterfaceC42178b) interfaceC42177a).resetState();
        }
    }

    @NotNull
    public String toString() {
        return "FormModuleInputState(id=" + this.id + ", inputField=" + this.inputField + ", infoBox=" + this.infoBox + ", link=" + this.link + ")";
    }
}
