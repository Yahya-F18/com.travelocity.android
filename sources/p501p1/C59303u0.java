package p501p1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: ObserverModifierNode.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m122960d2 = {"Lp1/u0;", "Lp1/x0;", "Lp1/s0;", "observerNode", "<init>", "(Lp1/s0;)V", "d", "Lp1/s0;", "b", "()Lp1/s0;", "", "d0", "()Z", "isValidOwnerScope", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.u0 */
/* loaded from: classes.dex */
public final class C59303u0 implements InterfaceC59309x0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f235612f = 8;

    /* renamed from: g */
    @NotNull
    public static final Function1<C59303u0, Unit> f235613g = a.f235615d;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59299s0 observerNode;

    /* compiled from: ObserverModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/u0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/u0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.u0$a */
    public static final class a extends Lambda implements Function1<C59303u0, Unit> {

        /* renamed from: d */
        public static final a f235615d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m185461a(@NotNull C59303u0 c59303u0) {
            if (c59303u0.mo14271d0()) {
                c59303u0.getObserverNode().mo6781P0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C59303u0 c59303u0) {
            m185461a(c59303u0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ObserverModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lp1/u0$b;", "", "<init>", "()V", "Lkotlin/Function1;", "Lp1/u0;", "", "OnObserveReadsChanged", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/jvm/functions/Function1;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.u0$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Function1<C59303u0, Unit> m185462a() {
            return C59303u0.f235613g;
        }

        public Companion() {
        }
    }

    public C59303u0(@NotNull InterfaceC59299s0 interfaceC59299s0) {
        this.observerNode = interfaceC59299s0;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC59299s0 getObserverNode() {
        return this.observerNode;
    }

    @Override // p501p1.InterfaceC59309x0
    /* renamed from: d0 */
    public boolean mo14271d0() {
        return this.observerNode.getNode().getIsAttached();
    }
}
