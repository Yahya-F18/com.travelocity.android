package kotlin;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.view.AbstractC4075a;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4135s0;
import androidx.view.C4142v0;
import androidx.view.C4152y0;
import androidx.view.C4153z;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p692w4.C78838d;
import p695w7.C78942c;
import p695w7.C78943d;
import p695w7.InterfaceC78944e;

/* compiled from: NavBackStackEntry.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 _2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003`abBS\b\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013B\u001d\b\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0000\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\tH\u0007¢\u0006\u0004\b*\u0010+J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010\b\u001a\u00020\u00078\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u0010<\u001a\u0004\b4\u0010=R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b>\u0010DR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010<R\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010IR\u0016\u0010M\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010Q\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010O\u001a\u0004\b6\u0010PR\u001b\u0010U\u001a\u00020R8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010O\u001a\u0004\bB\u0010TR*\u0010Z\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\u000b8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010?\u001a\u0004\b@\u0010X\"\u0004\bK\u0010YR\u0014\u0010^\u001a\u00020[8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006c"}, m122960d2 = {"Li7/n;", "Landroidx/lifecycle/x;", "Landroidx/lifecycle/i1;", "Landroidx/lifecycle/o;", "Lw7/e;", "Landroid/content/Context;", "context", "Li7/u;", "destination", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "Landroidx/lifecycle/q$b;", "hostLifecycleState", "Li7/h0;", "viewModelStoreProvider", "", "id", "savedState", "<init>", "(Landroid/content/Context;Li7/u;Landroid/os/Bundle;Landroidx/lifecycle/q$b;Li7/h0;Ljava/lang/String;Landroid/os/Bundle;)V", "entry", "(Li7/n;Landroid/os/Bundle;)V", "Landroidx/lifecycle/q;", "getLifecycle", "()Landroidx/lifecycle/q;", "Landroidx/lifecycle/q$a;", "event", "", "j", "(Landroidx/lifecycle/q$a;)V", "n", "()V", "Landroidx/lifecycle/h1;", "getViewModelStore", "()Landroidx/lifecycle/h1;", "Landroidx/lifecycle/g1$c;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/g1$c;", "Lw4/a;", "getDefaultViewModelCreationExtras", "()Lw4/a;", "outBundle", "k", "(Landroid/os/Bundle;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Landroid/content/Context;", "e", "Li7/u;", PhoneLaunchActivity.TAG, "()Li7/u;", "l", "(Li7/u;)V", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "g", "Landroidx/lifecycle/q$b;", "h", "Li7/h0;", "i", "Ljava/lang/String;", "()Ljava/lang/String;", "Landroidx/lifecycle/z;", "Landroidx/lifecycle/z;", "lifecycle", "Lw7/d;", "Lw7/d;", "savedStateRegistryController", "m", "Z", "savedStateRegistryAttached", "Landroidx/lifecycle/y0;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/y0;", "defaultFactory", "Landroidx/lifecycle/s0;", "o", "()Landroidx/lifecycle/s0;", "savedStateHandle", "maxState", "p", "()Landroidx/lifecycle/q$b;", "(Landroidx/lifecycle/q$b;)V", "maxLifecycle", "Lw7/c;", "getSavedStateRegistry", "()Lw7/c;", "savedStateRegistry", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.n */
/* loaded from: classes12.dex */
public final class C33744n implements InterfaceC4149x, InterfaceC4101i1, InterfaceC4121o, InterfaceC78944e {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C33752u destination;

    /* renamed from: f, reason: from kotlin metadata */
    public final Bundle arguments;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public AbstractC4126q.b hostLifecycleState;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC33733h0 viewModelStoreProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: j, reason: from kotlin metadata */
    public final Bundle savedState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public C4153z lifecycle;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C78943d savedStateRegistryController;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean savedStateRegistryAttached;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy defaultFactory;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy savedStateHandle;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public AbstractC4126q.b maxLifecycle;

