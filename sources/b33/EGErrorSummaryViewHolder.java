package b33;

import com.expediagroup.egds.components.core.views.EGDSErrorSummaryView;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSErrorSummaryAttributes;

/* compiled from: EGErrorSummaryViewHolder.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lb33/b;", "Lj23/o;", "Lb33/d;", "Lcom/expediagroup/egds/components/core/views/EGDSErrorSummaryView;", "view", "<init>", "(Lcom/expediagroup/egds/components/core/views/EGDSErrorSummaryView;)V", "viewModel", "", "d", "(Lb33/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expediagroup/egds/components/core/views/EGDSErrorSummaryView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b33.b, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGErrorSummaryViewHolder extends AbstractC36073o<EGErrorSummaryViewModel> {

    /* renamed from: e */
    public static final int f31272e = EGDSErrorSummaryView.f58764g;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSErrorSummaryView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGErrorSummaryViewHolder(@NotNull EGDSErrorSummaryView view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    /* renamed from: e */
    public static final void m26713e(EGErrorSummaryViewHolder eGErrorSummaryViewHolder, EGDSErrorSummaryAttributes eGDSErrorSummaryAttributes) {
        eGErrorSummaryViewHolder.view.setAccessibilityLiveRegion(2);
        eGErrorSummaryViewHolder.view.announceForAccessibility(eGDSErrorSummaryAttributes.getHeading());
    }

    @Override // j23.AbstractC36073o
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull EGErrorSummaryViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String heading = viewModel.getHeading();
        if (heading == null) {
            heading = "";
        }
        final EGDSErrorSummaryAttributes eGDSErrorSummaryAttributes = new EGDSErrorSummaryAttributes(heading, viewModel.getBody());
        this.view.m46602b(eGDSErrorSummaryAttributes);
        if (eGDSErrorSummaryAttributes.getHeading().length() > 0) {
            this.view.post(new Runnable() { // from class: b33.a
                @Override // java.lang.Runnable
                public final void run() {
                    EGErrorSummaryViewHolder.m26713e(this.f31270d, eGDSErrorSummaryAttributes);
                }
            });
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EGErrorSummaryViewHolder) && Intrinsics.m123810e(this.view, ((EGErrorSummaryViewHolder) other).view);
    }

    public int hashCode() {
        return this.view.hashCode();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4667e0
    @NotNull
    public String toString() {
        return "EGErrorSummaryViewHolder(view=" + this.view + ")";
    }
}
