package p373k7;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.C4610R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC33737j0;
import kotlin.C33725d0;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;

/* compiled from: FragmentNavigator.kt */
@AbstractC33737j0.b("fragment")
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000345*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001d\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020'2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, m122960d2 = {"Lk7/e;", "Li7/j0;", "Lk7/e$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "Li7/n;", "entry", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "", "n", "(Li7/n;Li7/d0;Li7/j0$a;)V", "popUpTo", "", "savedState", "j", "(Li7/n;Z)V", "l", "()Lk7/e$b;", "", "entries", "e", "(Ljava/util/List;Li7/d0;Li7/j0$a;)V", "backStackEntry", "g", "(Li7/n;)V", "Landroid/os/Bundle;", "i", "()Landroid/os/Bundle;", "h", "(Landroid/os/Bundle;)V", "Landroidx/fragment/app/m0;", "m", "(Li7/n;Li7/d0;)Landroidx/fragment/app/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/Context;", "d", "Landroidx/fragment/app/FragmentManager;", "I", "", "", PhoneLaunchActivity.TAG, "Ljava/util/Set;", "savedIds", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "navigation-fragment_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: k7.e */
/* loaded from: classes12.dex */
public class C38793e extends AbstractC33737j0<b> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final FragmentManager fragmentManager;

    /* renamed from: e, reason: from kotlin metadata */
    public final int containerId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Set<String> savedIds;

    /* compiled from: FragmentNavigator.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, m122960d2 = {"Lk7/e$b;", "Li7/u;", "Li7/j0;", "fragmentNavigator", "<init>", "(Li7/j0;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "C", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "L", "(Ljava/lang/String;)Lk7/e$b;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/String;", "_className", "K", "navigation-fragment_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: k7.e$b */
    public static class b extends C33752u {

        /* renamed from: o, reason: from kotlin metadata */
        public String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AbstractC33737j0<? extends b> fragmentNavigator) {
            super(fragmentNavigator);
            Intrinsics.checkNotNullParameter(fragmentNavigator, "fragmentNavigator");
        }

        @Override // kotlin.C33752u
        /* renamed from: C */
        public void mo100029C(@NotNull Context context, @NotNull AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.mo100029C(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, C4610R.styleable.FragmentNavigator);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…leable.FragmentNavigator)");
            String string = typedArrayObtainAttributes.getString(C4610R.styleable.FragmentNavigator_android_name);
            if (string != null) {
                m115980L(string);
            }
            Unit unit = Unit.f159932a;
            typedArrayObtainAttributes.recycle();
        }

        @NotNull
        /* renamed from: K */
        public final String m115979K() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        @NotNull
        /* renamed from: L */
        public final b m115980L(@NotNull String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this._className = className;
            return this;
        }

        @Override // kotlin.C33752u
        public boolean equals(Object other) {
            return other != null && (other instanceof b) && super.equals(other) && Intrinsics.m123810e(this._className, ((b) other)._className);
        }

        @Override // kotlin.C33752u
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.C33752u
        @NotNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(super.toString());
            sb4.append(" class=");
            String str = this._className;
            if (str == null) {
                sb4.append("null");
            } else {
                sb4.append(str);
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }
    }

    /* compiled from: FragmentNavigator.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001R0\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n¨\u0006\f"}, m122960d2 = {"Lk7/e$c;", "Li7/j0$a;", "Ljava/util/LinkedHashMap;", "Landroid/view/View;", "", "Lkotlin/collections/LinkedHashMap;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/LinkedHashMap;", "_sharedElements", "", "()Ljava/util/Map;", "sharedElements", "navigation-fragment_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: k7.e$c */
    public static final class c implements AbstractC33737j0.a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LinkedHashMap<View, String> _sharedElements;

        @NotNull
        /* renamed from: a */
        public final Map<View, String> m115981a() {
            return C41077t.m123604x(this._sharedElements);
        }
    }

    public C38793e(@NotNull Context context, @NotNull FragmentManager fragmentManager, int i14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.containerId = i14;
        this.savedIds = new LinkedHashSet();
    }

    /* renamed from: n */
    private final void m115976n(C33744n entry, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        boolean zIsEmpty = m100162b().m100192b().getValue().isEmpty();
        if (navOptions != null && !zIsEmpty && navOptions.getRestoreState() && this.savedIds.remove(entry.getId())) {
            this.fragmentManager.m18197v1(entry.getId());
            m100162b().mo100199i(entry);
            return;
        }
        AbstractC4020m0 abstractC4020m0M115978m = m115978m(entry, navOptions);
        if (!zIsEmpty) {
            abstractC4020m0M115978m.m18385h(entry.getId());
        }
        if (navigatorExtras instanceof c) {
            for (Map.Entry<View, String> entry2 : ((c) navigatorExtras).m115981a().entrySet()) {
                abstractC4020m0M115978m.m18384g(entry2.getKey(), entry2.getValue());
            }
        }
        abstractC4020m0M115978m.mo18250i();
        m100162b().mo100199i(entry);
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: e */
    public void mo100164e(@NotNull List<C33744n> entries, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.m18143Y0()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator<C33744n> it = entries.iterator();
        while (it.hasNext()) {
            m115976n(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: g */
    public void mo100166g(@NotNull C33744n backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.m18143Y0()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        AbstractC4020m0 abstractC4020m0M115978m = m115978m(backStackEntry, null);
        if (m100162b().m100192b().getValue().size() > 1) {
            this.fragmentManager.m18162i1(backStackEntry.getId(), 1);
            abstractC4020m0M115978m.m18385h(backStackEntry.getId());
        }
        abstractC4020m0M115978m.mo18250i();
        m100162b().m100196f(backStackEntry);
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: h */
    public void mo100167h(@NotNull Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            C41068k.m123544E(this.savedIds, stringArrayList);
        }
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: i */
    public Bundle mo100168i() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return C33545c.m99648b(TuplesKt.m122991a("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds)));
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: j */
    public void mo100169j(@NotNull C33744n popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.m18143Y0()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        if (savedState) {
            List<C33744n> value = m100162b().m100192b().getValue();
            C33744n c33744n = (C33744n) CollectionsKt.m123361v0(value);
            for (C33744n c33744n2 : CollectionsKt.m123322Y0(value.subList(value.indexOf(popUpTo), value.size()))) {
                if (Intrinsics.m123810e(c33744n2, c33744n)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + c33744n2);
                } else {
                    this.fragmentManager.m18082A1(c33744n2.getId());
                    this.savedIds.add(c33744n2.getId());
                }
            }
        } else {
            this.fragmentManager.m18162i1(popUpTo.getId(), 1);
        }
        m100162b().mo100197g(popUpTo, savedState);
    }

    @Override // kotlin.AbstractC33737j0
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public b mo100024a() {
        return new b(this);
    }

    /* renamed from: m */
    public final AbstractC4020m0 m115978m(C33744n entry, C33725d0 navOptions) {
        b bVar = (b) entry.getDestination();
        Bundle arguments = entry.getArguments();
        String strM115979K = bVar.m115979K();
        if (strM115979K.charAt(0) == '.') {
            strM115979K = this.context.getPackageName() + strM115979K;
        }
        Fragment fragmentInstantiate = this.fragmentManager.m18084B0().instantiate(this.context.getClassLoader(), strM115979K);
        Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "fragmentManager.fragment…t.classLoader, className)");
        fragmentInstantiate.setArguments(arguments);
        AbstractC4020m0 abstractC4020m0M18184r = this.fragmentManager.m18184r();
        Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "fragmentManager.beginTransaction()");
        int enterAnim = navOptions != null ? navOptions.getEnterAnim() : -1;
        int exitAnim = navOptions != null ? navOptions.getExitAnim() : -1;
        int popEnterAnim = navOptions != null ? navOptions.getPopEnterAnim() : -1;
        int popExitAnim = navOptions != null ? navOptions.getPopExitAnim() : -1;
        if (enterAnim != -1 || exitAnim != -1 || popEnterAnim != -1 || popExitAnim != -1) {
            if (enterAnim == -1) {
                enterAnim = 0;
            }
            if (exitAnim == -1) {
                exitAnim = 0;
            }
            if (popEnterAnim == -1) {
                popEnterAnim = 0;
            }
            abstractC4020m0M18184r.m18391v(enterAnim, exitAnim, popEnterAnim, popExitAnim != -1 ? popExitAnim : 0);
        }
        abstractC4020m0M18184r.m18387r(this.containerId, fragmentInstantiate);
        abstractC4020m0M18184r.mo18259x(fragmentInstantiate);
        abstractC4020m0M18184r.m18392y(true);
        return abstractC4020m0M18184r;
    }
}
