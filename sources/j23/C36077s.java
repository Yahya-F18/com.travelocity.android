package j23;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.recyclerview.widget.AbstractC4708n;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.UDSBadge;
import e53.EnumC24123c;
import kotlin.C7538e;
import kotlin.C7558w;
import kotlin.InterfaceC7546k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n23.C53635h;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LoBBadgeAdapter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0017\u001a\u001bB\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lj23/s;", "Landroidx/recyclerview/widget/n;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Le53/c;", "layoutTheme", "<init>", "(Le53/c;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "d", "Le53/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le53/c;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j23.s */
/* loaded from: classes3.dex */
public final class C36077s extends AbstractC4708n<DrawableResource.ResIdHolder, RecyclerView.AbstractC4667e0> {

    /* renamed from: d, reason: from kotlin metadata */
    public final EnumC24123c layoutTheme;

    /* compiled from: LoBBadgeAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lj23/s$b;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "d", "Landroidx/compose/ui/platform/ComposeView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.s$b */
    public static final class b extends RecyclerView.AbstractC4667e0 {

        /* renamed from: e */
        public static final int f138355e = ComposeView.f19384f;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ComposeView composeView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.composeView = composeView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ComposeView getComposeView() {
            return this.composeView;
        }
    }

    /* compiled from: LoBBadgeAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lj23/s$c;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/eg/android/ui/components/UDSBadge;", "badge", "<init>", "(Lcom/eg/android/ui/components/UDSBadge;)V", "d", "Lcom/eg/android/ui/components/UDSBadge;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/eg/android/ui/components/UDSBadge;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.s$c */
    public static final class c extends RecyclerView.AbstractC4667e0 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final UDSBadge badge;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull UDSBadge badge) {
            super(badge);
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.badge = badge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UDSBadge getBadge() {
            return this.badge;
        }
    }

    /* compiled from: LoBBadgeAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.s$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DrawableResource.ResIdHolder f138358d;

        public d(DrawableResource.ResIdHolder resIdHolder) {
            this.f138358d = resIdHolder;
        }

        /* renamed from: a */
        public final void m107952a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1561984758, i14, -1, "com.egcomponents.adapter.LoBBadgeAdapter.onBindViewHolder.<anonymous> (LoBBadgeAdapter.kt:46)");
            }
            DrawableResource.ResIdHolder resIdHolder = this.f138358d;
            Intrinsics.m123812g(resIdHolder);
            C53635h.m168106b(resIdHolder, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m107952a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C36077s(EnumC24123c enumC24123c) {
        super(C7558w.f38882a);
        this.layoutTheme = enumC24123c;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC24123c getLayoutTheme() {
        return this.layoutTheme;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return this.layoutTheme == EnumC24123c.f85172e ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DrawableResource.ResIdHolder item = getItem(position);
        if (holder instanceof c) {
            c cVar = (c) holder;
            cVar.getBadge().setIconResource(item.getId());
            cVar.getBadge().setContentDescription(item.getContentDescription());
        } else if (holder instanceof b) {
            ((b) holder).getComposeView().setContent(C76975c.m241306c(1561984758, true, new d(item)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new b(new ComposeView(context, null, 0, 6, null));
        }
        View viewM31531a = InterfaceC7546k.a.m31531a(C7538e.f38854a, C9494R.layout.full_bleed_image_card_badge, parent, false, 4, null);
        Intrinsics.m123813h(viewM31531a, "null cannot be cast to non-null type com.eg.android.ui.components.UDSBadge");
        return new c((UDSBadge) viewM31531a);
    }
}
