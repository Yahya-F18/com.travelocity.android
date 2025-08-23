package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p501p1.C59286m1;
import p501p1.InterfaceC59283l1;
import p501p1.InterfaceC59294q;

/* compiled from: FocusedBounds.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \"2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001#B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005R\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, m122960d2 = {"Landroidx/compose/foundation/g0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/l1;", "Lp1/q;", "<init>", "()V", "", "focused", "", "J1", "(Z)V", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "I1", "d", "Z", "isFocused", "e", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "", "B0", "()Ljava/lang/Object;", "traverseKey", "Landroidx/compose/foundation/h0;", "H1", "()Landroidx/compose/foundation/h0;", "observer", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.g0 */
/* loaded from: classes.dex */
public final class C1889g0 extends Modifier.AbstractC3066a implements InterfaceC59283l1, InterfaceC59294q {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f9198h = 8;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isFocused;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC3348w layoutCoordinates;

    /* compiled from: FocusedBounds.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/foundation/g0$a;", "", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.g0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: B0 */
    public Object getTraverseKey() {
        return INSTANCE;
    }

    /* renamed from: H1 */
    public final C1954h0 m6798H1() {
        if (getIsAttached()) {
            InterfaceC59283l1 interfaceC59283l1M185366a = C59286m1.m185366a(this, C1954h0.INSTANCE);
            if (interfaceC59283l1M185366a instanceof C1954h0) {
                return (C1954h0) interfaceC59283l1M185366a;
            }
        }
        return null;
    }

    /* renamed from: I1 */
    public final void m6799I1() {
        C1954h0 c1954h0M6798H1;
        InterfaceC3348w interfaceC3348w = this.layoutCoordinates;
        if (interfaceC3348w != null) {
            Intrinsics.m123812g(interfaceC3348w);
            if (!interfaceC3348w.isAttached() || (c1954h0M6798H1 = m6798H1()) == null) {
                return;
            }
            c1954h0M6798H1.m7157H1(this.layoutCoordinates);
        }
    }

    /* renamed from: J1 */
    public final void m6800J1(boolean focused) {
        if (focused == this.isFocused) {
            return;
        }
        if (focused) {
            m6799I1();
        } else {
            C1954h0 c1954h0M6798H1 = m6798H1();
            if (c1954h0M6798H1 != null) {
                c1954h0M6798H1.m7157H1(null);
            }
        }
        this.isFocused = focused;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        this.layoutCoordinates = coordinates;
        if (this.isFocused) {
            if (coordinates.isAttached()) {
                m6799I1();
                return;
            }
            C1954h0 c1954h0M6798H1 = m6798H1();
            if (c1954h0M6798H1 != null) {
                c1954h0M6798H1.m7157H1(null);
            }
        }
    }
}
