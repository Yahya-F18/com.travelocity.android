package p305i0;

import androidx.compose.material.ripple.RippleHostView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RippleContainer.android.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Li0/k;", "", "<init>", "()V", "Li0/j;", "indicationInstance", "Landroidx/compose/material/ripple/RippleHostView;", "rippleHostView", "", "d", "(Li0/j;Landroidx/compose/material/ripple/RippleHostView;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li0/j;)Landroidx/compose/material/ripple/RippleHostView;", "b", "(Landroidx/compose/material/ripple/RippleHostView;)Li0/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Li0/j;)V", "", "Ljava/util/Map;", "indicationToHostMap", "hostToIndicationMap", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.k */
/* loaded from: classes.dex */
public final class C33430k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC33429j, RippleHostView> indicationToHostMap = new LinkedHashMap();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<RippleHostView, InterfaceC33429j> hostToIndicationMap = new LinkedHashMap();

    /* renamed from: a */
    public final RippleHostView m99067a(@NotNull InterfaceC33429j indicationInstance) {
        return this.indicationToHostMap.get(indicationInstance);
    }

    /* renamed from: b */
    public final InterfaceC33429j m99068b(@NotNull RippleHostView rippleHostView) {
        return this.hostToIndicationMap.get(rippleHostView);
    }

    /* renamed from: c */
    public final void m99069c(@NotNull InterfaceC33429j indicationInstance) {
        RippleHostView rippleHostView = this.indicationToHostMap.get(indicationInstance);
        if (rippleHostView != null) {
            this.hostToIndicationMap.remove(rippleHostView);
        }
        this.indicationToHostMap.remove(indicationInstance);
    }

    /* renamed from: d */
    public final void m99070d(@NotNull InterfaceC33429j indicationInstance, @NotNull RippleHostView rippleHostView) {
        this.indicationToHostMap.put(indicationInstance, rippleHostView);
        this.hostToIndicationMap.put(rippleHostView, indicationInstance);
    }
}
