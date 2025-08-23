package lz2;

import android.content.res.Configuration;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p226f1.InterfaceC26241c;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59294q;
import tj0.EnumC72668w;

/* compiled from: ComponentTrackedNode.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\n\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Llz2/a;", "Landroidx/compose/ui/Modifier$a;", "Lp1/o;", "Lp1/q;", "Lp1/e;", "Lbk0/d;", "viewMetaData", "", "componentId", "", "isTracked", "<init>", "(Lbk0/d;Ljava/lang/String;Z)V", "Lf1/c;", "", "draw", "(Lf1/c;)V", "onAttach", "()V", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "d", "Lbk0/d;", "getViewMetaData", "()Lbk0/d;", "e", "Ljava/lang/String;", "getComponentId", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "Z", "()Z", "setTracked", "(Z)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lz2.a */
/* loaded from: classes2.dex */
public final class C45699a extends Modifier.AbstractC3066a implements InterfaceC59290o, InterfaceC59294q, InterfaceC59260e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ViewMetadata viewMetaData;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String componentId;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isTracked;

    public C45699a(@NotNull ViewMetadata viewMetaData, @NotNull String componentId, boolean z14) {
        Intrinsics.checkNotNullParameter(viewMetaData, "viewMetaData");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.viewMetaData = viewMetaData;
        this.componentId = componentId;
        this.isTracked = z14;
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        Intrinsics.checkNotNullParameter(interfaceC26241c, "<this>");
        if (!this.isTracked) {
            C45700b.f183524a.put("componentId", this.componentId);
            C33416e.f126056a.m99025h().trackEvent(EnumC72668w.f293459g, this.viewMetaData.getViewInfo().getPageName(), C45700b.f183524a, C41077t.m123590j());
            this.isTracked = true;
        }
        interfaceC26241c.mo77875z0();
        C45700b.f183524a.clear();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        super.onAttach();
        C45700b.f183524a.put("componentId", this.componentId);
        C33416e.f126056a.m99025h().trackEvent(EnumC72668w.f293458f, this.viewMetaData.getViewInfo().getPageName(), C45700b.f183524a, C41077t.m123590j());
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (this.isTracked) {
            return;
        }
        Configuration configuration = (Configuration) C59263f.m185257a(this, AndroidCompositionLocals_androidKt.m14819f());
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) C59263f.m185257a(this, C3448c1.m14926g());
        int iM143982i = C45704f.m143982i(C21061g.m61896m(C3350x.m14162g(coordinates)), C21061g.m61897n(C3350x.m14162g(coordinates)), C42759h.m134762p(C42769r.m134845f(coordinates.mo14052b())), C42759h.m134762p(C42769r.m134846g(coordinates.mo14052b())), C45704f.m143983j(C42759h.m134762p(configuration.screenHeightDp), interfaceC42755d.getDensity()), C45704f.m143983j(C42759h.m134762p(configuration.screenWidthDp), interfaceC42755d.getDensity()));
        C45700b.f183524a.put("viewPercentage", Integer.valueOf(iM143982i));
        if (iM143982i < 0) {
            C45700b.f183524a.put("viewPercentage", 0);
        }
    }
}
