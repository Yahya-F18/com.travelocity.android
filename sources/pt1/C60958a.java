package pt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ju1.FormModuleInputState;
import kotlin.C53513x2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku1.InterfaceC42177a;
import mt1.C53160b;
import org.jetbrains.annotations.NotNull;
import re.CreditCardApplicationFormModule;
import re.CreditCardApplicationFormModuleInput;
import rt1.InterfaceC65964a;

/* compiled from: ApplicationFormFactoryFieldHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Lpt1/a;", "Lrt1/a;", "Lre/pl$a;", "Lmt1/b;", "formModuleInputStateFactory", "<init>", "(Lmt1/b;)V", "", "fields", "Lku1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lmt1/b;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pt1.a */
/* loaded from: classes18.dex */
public final class C60958a implements InterfaceC65964a<CreditCardApplicationFormModule.InputField> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C53160b formModuleInputStateFactory;

    public C60958a(@NotNull C53160b formModuleInputStateFactory) {
        Intrinsics.checkNotNullParameter(formModuleInputStateFactory, "formModuleInputStateFactory");
        this.formModuleInputStateFactory = formModuleInputStateFactory;
    }

    @Override // rt1.InterfaceC65964a
    @NotNull
    /* renamed from: a */
    public List<InterfaceC42177a> mo190392a(@NotNull List<? extends CreditCardApplicationFormModule.InputField> fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = fields.iterator();
        while (it.hasNext()) {
            CreditCardApplicationFormModuleInput creditCardApplicationFormModuleInput = ((CreditCardApplicationFormModule.InputField) it.next()).getCreditCardApplicationFormModuleInput();
            InterfaceC42177a interfaceC42177aM166808c = this.formModuleInputStateFactory.m166808c(creditCardApplicationFormModuleInput.getInput().getCreditCardApplicationFormModuleField());
            FormModuleInputState formModuleInputState = null;
            if (interfaceC42177aM166808c != null) {
                formModuleInputState = new FormModuleInputState(interfaceC42177aM166808c.getId(), interfaceC42177aM166808c, C53513x2.m167685f(creditCardApplicationFormModuleInput.getInfoBox(), null, 2, null), creditCardApplicationFormModuleInput.getLink());
            }
            if (formModuleInputState != null) {
                arrayList.add(formModuleInputState);
            }
        }
        return arrayList;
    }
}
