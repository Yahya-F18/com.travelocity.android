package p687w;

import androidx.compose.p019ui.modifier.AbstractC3361f;
import androidx.compose.p019ui.modifier.C3363h;
import androidx.compose.p019ui.modifier.InterfaceC3362g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p050c1.C7329b;
import p501p1.AbstractC59275j;
import p501p1.InterfaceC59260e;
import p722x.AbstractC81220c;
import p722x.C81218a;
import p722x.C81219b;
import p722x.C81221d;
import p722x.C81222e;

/* compiled from: ReceiveContent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lw/e;", "Lp1/j;", "Landroidx/compose/ui/modifier/g;", "Lp1/e;", "Lw/d;", "receiveContentListener", "<init>", "(Lw/d;)V", "", "I1", "d", "Lw/d;", "H1", "()Lw/d;", "setReceiveContentListener", "Lx/c;", "e", "Lx/c;", "receiveContentConfiguration", "Landroidx/compose/ui/modifier/f;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/modifier/f;", "L", "()Landroidx/compose/ui/modifier/f;", "providedValues", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: w.e */
/* loaded from: classes.dex */
public final class C78644e extends AbstractC59275j implements InterfaceC3362g, InterfaceC59260e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC78643d receiveContentListener;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC81220c receiveContentConfiguration;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3361f providedValues;

    /* compiled from: ReceiveContent.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: w.e$a */
    public static final class a extends Lambda implements Function1<C7329b, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m246978a(@NotNull C7329b c7329b) {
            C81218a.m256774b(C78644e.this, c7329b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C7329b c7329b) {
            m246978a(c7329b);
            return Unit.f159932a;
        }
    }

    public C78644e(@NotNull InterfaceC78643d interfaceC78643d) {
        this.receiveContentListener = interfaceC78643d;
        C81219b c81219b = new C81219b(this);
        this.receiveContentConfiguration = c81219b;
        this.providedValues = C3363h.m14184b(TuplesKt.m122991a(C81221d.m256781a(), c81219b));
        delegate(C81222e.m256784a(c81219b, new a()));
    }

    @NotNull
    /* renamed from: H1, reason: from getter */
    public final InterfaceC78643d getReceiveContentListener() {
        return this.receiveContentListener;
    }

    /* renamed from: I1 */
    public final void m246977I1(@NotNull InterfaceC78643d receiveContentListener) {
        this.receiveContentListener = receiveContentListener;
    }

    @Override // androidx.compose.p019ui.modifier.InterfaceC3362g
    @NotNull
    /* renamed from: L, reason: from getter */
    public AbstractC3361f getProvidedValues() {
        return this.providedValues;
    }
}
