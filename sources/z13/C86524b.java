package z13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.CheckBox;
import o03.IdentityLegalConsentNestedCheckBox;
import o03.IdentityLegalConsentPopupComponent;
import o03.RequiredInputValidation;

/* compiled from: ConsentCheckBoxExtension.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0017\u0010\f\u001a\u00020\t*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lo03/b3$b;", "Lo03/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/b3$b;)Lo03/i;", "rootCheckBox", "", "d", "(Lo03/b3$b;)Ljava/util/List;", "subCheckboxes", "", "b", "(Lo03/b3$b;)Z", "requiredInputValidation", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/b3$b;)Ljava/lang/String;", "errorMessage", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z13.b */
/* loaded from: classes3.dex */
public final class C86524b {
    /* renamed from: a */
    public static final String m271536a(IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox) {
        IdentityLegalConsentNestedCheckBox identityLegalConsentNestedCheckBox;
        List<IdentityLegalConsentNestedCheckBox.ValidationRule> listM177030d;
        IdentityLegalConsentNestedCheckBox.ValidationRule validationRule;
        RequiredInputValidation requiredInputValidation;
        if (consentCheckBox == null || (identityLegalConsentNestedCheckBox = consentCheckBox.getIdentityLegalConsentNestedCheckBox()) == null || (listM177030d = identityLegalConsentNestedCheckBox.m177030d()) == null || (validationRule = (IdentityLegalConsentNestedCheckBox.ValidationRule) CollectionsKt.firstOrNull(listM177030d)) == null || (requiredInputValidation = validationRule.getRequiredInputValidation()) == null) {
            return null;
        }
        return requiredInputValidation.getErrorMessage();
    }

    /* renamed from: b */
    public static final boolean m271537b(IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox) {
        IdentityLegalConsentNestedCheckBox identityLegalConsentNestedCheckBox;
        List<IdentityLegalConsentNestedCheckBox.ValidationRule> listM177030d;
        IdentityLegalConsentNestedCheckBox.ValidationRule validationRule;
        return ((consentCheckBox == null || (identityLegalConsentNestedCheckBox = consentCheckBox.getIdentityLegalConsentNestedCheckBox()) == null || (listM177030d = identityLegalConsentNestedCheckBox.m177030d()) == null || (validationRule = (IdentityLegalConsentNestedCheckBox.ValidationRule) CollectionsKt.firstOrNull(listM177030d)) == null) ? null : validationRule.getRequiredInputValidation()) != null;
    }

    /* renamed from: c */
    public static final CheckBox m271538c(IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox) {
        IdentityLegalConsentNestedCheckBox identityLegalConsentNestedCheckBox;
        IdentityLegalConsentNestedCheckBox.RootCheckBox rootCheckBox;
        if (consentCheckBox == null || (identityLegalConsentNestedCheckBox = consentCheckBox.getIdentityLegalConsentNestedCheckBox()) == null || (rootCheckBox = identityLegalConsentNestedCheckBox.getRootCheckBox()) == null) {
            return null;
        }
        return rootCheckBox.getCheckBox();
    }

    /* renamed from: d */
    public static final List<CheckBox> m271539d(IdentityLegalConsentPopupComponent.ConsentCheckBox consentCheckBox) {
        IdentityLegalConsentNestedCheckBox identityLegalConsentNestedCheckBox;
        List<IdentityLegalConsentNestedCheckBox.SubCheckbox> listM177029c;
        if (consentCheckBox == null || (identityLegalConsentNestedCheckBox = consentCheckBox.getIdentityLegalConsentNestedCheckBox()) == null || (listM177029c = identityLegalConsentNestedCheckBox.m177029c()) == null) {
            return null;
        }
        List<IdentityLegalConsentNestedCheckBox.SubCheckbox> list = listM177029c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((IdentityLegalConsentNestedCheckBox.SubCheckbox) it.next()).getCheckBox());
        }
        return arrayList;
    }
}
