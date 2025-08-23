package androidx.compose.p019ui.draw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p396l2.C42757f;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: DrawModifier.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/draw/m;", "Landroidx/compose/ui/draw/d;", "<init>", "()V", "Ld1/m;", "e", "J", "d", "()J", "size", "Ll2/t;", PhoneLaunchActivity.TAG, "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "Ll2/d;", "g", "Ll2/d;", "getDensity", "()Ll2/d;", "density", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.draw.m */
/* loaded from: classes.dex */
public final class C3085m implements InterfaceC3076d {

    /* renamed from: d */
    @NotNull
    public static final C3085m f17904d = new C3085m();

    /* renamed from: e, reason: from kotlin metadata */
    public static final long size = C21067m.INSTANCE.m61974a();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42771t layoutDirection = EnumC42771t.Ltr;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC42755d density = C42757f.m134755a(1.0f, 1.0f);

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    /* renamed from: d */
    public long mo12829d() {
        return size;
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    @NotNull
    public InterfaceC42755d getDensity() {
        return density;
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return layoutDirection;
    }
}
