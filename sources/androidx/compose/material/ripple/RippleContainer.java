package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.p019ui.C3067R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p305i0.C33430k;
import p305i0.InterfaceC33429j;

/* compiled from: RippleContainer.android.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\f\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b\f\u0010\u0018J\u0011\u0010\u0019\u001a\u00020\r*\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001c¨\u0006*"}, m122960d2 = {"Landroidx/compose/material/ripple/RippleContainer;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "changed", "", "l", "t", "r", "b", "", "onLayout", "(ZIIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "requestLayout", "()V", "Li0/j;", "Landroidx/compose/material/ripple/RippleHostView;", "(Li0/j;)Landroidx/compose/material/ripple/RippleHostView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li0/j;)V", "d", "I", "MaxRippleHosts", "", "e", "Ljava/util/List;", "rippleHosts", PhoneLaunchActivity.TAG, "unusedRippleHosts", "Li0/k;", "g", "Li0/k;", "rippleHostMap", "h", "nextHostIndex", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class RippleContainer extends ViewGroup {

    /* renamed from: d, reason: from kotlin metadata */
    public final int MaxRippleHosts;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<RippleHostView> rippleHosts;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<RippleHostView> unusedRippleHosts;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C33430k rippleHostMap;

    /* renamed from: h, reason: from kotlin metadata */
    public int nextHostIndex;

    public RippleContainer(@NotNull Context context) {
        super(context);
        this.MaxRippleHosts = 5;
        ArrayList arrayList = new ArrayList();
        this.rippleHosts = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.unusedRippleHosts = arrayList2;
        this.rippleHostMap = new C33430k();
        setClipChildren(false);
        RippleHostView rippleHostView = new RippleHostView(context);
        addView(rippleHostView);
        arrayList.add(rippleHostView);
        arrayList2.add(rippleHostView);
        this.nextHostIndex = 1;
        setTag(C3067R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* renamed from: a */
    public final void m11155a(@NotNull InterfaceC33429j interfaceC33429j) {
        interfaceC33429j.mo99040o1();
        RippleHostView rippleHostViewM99067a = this.rippleHostMap.m99067a(interfaceC33429j);
        if (rippleHostViewM99067a != null) {
            rippleHostViewM99067a.m11160d();
            this.rippleHostMap.m99069c(interfaceC33429j);
            this.unusedRippleHosts.add(rippleHostViewM99067a);
        }
    }

    @NotNull
    /* renamed from: b */
    public final RippleHostView m11156b(@NotNull InterfaceC33429j interfaceC33429j) {
        RippleHostView rippleHostViewM99067a = this.rippleHostMap.m99067a(interfaceC33429j);
        if (rippleHostViewM99067a != null) {
            return rippleHostViewM99067a;
        }
        RippleHostView rippleHostView = (RippleHostView) C41068k.m123553N(this.unusedRippleHosts);
        if (rippleHostView == null) {
            if (this.nextHostIndex > C41063f.m123529p(this.rippleHosts)) {
                rippleHostView = new RippleHostView(getContext());
                addView(rippleHostView);
                this.rippleHosts.add(rippleHostView);
            } else {
                rippleHostView = this.rippleHosts.get(this.nextHostIndex);
                InterfaceC33429j interfaceC33429jM99068b = this.rippleHostMap.m99068b(rippleHostView);
                if (interfaceC33429jM99068b != null) {
                    interfaceC33429jM99068b.mo99040o1();
                    this.rippleHostMap.m99069c(interfaceC33429jM99068b);
                    rippleHostView.m11160d();
                }
            }
            int i14 = this.nextHostIndex;
            if (i14 < this.MaxRippleHosts - 1) {
                this.nextHostIndex = i14 + 1;
            } else {
                this.nextHostIndex = 0;
            }
        }
        this.rippleHostMap.m99070d(interfaceC33429j, rippleHostView);
        return rippleHostView;
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l14, int t14, int r14, int b14) {
    }
}
