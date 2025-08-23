package pp1;

import android.content.res.Resources;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.shareduicomponents.checkout.C9031R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import np1.NoTravelerCtaData;
import np1.SmartFormLowScrollModuleState;
import np1.UserCtaData;
import org.jetbrains.annotations.NotNull;
import p212ek.SmartFormMutation;
import p268gk.SmartFormFieldSet;
import p268gk.SmartFormInput;
import p268gk.SmartFormPhoneNumberInput;
import p268gk.SmartFormPrefillOption;
import p268gk.SmartFormPrefillSelection;
import p268gk.SmartFormSection;
import p268gk.SmartFormSelectInput;
import p268gk.SmartFormSelectInputOption;
import p737xe.GraphQLPair;
import p737xe.UISignalPayloadSharedType;

/* compiled from: SmartFormUtils.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00002\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\r\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0012\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u0001*\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010!\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0001H\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"", "", "", "inputMap", "keySubstring", PhoneLaunchActivity.TAG, "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "", "Lgk/q1$a;", "elements", "Lnp1/h;", "d", "(Ljava/util/Map;Ljava/util/List;)Lnp1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ljava/util/List;)Ljava/lang/String;", "Lgk/u1$b;", "countryCodeList", "countryCodePrefillOptionWithCountryName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "b", "(Ljava/util/List;)Ljava/util/List;", "h", "(Ljava/lang/String;)Ljava/lang/String;", "savedTravelers", "Landroid/content/res/Resources;", "resources", "Lnp1/g;", "i", "(Lgk/q1$a;Landroid/content/res/Resources;Ljava/util/List;)Lnp1/g;", "Lek/a$b;", "result", Element.JSON_PROPERTY_KEY, "g", "(Lek/a$b;Ljava/lang/String;)Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pp1.c */
/* loaded from: classes18.dex */
public final class C60777c {
    /* renamed from: a */
    public static final String m189812a(Map<String, ? extends Object> map, @NotNull List<SmartFormSection.Element> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return m189817f(map, "contact:phone:country_code");
        }
        List<SmartFormSelectInput.Option> listM189813b = m189813b(elements);
        String strM189817f = m189817f(map, "contact:phone:country_code");
        if (strM189817f == null) {
            strM189817f = "";
        }
        return m189814c(listM189813b, strM189817f);
    }

    @NotNull
    /* renamed from: b */
    public static final List<SmartFormSelectInput.Option> m189813b(@NotNull List<SmartFormSection.Element> elements) {
        List<SmartFormFieldSet.Element> listM90511b;
        SmartFormInput.InputComponent inputComponent;
        SmartFormPhoneNumberInput smartFormPhoneNumberInput;
        SmartFormPhoneNumberInput.CountryCode countryCode;
        SmartFormSelectInput smartFormSelectInput;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            SmartFormFieldSet smartFormFieldSet = ((SmartFormSection.Element) it.next()).getSmartFormFieldSet();
            if (smartFormFieldSet != null && (listM90511b = smartFormFieldSet.m90511b()) != null) {
                for (SmartFormFieldSet.Element element : listM90511b) {
                    SmartFormInput smartFormInput = element.getSmartFormInput();
                    if (((smartFormInput == null || (inputComponent = smartFormInput.getInputComponent()) == null || (smartFormPhoneNumberInput = inputComponent.getSmartFormPhoneNumberInput()) == null || (countryCode = smartFormPhoneNumberInput.getCountryCode()) == null || (smartFormSelectInput = countryCode.getSmartFormSelectInput()) == null) ? null : smartFormSelectInput.m90492d()) != null) {
                        return element.getSmartFormInput().getInputComponent().getSmartFormPhoneNumberInput().getCountryCode().getSmartFormSelectInput().m90492d();
                    }
                }
            }
        }
        return C41063f.m123527n();
    }

    /* renamed from: c */
    public static final String m189814c(List<SmartFormSelectInput.Option> list, @NotNull String countryCodePrefillOptionWithCountryName) {
        Object next;
        SmartFormSelectInputOption smartFormSelectInputOption;
        Intrinsics.checkNotNullParameter(countryCodePrefillOptionWithCountryName, "countryCodePrefillOptionWithCountryName");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                SmartFormSelectInput.Option option = (SmartFormSelectInput.Option) next;
                SmartFormSelectInputOption smartFormSelectInputOption2 = option.getSmartFormSelectInputOption();
                if (Intrinsics.m123810e(smartFormSelectInputOption2 != null ? smartFormSelectInputOption2.getValue() : null, countryCodePrefillOptionWithCountryName)) {
                    break;
                }
                SmartFormSelectInputOption smartFormSelectInputOption3 = option.getSmartFormSelectInputOption();
                if (Intrinsics.m123810e(smartFormSelectInputOption3 != null ? smartFormSelectInputOption3.getLabel() : null, countryCodePrefillOptionWithCountryName)) {
                    break;
                }
            }
            SmartFormSelectInput.Option option2 = (SmartFormSelectInput.Option) next;
            if (option2 != null && (smartFormSelectInputOption = option2.getSmartFormSelectInputOption()) != null) {
                return smartFormSelectInputOption.getValue();
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final UserCtaData m189815d(Map<String, ? extends Object> map, @NotNull List<SmartFormSection.Element> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        String strM189817f = m189817f(map, "contact:phone:number");
        String strValueOf = String.valueOf(m189817f(map, "traveler:name:first_name"));
        String strValueOf2 = String.valueOf(m189817f(map, "traveler:name:last_name"));
        String strValueOf3 = String.valueOf(m189817f(map, "contact:email"));
        if (strM189817f == null || strM189817f.length() == 0) {
            strM189817f = null;
        }
        String str = strM189817f;
        String strM189812a = m189812a(map, elements);
        if (strM189812a == null) {
            strM189812a = "";
        }
        return new UserCtaData(strValueOf, strValueOf2, strValueOf3, strM189812a, str);
    }

    /* renamed from: e */
    public static /* synthetic */ UserCtaData m189816e(Map map, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = C41063f.m123527n();
        }
        return m189815d(map, list);
    }

    /* renamed from: f */
    public static final String m189817f(Map<String, ? extends Object> map, @NotNull String keySubstring) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Object value;
        Intrinsics.checkNotNullParameter(keySubstring, "keySubstring");
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Object obj = null;
            for (Object obj2 : setEntrySet) {
                if (StringsKt.m130301U((CharSequence) ((Map.Entry) obj2).getKey(), keySubstring, false, 2, null)) {
                    obj = obj2;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry != null && (value = entry.getValue()) != null) {
                if (value instanceof List) {
                    Object objFirstOrNull = CollectionsKt.firstOrNull((List) value);
                    if (objFirstOrNull instanceof String) {
                        return (String) objFirstOrNull;
                    }
                    return null;
                }
                if (value instanceof String) {
                    return (String) value;
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final String m189818g(@NotNull SmartFormMutation.Data result, @NotNull String key) {
        List<UISignalPayloadSharedType.Metadatum> listM260700a;
        Object next;
        GraphQLPair graphQLPair;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(key, "key");
        List<SmartFormMutation.ServerSignal> listM74251a = result.getSmartForm().getUpdateFormData().m74251a();
        if (listM74251a != null) {
            Iterator<T> it = listM74251a.iterator();
            if (it.hasNext() && (listM260700a = ((SmartFormMutation.ServerSignal) it.next()).getUISignalSharedType().getPayload().getUISignalPayloadSharedType().m260700a()) != null) {
                Iterator<T> it4 = listM260700a.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    if (Intrinsics.m123810e(((UISignalPayloadSharedType.Metadatum) next).getGraphQLPair().getKey(), key)) {
                        break;
                    }
                }
                UISignalPayloadSharedType.Metadatum metadatum = (UISignalPayloadSharedType.Metadatum) next;
                if (metadatum != null && (graphQLPair = metadatum.getGraphQLPair()) != null) {
                    return graphQLPair.getValue();
                }
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public static final String m189819h(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex(".*?(\\+\\d+).*").replace(str, "$1");
    }

    @NotNull
    /* renamed from: i */
    public static final SmartFormLowScrollModuleState m189820i(SmartFormSection.Element element, @NotNull Resources resources, @NotNull List<SmartFormSection.Element> elements) throws Resources.NotFoundException {
        SmartFormPrefillSelection.Option option;
        SmartFormPrefillOption smartFormPrefillOption;
        List<SmartFormPrefillOption.PrefillDataList> listM90471c;
        List<SmartFormPrefillSelection.Option> listM90529f;
        Object next;
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (element == null) {
            int i14 = C18515R.drawable.icon__person_add;
            String string = resources.getString(C9031R.string.smartform_collapsible_cta_guest_user_heading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new SmartFormLowScrollModuleState(i14, null, new NoTravelerCtaData(string), null, null, 26, null);
        }
        SmartFormPrefillSelection smartFormPrefillSelection = element.getSmartFormPrefillSelection();
        LinkedHashMap linkedHashMap = null;
        if (smartFormPrefillSelection == null || (listM90529f = smartFormPrefillSelection.m90529f()) == null) {
            option = null;
        } else {
            Iterator<T> it = listM90529f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((SmartFormPrefillSelection.Option) next).getSmartFormPrefillOption().getSelected(), Boolean.TRUE)) {
                    break;
                }
            }
            option = (SmartFormPrefillSelection.Option) next;
        }
        if (option != null && (smartFormPrefillOption = option.getSmartFormPrefillOption()) != null && (listM90471c = smartFormPrefillOption.m90471c()) != null) {
            List<SmartFormPrefillOption.PrefillDataList> list = listM90471c;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (SmartFormPrefillOption.PrefillDataList prefillDataList : list) {
                Pair pairM122991a = TuplesKt.m122991a(prefillDataList.getSmartFormPrefillData().getInputId(), prefillDataList.getSmartFormPrefillData().getValue());
                linkedHashMap2.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
            linkedHashMap = linkedHashMap2;
        }
        String strM189817f = m189817f(linkedHashMap, "contact:phone:number");
        boolean z14 = strM189817f == null || strM189817f.length() == 0;
        UserCtaData userCtaDataM189815d = m189815d(linkedHashMap, elements);
        return z14 ? new SmartFormLowScrollModuleState(C18376R.drawable.icon__person, userCtaDataM189815d, null, resources.getString(C9031R.string.smartform_collapsible_cta_auth_user_error_message), Integer.valueOf(C18515R.drawable.icon__error), 4, null) : new SmartFormLowScrollModuleState(C18376R.drawable.icon__person, userCtaDataM189815d, null, null, Integer.valueOf(C18515R.drawable.icon__check_circle), 12, null);
    }
}
