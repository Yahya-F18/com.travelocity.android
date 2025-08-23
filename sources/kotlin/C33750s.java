package kotlin;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.C3755y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC33737j0;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavDeepLinkBuilder.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u001f&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\f\u001a\u00020\u00002\u0010\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u00002\b\b\u0001\u0010\u001a\u001a\u00020\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\u00002\b\b\u0001\u0010\u001a\u001a\u00020\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0001\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00109¨\u0006;"}, m122960d2 = {"Li7/s;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Li7/p;", "navController", "(Li7/p;)V", "Ljava/lang/Class;", "Landroid/app/Activity;", "activityClass", "h", "(Ljava/lang/Class;)Li7/s;", "Landroid/content/ComponentName;", "componentName", "g", "(Landroid/content/ComponentName;)Li7/s;", "", "navGraphId", "l", "(I)Li7/s;", "Li7/x;", "navGraph", "m", "(Li7/x;)Li7/s;", "destId", "Landroid/os/Bundle;", "args", "j", "(ILandroid/os/Bundle;)Li7/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "(Landroid/os/Bundle;)Li7/s;", "Landroidx/core/app/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/core/app/y;", "Landroid/app/PendingIntent;", "b", "()Landroid/app/PendingIntent;", "Li7/u;", "e", "(I)Li7/u;", "", "n", "()V", "d", "Landroid/content/Context;", "Landroid/content/Intent;", "Landroid/content/Intent;", CancelUrlParams.intent, "Li7/x;", "graph", "", "Li7/s$a;", "Ljava/util/List;", "destinations", "Landroid/os/Bundle;", "globalArgs", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.s */
/* loaded from: classes12.dex */
public final class C33750s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Intent intent;

    /* renamed from: c, reason: from kotlin metadata */
    public C33755x graph;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<a> destinations;

    /* renamed from: e, reason: from kotlin metadata */
    public Bundle globalArgs;

    /* compiled from: NavDeepLinkBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Li7/s$a;", "", "", "destinationId", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "<init>", "(ILandroid/os/Bundle;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.s$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int destinationId;

        /* renamed from: b, reason: from kotlin metadata */
        public final Bundle arguments;

        public a(int i14, Bundle bundle) {
            this.destinationId = i14;
            this.arguments = bundle;
        }

        /* renamed from: a, reason: from getter */
        public final Bundle getArguments() {
            return this.arguments;
        }

        /* renamed from: b, reason: from getter */
        public final int getDestinationId() {
            return this.destinationId;
        }
    }

    /* compiled from: NavDeepLinkBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0006*\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Li7/s$b;", "Li7/k0;", "<init>", "()V", "Li7/j0;", "Li7/u;", "T", "", "name", "e", "(Ljava/lang/String;)Li7/j0;", "d", "Li7/j0;", "mDestNavigator", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.s$b */
    public static final class b extends C33739k0 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final AbstractC33737j0<C33752u> mDestNavigator = new a();

        /* compiled from: NavDeepLinkBuilder.kt */
        @Metadata(m122959d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J7\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"i7/s$b$a", "Li7/j0;", "Li7/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/u;", "destination", "Landroid/os/Bundle;", "args", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "d", "(Li7/u;Landroid/os/Bundle;Li7/d0;Li7/j0$a;)Li7/u;", "", "k", "()Z", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: i7.s$b$a */
        public static final class a extends AbstractC33737j0<C33752u> {
            @Override // kotlin.AbstractC33737j0
            @NotNull
            /* renamed from: a */
            public C33752u mo100024a() {
                return new C33752u("permissive");
            }

            @Override // kotlin.AbstractC33737j0
            /* renamed from: d */
            public C33752u mo100025d(@NotNull C33752u destination, Bundle args, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
                Intrinsics.checkNotNullParameter(destination, "destination");
                throw new IllegalStateException("navigate is not supported");
            }

            @Override // kotlin.AbstractC33737j0
            /* renamed from: k */
            public boolean mo100026k() {
                throw new IllegalStateException("popBackStack is not supported");
            }
        }

        public b() {
            m100175b(new C33757z(this));
        }

        @Override // kotlin.C33739k0
        @NotNull
        /* renamed from: e */
        public <T extends AbstractC33737j0<? extends C33752u>> T mo100178e(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            try {
                return (T) super.mo100178e(name);
            } catch (IllegalStateException unused) {
                return this.mDestNavigator;
            }
        }
    }

    public C33750s(@NotNull Context context) {
        Intent launchIntentForPackage;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        if (context instanceof Activity) {
            launchIntentForPackage = new Intent(context, context.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.intent = launchIntentForPackage;
        this.destinations = new ArrayList();
    }

    /* renamed from: k */
    public static /* synthetic */ C33750s m100357k(C33750s c33750s, int i14, Bundle bundle, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            bundle = null;
        }
        return c33750s.m100367j(i14, bundle);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public final C33750s m100358a(int destId, Bundle args) {
        this.destinations.add(new a(destId, args));
        if (this.graph != null) {
            m100370n();
        }
        return this;
    }

    @NotNull
    /* renamed from: b */
    public final PendingIntent m100359b() {
        int destinationId;
        Bundle bundle = this.globalArgs;
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            destinationId = 0;
            while (it.hasNext()) {
                Object obj = bundle.get(it.next());
                destinationId = (destinationId * 31) + (obj != null ? obj.hashCode() : 0);
            }
        } else {
            destinationId = 0;
        }
        for (a aVar : this.destinations) {
            destinationId = (destinationId * 31) + aVar.getDestinationId();
            Bundle arguments = aVar.getArguments();
            if (arguments != null) {
                Iterator<String> it4 = arguments.keySet().iterator();
                while (it4.hasNext()) {
                    Object obj2 = arguments.get(it4.next());
                    destinationId = (destinationId * 31) + (obj2 != null ? obj2.hashCode() : 0);
                }
            }
        }
        PendingIntent pendingIntentM16491o = m100360c().m16491o(destinationId, 201326592);
        Intrinsics.m123812g(pendingIntentM16491o);
        return pendingIntentM16491o;
    }

    @NotNull
    /* renamed from: c */
    public final C3755y m100360c() {
        if (this.graph == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        if (this.destinations.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        m100361d();
        C3755y c3755yM16486i = C3755y.m16484l(this.context).m16486i(new Intent(this.intent));
        Intrinsics.checkNotNullExpressionValue(c3755yM16486i, "create(context)\n        …rentStack(Intent(intent))");
        int iM16490n = c3755yM16486i.m16490n();
        for (int i14 = 0; i14 < iM16490n; i14++) {
            Intent intentM16489m = c3755yM16486i.m16489m(i14);
            if (intentM16489m != null) {
                intentM16489m.putExtra("android-support-nav:controller:deepLinkIntent", this.intent);
            }
        }
        return c3755yM16486i;
    }

    /* renamed from: d */
    public final void m100361d() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        C33752u c33752u = null;
        for (a aVar : this.destinations) {
            int destinationId = aVar.getDestinationId();
            Bundle arguments = aVar.getArguments();
            C33752u c33752uM100362e = m100362e(destinationId);
            if (c33752uM100362e == null) {
                throw new IllegalArgumentException("Navigation destination " + C33752u.INSTANCE.m100400b(this.context, destinationId) + " cannot be found in the navigation graph " + this.graph);
            }
            for (int i14 : c33752uM100362e.m100391o(c33752u)) {
                arrayList.add(Integer.valueOf(i14));
                arrayList2.add(arguments);
            }
            c33752u = c33752uM100362e;
        }
        this.intent.putExtra("android-support-nav:controller:deepLinkIds", CollectionsKt.m123350p1(arrayList));
        this.intent.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    /* renamed from: e */
    public final C33752u m100362e(int destId) {
        ArrayDeque arrayDeque = new ArrayDeque();
        C33755x c33755x = this.graph;
        Intrinsics.m123812g(c33755x);
        arrayDeque.add(c33755x);
        while (!arrayDeque.isEmpty()) {
            C33752u c33752u = (C33752u) arrayDeque.removeFirst();
            if (c33752u.getId() == destId) {
                return c33752u;
            }
            if (c33752u instanceof C33755x) {
                Iterator<C33752u> it = ((C33755x) c33752u).iterator();
                while (it.hasNext()) {
                    arrayDeque.add(it.next());
                }
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public final C33750s m100363f(Bundle args) {
        this.globalArgs = args;
        this.intent.putExtra("android-support-nav:controller:deepLinkExtras", args);
        return this;
    }

    @NotNull
    /* renamed from: g */
    public final C33750s m100364g(@NotNull ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.intent.setComponent(componentName);
        return this;
    }

    @NotNull
    /* renamed from: h */
    public final C33750s m100365h(@NotNull Class<? extends Activity> activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        return m100364g(new ComponentName(this.context, activityClass));
    }

    @JvmOverloads
    @NotNull
    /* renamed from: i */
    public final C33750s m100366i(int i14) {
        return m100357k(this, i14, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: j */
    public final C33750s m100367j(int destId, Bundle args) {
        this.destinations.clear();
        this.destinations.add(new a(destId, args));
        if (this.graph != null) {
            m100370n();
        }
        return this;
    }

    @NotNull
    /* renamed from: l */
    public final C33750s m100368l(int navGraphId) {
        return m100369m(new C33723c0(this.context, new b()).m100046b(navGraphId));
    }

    @NotNull
    /* renamed from: m */
    public final C33750s m100369m(@NotNull C33755x navGraph) {
        Intrinsics.checkNotNullParameter(navGraph, "navGraph");
        this.graph = navGraph;
        m100370n();
        return this;
    }

    /* renamed from: n */
    public final void m100370n() {
        Iterator<a> it = this.destinations.iterator();
        while (it.hasNext()) {
            int destinationId = it.next().getDestinationId();
            if (m100362e(destinationId) == null) {
                throw new IllegalArgumentException("Navigation destination " + C33752u.INSTANCE.m100400b(this.context, destinationId) + " cannot be found in the navigation graph " + this.graph);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C33750s(@NotNull C33747p navController) {
        this(navController.getContext());
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.graph = navController.m100256E();
    }
}
