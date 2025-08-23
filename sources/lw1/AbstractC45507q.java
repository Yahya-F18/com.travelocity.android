package lw1;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hw1.AbstractC33191e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.C88696s1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import lw1.AbstractC45496f0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileDependsOnValidationRule;
import tm.UniversalProfileValidationRule;

/* compiled from: FormSection.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b!\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B%\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00028\u0000H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\rJ#\u0010\u001d\u001a\u00020\u000b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0015H'¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\rJ\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010)R\u001a\u00100\u001a\u00020,8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b.\u0010/R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R&\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\b2\u00106R+\u0010=\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00118D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;\"\u0004\b<\u0010\u0014R\"\u0010A\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010>\u001a\u0004\b?\u0010;\"\u0004\b@\u0010\u0014¨\u0006B"}, m122960d2 = {"Llw1/q;", "Llw1/f0;", "T", "", "", "Lhw1/e;", "fields", "Ltm/se;", "validations", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "r", "()V", "rule", "t", "(Ltm/se;)V", "", "error", "k", "(Ljava/lang/String;)V", "", "h", "()Z", "i", "()Llw1/f0;", "m", "", "errorFieldMap", "l", "(Ljava/util/Map;)V", "n", "enabled", "b", "(ZLandroidx/compose/runtime/a;I)V", "q", "Ltm/w6;", "s", "(Ltm/w6;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "e", "()Ljava/util/List;", "Lzv1/s1;", "Lzv1/s1;", "g", "()Lzv1/s1;", "validationEngine", "Lkotlin/Function1;", "d", "Lkotlin/jvm/functions/Function1;", "onValueChange", "Ljava/util/Map;", "()Ljava/util/Map;", "fieldMap", "<set-?>", PhoneLaunchActivity.TAG, "Ln0/i1;", "()Ljava/lang/String;", "o", "sectionError", "Ljava/lang/String;", "getSectionIdentifier", "p", "sectionIdentifier", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw1.q */
/* loaded from: classes18.dex */
public abstract class AbstractC45507q<T extends AbstractC45496f0> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC33191e> fields;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<UniversalProfileValidationRule> validations;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C88696s1 validationEngine;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> onValueChange;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AbstractC33191e> fieldMap;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 sectionError;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public String sectionIdentifier;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC45507q(@NotNull List<? extends AbstractC33191e> fields, @NotNull List<UniversalProfileValidationRule> validations) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(validations, "validations");
        this.fields = fields;
        this.validations = validations;
        this.validationEngine = new C88696s1();
        this.onValueChange = new Function1() { // from class: lw1.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC45507q.m143377j(this.f182822d, (String) obj);
            }
        };
        List<? extends AbstractC33191e> list = fields;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((AbstractC33191e) obj).getIdentifier(), obj);
        }
        this.fieldMap = linkedHashMap;
        Iterator<AbstractC33191e> it = this.fields.iterator();
        while (it.hasNext()) {
            it.next().m98327o(this.onValueChange);
        }
        this.sectionError = C53513x2.m167685f("", null, 2, null);
        this.sectionIdentifier = "";
    }

    /* renamed from: j */
    public static final Unit m143377j(AbstractC45507q abstractC45507q, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractC45507q.m143384k("");
        abstractC45507q.m143378c();
        return Unit.f159932a;
    }

    /* renamed from: b */
    public abstract void mo143318b(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: c */
    public final void m143378c() {
        Iterator<AbstractC33191e> it = this.fields.iterator();
        while (it.hasNext()) {
            it.next().m98317d();
        }
    }

    @NotNull
    /* renamed from: d */
    public final Map<String, AbstractC33191e> m143379d() {
        return this.fieldMap;
    }

    @NotNull
    /* renamed from: e */
    public final List<AbstractC33191e> m143380e() {
        return this.fields;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: f */
    public final String m143381f() {
        return (String) this.sectionError.getValue();
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final C88696s1 getValidationEngine() {
        return this.validationEngine;
    }

    /* renamed from: h */
    public final boolean m143383h() {
        Iterator<AbstractC33191e> it = this.fields.iterator();
        while (it.hasNext()) {
            if (it.next().m98319f()) {
                return true;
            }
        }
        return m143381f().length() > 0;
    }

    @NotNull
    /* renamed from: i */
    public abstract T mo143319i();

    /* renamed from: k */
    public final void m143384k(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        m143387o(error);
        if (error.length() > 0) {
            for (AbstractC33191e abstractC33191e : this.fields) {
                if (!abstractC33191e.m98319f()) {
                    abstractC33191e.m98324k();
                }
            }
            mo143385m();
        }
    }

    /* renamed from: l */
    public void mo143372l(@NotNull Map<String, String> errorFieldMap) {
        Intrinsics.checkNotNullParameter(errorFieldMap, "errorFieldMap");
        for (String str : errorFieldMap.keySet()) {
            String str2 = errorFieldMap.get(str);
            if (str2 == null) {
                str2 = "";
            }
            if (this.fieldMap.get(str) != null) {
                AbstractC33191e abstractC33191e = this.fieldMap.get(str);
                if (abstractC33191e != null) {
                    abstractC33191e.m98325m(str2);
                }
            } else if (Intrinsics.m123810e(str, this.sectionIdentifier)) {
                m143384k(str2);
            }
        }
    }

    /* renamed from: o */
    public final void m143387o(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sectionError.setValue(str);
    }

    /* renamed from: p */
    public final void m143388p(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sectionIdentifier = str;
    }

    /* renamed from: q */
    public final void m143389q() {
        for (UniversalProfileValidationRule universalProfileValidationRule : this.validations) {
            UniversalProfileValidationRule.OnUniversalProfileDependsOnValidationRule onUniversalProfileDependsOnValidationRule = universalProfileValidationRule.getOnUniversalProfileDependsOnValidationRule();
            UniversalProfileDependsOnValidationRule universalProfileDependsOnValidationRule = onUniversalProfileDependsOnValidationRule != null ? onUniversalProfileDependsOnValidationRule.getUniversalProfileDependsOnValidationRule() : null;
            if (universalProfileDependsOnValidationRule != null) {
                m143391s(universalProfileDependsOnValidationRule);
            } else {
                mo143363t(universalProfileValidationRule);
            }
        }
    }

    /* renamed from: r */
    public final void m143390r() {
        mo143386n();
        Iterator<AbstractC33191e> it = this.fields.iterator();
        while (it.hasNext()) {
            String strM98333u = it.next().m98333u();
            if (strM98333u.length() > 0) {
                m143384k(strM98333u);
                return;
            }
        }
        m143389q();
    }

    /* renamed from: s */
    public final void m143391s(UniversalProfileDependsOnValidationRule rule) {
        String dependantFieldId = rule.getCriteria().getUniversalProfileDependsOnCriteria().getDependantFieldId();
        String fieldIdentifier = rule.getFieldIdentifier();
        AbstractC33191e abstractC33191e = this.fieldMap.get(dependantFieldId);
        AbstractC33191e abstractC33191e2 = this.fieldMap.get(fieldIdentifier);
        if (abstractC33191e2 == null || abstractC33191e == null) {
            return;
        }
        String strM278645d = this.validationEngine.m278645d(rule, abstractC33191e2.m98321h(), abstractC33191e.m98321h());
        if (strM278645d.length() > 0) {
            abstractC33191e2.m98325m(strM278645d);
        }
    }

    /* renamed from: t */
    public void mo143363t(@NotNull UniversalProfileValidationRule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
    }

    public /* synthetic */ AbstractC45507q(List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? C41063f.m123527n() : list2);
    }

    /* renamed from: m */
    public void mo143385m() {
    }

    /* renamed from: n */
    public void mo143386n() {
    }
}
