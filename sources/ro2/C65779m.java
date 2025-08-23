package ro2;

import ap2.C5046a;
import ap2.C5052g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import ke.Date;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import yp2.C85878g;
import yp2.C85879h;
import yp2.C85881j;
import z10.SoftPackagesFragment;

/* compiled from: SoftPackages.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006\""}, m122960d2 = {"Lro2/m;", "", "Lz10/p0;", "softPackagesFragment", "<init>", "(Lz10/p0;)V", "Lmd0/ak2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/ak2;", "Lj10/f0;", "datePicker", "", "b", "(Lj10/f0;)Ljava/lang/String;", "Lq10/a;", "checkBox", "Ltz2/v;", "tracking", "", "d", "(Lq10/a;Ltz2/v;)Lkotlin/Unit;", "e", "Lz10/p0;", "Ln0/i1;", "Lro2/n;", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/i1;", "setSoftPackagesState", "(Ln0/i1;)V", "softPackagesState", "Lap2/g;", "Lap2/g;", "dateUtils", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro2.m */
/* loaded from: classes2.dex */
public final class C65779m {

    /* renamed from: a, reason: from kotlin metadata */
    public final SoftPackagesFragment softPackagesFragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<SoftPackagesState> softPackagesState = C53513x2.m167685f(new SoftPackagesState(null, 1, null), null, 2, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils = new C5052g();

    public C65779m(SoftPackagesFragment softPackagesFragment) {
        this.softPackagesFragment = softPackagesFragment;
        this.softPackagesState.setValue(new SoftPackagesState(C85881j.m269681c(softPackagesFragment)));
    }

    /* renamed from: a */
    public final ak2 m206442a() {
        EGDSBasicCheckBoxFragment addHotel = this.softPackagesState.getValue().getAddHotel();
        if (C85879h.m269647S(addHotel != null ? addHotel.getState() : null)) {
            return ak2.f187879h;
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final String m206443b(EgdsSearchFormDatePickerField datePicker) {
        Integer maxNumberOfDaysSelected;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment2;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(datePicker);
        Date date = (datePickerM23857a == null || (eGDSDateRangePickerFragment2 = datePickerM23857a.getEGDSDateRangePickerFragment()) == null || (selectedStartDate = eGDSDateRangePickerFragment2.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a2 = C5046a.m23857a(datePicker);
        Date date2 = (datePickerM23857a2 == null || (eGDSDateRangePickerFragment = datePickerM23857a2.getEGDSDateRangePickerFragment()) == null || (selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        SoftPackagesFragment softPackagesFragment = this.softPackagesFragment;
        int iIntValue = (softPackagesFragment == null || (maxNumberOfDaysSelected = softPackagesFragment.getMaxNumberOfDaysSelected()) == null) ? 29 : maxNumberOfDaysSelected.intValue();
        if (date == null || date2 == null || this.dateUtils.m23923b(date, date2) < iIntValue) {
            return "";
        }
        SoftPackagesFragment softPackagesFragment2 = this.softPackagesFragment;
        String maxDateRangeErrorMessage = softPackagesFragment2 != null ? softPackagesFragment2.getMaxDateRangeErrorMessage() : null;
        return maxDateRangeErrorMessage == null ? "" : maxDateRangeErrorMessage;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC53449i1<SoftPackagesState> m206444c() {
        return this.softPackagesState;
    }

    /* renamed from: d */
    public final Unit m206445d(@NotNull EGDSBasicCheckBoxFragment checkBox, InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(checkBox, "checkBox");
        if (tracking == null) {
            return null;
        }
        C68042r.m213549l(tracking, C85878g.m269619b(checkBox));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public final Unit m206446e(@NotNull EGDSBasicCheckBoxFragment checkBox, InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(checkBox, "checkBox");
        if (tracking == null) {
            return null;
        }
        C68042r.m213549l(tracking, C85878g.m269627j(checkBox));
        return Unit.f159932a;
    }
}
