package se;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import k10.C38601c;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51350wp;
import md0.C51974zp;
import md0.ef1;
import md0.pp0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCustomTriggerDatePickerFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lse/g0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__datePicker", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__trigger", "d", "__validationMessages", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.g0 */
/* loaded from: classes13.dex */
public final class C68350g0 {

    /* renamed from: a */
    @NotNull
    public static final C68350g0 f273674a = new C68350g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __datePicker;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validationMessages;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f273679f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSingleDatePicker", C41062e.m123518e("EGDSSingleDatePicker")).m146496c(C38601c.f149268a.m115467a()).m146494a());
        __datePicker = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingCustomTrigger", C41063f.m123530q(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C68363h0.f273737a.m214271a()).m146494a());
        __trigger = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingDatePickerValidation", C41062e.m123518e("BookingServicingDatePickerValidation")).m146496c(C68389j0.f273883a.m214297a()).m146494a());
        __validationMessages = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("datePicker", C46503v.m146498b(pp0.INSTANCE.m155748a())).m146486e(listM123530q).m146484c(), new C46499t.a("trigger", C46503v.m146498b(C51350wp.INSTANCE.m161843a())).m146486e(listM123530q2).m146484c(), new C46499t.a("validationMessages", C46503v.m146497a(C46503v.m146498b(C51974zp.INSTANCE.m163514a()))).m146486e(listM123530q3).m146484c());
        f273679f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214258a() {
        return __root;
    }
}
