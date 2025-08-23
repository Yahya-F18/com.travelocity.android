package mt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iu1.ApplicationFormScreenState;
import iu1.ModuleState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku1.InterfaceC42177a;
import org.jetbrains.annotations.NotNull;
import ou1.InterfaceC58394b;
import p699wb.CreditCardApplicationFormScreenQuery;
import re.CreditCardApplicationEarlyExitDialog;
import re.CreditCardApplicationFormModule;
import re.CreditCardApplicationFormScreen;
import re.CreditCardConsentAndCta;
import re.CreditCardInactivityAndTimeout;
import rt1.InterfaceC65964a;

/* compiled from: ApplicationFormScreenStateFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmt1/a;", "", "Lwb/r$b;", "Lre/pl$a;", "formData", "Lrt1/a;", "factoryFieldHandler", "<init>", "(Lwb/r$b;Lrt1/a;)V", "Lou1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lou1/b;", "", "Lre/am$e;", "modules", "Liu1/b;", "d", "(Ljava/util/List;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r$b;", "b", "()Lwb/r$b;", "Lrt1/a;", "()Lrt1/a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mt1.a */
/* loaded from: classes18.dex */
public final class C53159a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen formData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC65964a<CreditCardApplicationFormModule.InputField> factoryFieldHandler;

    public C53159a(@NotNull CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen formData, @NotNull InterfaceC65964a<CreditCardApplicationFormModule.InputField> factoryFieldHandler) {
        Intrinsics.checkNotNullParameter(formData, "formData");
        Intrinsics.checkNotNullParameter(factoryFieldHandler, "factoryFieldHandler");
        this.formData = formData;
        this.factoryFieldHandler = factoryFieldHandler;
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC65964a<CreditCardApplicationFormModule.InputField> m166801a() {
        return this.factoryFieldHandler;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen getFormData() {
        return this.formData;
    }

    /* renamed from: c */
    public InterfaceC58394b m166803c() {
        CreditCardApplicationFormScreen creditCardApplicationFormScreen = getFormData().getCreditCardApplicationFormScreen();
        if (creditCardApplicationFormScreen == null) {
            return null;
        }
        String toolbarTitle = creditCardApplicationFormScreen.getToolbarTitle();
        String title = creditCardApplicationFormScreen.getTitle();
        List<String> listM199351g = creditCardApplicationFormScreen.m199351g();
        CreditCardConsentAndCta creditCardConsentAndCta = creditCardApplicationFormScreen.getConsentAndCta().getCreditCardConsentAndCta();
        CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog = creditCardApplicationFormScreen.getEarlyExitDialog().getCreditCardApplicationEarlyExitDialog();
        List<ModuleState> listM166804d = m166804d(creditCardApplicationFormScreen.m199349e());
        CreditCardInactivityAndTimeout creditCardInactivityAndTimeout = creditCardApplicationFormScreen.getInactivityAndTimeout().getCreditCardInactivityAndTimeout();
        CreditCardApplicationFormScreen.Header header = creditCardApplicationFormScreen.getHeader();
        return new ApplicationFormScreenState(toolbarTitle, title, listM199351g, creditCardConsentAndCta, creditCardApplicationEarlyExitDialog, listM166804d, creditCardInactivityAndTimeout, null, false, header != null ? header.getCreditCardApplicationFormHeader() : null, 384, null);
    }

    /* renamed from: d */
    public final List<ModuleState> m166804d(List<CreditCardApplicationFormScreen.Module> modules) {
        ArrayList arrayList;
        List<CreditCardApplicationFormScreen.Module> list = modules;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CreditCardApplicationFormModule creditCardApplicationFormModule = ((CreditCardApplicationFormScreen.Module) it.next()).getCreditCardApplicationFormModule();
            String title = creditCardApplicationFormModule.getTitle();
            String description = creditCardApplicationFormModule.getDescription();
            String heading = creditCardApplicationFormModule.getHeading();
            List<InterfaceC42177a> listMo190392a = m166801a().mo190392a(creditCardApplicationFormModule.m202350c());
            String moduleId = creditCardApplicationFormModule.getModuleId();
            String parentId = creditCardApplicationFormModule.getParentId();
            List<CreditCardApplicationFormModule.VisibilityCondition> listM202354g = creditCardApplicationFormModule.m202354g();
            if (listM202354g != null) {
                List<CreditCardApplicationFormModule.VisibilityCondition> list2 = listM202354g;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((CreditCardApplicationFormModule.VisibilityCondition) it4.next()).getCreditCardVisibleConditions());
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new ModuleState(moduleId, title, description, heading, listMo190392a, parentId, arrayList, creditCardApplicationFormModule.getVisible(), creditCardApplicationFormModule.getIsRequired()));
        }
        return arrayList2;
    }
}
