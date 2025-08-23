package z33;

import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.RequestListener;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: EGMessagingCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lz33/a;", "Lj23/o;", "Lz33/c;", "Lcom/expedia/android/design/component/UDSMessagingCard;", "view", "<init>", "(Lcom/expedia/android/design/component/UDSMessagingCard;)V", "viewModel", "", "d", "(Lz33/c;)V", "Lcom/expedia/android/design/component/UDSMessagingCard;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z33.a */
/* loaded from: classes3.dex */
public final class C86766a extends AbstractC36073o<InterfaceViewOnClickListenerC86768c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSMessagingCard view;

    /* compiled from: EGMessagingCardViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"z33/a$a", "Lcom/expedia/bookings/utils/RequestListener;", "", "onSuccess", "()Z", "onError", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z33.a$a */
    public static final class a implements RequestListener {

        /* renamed from: b */
        public final /* synthetic */ InterfaceViewOnClickListenerC86768c f358216b;

        public a(InterfaceViewOnClickListenerC86768c interfaceViewOnClickListenerC86768c) {
            this.f358216b = interfaceViewOnClickListenerC86768c;
        }

        @Override // com.expedia.bookings.utils.RequestListener
        public boolean onError() {
            C86766a.this.view.getLeftIcon().setVisibility(8);
            DrawableResource.ResIdHolder resIdHolderM272401A = this.f358216b.m272401A();
            if (resIdHolderM272401A != null) {
                C86766a c86766a = C86766a.this;
                c86766a.view.setLeftIconImage(C0149a.getDrawable(c86766a.view.getContext(), resIdHolderM272401A.getId()));
            }
            DrawableResource.ResIdHolder resIdHolderM272403J = this.f358216b.m272403J();
            if (resIdHolderM272403J == null) {
                return true;
            }
            InterfaceViewOnClickListenerC86768c interfaceViewOnClickListenerC86768c = this.f358216b;
            C86766a c86766a2 = C86766a.this;
            if (interfaceViewOnClickListenerC86768c.m272402G()) {
                c86766a2.view.setLeftMarkImage(C0149a.getDrawable(c86766a2.view.getContext(), resIdHolderM272403J.getId()));
                return true;
            }
            c86766a2.view.setLeftIconImageWithBackground(C0149a.getDrawable(c86766a2.view.getContext(), resIdHolderM272403J.getId()));
            return true;
        }

        @Override // com.expedia.bookings.utils.RequestListener
        public boolean onSuccess() {
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C86766a(@NotNull UDSMessagingCard view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC86768c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.view.setHeading(viewModel.m272407j());
        this.view.setBody(viewModel.m272406g0());
        this.view.setBottomLink(viewModel.m272404V());
        this.view.setOnClickListener(viewModel);
        this.view.setBottomLinkClickListener(viewModel);
        this.view.setBottomLinkSecondaryClickListener(viewModel);
        this.view.setBottomLinkSecondary(viewModel.m272405W());
        ViewExtensionsKt.setVisibility(this.view.getLeftIcon(), viewModel.getImage() != null);
        C53659a.f214981a.load(this.view.getLeftIcon(), viewModel.getImage(), null, new a(viewModel));
    }
}
