package ro2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l10.EGDSSearchFormSelectActionFragment;
import l10.EgdsSearchFormInputField;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import wo2.C80115g;

/* compiled from: FlightTypeTab.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\tJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\u001d\u0010\"¨\u0006$"}, m122960d2 = {"Lro2/f;", "", "Ll10/q1;", "inputElement", "<init>", "(Ll10/q1;)V", "", "Lkd3/a;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Ll10/q0$c;", "g", "", "b", "()I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "d", "(I)V", "Ltz2/v;", "tracking", "e", "(Ltz2/v;)V", "", "first", "second", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll10/q1;", "Ln0/i1;", "Lmd0/ud1;", "Ln0/i1;", "()Ln0/i1;", "flightType", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ro2.f */
/* loaded from: classes2.dex */
public final class C65772f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EgdsSearchFormInputField inputElement;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<ud1> flightType;

    public C65772f(@NotNull EgdsSearchFormInputField inputElement) {
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        Intrinsics.checkNotNullParameter(inputElement, "inputElement");
        this.inputElement = inputElement;
        Object obj = null;
        this.flightType = C53513x2.m167685f(ud1.f202151i, null, 2, null);
        List<EGDSSearchFormSelectActionFragment.Option> listM206388g = m206388g();
        Iterator<T> it = (listM206388g == null ? C41063f.m123527n() : listM206388g).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            EGDSBasicOptionFragment eGDSBasicOptionFragment2 = ((EGDSSearchFormSelectActionFragment.Option) next).getEGDSBasicOptionFragment();
            if (eGDSBasicOptionFragment2 != null ? Intrinsics.m123810e(eGDSBasicOptionFragment2.getSelected(), Boolean.TRUE) : false) {
                obj = next;
                break;
            }
        }
        EGDSSearchFormSelectActionFragment.Option option = (EGDSSearchFormSelectActionFragment.Option) obj;
        String value = (option == null || (eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment()) == null || (value = eGDSBasicOptionFragment.getValue()) == null) ? "ROUND_TRIP" : value;
        this.flightType.setValue(ud1.valueOf(value.contentEquals("MULTI_CITY") ? "MULTI_DESTINATION" : value));
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC53449i1<ud1> m206382a() {
        return this.flightType;
    }

    /* renamed from: b */
    public final int m206383b() {
        String rawValue = this.flightType.getValue().getRawValue();
        if (rawValue.contentEquals("MULTI_DESTINATION")) {
            rawValue = "MULTI_CITY";
        }
        List<EGDSSearchFormSelectActionFragment.Option> listM206388g = m206388g();
        if (listM206388g != null) {
            Iterator<EGDSSearchFormSelectActionFragment.Option> it = listM206388g.iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                }
                EGDSBasicOptionFragment eGDSBasicOptionFragment = it.next().getEGDSBasicOptionFragment();
                if (Intrinsics.m123810e(eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getValue() : null, rawValue)) {
                    break;
                }
                i14++;
            }
            Integer numValueOf = Integer.valueOf(i14);
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            if (num != null) {
                return num.intValue();
            }
        }
        return 0;
    }

    /* renamed from: c */
    public final boolean m206384c(String first, String second) {
        if (C41405k.m130416u(first, "MULTI_CITY") || C41405k.m130416u(first, "MULTI_DESTINATION")) {
            return C41405k.m130416u(second, "MULTI_CITY") || C41405k.m130416u(second, "MULTI_DESTINATION");
        }
        return false;
    }

    /* renamed from: d */
    public final void m206385d(int index) {
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        List<EGDSSearchFormSelectActionFragment.Option> listM206388g = m206388g();
        if (listM206388g == null) {
            return;
        }
        EGDSSearchFormSelectActionFragment.Option option = (EGDSSearchFormSelectActionFragment.Option) CollectionsKt.m123365x0(listM206388g, index);
        String value = (option == null || (eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment()) == null) ? null : eGDSBasicOptionFragment.getValue();
        if (value == null) {
            value = "";
        }
        if (value.contentEquals("MULTI_CITY")) {
            value = "MULTI_DESTINATION";
        }
        this.flightType.setValue(ud1.INSTANCE.m159106c(value));
    }

    /* renamed from: e */
    public final void m206386e(InterfaceC74590v tracking) {
        EGDSSearchFormSelectActionFragment eGDSSearchFormSelectActionFragment;
        List<EGDSSearchFormSelectActionFragment.Option> listM134534d;
        Object next;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        EGDSBasicOptionFragment.ChangeAnalytics changeAnalytics;
        EgdsSearchFormInputField.Action action = this.inputElement.getAction();
        ClientSideAnalytics clientSideAnalytics = null;
        if (action != null && (eGDSSearchFormSelectActionFragment = action.getEGDSSearchFormSelectActionFragment()) != null && (listM134534d = eGDSSearchFormSelectActionFragment.m134534d()) != null) {
            Iterator<T> it = listM134534d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSSearchFormSelectActionFragment.Option option = (EGDSSearchFormSelectActionFragment.Option) next;
                EGDSBasicOptionFragment eGDSBasicOptionFragment2 = option.getEGDSBasicOptionFragment();
                if (Intrinsics.m123810e(eGDSBasicOptionFragment2 != null ? eGDSBasicOptionFragment2.getValue() : null, this.flightType.getValue().getRawValue())) {
                    break;
                }
                EGDSBasicOptionFragment eGDSBasicOptionFragment3 = option.getEGDSBasicOptionFragment();
                if (m206384c(eGDSBasicOptionFragment3 != null ? eGDSBasicOptionFragment3.getValue() : null, this.flightType.getValue().getRawValue())) {
                    break;
                }
            }
            EGDSSearchFormSelectActionFragment.Option option2 = (EGDSSearchFormSelectActionFragment.Option) next;
            if (option2 != null && (eGDSBasicOptionFragment = option2.getEGDSBasicOptionFragment()) != null && (changeAnalytics = eGDSBasicOptionFragment.getChangeAnalytics()) != null) {
                clientSideAnalytics = changeAnalytics.getClientSideAnalytics();
            }
        }
        if (tracking != null) {
            C68042r.m213549l(tracking, clientSideAnalytics);
        }
    }

    @NotNull
    /* renamed from: f */
    public final List<EGDSTab> m206387f() {
        List<EGDSSearchFormSelectActionFragment.Option> listM206388g = m206388g();
        if (listM206388g == null) {
            return C80115g.f330968a.m253064e();
        }
        List<EGDSSearchFormSelectActionFragment.Option> list = listM206388g;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EGDSBasicOptionFragment eGDSBasicOptionFragment = ((EGDSSearchFormSelectActionFragment.Option) it.next()).getEGDSBasicOptionFragment();
            String label = eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getLabel() : null;
            if (label == null) {
                label = "";
            }
            arrayList.add(new EGDSTab(label, false, 2, null));
        }
        return arrayList;
    }

    /* renamed from: g */
    public final List<EGDSSearchFormSelectActionFragment.Option> m206388g() {
        EGDSSearchFormSelectActionFragment eGDSSearchFormSelectActionFragment;
        EgdsSearchFormInputField.Action action = this.inputElement.getAction();
        if (action == null || (eGDSSearchFormSelectActionFragment = action.getEGDSSearchFormSelectActionFragment()) == null) {
            return null;
        }
        return eGDSSearchFormSelectActionFragment.m134534d();
    }
}
