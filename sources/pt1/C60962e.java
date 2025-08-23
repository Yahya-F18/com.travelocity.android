package pt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import iu1.ModuleState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kt1.C41790a;
import md0.g70;
import org.jetbrains.annotations.NotNull;
import re.CreditCardVisibleConditions;

/* compiled from: FieldVisibilityHandler.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000e\u001a\u00020\u00072\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\r\u001a\u00020\n2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u001a*\u00020\u00162\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 R(\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\"0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#¨\u0006%"}, m122960d2 = {"Lpt1/e;", "Lpt1/m;", "<init>", "()V", "", "Liu1/b;", "modules", "", "b", "(Ljava/util/List;)V", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "id", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "e", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", PhoneLaunchActivity.TAG, "module", "g", "(Liu1/b;)V", "Lre/uq;", ConditionalElement.JSON_PROPERTY_CONDITION, "h", "(Ljava/lang/String;Liu1/b;Lre/uq;)V", "", "conditionList", "fallbackValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Z)Z", "d", "(Lre/uq;Ljava/lang/String;)Z", "", "", "Ljava/util/Map;", "conditionsMap", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pt1.e */
/* loaded from: classes18.dex */
public final class C60962e implements InterfaceC60970m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Map<String, List<Boolean>> conditionsMap = new LinkedHashMap();

    /* compiled from: FieldVisibilityHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt1.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f242608a;

        static {
            int[] iArr = new int[g70.values().length];
            try {
                iArr[g70.f191538g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g70.f191543l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g70.f191540i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g70.f191542k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g70.f191539h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[g70.f191541j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[g70.f191545n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[g70.f191544m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f242608a = iArr;
        }
    }

    @Override // pt1.InterfaceC60970m
    /* renamed from: a */
    public void mo190405a(@NotNull String id4, @NotNull String value, List<ModuleState> modules) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        if (modules != null) {
            for (ModuleState moduleState : modules) {
                List<CreditCardVisibleConditions> listM106257c = moduleState.m106257c(id4);
                if (listM106257c != null) {
                    Iterator<T> it = listM106257c.iterator();
                    while (it.hasNext()) {
                        m190412h(value, moduleState, (CreditCardVisibleConditions) it.next());
                    }
                    moduleState.m106268n(m190407c(this.conditionsMap.get(moduleState.getModuleId()), moduleState.m106266l()));
                    if (!moduleState.m106266l()) {
                        moduleState.m106267m();
                        m190410f(m190409e(modules, moduleState.getModuleId()));
                    }
                }
            }
        }
    }

    @Override // pt1.InterfaceC60970m
    /* renamed from: b */
    public void mo190406b(List<ModuleState> modules) {
        if (modules != null) {
            Iterator<T> it = modules.iterator();
            while (it.hasNext()) {
                m190411g((ModuleState) it.next());
            }
        }
    }

    /* renamed from: c */
    public final boolean m190407c(List<Boolean> conditionList, boolean fallbackValue) {
        if (conditionList != null) {
            List<Boolean> list = conditionList;
            fallbackValue = true;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    return false;
                }
            }
        }
        return fallbackValue;
    }

    /* renamed from: d */
    public final boolean m190408d(CreditCardVisibleConditions creditCardVisibleConditions, String str) {
        switch (a.f242608a[creditCardVisibleConditions.getOperation().ordinal()]) {
            case 1:
                return C41405k.m130398A(str, creditCardVisibleConditions.getFieldValue(), true);
            case 2:
                return !C41405k.m130398A(str, creditCardVisibleConditions.getFieldValue(), true);
            case 3:
                return C41790a.m131604a(C41404j.m130397n(str), C41404j.m130397n(creditCardVisibleConditions.getFieldValue()));
            case 4:
                return C41790a.m131606c(C41404j.m130397n(str), C41404j.m130397n(creditCardVisibleConditions.getFieldValue()));
            case 5:
                return C41790a.m131605b(C41404j.m130397n(str), C41404j.m130397n(creditCardVisibleConditions.getFieldValue()));
            case 6:
                return C41790a.m131607d(C41404j.m130397n(str), C41404j.m130397n(creditCardVisibleConditions.getFieldValue()));
            case 7:
                return new Regex(creditCardVisibleConditions.getFieldValue()).m130253h(str);
            case 8:
                return !new Regex(creditCardVisibleConditions.getFieldValue()).m130253h(str);
            default:
                return false;
        }
    }

    /* renamed from: e */
    public final List<ModuleState> m190409e(List<ModuleState> modules, String id4) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : modules) {
            if (Intrinsics.m123810e(((ModuleState) obj).getParentId(), id4)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final void m190410f(List<ModuleState> modules) {
        for (ModuleState moduleState : modules) {
            m190411g(moduleState);
            moduleState.m106268n(false);
            moduleState.m106267m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m190411g(iu1.ModuleState r4) {
        /*
            r3 = this;
            java.util.Map<java.lang.String, java.util.List<java.lang.Boolean>> r3 = r3.conditionsMap
            java.lang.String r0 = r4.getModuleId()
            java.util.List r4 = r4.m106264j()
            if (r4 == 0) goto L35
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.C41064g.m123540y(r4, r2)
            r1.<init>(r2)
            java.util.Iterator r4 = r4.iterator()
        L1d:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r4.next()
            re.uq r2 = (re.CreditCardVisibleConditions) r2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.add(r2)
            goto L1d
        L2f:
            java.util.List r4 = kotlin.collections.CollectionsKt.m123358t1(r1)
            if (r4 != 0) goto L3a
        L35:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L3a:
            r3.put(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pt1.C60962e.m190411g(iu1.b):void");
    }

    /* renamed from: h */
    public final void m190412h(String value, ModuleState module, CreditCardVisibleConditions condition) {
        List<CreditCardVisibleConditions> listM106264j = module.m106264j();
        if (listM106264j != null) {
            int iIndexOf = listM106264j.indexOf(condition);
            List<Boolean> list = this.conditionsMap.get(module.getModuleId());
            if (list != null) {
                list.set(iIndexOf, Boolean.valueOf(condition != null ? m190408d(condition, value) : false));
            }
        }
    }
}
