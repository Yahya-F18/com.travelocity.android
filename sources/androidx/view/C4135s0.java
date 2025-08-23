package androidx.view;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p695w7.C78942c;

/* compiled from: SavedStateHandle.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0002!$B\u001f\b\u0016\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u0018\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00018\u0000H\u0087\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001a\u0010\u0015J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030&0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R(\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010)0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010-\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010,¨\u0006."}, m122960d2 = {"Landroidx/lifecycle/s0;", "", "", "", "initialState", "<init>", "(Ljava/util/Map;)V", "()V", "Lw7/c$c;", "j", "()Lw7/c$c;", Element.JSON_PROPERTY_KEY, "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Z", "T", "initialValue", "Law3/s0;", "h", "(Ljava/lang/String;Ljava/lang/Object;)Law3/s0;", "g", "(Ljava/lang/String;)Ljava/lang/Object;", "value", "", "l", "(Ljava/lang/String;Ljava/lang/Object;)V", "i", "provider", "m", "(Ljava/lang/String;Lw7/c$c;)V", "e", "(Ljava/lang/String;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "regular", "b", "savedStateProviders", "Landroidx/lifecycle/s0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "liveDatas", "Law3/e0;", "d", "flows", "Lw7/c$c;", "savedStateProvider", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.lifecycle.s0 */
/* loaded from: classes.dex */
public final class C4135s0 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final Class<? extends Object>[] f22632g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> regular;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C78942c.c> savedStateProviders;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, b<?>> liveDatas;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC5597e0<Object>> flows;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C78942c.c savedStateProvider;

    /* compiled from: SavedStateHandle.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\f\u0010\rR$\u0010\u0010\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/lifecycle/s0$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "restoredState", "defaultState", "Landroidx/lifecycle/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/s0;", "value", "", "b", "(Ljava/lang/Object;)Z", "", "Ljava/lang/Class;", "ACCEPTABLE_CLASSES", "[Ljava/lang/Class;", "", "KEYS", "Ljava/lang/String;", "VALUES", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.s0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C4135s0 m18779a(Bundle restoredState, Bundle defaultState) {
            if (restoredState == null) {
                if (defaultState == null) {
                    return new C4135s0();
                }
                HashMap map = new HashMap();
                for (String key : defaultState.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, defaultState.get(key));
                }
                return new C4135s0(map);
            }
            ClassLoader classLoader = C4135s0.class.getClassLoader();
            Intrinsics.m123812g(classLoader);
            restoredState.setClassLoader(classLoader);
            ArrayList parcelableArrayList = restoredState.getParcelableArrayList(C20312i.a.f69511n);
            ArrayList parcelableArrayList2 = restoredState.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                Object obj = parcelableArrayList.get(i14);
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i14));
            }
            return new C4135s0(linkedHashMap);
        }

        /* renamed from: b */
        public final boolean m18780b(Object value) {
            if (value == null) {
                return true;
            }
            for (Class cls : C4135s0.f22632g) {
                Intrinsics.m123812g(cls);
                if (cls.isInstance(value)) {
                    return true;
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    /* compiled from: SavedStateHandle.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Landroidx/lifecycle/s0$b;", "T", "Landroidx/lifecycle/j0;", "value", "", "p", "(Ljava/lang/Object;)V", "q", "()V", "", "l", "Ljava/lang/String;", Element.JSON_PROPERTY_KEY, "Landroidx/lifecycle/s0;", "m", "Landroidx/lifecycle/s0;", "handle", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.s0$b */
    public static final class b<T> extends C4103j0<T> {

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public String key;

        /* renamed from: m, reason: from kotlin metadata */
        public C4135s0 handle;

        @Override // androidx.view.C4103j0, androidx.view.AbstractC4088e0
        /* renamed from: p */
        public void mo18675p(T value) {
            C4135s0 c4135s0 = this.handle;
            if (c4135s0 != null) {
                c4135s0.regular.put(this.key, value);
                InterfaceC5597e0 interfaceC5597e0 = (InterfaceC5597e0) c4135s0.flows.get(this.key);
                if (interfaceC5597e0 != null) {
                    interfaceC5597e0.setValue(value);
                }
            }
            super.mo18675p(value);
        }

        /* renamed from: q */
        public final void m18781q() {
            this.handle = null;
        }
    }

    public C4135s0(@NotNull Map<String, ? extends Object> initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.regular = linkedHashMap;
        this.savedStateProviders = new LinkedHashMap();
        this.liveDatas = new LinkedHashMap();
        this.flows = new LinkedHashMap();
        this.savedStateProvider = new C78942c.c() { // from class: androidx.lifecycle.r0
            @Override // p695w7.C78942c.c
            public final Bundle saveState() {
                return C4135s0.m18770k(this.f22625a);
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* renamed from: k */
    public static final Bundle m18770k(C4135s0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (Map.Entry entry : C41077t.m123604x(this$0.savedStateProviders).entrySet()) {
            this$0.m18777l((String) entry.getKey(), ((C78942c.c) entry.getValue()).saveState());
        }
        Set<String> setKeySet = this$0.regular.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(this$0.regular.get(str));
        }
        return C33545c.m99648b(TuplesKt.m122991a(C20312i.a.f69511n, arrayList), TuplesKt.m122991a("values", arrayList2));
    }

    /* renamed from: e */
    public final void m18771e(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.savedStateProviders.remove(key);
    }

    /* renamed from: f */
    public final boolean m18772f(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.regular.containsKey(key);
    }

    /* renamed from: g */
    public final <T> T m18773g(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return (T) this.regular.get(key);
        } catch (ClassCastException unused) {
            this.m18775i(key);
            return null;
        }
    }

    @NotNull
    /* renamed from: h */
    public final <T> InterfaceC5625s0<T> m18774h(@NotNull String key, T initialValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, InterfaceC5597e0<Object>> map = this.flows;
        InterfaceC5597e0<Object> interfaceC5597e0M25784a = map.get(key);
        if (interfaceC5597e0M25784a == null) {
            if (!this.regular.containsKey(key)) {
                this.regular.put(key, initialValue);
            }
            interfaceC5597e0M25784a = C5629u0.m25784a(this.regular.get(key));
            this.flows.put(key, interfaceC5597e0M25784a);
            map.put(key, interfaceC5597e0M25784a);
        }
        InterfaceC5625s0<T> interfaceC5625s0M25678b = C5608k.m25678b(interfaceC5597e0M25784a);
        Intrinsics.m123813h(interfaceC5625s0M25678b, "null cannot be cast to non-null type kotlinx.coroutines.flow.StateFlow<T of androidx.lifecycle.SavedStateHandle.getStateFlow>");
        return interfaceC5625s0M25678b;
    }

    /* renamed from: i */
    public final <T> T m18775i(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t14 = (T) this.regular.remove(key);
        b<?> bVarRemove = this.liveDatas.remove(key);
        if (bVarRemove != null) {
            bVarRemove.m18781q();
        }
        this.flows.remove(key);
        return t14;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final C78942c.c getSavedStateProvider() {
        return this.savedStateProvider;
    }

    /* renamed from: l */
    public final <T> void m18777l(@NotNull String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!INSTANCE.m18780b(value)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Can't put value with type ");
            Intrinsics.m123812g(value);
            sb4.append(value.getClass());
            sb4.append(" into saved state");
            throw new IllegalArgumentException(sb4.toString());
        }
        b<?> bVar = this.liveDatas.get(key);
        b<?> bVar2 = bVar instanceof C4103j0 ? bVar : null;
        if (bVar2 != null) {
            bVar2.mo18675p(value);
        } else {
            this.regular.put(key, value);
        }
        InterfaceC5597e0<Object> interfaceC5597e0 = this.flows.get(key);
        if (interfaceC5597e0 == null) {
            return;
        }
        interfaceC5597e0.setValue(value);
    }

    /* renamed from: m */
    public final void m18778m(@NotNull String key, @NotNull C78942c.c provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.savedStateProviders.put(key, provider);
    }

    public C4135s0() {
        this.regular = new LinkedHashMap();
        this.savedStateProviders = new LinkedHashMap();
        this.liveDatas = new LinkedHashMap();
        this.flows = new LinkedHashMap();
        this.savedStateProvider = new C78942c.c() { // from class: androidx.lifecycle.r0
            @Override // p695w7.C78942c.c
            public final Bundle saveState() {
                return C4135s0.m18770k(this.f22625a);
            }
        };
    }
}
