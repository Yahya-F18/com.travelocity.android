package kt1;

import au1.C5416d;
import au1.InterfaceC5413a;
import au1.MaxLengthInputValidation;
import au1.MinLengthInputValidation;
import au1.RangeInputValidation;
import au1.RegexInputValidation;
import au1.RequiredInputValidation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku1.InterfaceC42177a;
import ku1.InterfaceC42181e;
import org.jetbrains.annotations.NotNull;
import re.EgdsCreditCardApplicationNumberInputField;
import re.EgdsCreditCardApplicationTextInputField;
import re.EgdsCreditCardInputValidation;
import re.EgdsRangeInputValidationFragment;
import re.Validation;

/* compiled from: ValidationExtension.kt */
@Metadata(m122959d1 = {"\u00008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\u0002*\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0010\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0001*\b\u0012\u0004\u0012\u00020\u00120\u0001H\u0000¢\u0006\u0004\b\u0014\u0010\u0004\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"E", "", "Lau1/a;", "b", "(Ljava/util/List;)Ljava/util/List;", "", "errorMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "validation", "g", "(Ljava/util/List;Lau1/a;)Ljava/util/List;", "Lre/lt;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/lt;)Lau1/a;", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Z", "Lku1/a;", "Lku1/e;", "d", "", "e", "(Ljava/util/List;)Ljava/lang/Integer;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kt1.d */
/* loaded from: classes18.dex */
public final class C41793d {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC5413a m131616a(@NotNull EgdsCreditCardInputValidation c64631lt) {
        Intrinsics.checkNotNullParameter(c64631lt, "<this>");
        InterfaceC5413a c5417e = C5416d.f29220a;
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragmentM201538d = c64631lt.getEgdsRegexInputValidationFragment();
        if (egdsRegexInputValidationFragmentM201538d != null) {
            c5417e = new RegexInputValidation(c64631lt.getErrorMessage(), egdsRegexInputValidationFragmentM201538d.getPattern());
        }
        EgdsMinLengthInputValidation egdsMinLengthInputValidationM201536b = c64631lt.getEgdsMinLengthInputValidation();
        if (egdsMinLengthInputValidationM201536b != null) {
            c5417e = new MinLengthInputValidation(c64631lt.getErrorMessage(), egdsMinLengthInputValidationM201536b.getMinLength());
        }
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidationM201535a = c64631lt.getEgdsMaxLengthInputValidation();
        if (egdsMaxLengthInputValidationM201535a != null) {
            c5417e = new MaxLengthInputValidation(c64631lt.getErrorMessage(), egdsMaxLengthInputValidationM201535a.getMaxLength());
        }
        EgdsRangeInputValidationFragment egdsRangeInputValidationFragmentM201537c = c64631lt.getEgdsRangeInputValidationFragment();
        if (egdsRangeInputValidationFragmentM201537c != null) {
            c5417e = new RangeInputValidation(c64631lt.getErrorMessage(), egdsRangeInputValidationFragmentM201537c.getMin(), egdsRangeInputValidationFragmentM201537c.getMax());
        }
        return c64631lt.getEgdsRequiredInputValidationFragment() != null ? new RequiredInputValidation(c64631lt.getErrorMessage()) : c5417e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final <E> List<InterfaceC5413a> m131617b(List<? extends E> list) {
        if (list == null) {
            return C41063f.m123527n();
        }
        List<? extends E> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (Object obj : list2) {
            arrayList.add(obj instanceof EgdsCreditCardApplicationTextInputField.Validation ? m131616a(((EgdsCreditCardApplicationTextInputField.Validation) obj).getEgdsCreditCardInputValidation()) : obj instanceof EgdsCreditCardApplicationNumberInputField.Validation ? m131616a(((EgdsCreditCardApplicationNumberInputField.Validation) obj).getEgdsCreditCardInputValidation()) : obj instanceof Validation ? m131616a(((Validation) obj).getEgdsCreditCardInputValidation()) : C5416d.f29220a);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: c */
    public static final List<InterfaceC5413a> m131618c(@NotNull List<? extends InterfaceC5413a> list, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return (str == null || str.length() == 0) ? list : m131622g(list, new RequiredInputValidation(str));
    }

    @NotNull
    /* renamed from: d */
    public static final List<InterfaceC42181e> m131619d(@NotNull List<? extends InterfaceC42177a> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof InterfaceC42181e) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static final Integer m131620e(@NotNull List<? extends InterfaceC5413a> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MaxLengthInputValidation) {
                arrayList.add(obj);
            }
        }
        MaxLengthInputValidation c5414b = (MaxLengthInputValidation) CollectionsKt.firstOrNull(arrayList);
        if (c5414b != null) {
            return Integer.valueOf(c5414b.getMaxLength());
        }
        return null;
    }

    /* renamed from: f */
    public static final boolean m131621f(@NotNull List<? extends InterfaceC5413a> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof RequiredInputValidation) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: g */
    public static final List<InterfaceC5413a> m131622g(@NotNull List<? extends InterfaceC5413a> list, @NotNull InterfaceC5413a validation) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(validation, "validation");
        List<InterfaceC5413a> listT1 = CollectionsKt.m123358t1(list);
        C41791b.m131608a(listT1, validation);
        return listT1;
    }
}
