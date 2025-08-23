package androidx.compose.p019ui.platform;

import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ViewCompositionStrategy.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Landroidx/lifecycle/q;", "lifecycle", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/lifecycle/q;)Lkotlin/jvm/functions/Function0;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.b3 */
/* loaded from: classes.dex */
public final class C3445b3 {

    /* compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.b3$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q f19461d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4139u f19462e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            super(0);
            this.f19461d = abstractC4126q;
            this.f19462e = interfaceC4139u;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f19461d.mo18746d(this.f19462e);
        }
    }

    /* renamed from: c */
    public static final Function0<Unit> m14912c(final AbstractComposeView abstractComposeView, AbstractC4126q abstractC4126q) {
        if (abstractC4126q.getState().compareTo(AbstractC4126q.b.DESTROYED) > 0) {
            InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: androidx.compose.ui.platform.a3
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                    C3445b3.m14913d(abstractComposeView, interfaceC4149x, aVar);
                }
            };
            abstractC4126q.mo18743a(interfaceC4139u);
            return new a(abstractC4126q, interfaceC4139u);
        }
        throw new IllegalStateException(("Cannot configure " + abstractComposeView + " to disposeComposition at Lifecycle ON_DESTROY: " + abstractC4126q + "is already destroyed").toString());
    }

    /* renamed from: d */
    public static final void m14913d(AbstractComposeView abstractComposeView, InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        if (aVar == AbstractC4126q.a.ON_DESTROY) {
            abstractComposeView.disposeComposition();
        }
    }
}
