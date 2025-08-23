package iw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lw1.AboutYouSectionValue;
import lw1.AbstractC45496f0;
import lw1.AccessibilityNeedsSectionValue;
import lw1.AddressSectionValue;
import lw1.DobSectionValue;
import lw1.EmergencyContactSectionValue;
import lw1.GenderSectionValue;
import lw1.NameSectionValue;
import lw1.PhoneNumberSectionValue;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileFormValue.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "Llw1/f0;", "Liw1/b;", "b", "(Ljava/util/List;)Liw1/b;", "Liw1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Liw1/a;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iw1.j */
/* loaded from: classes18.dex */
public final class C35686j {
    @NotNull
    /* renamed from: a */
    public static final BasicInfoProfileFormValue m106751a(@NotNull List<? extends AbstractC45496f0> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        NameSectionValue nameSectionValue = null;
        AboutYouSectionValue aboutYouSectionValue = null;
        DobSectionValue dobSectionValue = null;
        GenderSectionValue genderSectionValue = null;
        AccessibilityNeedsSectionValue accessibilityNeedsSectionValue = null;
        for (AbstractC45496f0 abstractC45496f0 : list) {
            if (abstractC45496f0 instanceof NameSectionValue) {
                nameSectionValue = (NameSectionValue) abstractC45496f0;
            } else if (abstractC45496f0 instanceof AboutYouSectionValue) {
                aboutYouSectionValue = (AboutYouSectionValue) abstractC45496f0;
            } else if (abstractC45496f0 instanceof AccessibilityNeedsSectionValue) {
                accessibilityNeedsSectionValue = (AccessibilityNeedsSectionValue) abstractC45496f0;
            } else if (abstractC45496f0 instanceof DobSectionValue) {
                dobSectionValue = (DobSectionValue) abstractC45496f0;
            } else if (abstractC45496f0 instanceof GenderSectionValue) {
                genderSectionValue = (GenderSectionValue) abstractC45496f0;
            }
        }
        if (nameSectionValue == null) {
            throw new IllegalStateException("name value is invalid");
        }
        if (aboutYouSectionValue == null) {
            throw new IllegalStateException("about you value is invalid");
        }
        if (dobSectionValue == null) {
            throw new IllegalStateException("dob value is invalid");
        }
        if (genderSectionValue == null) {
            throw new IllegalStateException("gender value is invalid");
        }
        if (accessibilityNeedsSectionValue != null) {
            return new BasicInfoProfileFormValue(nameSectionValue, aboutYouSectionValue, dobSectionValue, genderSectionValue, accessibilityNeedsSectionValue);
        }
        throw new IllegalStateException("accessibility value is invalid");
    }

    @NotNull
    /* renamed from: b */
    public static final ContactInfoProfileFormValue m106752b(@NotNull List<? extends AbstractC45496f0> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        PhoneNumberSectionValue phoneNumberSectionValue = null;
        EmergencyContactSectionValue emergencyContactSectionValue = null;
        AddressSectionValue addressSectionValue = null;
        for (AbstractC45496f0 abstractC45496f0 : list) {
            if (abstractC45496f0 instanceof PhoneNumberSectionValue) {
                phoneNumberSectionValue = (PhoneNumberSectionValue) abstractC45496f0;
            } else if (abstractC45496f0 instanceof EmergencyContactSectionValue) {
                emergencyContactSectionValue = (EmergencyContactSectionValue) abstractC45496f0;
            } else if (abstractC45496f0 instanceof AddressSectionValue) {
                addressSectionValue = (AddressSectionValue) abstractC45496f0;
            }
        }
        if (phoneNumberSectionValue == null) {
            throw new IllegalStateException("mobile number value is invalid");
        }
        if (emergencyContactSectionValue == null) {
            throw new IllegalStateException("emergency contact value is invalid");
        }
        if (addressSectionValue != null) {
            return new ContactInfoProfileFormValue(phoneNumberSectionValue, emergencyContactSectionValue, addressSectionValue);
        }
        throw new IllegalStateException("address value is invalid");
    }
}