    /* compiled from: NavBackStackEntry.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Li7/n$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Li7/u;", "destination", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "Landroidx/lifecycle/q$b;", "hostLifecycleState", "Li7/h0;", "viewModelStoreProvider", "", "id", "savedState", "Li7/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Li7/u;Landroid/os/Bundle;Landroidx/lifecycle/q$b;Li7/h0;Ljava/lang/String;Landroid/os/Bundle;)Li7/n;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.n$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ C33744n m100224b(Companion companion, Context context, C33752u c33752u, Bundle bundle, AbstractC4126q.b bVar, InterfaceC33733h0 interfaceC33733h0, String str, Bundle bundle2, int i14, Object obj) {
            if ((i14 & 4) != 0) {
                bundle = null;
            }
            if ((i14 & 8) != 0) {
                bVar = AbstractC4126q.b.CREATED;
            }
            if ((i14 & 16) != 0) {
                interfaceC33733h0 = null;
            }
            if ((i14 & 32) != 0) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
            }
            if ((i14 & 64) != 0) {
                bundle2 = null;
            }
            return companion.m100225a(context, c33752u, bundle, bVar, interfaceC33733h0, str, bundle2);
        }

        @NotNull
        /* renamed from: a */
        public final C33744n m100225a(Context context, @NotNull C33752u destination, Bundle arguments, @NotNull AbstractC4126q.b hostLifecycleState, InterfaceC33733h0 viewModelStoreProvider, @NotNull String id4, Bundle savedState) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
            Intrinsics.checkNotNullParameter(id4, "id");
            return new C33744n(context, destination, arguments, hostLifecycleState, viewModelStoreProvider, id4, savedState, null);
        }

        public Companion() {
        }
    }

    /* compiled from: NavBackStackEntry.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Li7/n$b;", "Landroidx/lifecycle/a;", "Lw7/e;", "owner", "<init>", "(Lw7/e;)V", "Landroidx/lifecycle/d1;", "T", "", Element.JSON_PROPERTY_KEY, "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/s0;", "handle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/s0;)Landroidx/lifecycle/d1;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.n$b */
    public static final class b extends AbstractC4075a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull InterfaceC78944e owner) {
            super(owner, null);
            Intrinsics.checkNotNullParameter(owner, "owner");
        }

        @Override // androidx.view.AbstractC4075a
        @NotNull
        /* renamed from: c */
        public <T extends AbstractC4086d1> T mo18623c(@NotNull String key, @NotNull Class<T> modelClass, @NotNull C4135s0 handle) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(handle, "handle");
            return new c(handle);
        }
    }

    /* compiled from: NavBackStackEntry.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Li7/n$c;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "handle", "<init>", "(Landroidx/lifecycle/s0;)V", "d", "Landroidx/lifecycle/s0;", "o3", "()Landroidx/lifecycle/s0;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.n$c */
    public static final class c extends AbstractC4086d1 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C4135s0 handle;

        public c(@NotNull C4135s0 handle) {
            Intrinsics.checkNotNullParameter(handle, "handle");
            this.handle = handle;
        }

        @NotNull
        /* renamed from: o3, reason: from getter */
        public final C4135s0 getHandle() {
            return this.handle;
        }
    }

    /* compiled from: NavBackStackEntry.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/y0;", "g", "()Landroidx/lifecycle/y0;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.n$d */
    public static final class d extends Lambda implements Function0<C4152y0> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C4152y0 invoke() {
            Context context = C33744n.this.context;
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            C33744n c33744n = C33744n.this;
            return new C4152y0(application, c33744n, c33744n.getArguments());
        }
    }

    /* compiled from: NavBackStackEntry.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/s0;", "g", "()Landroidx/lifecycle/s0;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.n$e */
    public static final class e extends Lambda implements Function0<C4135s0> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C4135s0 invoke() {
            if (!C33744n.this.savedStateRegistryAttached) {
                throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            }
            if (C33744n.this.lifecycle.getState() != AbstractC4126q.b.DESTROYED) {
                return ((c) new C4095g1(C33744n.this, new b(C33744n.this)).m18687a(c.class)).getHandle();
            }
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
        }
    }

    public /* synthetic */ C33744n(Context context, C33752u c33752u, Bundle bundle, AbstractC4126q.b bVar, InterfaceC33733h0 interfaceC33733h0, String str, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c33752u, bundle, bVar, interfaceC33733h0, str, bundle2);
    }

    /* renamed from: d, reason: from getter */
    public final Bundle getArguments() {
        return this.arguments;
    }

    /* renamed from: e */
    public final C4152y0 m100214e() {
        return (C4152y0) this.defaultFactory.getValue();
    }

    public boolean equals(Object other) {
        Set<String> setKeySet;
        if (other != null && (other instanceof C33744n)) {
            C33744n c33744n = (C33744n) other;
            if (Intrinsics.m123810e(this.id, c33744n.id) && Intrinsics.m123810e(this.destination, c33744n.destination) && Intrinsics.m123810e(this.lifecycle, c33744n.lifecycle) && Intrinsics.m123810e(getSavedStateRegistry(), c33744n.getSavedStateRegistry())) {
                if (Intrinsics.m123810e(this.arguments, c33744n.arguments)) {
                    return true;
                }
                Bundle bundle = this.arguments;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        Object obj = this.arguments.get(str);
                        Bundle bundle2 = c33744n.arguments;
                        if (!Intrinsics.m123810e(obj, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final C33752u getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Override // androidx.view.InterfaceC4121o
    @NotNull
    public AbstractC78835a getDefaultViewModelCreationExtras() {
        C78838d c78838d = new C78838d(false ? 1 : 0, 1, false ? 1 : 0);
        Context context = this.context;
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            c78838d.m247561c(C4095g1.a.f22514e, application);
        }
        c78838d.m247561c(C4142v0.f22646a, this);
        c78838d.m247561c(C4142v0.f22647b, this);
        Bundle bundle = this.arguments;
        if (bundle != null) {
            c78838d.m247561c(C4142v0.f22648c, bundle);
        }
        return c78838d;
    }

    @Override // androidx.view.InterfaceC4121o
    @NotNull
    public C4095g1.c getDefaultViewModelProviderFactory() {
        return m100214e();
    }

    @Override // androidx.view.InterfaceC4149x
    @NotNull
    public AbstractC4126q getLifecycle() {
        return this.lifecycle;
    }

    @Override // p695w7.InterfaceC78944e
    @NotNull
    public C78942c getSavedStateRegistry() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    @Override // androidx.view.InterfaceC4101i1
    @NotNull
    public C4098h1 getViewModelStore() {
        if (!this.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.lifecycle.getState() == AbstractC4126q.b.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        InterfaceC33733h0 interfaceC33733h0 = this.viewModelStoreProvider;
        if (interfaceC33733h0 != null) {
            return interfaceC33733h0.mo100152y1(this.id);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final AbstractC4126q.b getMaxLifecycle() {
        return this.maxLifecycle;
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.id.hashCode() * 31) + this.destination.hashCode();
        Bundle bundle = this.arguments;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i14 = iHashCode * 31;
                Object obj = this.arguments.get((String) it.next());
                iHashCode = i14 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + this.lifecycle.hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final C4135s0 m100218i() {
        return (C4135s0) this.savedStateHandle.getValue();
    }

    /* renamed from: j */
    public final void m100219j(@NotNull AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC4126q.b bVarM18750i = event.m18750i();
        Intrinsics.checkNotNullExpressionValue(bVarM18750i, "event.targetState");
        this.hostLifecycleState = bVarM18750i;
        m100223n();
    }

    /* renamed from: k */
    public final void m100220k(@NotNull Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.savedStateRegistryController.m247844e(outBundle);
    }

    /* renamed from: l */
    public final void m100221l(@NotNull C33752u c33752u) {
        Intrinsics.checkNotNullParameter(c33752u, "<set-?>");
        this.destination = c33752u;
    }

    /* renamed from: m */
    public final void m100222m(@NotNull AbstractC4126q.b maxState) {
        Intrinsics.checkNotNullParameter(maxState, "maxState");
        this.maxLifecycle = maxState;
        m100223n();
    }

    /* renamed from: n */
    public final void m100223n() {
        if (!this.savedStateRegistryAttached) {
            this.savedStateRegistryController.m247842c();
            this.savedStateRegistryAttached = true;
            if (this.viewModelStoreProvider != null) {
                C4142v0.m18789c(this);
            }
            this.savedStateRegistryController.m247843d(this.savedState);
        }
        if (this.hostLifecycleState.ordinal() < this.maxLifecycle.ordinal()) {
            this.lifecycle.m18808n(this.hostLifecycleState);
        } else {
            this.lifecycle.m18808n(this.maxLifecycle);
        }
    }

    public C33744n(Context context, C33752u c33752u, Bundle bundle, AbstractC4126q.b bVar, InterfaceC33733h0 interfaceC33733h0, String str, Bundle bundle2) {
        this.context = context;
        this.destination = c33752u;
        this.arguments = bundle;
        this.hostLifecycleState = bVar;
        this.viewModelStoreProvider = interfaceC33733h0;
        this.id = str;
        this.savedState = bundle2;
        this.lifecycle = new C4153z(this);
        this.savedStateRegistryController = C78943d.INSTANCE.m247845a(this);
        this.defaultFactory = LazyKt__LazyJVMKt.m122956b(new d());
        this.savedStateHandle = LazyKt__LazyJVMKt.m122956b(new e());
        this.maxLifecycle = AbstractC4126q.b.INITIALIZED;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C33744n(@NotNull C33744n entry, Bundle bundle) {
        this(entry.context, entry.destination, bundle, entry.hostLifecycleState, entry.viewModelStoreProvider, entry.id, entry.savedState);
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.hostLifecycleState = entry.hostLifecycleState;
        m100222m(entry.maxLifecycle);
    }
}
