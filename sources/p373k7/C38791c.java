package p373k7;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.InterfaceC4012i0;
import androidx.navigation.fragment.C4610R;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.AbstractC33737j0;
import kotlin.AbstractC33741l0;
import kotlin.C33725d0;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.InterfaceC33726e;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogFragmentNavigator.kt */
@AbstractC33737j0.b("dialog")
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0018\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*¨\u0006/"}, m122960d2 = {"Lk7/c;", "Li7/j0;", "Lk7/c$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "Li7/n;", "popUpTo", "", "savedState", "", "j", "(Li7/n;Z)V", "n", "()Lk7/c$b;", "", "entries", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "e", "(Ljava/util/List;Li7/d0;Li7/j0$a;)V", "Li7/l0;", "state", PhoneLaunchActivity.TAG, "(Li7/l0;)V", "entry", "o", "(Li7/n;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/Context;", "d", "Landroidx/fragment/app/FragmentManager;", "", "", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/u;", "observer", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "navigation-fragment_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: k7.c */
/* loaded from: classes12.dex */
public final class C38791c extends AbstractC33737j0<b> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final FragmentManager fragmentManager;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Set<String> restoredTagsAwaitingAttach;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4139u observer;

    /* compiled from: DialogFragmentNavigator.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lk7/c$b;", "Li7/u;", "Li7/e;", "Li7/j0;", "fragmentNavigator", "<init>", "(Li7/j0;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "C", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "L", "(Ljava/lang/String;)Lk7/c$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/String;", "_className", "K", "()Ljava/lang/String;", "navigation-fragment_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: k7.c$b */
    public static class b extends C33752u implements InterfaceC33726e {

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
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, C4610R.styleable.DialogFragmentNavigator);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…ntNavigator\n            )");
            String string = typedArrayObtainAttributes.getString(C4610R.styleable.DialogFragmentNavigator_android_name);
            if (string != null) {
                m115974L(string);
            }
            typedArrayObtainAttributes.recycle();
        }

        @NotNull
        /* renamed from: K */
        public final String m115973K() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        @NotNull
        /* renamed from: L */
        public final b m115974L(@NotNull String className) {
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
    }

    public C38791c(@NotNull Context context, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.restoredTagsAwaitingAttach = new LinkedHashSet();
        this.observer = new InterfaceC4139u() { // from class: k7.a
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C38791c.m115969p(this.f150064d, interfaceC4149x, aVar);
            }
        };
    }

    /* renamed from: p */
    public static final void m115969p(C38791c this$0, InterfaceC4149x source, AbstractC4126q.a event) {
        C33744n c33744nPrevious;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_CREATE) {
            DialogInterfaceOnCancelListenerC4017l dialogInterfaceOnCancelListenerC4017l = (DialogInterfaceOnCancelListenerC4017l) source;
            List<C33744n> value = this$0.m100162b().m100192b().getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m123810e(((C33744n) it.next()).getId(), dialogInterfaceOnCancelListenerC4017l.getTag())) {
                        return;
                    }
                }
            }
            dialogInterfaceOnCancelListenerC4017l.dismiss();
            return;
        }
        if (event == AbstractC4126q.a.ON_STOP) {
            DialogInterfaceOnCancelListenerC4017l dialogInterfaceOnCancelListenerC4017l2 = (DialogInterfaceOnCancelListenerC4017l) source;
            if (dialogInterfaceOnCancelListenerC4017l2.requireDialog().isShowing()) {
                return;
            }
            List<C33744n> value2 = this$0.m100162b().m100192b().getValue();
            ListIterator<C33744n> listIterator = value2.listIterator(value2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    c33744nPrevious = null;
                    break;
                } else {
                    c33744nPrevious = listIterator.previous();
                    if (Intrinsics.m123810e(c33744nPrevious.getId(), dialogInterfaceOnCancelListenerC4017l2.getTag())) {
                        break;
                    }
                }
            }
            if (c33744nPrevious == null) {
                throw new IllegalStateException(("Dialog " + dialogInterfaceOnCancelListenerC4017l2 + " has already been popped off of the Navigation back stack").toString());
            }
            C33744n c33744n = c33744nPrevious;
            if (!Intrinsics.m123810e(CollectionsKt.m123306I0(value2), c33744n)) {
                Log.i("DialogFragmentNavigator", "Dialog " + dialogInterfaceOnCancelListenerC4017l2 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
            }
            this$0.mo100169j(c33744n, false);
        }
    }

    /* renamed from: q */
    public static final void m115970q(C38791c this$0, FragmentManager fragmentManager, Fragment childFragment) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fragmentManager, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(childFragment, "childFragment");
        Set<String> set = this$0.restoredTagsAwaitingAttach;
        if (TypeIntrinsics.m123872a(set).remove(childFragment.getTag())) {
            childFragment.getLifecycle().mo18743a(this$0.observer);
        }
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: e */
    public void mo100164e(@NotNull List<C33744n> entries, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.m18143Y0()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator<C33744n> it = entries.iterator();
        while (it.hasNext()) {
            m115972o(it.next());
        }
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: f */
    public void mo100165f(@NotNull AbstractC33741l0 state) {
        AbstractC4126q lifecycle;
        Intrinsics.checkNotNullParameter(state, "state");
        super.mo100165f(state);
        for (C33744n c33744n : state.m100192b().getValue()) {
            DialogInterfaceOnCancelListenerC4017l dialogInterfaceOnCancelListenerC4017l = (DialogInterfaceOnCancelListenerC4017l) this.fragmentManager.m18177o0(c33744n.getId());
            if (dialogInterfaceOnCancelListenerC4017l == null || (lifecycle = dialogInterfaceOnCancelListenerC4017l.getLifecycle()) == null) {
                this.restoredTagsAwaitingAttach.add(c33744n.getId());
            } else {
                lifecycle.mo18743a(this.observer);
            }
        }
        this.fragmentManager.m18171m(new InterfaceC4012i0() { // from class: k7.b
            @Override // androidx.fragment.app.InterfaceC4012i0
            /* renamed from: a */
            public final void mo18053a(FragmentManager fragmentManager, Fragment fragment) {
                C38791c.m115970q(this.f150065d, fragmentManager, fragment);
            }
        });
    }

    @Override // kotlin.AbstractC33737j0
    /* renamed from: j */
    public void mo100169j(@NotNull C33744n popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.m18143Y0()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List<C33744n> value = m100162b().m100192b().getValue();
        Iterator it = CollectionsKt.m123322Y0(value.subList(value.indexOf(popUpTo), value.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentM18177o0 = this.fragmentManager.m18177o0(((C33744n) it.next()).getId());
            if (fragmentM18177o0 != null) {
                fragmentM18177o0.getLifecycle().mo18746d(this.observer);
                ((DialogInterfaceOnCancelListenerC4017l) fragmentM18177o0).dismiss();
            }
        }
        m100162b().mo100197g(popUpTo, savedState);
    }

    @Override // kotlin.AbstractC33737j0
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public b mo100024a() {
        return new b(this);
    }

    /* renamed from: o */
    public final void m115972o(C33744n entry) {
        b bVar = (b) entry.getDestination();
        String strM115973K = bVar.m115973K();
        if (strM115973K.charAt(0) == '.') {
            strM115973K = this.context.getPackageName() + strM115973K;
        }
        Fragment fragmentInstantiate = this.fragmentManager.m18084B0().instantiate(this.context.getClassLoader(), strM115973K);
        Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "fragmentManager.fragment…ader, className\n        )");
        if (!DialogInterfaceOnCancelListenerC4017l.class.isAssignableFrom(fragmentInstantiate.getClass())) {
            throw new IllegalArgumentException(("Dialog destination " + bVar.m115973K() + " is not an instance of DialogFragment").toString());
        }
        DialogInterfaceOnCancelListenerC4017l dialogInterfaceOnCancelListenerC4017l = (DialogInterfaceOnCancelListenerC4017l) fragmentInstantiate;
        dialogInterfaceOnCancelListenerC4017l.setArguments(entry.getArguments());
        dialogInterfaceOnCancelListenerC4017l.getLifecycle().mo18743a(this.observer);
        dialogInterfaceOnCancelListenerC4017l.show(this.fragmentManager, entry.getId());
        m100162b().mo100199i(entry);
    }
}
