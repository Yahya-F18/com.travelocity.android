package p759y;

import androidx.compose.p019ui.window.InterfaceC3639m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.EnumC42771t;

/* compiled from: ContextMenuPopupPositionProvider.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, m122960d2 = {"Ly/e;", "Landroidx/compose/ui/window/m;", "Ll2/n;", "localPosition", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/p;", "anchorBounds", "Ll2/r;", "windowSize", "Ll2/t;", "layoutDirection", "popupContentSize", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;JLl2/t;J)J", "J", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y.e */
/* loaded from: classes.dex */
public final class C84427e implements InterfaceC3639m {

    /* renamed from: a, reason: from kotlin metadata */
    public final long localPosition;

    public /* synthetic */ C84427e(long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14);
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3639m
    /* renamed from: a */
    public long mo10126a(@NotNull C42767p anchorBounds, long windowSize, @NotNull EnumC42771t layoutDirection, long popupContentSize) {
        return C42766o.m134819a(C84428f.m265639b(anchorBounds.getLeft() + C42765n.m134810j(this.localPosition), C42769r.m134846g(popupContentSize), C42769r.m134846g(windowSize), layoutDirection == EnumC42771t.Ltr), C84428f.m265640c(anchorBounds.getTop() + C42765n.m134811k(this.localPosition), C42769r.m134845f(popupContentSize), C42769r.m134845f(windowSize), false, 8, null));
    }

    public C84427e(long j14) {
        this.localPosition = j14;
    }
}
