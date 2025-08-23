package l23;

import com.egcomponents.avatargroup.EGAvatarGroup;
import j23.AbstractC36073o;
import kotlin.InterfaceC7536d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGAvatarGroupViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ll23/d;", "Lj23/o;", "Ll23/f;", "Lcom/egcomponents/avatargroup/EGAvatarGroup;", "view", "<init>", "(Lcom/egcomponents/avatargroup/EGAvatarGroup;)V", "viewModel", "", "d", "(Ll23/f;)V", "Lcom/egcomponents/avatargroup/EGAvatarGroup;", "getView", "()Lcom/egcomponents/avatargroup/EGAvatarGroup;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l23.d */
/* loaded from: classes3.dex */
public final class C42815d extends AbstractC36073o<InterfaceViewOnClickListenerC42817f> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGAvatarGroup view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C42815d(@NotNull EGAvatarGroup view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    /* renamed from: e */
    public static final Unit m135036e(InterfaceViewOnClickListenerC42817f interfaceViewOnClickListenerC42817f, EGAvatarGroup eGAvatarGroup) {
        interfaceViewOnClickListenerC42817f.onClick(eGAvatarGroup);
        return Unit.f159932a;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull final InterfaceViewOnClickListenerC42817f viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final EGAvatarGroup eGAvatarGroup = this.view;
        eGAvatarGroup.setAvatars(viewModel.getAvatars());
        eGAvatarGroup.setSize(viewModel.getSize());
        eGAvatarGroup.setOnClick(new Function0() { // from class: l23.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C42815d.m135036e(viewModel, eGAvatarGroup);
            }
        });
        if (viewModel instanceof InterfaceC7536d) {
            this.view.setAvatarsClickLabel(((InterfaceC7536d) viewModel).getContentDescription());
        }
    }
}
