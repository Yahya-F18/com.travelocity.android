package hk1;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import hk1.AbstractC32317o;
import hk1.AbstractC32318p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesCreateLinkRequestInput;
import md0.AffiliatesPropertyContextInput;
import md0.AffiliatesVideoUploadRequestInput;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesMenu;
import p378kc.AffiliatesNavigateAction;

/* compiled from: AffiliateCreatorToolBoxViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lhk1/m;", "Landroidx/lifecycle/d1;", "Lhk1/s;", "toolboxInputParams", "<init>", "(Lhk1/s;)V", "Lhk1/o;", "action", "", "data", "", "r3", "(Lhk1/o;Ljava/lang/Object;)V", "Lkc/d3;", "s3", "(Lkc/d3;Ljava/lang/Object;)V", "Lkc/oi$a;", "t3", "(Lkc/oi$a;)V", "Lmd0/v9;", "o3", "()Lmd0/v9;", "Lmd0/oj;", "q3", "()Lmd0/oj;", "d", "Lhk1/s;", "getToolboxInputParams", "()Lhk1/s;", "Law3/e0;", "Lhk1/p;", "e", "Law3/e0;", "_menuView", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "p3", "()Law3/s0;", "menuView", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk1.m */
/* loaded from: classes18.dex */
public final class C32315m extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ToolboxInputParams toolboxInputParams;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC32318p> _menuView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC32318p> menuView;

    public C32315m(@NotNull ToolboxInputParams toolboxInputParams) {
        Intrinsics.checkNotNullParameter(toolboxInputParams, "toolboxInputParams");
        this.toolboxInputParams = toolboxInputParams;
        InterfaceC5597e0<AbstractC32318p> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC32318p.b.f121511a);
        this._menuView = interfaceC5597e0M25784a;
        this.menuView = interfaceC5597e0M25784a;
    }

    /* renamed from: o3 */
    public final AffiliatesCreateLinkRequestInput m95666o3() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new AffiliatesCreateLinkRequestInput(this.toolboxInputParams.m95695c(), companion.m146518b(new AffiliatesPropertyContextInput(companion.m146518b(this.toolboxInputParams.getHotelId()), null, 2, null)), "");
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<AbstractC32318p> m95667p3() {
        return this.menuView;
    }

    /* renamed from: q3 */
    public final AffiliatesVideoUploadRequestInput m95668q3() {
        return new AffiliatesVideoUploadRequestInput(this.toolboxInputParams.getHotelId());
    }

    /* renamed from: r3 */
    public final void m95669r3(@NotNull AbstractC32317o action, Object data) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC32317o.MenuItemClick) {
            m95671t3(((AbstractC32317o.MenuItemClick) action).getItem().getAction());
        } else if (action instanceof AbstractC32317o.HeaderButtonClick) {
            m95670s3(((AbstractC32317o.HeaderButtonClick) action).getButtonAction(), data);
        } else {
            if (!(action instanceof AbstractC32317o.MenuButtonClick)) {
                throw new NoWhenBranchMatchedException();
            }
            m95670s3(((AbstractC32317o.MenuButtonClick) action).getButtonAction(), data);
        }
    }

    /* renamed from: s3 */
    public final void m95670s3(AffiliatesButtonAction action, Object data) {
        if (action.getAffiliatesCloseAction() != null) {
            this._menuView.setValue(AbstractC32318p.b.f121511a);
        }
        if (action.getAffiliatesOpenToolboxAction() != null) {
            InterfaceC5597e0<AbstractC32318p> interfaceC5597e0 = this._menuView;
            Intrinsics.m123813h(data, "null cannot be cast to non-null type com.bex.graphqlmodels.affiliate.toolbox.fragment.AffiliatesMenu");
            interfaceC5597e0.setValue(new AbstractC32318p.OpenMenu((AffiliatesMenu) data));
        }
        AffiliatesNavigateAction affiliatesNavigateAction = action.getAffiliatesNavigateAction();
        if (affiliatesNavigateAction != null) {
            this._menuView.setValue(new AbstractC32318p.Navigate(affiliatesNavigateAction));
        }
    }

    /* renamed from: t3 */
    public final void m95671t3(AffiliatesMenu.Action action) {
        if (action.getAffiliatesMenuItemAction().getAffiliatesCreateLinkAction() != null) {
            this._menuView.setValue(new AbstractC32318p.LinkView(m95666o3(), this.toolboxInputParams.getAffiliateViewModel(), this.toolboxInputParams.getAffiliateContext()));
        }
        if (action.getAffiliatesMenuItemAction().getAffiliatesViewStatsAction() != null) {
            this._menuView.setValue(new AbstractC32318p.StatsView(m95666o3(), this.toolboxInputParams.getAffiliateViewModel(), this.toolboxInputParams.getAffiliateContext()));
        }
        if (action.getAffiliatesMenuItemAction().getAffiliatesSelectVideoAction() != null) {
            this._menuView.setValue(new AbstractC32318p.UploadVideoView(m95668q3(), this.toolboxInputParams.getAffiliateViewModel(), this.toolboxInputParams.getAffiliateViewModel(), this.toolboxInputParams.getAffiliateContext()));
        }
        if (action.getAffiliatesMenuItemAction().getAffiliatesShowCollectionItemFormAction() != null) {
            this._menuView.setValue(AbstractC32318p.a.f121510a);
        }
    }
}
