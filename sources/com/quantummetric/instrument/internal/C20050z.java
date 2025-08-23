package com.quantummetric.instrument.internal;

import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.AbstractApplier;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.compose.runtime.Recomposer;
import com.quantummetric.instrument.internal.C19987d;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53462l;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension
/* renamed from: com.quantummetric.instrument.internal.z */
/* loaded from: classes11.dex */
final class C20050z {

    /* renamed from: a */
    private boolean f68111a;

    /* renamed from: com.quantummetric.instrument.internal.z$a */
    public final class a implements C19987d.a<Object> {
        public a() {
        }

        @Override // com.quantummetric.instrument.internal.C19987d.a
        /* renamed from: a */
        public final void mo56466a() {
        }

        @Override // com.quantummetric.instrument.internal.C19987d.a
        /* renamed from: a */
        public final void mo56467a(Object obj) {
            try {
                if (obj instanceof InterfaceC53462l) {
                    C20050z.m57510a((InterfaceC53462l) obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    private static InterfaceC3048a m57511b(InterfaceC53462l interfaceC53462l) {
        if (interfaceC53462l == null) {
            return null;
        }
        if (Intrinsics.m123810e(interfaceC53462l.getClass().getSimpleName(), "WrappedComposition")) {
            interfaceC53462l = (InterfaceC53462l) C19905aa.m56169b(interfaceC53462l, "original");
        }
        int i14 = CompositionImpl.f17630y;
        return (InterfaceC3048a) C19905aa.m56168b(interfaceC53462l, CompositionImpl.class, "composer");
    }

    /* renamed from: a */
    public final void m57512a(@NotNull View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        InterfaceC53462l interfaceC53462l;
        Field declaredField;
        SparseArray sparseArray = (SparseArray) C19905aa.m56168b(view, View.class, "mKeyedTags");
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i14 = 0; i14 < size; i14++) {
                Object objValueAt = sparseArray.valueAt(i14);
                if (objValueAt instanceof InterfaceC53462l) {
                    interfaceC53462l = (InterfaceC53462l) objValueAt;
                    break;
                }
            }
            interfaceC53462l = null;
        } else {
            interfaceC53462l = null;
        }
        Object objM56169b = C19905aa.m56169b(m57511b(interfaceC53462l), "parentContext");
        if (objM56169b instanceof Recomposer) {
            Recomposer recomposer = (Recomposer) objM56169b;
            try {
                declaredField = recomposer.getClass().getDeclaredField("knownCompositions");
            } catch (Throwable unused) {
                declaredField = recomposer.getClass().getDeclaredField("_knownCompositions");
            }
            declaredField.setAccessible(true);
            ArrayList<?> arrayList = (ArrayList) declaredField.get(recomposer);
            if (arrayList instanceof C19987d) {
                return;
            }
            Object objM56169b2 = C19905aa.m56169b(recomposer, "stateLock");
            if (objM56169b2 == null) {
                m57507a(recomposer, declaredField, arrayList);
                return;
            }
            synchronized (objM56169b2) {
                m57507a(recomposer, declaredField, arrayList);
                Unit unit = Unit.f159932a;
            }
        }
    }

    /* renamed from: a */
    private void m57507a(@NotNull Recomposer recomposer, @NotNull Field field, @NotNull ArrayList<?> arrayList) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C19987d c19987d = new C19987d(new a());
        c19987d.addAll(arrayList);
        field.set(recomposer, c19987d);
        m57509a(arrayList);
    }

    /* renamed from: a */
    private static void m57508a(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        AbstractApplier<?> abstractApplierM56203a;
        Field declaredField = obj.getClass().getDeclaredField("applier");
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        if (obj2 == null || (obj2 instanceof C19914aj) || (abstractApplierM56203a = C19914aj.m56203a((InterfaceC53427e<?>) obj2)) == null) {
            return;
        }
        declaredField.set(obj, abstractApplierM56203a);
    }

    /* renamed from: a */
    private final void m57509a(ArrayList<?> arrayList) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC53462l interfaceC53462l = (InterfaceC53462l) it.next();
            InterfaceC3048a interfaceC3048aM57511b = m57511b(interfaceC53462l);
            if (interfaceC53462l != null && interfaceC3048aM57511b != null) {
                m57508a((Object) interfaceC53462l);
            }
        }
        this.f68111a = true;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m57510a(InterfaceC53462l interfaceC53462l) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        InterfaceC3048a interfaceC3048aM57511b = m57511b(interfaceC53462l);
        if (interfaceC53462l == null || interfaceC3048aM57511b == null) {
            return;
        }
        m57508a((Object) interfaceC53462l);
    }

    /* renamed from: a */
    public final boolean m57513a() {
        return this.f68111a;
    }
}
