package st1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iu1.ModuleState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ju1.FormModuleInputState;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import ku1.InterfaceC42177a;
import ku1.InterfaceC42180d;
import lt1.C45278k;
import md0.GraphQLPairInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApplicationFormCheckPrequalificationMapper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0002¢\u0006\u0004\b\f\u0010\tJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lst1/a;", "Lst1/b;", "<init>", "()V", "", "Liu1/b;", "modules", "Lmd0/df1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lku1/a;", "fieldStates", "b", "fieldState", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lku1/a;)Ljava/util/Map;", "d", "(Lku1/a;)Ljava/lang/String;", "results", "e", "(Ljava/util/Map;)Ljava/util/List;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: st1.a */
/* loaded from: classes18.dex */
public final class C69667a implements InterfaceC69668b {
    @Override // st1.InterfaceC69668b
    @NotNull
    /* renamed from: a */
    public List<GraphQLPairInput> mo217541a(@NotNull List<ModuleState> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = modules.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, m217542b(((ModuleState) it.next()).m106260f()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public final List<GraphQLPairInput> m217542b(List<? extends InterfaceC42177a> fieldStates) {
        ArrayList arrayList = new ArrayList();
        List<? extends InterfaceC42177a> list = fieldStates;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boolean.valueOf(arrayList.addAll(m217545e(m217543c((InterfaceC42177a) it.next())))));
        }
        return arrayList;
    }

    /* renamed from: c */
    public final Map<String, String> m217543c(InterfaceC42177a fieldState) {
        String strM217544d = m217544d(fieldState);
        return (strM217544d.length() <= 0 || fieldState.getId().length() <= 0) ? C41077t.m123590j() : C41076s.m123584f(TuplesKt.m122991a(fieldState.getId(), strM217544d));
    }

    /* renamed from: d */
    public final String m217544d(InterfaceC42177a fieldState) {
        if (!(fieldState instanceof FormModuleInputState)) {
            return fieldState instanceof InterfaceC42180d ? ((InterfaceC42180d) fieldState).getValue() : C45278k.m142997a(StringCompanionObject.f160334a);
        }
        InterfaceC42177a inputField = ((FormModuleInputState) fieldState).getInputField();
        InterfaceC42180d interfaceC42180d = inputField instanceof InterfaceC42180d ? (InterfaceC42180d) inputField : null;
        String value = interfaceC42180d != null ? interfaceC42180d.getValue() : null;
        return value == null ? "" : value;
    }

    /* renamed from: e */
    public final List<GraphQLPairInput> m217545e(Map<String, String> results) {
        ArrayList arrayList = new ArrayList(results.size());
        for (Map.Entry<String, String> entry : results.entrySet()) {
            arrayList.add(new GraphQLPairInput(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }
}
