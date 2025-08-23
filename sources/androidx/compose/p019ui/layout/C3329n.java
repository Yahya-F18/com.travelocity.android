package androidx.compose.p019ui.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: Layout.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/layout/n;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/r;", "measurable", "Landroidx/compose/ui/layout/t;", "minMax", "Landroidx/compose/ui/layout/u;", "widthHeight", "<init>", "(Landroidx/compose/ui/layout/r;Landroidx/compose/ui/layout/t;Landroidx/compose/ui/layout/u;)V", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/c1;", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "d", "Landroidx/compose/ui/layout/r;", "getMeasurable", "()Landroidx/compose/ui/layout/r;", "e", "Landroidx/compose/ui/layout/t;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/layout/u;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "parentData", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.n */
/* loaded from: classes.dex */
public final class C3329n implements InterfaceC3318j0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3338r measurable;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC3342t minMax;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC3344u widthHeight;

    public C3329n(@NotNull InterfaceC3338r interfaceC3338r, @NotNull EnumC3342t enumC3342t, @NotNull EnumC3344u enumC3344u) {
        this.measurable = interfaceC3338r;
        this.minMax = enumC3342t;
        this.widthHeight = enumC3344u;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: I0 */
    public int mo14132I0(int width) {
        return this.measurable.mo14132I0(width);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: R0 */
    public int mo14133R0(int height) {
        return this.measurable.mo14133R0(height);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: W0 */
    public int mo14134W0(int height) {
        return this.measurable.mo14134W0(height);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
    @NotNull
    /* renamed from: Y0 */
    public AbstractC3298c1 mo14089Y0(long constraints) {
        if (this.widthHeight == EnumC3344u.Width) {
            return new C3334p(this.minMax == EnumC3342t.Max ? this.measurable.mo14134W0(C42753b.m134726k(constraints)) : this.measurable.mo14133R0(C42753b.m134726k(constraints)), C42753b.m134722g(constraints) ? C42753b.m134726k(constraints) : 32767);
        }
        return new C3334p(C42753b.m134723h(constraints) ? C42753b.m134727l(constraints) : 32767, this.minMax == EnumC3342t.Max ? this.measurable.mo14136o0(C42753b.m134727l(constraints)) : this.measurable.mo14132I0(C42753b.m134727l(constraints)));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: a */
    public Object mo14135a() {
        return this.measurable.mo14135a();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: o0 */
    public int mo14136o0(int width) {
        return this.measurable.mo14136o0(width);
    }
}
