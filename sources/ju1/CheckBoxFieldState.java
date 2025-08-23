package ju1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import gu1.CheckBoxResult;
import io.ably.lib.transport.Defaults;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import lt1.C45278k;
import mu1.AbstractC53213g;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import pt1.InterfaceC60961d;

/* compiled from: CheckBoxFieldState.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0007\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010\u0019R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010.\u001a\u0004\b5\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010A\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Lju1/a;", "Lju1/b;", "Lmu1/g;", "", "id", "Lw1/a;", "initialValue", PillElement.JSON_PROPERTY_LABEL, "", "required", "Ln0/i1;", "errorMessage", "enabled", "description", "Lpt1/d;", "fieldValidationHandler", "<init>", "(Ljava/lang/String;Lw1/a;Ljava/lang/String;ZLn0/i1;ZLjava/lang/String;Lpt1/d;)V", "newValue", "", "C", "(Lw1/a;)V", "resetState", "()V", "getValue", "()Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "()Z", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getId", "d", "Lw1/a;", "A", "()Lw1/a;", "e", "getLabel", PhoneLaunchActivity.TAG, "Z", "getRequired", "g", "Ln0/i1;", "getErrorMessage", "()Ln0/i1;", "h", "getEnabled", "i", "getDescription", "j", "Lpt1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpt1/d;", "Lgu1/a;", "k", "Lgu1/a;", "B", "()Lgu1/a;", "result", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ju1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CheckBoxFieldState extends AbstractC53213g implements InterfaceC38145b {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78664a initialValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> errorMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final InterfaceC60961d fieldValidationHandler;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final CheckBoxResult result;

    /* compiled from: CheckBoxFieldState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ju1.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f147572a;

        static {
            int[] iArr = new int[EnumC78664a.values().length];
            try {
                iArr[EnumC78664a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78664a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC78664a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f147572a = iArr;
        }
    }

    public /* synthetic */ CheckBoxFieldState(String str, EnumC78664a enumC78664a, String str2, boolean z14, InterfaceC53449i1 interfaceC53449i1, boolean z15, String str3, InterfaceC60961d interfaceC60961d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? EnumC78664a.Off : enumC78664a, (i14 & 4) != 0 ? C45278k.m142997a(StringCompanionObject.f160334a) : str2, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? C53513x2.m167685f(C45278k.m142997a(StringCompanionObject.f160334a), null, 2, null) : interfaceC53449i1, z15, (i14 & 64) != 0 ? null : str3, interfaceC60961d);
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public EnumC78664a getInitialValue() {
        return this.initialValue;
    }

    @Override // ku1.InterfaceC42179c
    @NotNull
    /* renamed from: B, reason: from getter */
    public CheckBoxResult getResult() {
        return this.result;
    }

    @Override // ku1.InterfaceC42179c
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo114284f(@NotNull EnumC78664a newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        getResult().m91635a().setValue(newValue);
        validate();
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
        if (!(other instanceof CheckBoxFieldState)) {
            return false;
        }
        CheckBoxFieldState checkBoxFieldState = (CheckBoxFieldState) other;
        return Intrinsics.m123810e(this.id, checkBoxFieldState.id) && this.initialValue == checkBoxFieldState.initialValue && Intrinsics.m123810e(this.label, checkBoxFieldState.label) && this.required == checkBoxFieldState.required && Intrinsics.m123810e(this.errorMessage, checkBoxFieldState.errorMessage) && this.enabled == checkBoxFieldState.enabled && Intrinsics.m123810e(this.description, checkBoxFieldState.description) && Intrinsics.m123810e(this.fieldValidationHandler, checkBoxFieldState.fieldValidationHandler);
    }

    @Override // lu1.InterfaceC45402a
    public String getDescription() {
        return this.description;
    }

    @Override // lu1.InterfaceC45402a
    public boolean getEnabled() {
        return this.enabled;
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

    @Override // ku1.InterfaceC42180d
    @NotNull
    public String getValue() {
        int i14 = a.f147572a[getResult().m91635a().getValue().ordinal()];
        if (i14 == 1) {
            return InterfaceC20301b.a.f69438p;
        }
        if (i14 == 2) {
            return "false";
        }
        if (i14 == 3) {
            return C45278k.m142997a(StringCompanionObject.f160334a);
        }
        throw new NoWhenBranchMatchedException();
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.initialValue.hashCode()) * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.required)) * 31) + this.errorMessage.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        InterfaceC60961d interfaceC60961d = this.fieldValidationHandler;
        return iHashCode2 + (interfaceC60961d != null ? interfaceC60961d.hashCode() : 0);
    }

    @Override // ku1.InterfaceC42178b
    public void resetState() {
        getResult().m91635a().setValue(getInitialValue());
    }

    @NotNull
    public String toString() {
        return "CheckBoxFieldState(id=" + this.id + ", initialValue=" + this.initialValue + ", label=" + this.label + ", required=" + this.required + ", errorMessage=" + this.errorMessage + ", enabled=" + this.enabled + ", description=" + this.description + ", fieldValidationHandler=" + this.fieldValidationHandler + ")";
    }

    @Override // mu1.AbstractC53213g
    /* renamed from: v */
    public boolean mo114285v() {
        return getResult().m91635a().getValue() == getInitialValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckBoxFieldState(@NotNull String id4, @NotNull EnumC78664a initialValue, @NotNull String label, boolean z14, @NotNull InterfaceC53449i1<String> errorMessage, boolean z15, String str, InterfaceC60961d interfaceC60961d) {
        super(errorMessage);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.id = id4;
        this.initialValue = initialValue;
        this.label = label;
        this.required = z14;
        this.errorMessage = errorMessage;
        this.enabled = z15;
        this.description = str;
        this.fieldValidationHandler = interfaceC60961d;
        this.result = new CheckBoxResult(C53513x2.m167685f(getInitialValue(), null, 2, null));
    }
}
