package com.expedia.bookings.androidcommon.mojo.adapters.localstate;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateScopeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;

/* compiled from: ILocalStateContext.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a?\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\"\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/LocalStateScopeElement;", "model", "Lkotlin/Function1;", "", "", "onAction", "Lkotlin/Function0;", "content", "MJLocalStateScopeView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/LocalStateScopeElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "currentValue", "Lcom/expediagroup/ui/platform/mojo/protocol/model/LocalStatePropertyMutation;", "mutation", "updatePropertyValue", "(Ljava/lang/String;Lcom/expediagroup/ui/platform/mojo/protocol/model/LocalStatePropertyMutation;)Ljava/lang/String;", "Ln0/u1;", "Lcom/expedia/bookings/androidcommon/mojo/adapters/localstate/ILocalStateContext;", "LocalStateContext", "Ln0/u1;", "getLocalStateContext", "()Ln0/u1;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ILocalStateContextKt {

    @NotNull
    private static final AbstractC53500u1<ILocalStateContext> LocalStateContext = C53482q.m167588d(null, new Function0() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.localstate.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ILocalStateContextKt.LocalStateContext$lambda$1();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ILocalStateContext LocalStateContext$lambda$1() {
        return new ILocalStateContext(C41077t.m123590j(), new Function1() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.localstate.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ILocalStateContextKt.LocalStateContext$lambda$1$lambda$0((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalStateContext$lambda$1$lambda$0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    public static final void MJLocalStateScopeView(@NotNull final LocalStateScopeElement model, Function1<Object, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22;
        final Function1<Object, Unit> function12;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1282978312);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(model) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            function22 = function2;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-422961964);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.localstate.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ILocalStateContextKt.MJLocalStateScopeView$lambda$3$lambda$2(obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            final Function1<Object, Unit> function13 = function1;
            if (i18 != 0) {
                function2 = null;
            }
            function22 = function2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1282978312, i16, -1, "com.expedia.bookings.androidcommon.mojo.adapters.localstate.MJLocalStateScopeView (ILocalStateContext.kt:16)");
            }
            interfaceC3048aMo12172C.mo12271u(-422960184);
            if (function22 == null) {
                List<Element> children = model.getChildren();
                Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
                MJRootViewKt.MJRootView(children, null, function13, interfaceC3048aMo12172C, (i16 << 3) & 896, 2);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.localstate.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ILocalStateContextKt.MJLocalStateScopeView$lambda$4(model, function13, function22, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function12 = function13;
            interfaceC3048aMo12172C.mo12262r();
            List<StateProperty> properties = model.getProperties();
            interfaceC3048aMo12172C.mo12271u(-422956205);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(properties);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                List listM123516c = C41062e.m123516c();
                List<StateProperty> properties2 = model.getProperties();
                if (properties2 != null) {
                    for (StateProperty stateProperty : properties2) {
                        String name = stateProperty.getName();
                        if (name != null && !StringsKt.m130339n0(name) && stateProperty.getValue() != null) {
                            String name2 = stateProperty.getName();
                            Intrinsics.m123812g(name2);
                            String value = stateProperty.getValue();
                            Intrinsics.m123812g(value);
                            listM123516c.add(new Pair(name2, value));
                        }
                    }
                }
                Pair[] pairArr = (Pair[]) C41062e.m123514a(listM123516c).toArray(new Pair[0]);
                objMo12199O2 = C53493s2.m167622i((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC53500u1<ILocalStateContext> abstractC53500u1 = LocalStateContext;
            final ILocalStateContext iLocalStateContext = (ILocalStateContext) interfaceC3048aMo12172C.mo12231e(abstractC53500u1);
            interfaceC3048aMo12172C.mo12271u(-422940342);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(snapshotStateMap) | interfaceC3048aMo12172C.mo12203Q(iLocalStateContext);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.localstate.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ILocalStateContextKt.MJLocalStateScopeView$lambda$13$lambda$12(iLocalStateContext, snapshotStateMap, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C53482q.m167585a(abstractC53500u1.m167645d(new ILocalStateContext(C41077t.m123597q(iLocalStateContext.getProperties(), snapshotStateMap), (Function1) objMo12199O3)), C76975c.m241308e(-694733496, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.localstate.ILocalStateContextKt.MJLocalStateScopeView.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i19) {
                    if ((i19 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-694733496, i19, -1, "com.expedia.bookings.androidcommon.mojo.adapters.localstate.MJLocalStateScopeView.<anonymous> (ILocalStateContext.kt:55)");
                    }
                    function22.invoke(interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.mojo.adapters.localstate.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ILocalStateContextKt.MJLocalStateScopeView$lambda$14(model, function12, function22, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit MJLocalStateScopeView$lambda$13$lambda$12(ILocalStateContext iLocalStateContext, SnapshotStateMap snapshotStateMap, List mutations) {
        String operation;
        Intrinsics.checkNotNullParameter(mutations, "mutations");
        List list = mutations;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!snapshotStateMap.containsKey(((LocalStatePropertyMutation) obj).getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (snapshotStateMap.containsKey(((LocalStatePropertyMutation) obj2).getName())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList<LocalStatePropertyMutation> arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            LocalStatePropertyMutation localStatePropertyMutation = (LocalStatePropertyMutation) obj3;
            String name = localStatePropertyMutation.getName();
            if (name != null && !StringsKt.m130339n0(name) && localStatePropertyMutation.getValue() != null && (operation = localStatePropertyMutation.getOperation()) != null && !StringsKt.m130339n0(operation)) {
                arrayList3.add(obj3);
            }
        }
        for (LocalStatePropertyMutation localStatePropertyMutation2 : arrayList3) {
            try {
                String str = (String) snapshotStateMap.get(localStatePropertyMutation2.getName());
                String name2 = localStatePropertyMutation2.getName();
                Intrinsics.m123812g(name2);
                Intrinsics.m123812g(str);
                snapshotStateMap.put(name2, updatePropertyValue(str, localStatePropertyMutation2));
            } catch (Exception e14) {
                Log.m40557e("LocalStatePropertyMutation", "Failed to update property: " + localStatePropertyMutation2.getName() + ". Error: " + e14.getMessage(), e14);
            }
        }
        iLocalStateContext.getUpdate().invoke(arrayList);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLocalStateScopeView$lambda$14(LocalStateScopeElement localStateScopeElement, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJLocalStateScopeView(localStateScopeElement, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLocalStateScopeView$lambda$3$lambda$2(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJLocalStateScopeView$lambda$4(LocalStateScopeElement localStateScopeElement, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MJLocalStateScopeView(localStateScopeElement, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC53500u1<ILocalStateContext> getLocalStateContext() {
        return LocalStateContext;
    }

    @NotNull
    public static final String updatePropertyValue(@NotNull String currentValue, @NotNull LocalStatePropertyMutation mutation) {
        Intrinsics.checkNotNullParameter(currentValue, "currentValue");
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        if (!Intrinsics.m123810e(mutation.getOperation(), "SET")) {
            return currentValue;
        }
        String value = mutation.getValue();
        Intrinsics.m123812g(value);
        return value;
    }
}
