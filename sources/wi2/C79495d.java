package wi2;

import aj2.InterfaceC1111s1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.OffersInquiryFormInputValidation;
import sb3.Option;
import xi2.C83022a;
import xi2.C83023b;
import xi2.C83024c;
import xi2.C83027f;
import xi2.C83032k;
import xi2.TravelerSelectorData;

/* compiled from: InquiryViewModelExtensions.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u000e\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0012\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0016\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u001a\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Laj2/s1;", "", "id", "value", "", "Lre/l40;", "validationList", "", "isRequired", "requiredErrorMessage", "", PhoneLaunchActivity.TAG, "(Laj2/s1;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;)V", "isChecked", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Laj2/s1;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;)V", "Lsb3/t;", "selectedOption", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Laj2/s1;Ljava/lang/String;Lsb3/t;Z)V", "Lxi2/l;", "travelerSelectorData", "g", "(Laj2/s1;Ljava/lang/String;Ljava/lang/String;Lxi2/l;Z)V", "Ljava/time/LocalDate;", "date", "d", "(Laj2/s1;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Z)V", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wi2.d */
/* loaded from: classes2.dex */
public final class C79495d {
    /* renamed from: a */
    public static final void m250662a(@NotNull InterfaceC1111s1 interfaceC1111s1, @NotNull String id4, Option option, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC1111s1, "<this>");
        Intrinsics.checkNotNullParameter(id4, "id");
        interfaceC1111s1.mo3557B2(id4, new C83022a(false, z14, null, null, option, 13, null));
    }

    /* renamed from: b */
    public static /* synthetic */ void m250663b(InterfaceC1111s1 interfaceC1111s1, String str, Option option, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        m250662a(interfaceC1111s1, str, option, z14);
    }

    /* renamed from: c */
    public static final void m250664c(@NotNull InterfaceC1111s1 interfaceC1111s1, @NotNull String id4, Boolean bool, boolean z14, @NotNull String requiredErrorMessage) {
        Intrinsics.checkNotNullParameter(interfaceC1111s1, "<this>");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        interfaceC1111s1.mo3557B2(id4, new C83023b(false, z14, requiredErrorMessage, null, bool, 9, null));
    }

    /* renamed from: d */
    public static final void m250665d(@NotNull InterfaceC1111s1 interfaceC1111s1, @NotNull String id4, String str, LocalDate localDate, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC1111s1, "<this>");
        Intrinsics.checkNotNullParameter(id4, "id");
        interfaceC1111s1.mo3557B2(id4, new C83024c(false, z14, null, null, str, localDate, 13, null));
    }

    /* renamed from: e */
    public static /* synthetic */ void m250666e(InterfaceC1111s1 interfaceC1111s1, String str, String str2, LocalDate localDate, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        m250665d(interfaceC1111s1, str, str2, localDate, z14);
    }

    /* renamed from: f */
    public static final void m250667f(@NotNull InterfaceC1111s1 interfaceC1111s1, @NotNull String id4, String str, List<OffersInquiryFormInputValidation> list, boolean z14, @NotNull String requiredErrorMessage) {
        Intrinsics.checkNotNullParameter(interfaceC1111s1, "<this>");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(requiredErrorMessage, "requiredErrorMessage");
        interfaceC1111s1.mo3557B2(id4, new C83027f(false, z14, requiredErrorMessage, null, str, list, 9, null));
    }

    /* renamed from: g */
    public static final void m250668g(@NotNull InterfaceC1111s1 interfaceC1111s1, @NotNull String id4, String str, TravelerSelectorData travelerSelectorData, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC1111s1, "<this>");
        Intrinsics.checkNotNullParameter(id4, "id");
        interfaceC1111s1.mo3557B2(id4, new C83032k(false, z14, null, null, str, travelerSelectorData, 13, null));
    }

    /* renamed from: h */
    public static /* synthetic */ void m250669h(InterfaceC1111s1 interfaceC1111s1, String str, String str2, TravelerSelectorData travelerSelectorData, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        m250668g(interfaceC1111s1, str, str2, travelerSelectorData, z14);
    }
}
