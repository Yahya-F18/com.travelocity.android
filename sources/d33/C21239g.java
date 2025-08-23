package d33;

import androidx.recyclerview.widget.C4702h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36062d;
import j23.C36070l;
import j23.InterfaceC36071m;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexEGComponentsRecyclerViewAdapterFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\u00018F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Ld33/g;", "Lj23/m;", "<init>", "()V", "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "Lj23/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/recyclerview/widget/h$f;)Lj23/l;", "Ld33/h;", "b", "Lkotlin/Lazy;", "d", "()Ld33/h;", "internalDelegate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lj23/m;", "()Lj23/m;", "setDelegate", "(Lj23/m;)V", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d33.g */
/* loaded from: classes3.dex */
public final class C21239g implements InterfaceC36071m {

    /* renamed from: c, reason: from kotlin metadata */
    public static InterfaceC36071m delegate;

    /* renamed from: a */
    @NotNull
    public static final C21239g f73218a = new C21239g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy internalDelegate = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: d33.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21239g.m62389e();
        }
    });

    /* renamed from: d */
    public static final int f73221d = 8;

    /* renamed from: e */
    public static final C21240h m62389e() {
        return new C21240h();
    }

    @Override // j23.InterfaceC36071m
    @NotNull
    /* renamed from: a */
    public C36070l mo62390a(@NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        InterfaceC36071m interfaceC36071mM62391c = m62391c();
        Intrinsics.m123812g(interfaceC36071mM62391c);
        return interfaceC36071mM62391c.mo62390a(diffCallback);
    }

    /* renamed from: c */
    public final InterfaceC36071m m62391c() {
        InterfaceC36071m interfaceC36071m = delegate;
        return interfaceC36071m == null ? m62392d() : interfaceC36071m;
    }

    /* renamed from: d */
    public final C21240h m62392d() {
        return (C21240h) internalDelegate.getValue();
    }
}
