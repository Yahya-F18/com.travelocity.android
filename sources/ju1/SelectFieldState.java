package ju1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import gu1.SelectFieldResult;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import lt1.C45278k;
import mu1.AbstractC53213g;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60961d;
import sb3.Option;

/* compiled from: SelectFieldState.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B}\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u0010\t\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u0010\u001fR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u0010\u001fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u00108\u001a\u0004\b=\u0010:R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, m122960d2 = {"Lju1/m;", "Lju1/n;", "Lmu1/g;", "", "id", "Lsb3/t;", "initialValue", "Lgu1/c;", "result", PillElement.JSON_PROPERTY_LABEL, "", "required", "Ln0/i1;", "errorMessage", "enabled", "", UrlParamsAndKeys.optionsParam, "expanded", "Lpt1/d;", "fieldValidationHandler", "<init>", "(Ljava/lang/String;Lsb3/t;Lgu1/c;Ljava/lang/String;ZLn0/i1;ZLjava/util/List;Ln0/i1;Lpt1/d;)V", "newValue", "", "C", "(Lsb3/t;)V", "resetState", "()V", "getValue", "()Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "()Z", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "Lsb3/t;", "A", "()Lsb3/t;", "e", "Lgu1/c;", "B", "()Lgu1/c;", PhoneLaunchActivity.TAG, "getLabel", "g", "Z", "h", "Ln0/i1;", "getErrorMessage", "()Ln0/i1;", "i", "getEnabled", "j", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "k", "l", "Lpt1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpt1/d;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ju1.m, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SelectFieldState extends AbstractC53213g implements InterfaceC38157n {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Option initialValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectFieldResult result;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> errorMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<Boolean> expanded;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final InterfaceC60961d fieldValidationHandler;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SelectFieldState(String str, Option option, SelectFieldResult selectFieldResult, String str2, boolean z14, InterfaceC53449i1 interfaceC53449i1, boolean z15, List list, InterfaceC53449i1 interfaceC53449i12, InterfaceC60961d interfaceC60961d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        option = (i14 & 2) != 0 ? null : option;
        this(str, option, (i14 & 4) != 0 ? new SelectFieldResult(C53513x2.m167685f(option, null, 2, null)) : selectFieldResult, (i14 & 8) != 0 ? C45278k.m142997a(StringCompanionObject.f160334a) : str2, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? C53513x2.m167685f(C45278k.m142997a(StringCompanionObject.f160334a), null, 2, null) : interfaceC53449i1, (i14 & 64) != 0 ? true : z15, (i14 & 128) != 0 ? C41063f.m123527n() : list, (i14 & 256) != 0 ? C53513x2.m167685f(Boolean.FALSE, null, 2, null) : interfaceC53449i12, interfaceC60961d);
    }

    /* renamed from: A, reason: from getter */
    public Option getInitialValue() {
        return this.initialValue;
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    /* renamed from: B, reason: from getter */
    public SelectFieldResult getResult() {
        return this.result;
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo114284f(Option newValue) {
        if (CollectionsKt.m123339k0(getOptions(), newValue)) {
            getResult().m91637a().setValue(newValue);
            validate();
        }
    }

    @Override // mu1.InterfaceC53211e
    /* renamed from: a, reason: from getter */
    public InterfaceC60961d getFieldValidationHandler() {
        return this.fieldValidationHandler;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectFieldState)) {
            return false;
        }
        SelectFieldState selectFieldState = (SelectFieldState) other;
        return Intrinsics.m123810e(this.id, selectFieldState.id) && Intrinsics.m123810e(this.initialValue, selectFieldState.initialValue) && Intrinsics.m123810e(this.result, selectFieldState.result) && Intrinsics.m123810e(this.label, selectFieldState.label) && this.required == selectFieldState.required && Intrinsics.m123810e(this.errorMessage, selectFieldState.errorMessage) && this.enabled == selectFieldState.enabled && Intrinsics.m123810e(this.options, selectFieldState.options) && Intrinsics.m123810e(this.expanded, selectFieldState.expanded) && Intrinsics.m123810e(this.fieldValidationHandler, selectFieldState.fieldValidationHandler);
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: g, reason: from getter */
    public boolean getRequired() {
        return this.required;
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

    @Override // ku1.InterfaceC42179c
    @NotNull
    public String getLabel() {
        return this.label;
    }

    @Override // lu1.InterfaceC45405d
    @NotNull
    public List<Option> getOptions() {
        return this.options;
    }

    @Override // ku1.InterfaceC42180d
    @NotNull
    public String getValue() {
        String label;
        Option value = getResult().m91637a().getValue();
        return (value == null || (label = value.getLabel()) == null) ? C45278k.m142997a(StringCompanionObject.f160334a) : label;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Option option = this.initialValue;
        int iHashCode2 = (((((((((((((((iHashCode + (option == null ? 0 : option.hashCode())) * 31) + this.result.hashCode()) * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.options.hashCode()) * 31) + this.expanded.hashCode()) * 31;
        InterfaceC60961d interfaceC60961d = this.fieldValidationHandler;
        return iHashCode2 + (interfaceC60961d != null ? interfaceC60961d.hashCode() : 0);
    }

    @Override // lu1.InterfaceC45405d
    @NotNull
    /* renamed from: j */
    public InterfaceC53449i1<Boolean> mo114326j() {
        return this.expanded;
    }

    @Override // ku1.InterfaceC42178b
    public void resetState() {
        getResult().m91637a().setValue(getInitialValue());
    }

    @NotNull
    public String toString() {
        return "SelectFieldState(id=" + this.id + ", initialValue=" + this.initialValue + ", result=" + this.result + ", label=" + this.label + ", required=" + this.required + ", errorMessage=" + this.errorMessage + ", enabled=" + this.enabled + ", options=" + this.options + ", expanded=" + this.expanded + ", fieldValidationHandler=" + this.fieldValidationHandler + ")";
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: v */
    public boolean mo114285v() {
        if (getResult().m91637a().getValue() == null) {
            return true;
        }
        Option value = getResult().m91637a().getValue();
        String identifier = value != null ? value.getIdentifier() : null;
        return identifier == null || identifier.length() == 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectFieldState(@NotNull String id4, Option option, @NotNull SelectFieldResult result, @NotNull String label, boolean z14, @NotNull InterfaceC53449i1<String> errorMessage, boolean z15, @NotNull List<Option> options, @NotNull InterfaceC53449i1<Boolean> expanded, InterfaceC60961d interfaceC60961d) {
        super(errorMessage);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(expanded, "expanded");
        this.id = id4;
        this.initialValue = option;
        this.result = result;
        this.label = label;
        this.required = z14;
        this.errorMessage = errorMessage;
        this.enabled = z15;
        this.options = options;
        this.expanded = expanded;
        this.fieldValidationHandler = interfaceC60961d;
    }
}
