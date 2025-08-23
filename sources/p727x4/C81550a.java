package p727x4;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4101i1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocalViewModelStoreOwner.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lx4/a;", "", "<init>", "()V", "Landroidx/lifecycle/i1;", "viewModelStoreOwner", "Ln0/v1;", "b", "(Landroidx/lifecycle/i1;)Ln0/v1;", "Ln0/u1;", "Ln0/u1;", "LocalViewModelStoreOwner", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/lifecycle/i1;", "current", "lifecycle-viewmodel-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x4.a */
/* loaded from: classes.dex */
public final class C81550a {

    /* renamed from: a */
    @NotNull
    public static final C81550a f337110a = new C81550a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC53500u1<InterfaceC4101i1> LocalViewModelStoreOwner = C53482q.m167588d(null, a.f337113d, 1, null);

    /* renamed from: c */
    public static final int f337112c = 0;

    /* compiled from: LocalViewModelStoreOwner.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/lifecycle/i1;", "invoke", "()Landroidx/lifecycle/i1;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x4.a$a */
    public static final class a extends Lambda implements Function0<InterfaceC4101i1> {

        /* renamed from: d */
        public static final a f337113d = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final InterfaceC4101i1 invoke() {
            return null;
        }
    }

    @JvmName
    /* renamed from: a */
    public final InterfaceC4101i1 m258235a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-584162872);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-584162872, i14, -1, "androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner.<get-current> (LocalViewModelStoreOwner.kt:38)");
        }
        InterfaceC4101i1 interfaceC4101i1M258237a = (InterfaceC4101i1) interfaceC3048a.mo12231e(LocalViewModelStoreOwner);
        if (interfaceC4101i1M258237a == null) {
            interfaceC4101i1M258237a = C81551b.m258237a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return interfaceC4101i1M258237a;
    }

    @NotNull
    /* renamed from: b */
    public final C53504v1<InterfaceC4101i1> m258236b(@NotNull InterfaceC4101i1 viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        return LocalViewModelStoreOwner.m167645d(viewModelStoreOwner);
    }
}
