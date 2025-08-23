package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: MutableWindowInsets.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rR+\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/material3/internal/m;", "Landroidx/compose/foundation/layout/y1;", "initialInsets", "<init>", "(Landroidx/compose/foundation/layout/y1;)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;Ll2/t;)I", "d", "(Ll2/d;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "<set-?>", "Ln0/i1;", "e", "()Landroidx/compose/foundation/layout/y1;", PhoneLaunchActivity.TAG, "insets", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.internal.m */
/* loaded from: classes.dex */
public final class C2962m implements InterfaceC2064y1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 insets;

    /* JADX WARN: Multi-variable type inference failed */
    public C2962m() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: a */
    public int mo7241a(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return m11873e().mo7241a(density, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: b */
    public int mo7242b(@NotNull InterfaceC42755d density) {
        return m11873e().mo7242b(density);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: c */
    public int mo7243c(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return m11873e().mo7243c(density, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: d */
    public int mo7244d(@NotNull InterfaceC42755d density) {
        return m11873e().mo7244d(density);
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC2064y1 m11873e() {
        return (InterfaceC2064y1) this.insets.getValue();
    }

    /* renamed from: f */
    public final void m11874f(@NotNull InterfaceC2064y1 interfaceC2064y1) {
        this.insets.setValue(interfaceC2064y1);
    }

    public C2962m(@NotNull InterfaceC2064y1 interfaceC2064y1) {
        this.insets = C53513x2.m167685f(interfaceC2064y1, null, 2, null);
    }

    public /* synthetic */ C2962m(InterfaceC2064y1 interfaceC2064y1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C1987a2.m7252a(0, 0, 0, 0) : interfaceC2064y1);
    }
}
