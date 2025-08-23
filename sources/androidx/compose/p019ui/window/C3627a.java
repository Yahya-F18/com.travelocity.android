package androidx.compose.p019ui.window;

import androidx.compose.p019ui.InterfaceC3070c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.EnumC42771t;

/* compiled from: Popup.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/window/a;", "Landroidx/compose/ui/window/m;", "Landroidx/compose/ui/c;", "alignment", "Ll2/n;", "offset", "<init>", "(Landroidx/compose/ui/c;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/p;", "anchorBounds", "Ll2/r;", "windowSize", "Ll2/t;", "layoutDirection", "popupContentSize", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;JLl2/t;J)J", "Landroidx/compose/ui/c;", "getAlignment", "()Landroidx/compose/ui/c;", "b", "J", "getOffset-nOcc-ac", "()J", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.window.a */
/* loaded from: classes.dex */
public final class C3627a implements InterfaceC3639m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3070c alignment;

    /* renamed from: b, reason: from kotlin metadata */
    public final long offset;

    public /* synthetic */ C3627a(InterfaceC3070c interfaceC3070c, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3070c, j14);
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3639m
    /* renamed from: a */
    public long mo10126a(@NotNull C42767p anchorBounds, long windowSize, @NotNull EnumC42771t layoutDirection, long popupContentSize) {
        InterfaceC3070c interfaceC3070c = this.alignment;
        C42769r.Companion companion = C42769r.INSTANCE;
        long jMo12797a = interfaceC3070c.mo12797a(companion.m134850a(), anchorBounds.m134831i(), layoutDirection);
        return C42765n.m134814n(C42765n.m134814n(C42765n.m134814n(anchorBounds.m134833k(), jMo12797a), C42765n.m134816p(this.alignment.mo12797a(companion.m134850a(), popupContentSize, layoutDirection))), C42766o.m134819a(C42765n.m134810j(this.offset) * (layoutDirection == EnumC42771t.Ltr ? 1 : -1), C42765n.m134811k(this.offset)));
    }

    public C3627a(InterfaceC3070c interfaceC3070c, long j14) {
        this.alignment = interfaceC3070c;
        this.offset = j14;
    }
}
