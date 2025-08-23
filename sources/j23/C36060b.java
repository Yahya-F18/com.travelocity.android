package j23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGViewHolderFactoryProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lj23/b;", "Lj23/q;", "<init>", "()V", "Lj23/g;", "viewType", "Lj23/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj23/g;)Lj23/p;", "b", "Lj23/q;", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j23.b */
/* loaded from: classes3.dex */
public final class C36060b implements InterfaceC36075q {

    /* renamed from: a */
    @NotNull
    public static final C36060b f138185a = new C36060b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC36075q delegate = C36076r.f138349a;

    /* renamed from: c */
    public static final int f138187c = 8;

    @Override // j23.InterfaceC36075q
    @NotNull
    /* renamed from: a */
    public InterfaceC36074p<?> mo107862a(@NotNull EnumC36065g viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return delegate.mo107862a(viewType);
    }
}
