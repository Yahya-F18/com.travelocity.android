package androidx.view;

import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p695w7.C78942c;

/* compiled from: SavedStateHandleSupport.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Landroidx/lifecycle/w0;", "Lw7/c$c;", "Lw7/c;", "savedStateRegistry", "Landroidx/lifecycle/i1;", "viewModelStoreOwner", "<init>", "(Lw7/c;Landroidx/lifecycle/i1;)V", "Landroid/os/Bundle;", "saveState", "()Landroid/os/Bundle;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Landroid/os/Bundle;", "Lw7/c;", "", "b", "Z", "restored", "Landroid/os/Bundle;", "restoredState", "Landroidx/lifecycle/x0;", "d", "Lkotlin/Lazy;", "()Landroidx/lifecycle/x0;", "viewModel", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.lifecycle.w0 */
/* loaded from: classes.dex */
public final class C4148w0 implements C78942c.c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C78942c savedStateRegistry;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean restored;

    /* renamed from: c, reason: from kotlin metadata */
    public Bundle restoredState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* compiled from: SavedStateHandleSupport.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/x0;", "g", "()Landroidx/lifecycle/x0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.lifecycle.w0$a */
    public static final class a extends Lambda implements Function0<C4150x0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4101i1 f22653d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4101i1 interfaceC4101i1) {
            super(0);
            this.f22653d = interfaceC4101i1;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C4150x0 invoke() {
            return C4142v0.m18791e(this.f22653d);
        }
    }

    public C4148w0(@NotNull C78942c savedStateRegistry, @NotNull InterfaceC4101i1 viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.savedStateRegistry = savedStateRegistry;
        this.viewModel = LazyKt__LazyJVMKt.m122956b(new a(viewModelStoreOwner));
    }

    /* renamed from: a */
    public final Bundle m18792a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m18794c();
        Bundle bundle = this.restoredState;
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.restoredState;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.restoredState;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.restoredState = null;
        }
        return bundle2;
    }

    /* renamed from: b */
    public final C4150x0 m18793b() {
        return (C4150x0) this.viewModel.getValue();
    }

    /* renamed from: c */
    public final void m18794c() {
        if (this.restored) {
            return;
        }
        Bundle bundleM247832b = this.savedStateRegistry.m247832b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.restoredState;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleM247832b != null) {
            bundle.putAll(bundleM247832b);
        }
        this.restoredState = bundle;
        this.restored = true;
        m18793b();
    }

    @Override // p695w7.C78942c.c
    @NotNull
    public Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.restoredState;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry<String, C4135s0> entry : m18793b().m18796o3().entrySet()) {
            String key = entry.getKey();
            Bundle bundleSaveState = entry.getValue().getSavedStateProvider().saveState();
            if (!Intrinsics.m123810e(bundleSaveState, Bundle.EMPTY)) {
                bundle.putBundle(key, bundleSaveState);
            }
        }
        this.restored = false;
        return bundle;
    }
}
