package pt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iu1.ModuleState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ju1.FormModuleInputState;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kt1.C41793d;
import ku1.InterfaceC42177a;
import ku1.InterfaceC42181e;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormValidationHandler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lpt1/l;", "Lpt1/f;", "<init>", "()V", "", "Liu1/b;", "modules", "", "b", "(Ljava/util/List;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/Integer;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pt1.l */
/* loaded from: classes18.dex */
public final class C60969l implements InterfaceC60963f {
    @Override // pt1.InterfaceC60963f
    /* renamed from: a */
    public Integer mo190413a(@NotNull List<ModuleState> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        ArrayList arrayList = new ArrayList();
        for (Object obj : modules) {
            if (((ModuleState) obj).m106266l()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, ((ModuleState) it.next()).m106260f());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            InterfaceC42177a interfaceC42177a = (InterfaceC42177a) it4.next();
            FormModuleInputState formModuleInputState = interfaceC42177a instanceof FormModuleInputState ? (FormModuleInputState) interfaceC42177a : null;
            InterfaceC42177a inputField = formModuleInputState != null ? formModuleInputState.getInputField() : null;
            if (inputField != null) {
                arrayList3.add(inputField);
            }
        }
        Iterator<InterfaceC42181e> it5 = C41793d.m131619d(arrayList3).iterator();
        int i14 = 0;
        while (true) {
            if (!it5.hasNext()) {
                i14 = -1;
                break;
            }
            if (!it5.next().mo132874h()) {
                break;
            }
            i14++;
        }
        Integer numValueOf = Integer.valueOf(i14);
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    @Override // pt1.InterfaceC60963f
    /* renamed from: b */
    public boolean mo190414b(@NotNull List<ModuleState> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        ArrayList arrayList = new ArrayList();
        for (Object obj : modules) {
            if (((ModuleState) obj).m106266l()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<InterfaceC42177a> listM106260f = ((ModuleState) it.next()).m106260f();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listM106260f) {
                if (obj2 instanceof FormModuleInputState) {
                    arrayList3.add(obj2);
                }
            }
            C41068k.m123544E(arrayList2, arrayList3);
        }
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((FormModuleInputState) it4.next()).getInputField());
        }
        List<InterfaceC42181e> listM131619d = C41793d.m131619d(arrayList4);
        ArrayList arrayList5 = new ArrayList(C41064g.m123540y(listM131619d, 10));
        Iterator<T> it5 = listM131619d.iterator();
        while (it5.hasNext()) {
            arrayList5.add(Boolean.valueOf(((InterfaceC42181e) it5.next()).validate()));
        }
        if (arrayList5.isEmpty()) {
            return true;
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            if (!((Boolean) it6.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
