package p003a1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidAutofillType.android.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\"6\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u00038\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007\"\u001e\u0010\f\u001a\u00020\u0002*\u00020\u00018@X\u0081\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\u0004\u0010\t¨\u0006\r"}, m122960d2 = {"Ljava/util/HashMap;", "La1/j;", "", "Lkotlin/collections/HashMap;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/HashMap;", "getAndroidAutofillTypes$annotations", "()V", "androidAutofillTypes", "(La1/j;)Ljava/lang/String;", "getAndroidType$annotations", "(La1/j;)V", "androidType", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a1.b */
/* loaded from: classes.dex */
public final class C0093b {

    /* renamed from: a */
    @NotNull
    public static final HashMap<EnumC0101j, String> f402a = C41077t.m123592l(TuplesKt.m122991a(EnumC0101j.EmailAddress, "emailAddress"), TuplesKt.m122991a(EnumC0101j.Username, "username"), TuplesKt.m122991a(EnumC0101j.Password, "password"), TuplesKt.m122991a(EnumC0101j.NewUsername, "newUsername"), TuplesKt.m122991a(EnumC0101j.NewPassword, "newPassword"), TuplesKt.m122991a(EnumC0101j.PostalAddress, "postalAddress"), TuplesKt.m122991a(EnumC0101j.PostalCode, "postalCode"), TuplesKt.m122991a(EnumC0101j.CreditCardNumber, "creditCardNumber"), TuplesKt.m122991a(EnumC0101j.CreditCardSecurityCode, "creditCardSecurityCode"), TuplesKt.m122991a(EnumC0101j.CreditCardExpirationDate, "creditCardExpirationDate"), TuplesKt.m122991a(EnumC0101j.CreditCardExpirationMonth, "creditCardExpirationMonth"), TuplesKt.m122991a(EnumC0101j.CreditCardExpirationYear, "creditCardExpirationYear"), TuplesKt.m122991a(EnumC0101j.CreditCardExpirationDay, "creditCardExpirationDay"), TuplesKt.m122991a(EnumC0101j.AddressCountry, "addressCountry"), TuplesKt.m122991a(EnumC0101j.AddressRegion, "addressRegion"), TuplesKt.m122991a(EnumC0101j.AddressLocality, "addressLocality"), TuplesKt.m122991a(EnumC0101j.AddressStreet, "streetAddress"), TuplesKt.m122991a(EnumC0101j.AddressAuxiliaryDetails, "extendedAddress"), TuplesKt.m122991a(EnumC0101j.PostalCodeExtended, "extendedPostalCode"), TuplesKt.m122991a(EnumC0101j.PersonFullName, "personName"), TuplesKt.m122991a(EnumC0101j.PersonFirstName, "personGivenName"), TuplesKt.m122991a(EnumC0101j.PersonLastName, "personFamilyName"), TuplesKt.m122991a(EnumC0101j.PersonMiddleName, "personMiddleName"), TuplesKt.m122991a(EnumC0101j.PersonMiddleInitial, "personMiddleInitial"), TuplesKt.m122991a(EnumC0101j.PersonNamePrefix, "personNamePrefix"), TuplesKt.m122991a(EnumC0101j.PersonNameSuffix, "personNameSuffix"), TuplesKt.m122991a(EnumC0101j.PhoneNumber, "phoneNumber"), TuplesKt.m122991a(EnumC0101j.PhoneNumberDevice, "phoneNumberDevice"), TuplesKt.m122991a(EnumC0101j.PhoneCountryCode, "phoneCountryCode"), TuplesKt.m122991a(EnumC0101j.PhoneNumberNational, "phoneNational"), TuplesKt.m122991a(EnumC0101j.Gender, "gender"), TuplesKt.m122991a(EnumC0101j.BirthDateFull, "birthDateFull"), TuplesKt.m122991a(EnumC0101j.BirthDateDay, "birthDateDay"), TuplesKt.m122991a(EnumC0101j.BirthDateMonth, "birthDateMonth"), TuplesKt.m122991a(EnumC0101j.BirthDateYear, "birthDateYear"), TuplesKt.m122991a(EnumC0101j.SmsOtpCode, "smsOTPCode"));

    @NotNull
    /* renamed from: a */
    public static final String m262a(@NotNull EnumC0101j enumC0101j) {
        String str = f402a.get(enumC0101j);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported autofill type");
    }
}
