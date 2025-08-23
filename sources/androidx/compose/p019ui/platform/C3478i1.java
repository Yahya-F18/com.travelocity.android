package androidx.compose.p019ui.platform;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.p019ui.C3067R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p695w7.C78942c;
import p695w7.InterfaceC78944e;
import p723x0.C81232j;
import p723x0.InterfaceC81230h;
import p760y0.InterfaceC84466u;

/* compiled from: DisposableSaveableStateRegistry.android.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0013\u0018\u00010\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u0011*\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroid/view/View;", "view", "Lw7/e;", "owner", "Landroidx/compose/ui/platform/g1;", "b", "(Landroid/view/View;Lw7/e;)Landroidx/compose/ui/platform/g1;", "", "id", "savedStateRegistryOwner", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lw7/e;)Landroidx/compose/ui/platform/g1;", "", "value", "", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Z", "Landroid/os/Bundle;", "", "", "h", "(Landroid/os/Bundle;)Ljava/util/Map;", "g", "(Ljava/util/Map;)Landroid/os/Bundle;", "", "Ljava/lang/Class;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Ljava/lang/Class;", "AcceptableClasses", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.i1 */
/* loaded from: classes.dex */
public final class C3478i1 {

    /* renamed from: a */
    @NotNull
    public static final Class<? extends Object>[] f19555a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* compiled from: DisposableSaveableStateRegistry.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.i1$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f19556d;

        /* renamed from: e */
        public final /* synthetic */ C78942c f19557e;

        /* renamed from: f */
        public final /* synthetic */ String f19558f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, C78942c c78942c, String str) {
            super(0);
            this.f19556d = z14;
            this.f19557e = c78942c;
            this.f19558f = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f19556d) {
                this.f19557e.m247839j(this.f19558f);
            }
        }
    }

    /* compiled from: DisposableSaveableStateRegistry.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.i1$b */
    public static final class b extends Lambda implements Function1<Object, Boolean> {

        /* renamed from: d */
        public static final b f19559d = new b();

        public b() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull Object obj) {
            return Boolean.valueOf(C3478i1.m15068f(obj));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final C3468g1 m15064b(@NotNull View view, @NotNull InterfaceC78944e interfaceC78944e) {
        Object parent = view.getParent();
        Intrinsics.m123813h(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        Object tag = view2.getTag(C3067R.id.compose_view_saveable_id_tag);
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view2.getId());
        }
        return m15065c(strValueOf, interfaceC78944e);
    }

    @NotNull
    /* renamed from: c */
    public static final C3468g1 m15065c(@NotNull String str, @NotNull InterfaceC78944e interfaceC78944e) {
        boolean z14;
        String str2 = InterfaceC81230h.class.getSimpleName() + ':' + str;
        C78942c savedStateRegistry = interfaceC78944e.getSavedStateRegistry();
        Bundle bundleM247832b = savedStateRegistry.m247832b(str2);
        final InterfaceC81230h interfaceC81230hM256824a = C81232j.m256824a(bundleM247832b != null ? m15070h(bundleM247832b) : null, b.f19559d);
        try {
            savedStateRegistry.m247837h(str2, new C78942c.c() { // from class: androidx.compose.ui.platform.h1
                @Override // p695w7.C78942c.c
                public final Bundle saveState() {
                    return C3478i1.m15066d(interfaceC81230hM256824a);
                }
            });
            z14 = true;
        } catch (IllegalArgumentException unused) {
            z14 = false;
        }
        return new C3468g1(interfaceC81230hM256824a, new a(z14, savedStateRegistry, str2));
    }

    /* renamed from: d */
    public static final Bundle m15066d(InterfaceC81230h interfaceC81230h) {
        return m15069g(interfaceC81230h.mo8096c());
    }

    /* renamed from: f */
    public static final boolean m15068f(Object obj) {
        if (obj instanceof InterfaceC84466u) {
            InterfaceC84466u interfaceC84466u = (InterfaceC84466u) obj;
            if (interfaceC84466u.getPolicy() != C53493s2.m167625l() && interfaceC84466u.getPolicy() != C53493s2.m167633t() && interfaceC84466u.getPolicy() != C53493s2.m167630q()) {
                return false;
            }
            T value = interfaceC84466u.getValue();
            if (value == 0) {
                return true;
            }
            return m15068f(value);
        }
        if ((obj instanceof Function) && (obj instanceof Serializable)) {
            return false;
        }
        for (Class<? extends Object> cls : f19555a) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static final Bundle m15069g(Map<String, ? extends List<? extends Object>> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, ? extends List<? extends Object>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<? extends Object> value = entry.getValue();
            bundle.putParcelableArrayList(key, value instanceof ArrayList ? (ArrayList) value : new ArrayList<>(value));
        }
        return bundle;
    }

    /* renamed from: h */
    public static final Map<String, List<Object>> m15070h(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
            Intrinsics.m123813h(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
            linkedHashMap.put(str, parcelableArrayList);
        }
        return linkedHashMap;
    }
}
