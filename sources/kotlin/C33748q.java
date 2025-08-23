package kotlin;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavControllerViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m122960d2 = {"Li7/q;", "Landroidx/lifecycle/d1;", "Li7/h0;", "<init>", "()V", "", "backStackEntryId", "", "p3", "(Ljava/lang/String;)V", "onCleared", "Landroidx/lifecycle/h1;", "y1", "(Ljava/lang/String;)Landroidx/lifecycle/h1;", "toString", "()Ljava/lang/String;", "", "d", "Ljava/util/Map;", "viewModelStores", "e", "b", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.q */
/* loaded from: classes12.dex */
public final class C33748q extends AbstractC4086d1 implements InterfaceC33733h0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final C4095g1.c f127524f = new a();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C4098h1> viewModelStores = new LinkedHashMap();

    /* compiled from: NavControllerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"i7/q$a", "Landroidx/lifecycle/g1$c;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.q$a */
    public static final class a implements C4095g1.c {
        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C33748q();
        }
    }

    /* compiled from: NavControllerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Li7/q$b;", "", "<init>", "()V", "Landroidx/lifecycle/h1;", "viewModelStore", "Li7/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/h1;)Li7/q;", "Landroidx/lifecycle/g1$c;", "FACTORY", "Landroidx/lifecycle/g1$c;", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.q$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C33748q m100328a(@NotNull C4098h1 viewModelStore) {
            Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
            return (C33748q) new C4095g1(viewModelStore, C33748q.f127524f, null, 4, null).m18687a(C33748q.class);
        }

        public Companion() {
        }
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        Iterator<C4098h1> it = this.viewModelStores.values().iterator();
        while (it.hasNext()) {
            it.next().m18703a();
        }
        this.viewModelStores.clear();
    }

    /* renamed from: p3 */
    public final void m100327p3(@NotNull String backStackEntryId) {
        Intrinsics.checkNotNullParameter(backStackEntryId, "backStackEntryId");
        C4098h1 c4098h1Remove = this.viewModelStores.remove(backStackEntryId);
        if (c4098h1Remove != null) {
            c4098h1Remove.m18703a();
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder("NavControllerViewModel{");
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        sb4.append("} ViewModelStores (");
        Iterator<String> it = this.viewModelStores.keySet().iterator();
        while (it.hasNext()) {
            sb4.append(it.next());
            if (it.hasNext()) {
                sb4.append(", ");
            }
        }
        sb4.append(')');
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    @Override // kotlin.InterfaceC33733h0
    @NotNull
    /* renamed from: y1 */
    public C4098h1 mo100152y1(@NotNull String backStackEntryId) {
        Intrinsics.checkNotNullParameter(backStackEntryId, "backStackEntryId");
        C4098h1 c4098h1 = this.viewModelStores.get(backStackEntryId);
        if (c4098h1 != null) {
            return c4098h1;
        }
        C4098h1 c4098h12 = new C4098h1();
        this.viewModelStores.put(backStackEntryId, c4098h12);
        return c4098h12;
    }
}
