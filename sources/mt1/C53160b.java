package mt1;

import ad3.EGDSRadioButtonAttributes;
import au1.InterfaceC5413a;
import au1.RequiredInputValidation;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gu1.TextFieldResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ju1.C38151h;
import ju1.CheckBoxFieldState;
import ju1.DateInputFieldState;
import ju1.InterfaceC38145b;
import ju1.InterfaceC38152i;
import ju1.InterfaceC38155l;
import ju1.InterfaceC38157n;
import ju1.RadioButtonAttributes;
import ju1.RadioGroupFieldState;
import ju1.SelectFieldState;
import kotlin.C53513x2;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kt1.C41793d;
import ku1.InterfaceC42177a;
import md0.aa0;
import md0.kl0;
import nu1.InterfaceC56158c;
import nu1.TextInputFieldState;
import org.jetbrains.annotations.NotNull;
import ot1.InterfaceC58334a;
import p689w1.EnumC78664a;
import pt1.C60960c;
import re.CreditCardApplicationFormMaskedNumberInputField;
import re.CreditCardApplicationFormModuleField;
import re.CreditCardDateInputField;
import re.CreditCardInputFieldRemoteValidation;
import re.EgdsCreditCardApplicationBasicCheckBox;
import re.EgdsCreditCardApplicationBasicSelect;
import re.EgdsCreditCardApplicationNumberInputField;
import re.EgdsCreditCardApplicationRadioGroup;
import re.EgdsCreditCardApplicationTextInputField;
import sb3.EnumC68191p;
import sb3.Option;

/* compiled from: FormModuleInputFieldStateFactory.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\f2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00102\u001a\u000201*\u00020\u000eH\u0002¢\u0006\u0004\b2\u00103J)\u00108\u001a\u0004\u0018\u000105*\b\u0012\u0004\u0012\u000205042\f\u00107\u001a\b\u0012\u0004\u0012\u00020604H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020;2\b\u0010:\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b<\u0010=J\u0013\u0010@\u001a\u00020?*\u00020>H\u0002¢\u0006\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Lmt1/b;", "", "Lre/ql;", "Lot1/a;", "<init>", "()V", "formField", "Lku1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/ql;)Lku1/a;", "", "typename", "Lre/ml;", "maskedNumberInputField", "Lre/ys;", "numberInputField", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lre/ml;Lre/ys;)Lku1/a;", "Lre/us;", "basicSelectField", "Lju1/n;", "l", "(Lre/us;)Lju1/n;", "Lnu1/c;", "j", "(Lre/ys;)Lnu1/c;", "Lre/gt;", "textInputField", "m", "(Lre/gt;)Lnu1/c;", "Lre/rs;", "egdsBasicCheckBox", "Lju1/b;", "e", "(Lre/rs;)Lju1/b;", "Lre/dt;", "egdsBasicRadioGroup", "Lju1/l;", "k", "(Lre/dt;)Lju1/l;", "Lmd0/aa0;", "remoteValidationType", "h", "(Lre/ml;Lmd0/aa0;)Lnu1/c;", "Lre/qn;", "creditCardDateInputField", "Lju1/i;", PhoneLaunchActivity.TAG, "(Lre/qn;)Lju1/i;", "Lju1/d;", "g", "(Lre/ys;)Lju1/d;", "", "Lsb3/t;", "Lre/us$a;", UrlParamsAndKeys.optionsParam, "d", "(Ljava/util/List;Ljava/util/List;)Lsb3/t;", "errorMessage", "Lpt1/c;", "b", "(Ljava/lang/String;)Lpt1/c;", "Lmd0/kl0;", "Lw1/a;", "n", "(Lmd0/kl0;)Lw1/a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mt1.b */
/* loaded from: classes18.dex */
public final class C53160b implements InterfaceC58334a {

    /* compiled from: FormModuleInputFieldStateFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mt1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f213188a;

        static {
            int[] iArr = new int[kl0.values().length];
            try {
                iArr[kl0.f194392g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kl0.f194394i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kl0.f194393h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[kl0.f194395j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f213188a = iArr;
        }
    }

    /* renamed from: i */
    public static /* synthetic */ InterfaceC56158c m166805i(C53160b c53160b, CreditCardApplicationFormMaskedNumberInputField creditCardApplicationFormMaskedNumberInputField, aa0 aa0Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            aa0Var = null;
        }
        return c53160b.m166813h(creditCardApplicationFormMaskedNumberInputField, aa0Var);
    }

    @Override // ot1.InterfaceC58334a
    /* renamed from: a */
    public InterfaceC42177a mo166806a(@NotNull String typename, CreditCardApplicationFormMaskedNumberInputField maskedNumberInputField, EgdsCreditCardApplicationNumberInputField numberInputField) {
        Intrinsics.checkNotNullParameter(typename, "typename");
        return m166808c(new CreditCardApplicationFormModuleField(typename, null, null, null, null, numberInputField, maskedNumberInputField, null, null));
    }

    /* renamed from: b */
    public final C60960c m166807b(String errorMessage) {
        if (errorMessage == null) {
            errorMessage = "";
        }
        return new C60960c(C41062e.m123518e(new RequiredInputValidation(errorMessage)));
    }

    /* renamed from: c */
    public InterfaceC42177a m166808c(CreditCardApplicationFormModuleField formField) {
        if ((formField != null ? formField.getEgdsCreditCardApplicationTextInputField() : null) != null) {
            return m166817m(formField.getEgdsCreditCardApplicationTextInputField());
        }
        if ((formField != null ? formField.getEgdsCreditCardApplicationBasicCheckBox() : null) != null) {
            return m166810e(formField.getEgdsCreditCardApplicationBasicCheckBox());
        }
        if ((formField != null ? formField.getEgdsCreditCardApplicationRadioGroup() : null) != null) {
            return m166815k(formField.getEgdsCreditCardApplicationRadioGroup());
        }
        if ((formField != null ? formField.getEgdsCreditCardApplicationNumberInputField() : null) != null) {
            return m166814j(formField.getEgdsCreditCardApplicationNumberInputField());
        }
        if ((formField != null ? formField.getEgdsCreditCardApplicationBasicSelect() : null) != null) {
            return m166816l(formField.getEgdsCreditCardApplicationBasicSelect());
        }
        if ((formField != null ? formField.getCreditCardApplicationFormMaskedNumberInputField() : null) != null) {
            return m166805i(this, formField.getCreditCardApplicationFormMaskedNumberInputField(), null, 2, null);
        }
        if ((formField != null ? formField.getCreditCardDateInputField() : null) != null) {
            return m166811f(formField.getCreditCardDateInputField());
        }
        if ((formField != null ? formField.getCreditCardInputFieldRemoteValidation() : null) == null) {
            return null;
        }
        CreditCardInputFieldRemoteValidation creditCardInputFieldRemoteValidation = formField.getCreditCardInputFieldRemoteValidation();
        return m166813h(creditCardInputFieldRemoteValidation.getInputField().getCreditCardApplicationFormMaskedNumberInputField(), creditCardInputFieldRemoteValidation.getValidationType());
    }

    /* renamed from: d */
    public final Option m166809d(List<Option> list, List<EgdsCreditCardApplicationBasicSelect.Option> list2) {
        Object obj;
        Object next;
        Iterator<T> it = list2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((EgdsCreditCardApplicationBasicSelect.Option) next).getSelected(), Boolean.TRUE)) {
                break;
            }
        }
        EgdsCreditCardApplicationBasicSelect.Option option = (EgdsCreditCardApplicationBasicSelect.Option) next;
        if (option == null) {
            return null;
        }
        Iterator<T> it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            if (Intrinsics.m123810e(((Option) next2).getIdentifier(), option.getValue())) {
                obj = next2;
                break;
            }
        }
        return (Option) obj;
    }

    /* renamed from: e */
    public final InterfaceC38145b m166810e(EgdsCreditCardApplicationBasicCheckBox egdsBasicCheckBox) {
        C60960c c60960cM166807b = egdsBasicCheckBox.getNeeded() ? m166807b(egdsBasicCheckBox.getErrorMessage()) : null;
        String egdsElementId = egdsBasicCheckBox.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        return new CheckBoxFieldState(egdsElementId, m166818n(egdsBasicCheckBox.getState()), egdsBasicCheckBox.getEgdsText().getText(), egdsBasicCheckBox.getNeeded(), null, egdsBasicCheckBox.getEnabled(), egdsBasicCheckBox.getDescription(), c60960cM166807b, 16, null);
    }

    /* renamed from: f */
    public final InterfaceC38152i m166811f(CreditCardDateInputField creditCardDateInputField) {
        List listM123527n;
        String egdsElementId = creditCardDateInputField.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String str = egdsElementId;
        List<CreditCardDateInputField.Validation> listM202537d = creditCardDateInputField.m202537d();
        if (listM202537d != null) {
            List<CreditCardDateInputField.Validation> list = listM202537d;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(C41793d.m131616a(((CreditCardDateInputField.Validation) it.next()).getEgdsCreditCardInputValidation()));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new C38151h(str, C41063f.m123530q(m166812g(creditCardDateInputField.getMonth().getEgdsCreditCardApplicationNumberInputField()), m166812g(creditCardDateInputField.getDay().getEgdsCreditCardApplicationNumberInputField()), m166812g(creditCardDateInputField.getYear().getEgdsCreditCardApplicationNumberInputField())), null, new C60960c(listM123527n), 4, null);
    }

    /* renamed from: g */
    public final DateInputFieldState m166812g(EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField) {
        String egdsElementId = egdsCreditCardApplicationNumberInputField.getEgdsElementId();
        String str = egdsElementId == null ? "" : egdsElementId;
        String title = egdsCreditCardApplicationNumberInputField.getTitle();
        String str2 = title == null ? "" : title;
        String placeholder = egdsCreditCardApplicationNumberInputField.getPlaceholder();
        Boolean required = egdsCreditCardApplicationNumberInputField.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        String value = egdsCreditCardApplicationNumberInputField.getValue();
        return new DateInputFieldState(str, null, str2, new TextFieldResult(C53513x2.m167685f(value != null ? value : "", null, 2, null)), placeholder, null, false, false, zBooleanValue, null, new C60960c(C41793d.m131617b(egdsCreditCardApplicationNumberInputField.m204047j())), null, null, null, 15074, null);
    }

    /* renamed from: h */
    public final InterfaceC56158c m166813h(CreditCardApplicationFormMaskedNumberInputField formField, aa0 remoteValidationType) {
        EgdsCreditCardApplicationNumberInputField egdsCreditCardApplicationNumberInputField = formField.getInput().getEgdsCreditCardApplicationNumberInputField();
        Boolean required = egdsCreditCardApplicationNumberInputField.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        List<InterfaceC5413a> listM131617b = C41793d.m131617b(egdsCreditCardApplicationNumberInputField.m204047j());
        if (zBooleanValue) {
            listM131617b = C41793d.m131618c(listM131617b, egdsCreditCardApplicationNumberInputField.getErrorMessage());
        }
        String egdsElementId = egdsCreditCardApplicationNumberInputField.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String value = egdsCreditCardApplicationNumberInputField.getValue();
        if (value == null) {
            value = "";
        }
        String title = egdsCreditCardApplicationNumberInputField.getTitle();
        if (title == null) {
            title = "";
        }
        boolean readOnly = egdsCreditCardApplicationNumberInputField.getReadOnly();
        EgdsCreditCardApplicationNumberInputField.RightIcon rightIcon = egdsCreditCardApplicationNumberInputField.getRightIcon();
        Icon icon = rightIcon != null ? rightIcon.getIcon() : null;
        EgdsCreditCardApplicationNumberInputField.LeftIcon leftIcon = egdsCreditCardApplicationNumberInputField.getLeftIcon();
        Icon icon2 = leftIcon != null ? leftIcon.getIcon() : null;
        String masking = formField.getMasking();
        String placeholder = egdsCreditCardApplicationNumberInputField.getPlaceholder();
        return new TextInputFieldState(egdsElementId, value, title, placeholder == null ? "" : placeholder, zBooleanValue, readOnly, null, false, EnumC68191p.f272823k, null, masking, null, new C60960c(listM131617b), remoteValidationType, icon, icon2, 2752, null);
    }

    /* renamed from: j */
    public final InterfaceC56158c m166814j(EgdsCreditCardApplicationNumberInputField numberInputField) {
        Boolean required = numberInputField.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        List<InterfaceC5413a> listM131617b = C41793d.m131617b(numberInputField.m204047j());
        if (zBooleanValue) {
            listM131617b = C41793d.m131618c(listM131617b, numberInputField.getErrorMessage());
        }
        String egdsElementId = numberInputField.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String value = numberInputField.getValue();
        if (value == null) {
            value = "";
        }
        String title = numberInputField.getTitle();
        if (title == null) {
            title = "";
        }
        return new TextInputFieldState(egdsElementId, value, title, null, zBooleanValue, numberInputField.getReadOnly(), null, false, EnumC68191p.f272823k, null, null, null, new C60960c(listM131617b), null, null, null, 61128, null);
    }

    /* renamed from: k */
    public final InterfaceC38155l m166815k(EgdsCreditCardApplicationRadioGroup egdsBasicRadioGroup) {
        Object next;
        Iterator it = CollectionsKt.m123297A1(egdsBasicRadioGroup.m200001a()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((EgdsCreditCardApplicationRadioGroup.Button) ((IndexedValue) next).m123385d()).getEgdsRadioButton().getValue(), egdsBasicRadioGroup.getSelected())) {
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        int iM123384c = indexedValue != null ? indexedValue.m123384c() : -1;
        String groupName = egdsBasicRadioGroup.getGroupName();
        String groupLabel = egdsBasicRadioGroup.getGroupLabel();
        if (groupLabel == null) {
            groupLabel = "";
        }
        String str = groupLabel;
        List<EgdsCreditCardApplicationRadioGroup.Button> listM200001a = egdsBasicRadioGroup.m200001a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM200001a, 10));
        for (EgdsCreditCardApplicationRadioGroup.Button button : listM200001a) {
            arrayList.add(new RadioButtonAttributes(button.getEgdsRadioButton().getValue(), new EGDSRadioButtonAttributes(button.getEgdsRadioButton().getLabel(), button.getEgdsRadioButton().getLabelSuffix(), button.getEgdsRadioButton().getDescription(), !button.getEgdsRadioButton().getDisabled())));
        }
        return new RadioGroupFieldState(groupName, iM123384c, null, str, true, null, arrayList, m166807b(egdsBasicRadioGroup.getErrorMessage()), 36, null);
    }

    /* renamed from: l */
    public final InterfaceC38157n m166816l(EgdsCreditCardApplicationBasicSelect basicSelectField) {
        List<EgdsCreditCardApplicationBasicSelect.Option> listM203310c = basicSelectField.m203310c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM203310c, 10));
        for (EgdsCreditCardApplicationBasicSelect.Option option : listM203310c) {
            arrayList.add(new Option(option.getLabel(), option.getValue()));
        }
        Option optionM166809d = m166809d(arrayList, basicSelectField.m203310c());
        boolean zM123810e = Intrinsics.m123810e(basicSelectField.getRequired(), Boolean.TRUE);
        String egdsElementId = basicSelectField.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        return new SelectFieldState(egdsElementId, optionM166809d, null, basicSelectField.getSelectLabel(), zM123810e, null, false, arrayList, null, zM123810e ? m166807b(basicSelectField.getErrorMessage()) : null, 356, null);
    }

    /* renamed from: m */
    public final InterfaceC56158c m166817m(EgdsCreditCardApplicationTextInputField textInputField) {
        Boolean required = textInputField.getRequired();
        boolean zBooleanValue = required != null ? required.booleanValue() : false;
        List<InterfaceC5413a> listM131617b = C41793d.m131617b(textInputField.m200565i());
        if (zBooleanValue) {
            listM131617b = C41793d.m131618c(listM131617b, textInputField.getErrorMessage());
        }
        String egdsElementId = textInputField.getEgdsElementId();
        if (egdsElementId == null) {
            egdsElementId = "";
        }
        String value = textInputField.getValue();
        if (value == null) {
            value = "";
        }
        return new TextInputFieldState(egdsElementId, value, textInputField.getLabel(), null, zBooleanValue, textInputField.getReadOnly(), null, false, null, textInputField.getInstructions(), null, null, new C60960c(listM131617b), null, null, null, 60872, null);
    }

    /* renamed from: n */
    public final EnumC78664a m166818n(kl0 kl0Var) {
        int i14 = a.f213188a[kl0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? EnumC78664a.Off : EnumC78664a.Off : EnumC78664a.Indeterminate : EnumC78664a.Off : EnumC78664a.On;
    }
}
