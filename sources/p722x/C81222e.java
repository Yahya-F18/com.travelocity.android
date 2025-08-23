package p722x;

import android.view.DragEvent;
import androidx.compose.p019ui.platform.C3486k;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p050c1.C7329b;
import p050c1.C7333f;
import p050c1.C7336i;
import p050c1.InterfaceC7331d;
import p050c1.InterfaceC7334g;
import p687w.C78645f;

/* compiled from: ReceiveContentDragAndDropNode.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lx/c;", "receiveContentConfiguration", "Lkotlin/Function1;", "Lc1/b;", "", "dragAndDropRequestPermission", "Lc1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx/c;Lkotlin/jvm/functions/Function1;)Lc1/d;", "Lw/f;", "b", "(Lc1/b;)Lw/f;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x.e */
/* loaded from: classes.dex */
public final class C81222e {

    /* compiled from: ReceiveContentDragAndDropNode.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x.e$a */
    public static final class a extends Lambda implements Function1<C7329b, Boolean> {

        /* renamed from: d */
        public static final a f335369d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C7329b c7329b) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: ReceiveContentDragAndDropNode.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"x/e$b", "Lc1/g;", "Lc1/b;", "event", "", "s0", "(Lc1/b;)V", "G1", "j1", "A0", "", "p1", "(Lc1/b;)Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x.e$b */
    public static final class b implements InterfaceC7334g {

        /* renamed from: d */
        public final /* synthetic */ AbstractC81220c f335370d;

        /* renamed from: e */
        public final /* synthetic */ Function1<C7329b, Unit> f335371e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC81220c abstractC81220c, Function1<? super C7329b, Unit> function1) {
            this.f335370d = abstractC81220c;
            this.f335371e = function1;
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: A0 */
        public void mo9393A0(@NotNull C7329b event) {
            this.f335370d.getReceiveContentListener().mo246975e();
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: G1 */
        public void mo9394G1(@NotNull C7329b event) {
            this.f335370d.getReceiveContentListener().mo246974d();
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: j1 */
        public void mo9395j1(@NotNull C7329b event) {
            this.f335370d.getReceiveContentListener().mo246972b();
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: p1 */
        public boolean mo9396p1(@NotNull C7329b event) {
            this.f335371e.invoke(event);
            C78645f c78645fM256785b = C81222e.m256785b(event);
            return !Intrinsics.m123810e(c78645fM256785b, this.f335370d.getReceiveContentListener().mo106038a(c78645fM256785b));
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: s0 */
        public void mo9397s0(@NotNull C7329b event) {
            this.f335370d.getReceiveContentListener().mo246973c();
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC7331d m256784a(@NotNull AbstractC81220c abstractC81220c, @NotNull Function1<? super C7329b, Unit> function1) {
        return C7333f.m30894b(a.f335369d, new b(abstractC81220c, function1));
    }

    @NotNull
    /* renamed from: b */
    public static final C78645f m256785b(@NotNull C7329b c7329b) {
        DragEvent dragEventM30907b = C7336i.m30907b(c7329b);
        return new C78645f(C3486k.m15100c(dragEventM30907b.getClipData()), C3486k.m15101d(dragEventM30907b.getClipDescription()), C78645f.a.INSTANCE.m246988b(), null, 8, null);
    }
}
