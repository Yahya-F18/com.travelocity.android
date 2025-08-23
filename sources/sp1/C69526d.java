package sp1;

import androidx.compose.p019ui.window.InterfaceC3639m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.EnumC42771t;

/* compiled from: CoachMarkPopupPositionProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lsp1/d;", "Landroidx/compose/ui/window/m;", "Ll2/p;", "target", "Lsp1/e;", "desiredPosition", "<init>", "(Ll2/p;Lsp1/e;)V", "anchorBounds", "Ll2/r;", "windowSize", "Ll2/t;", "layoutDirection", "popupContentSize", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;JLl2/t;J)J", "Ll2/p;", "b", "Lsp1/e;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sp1.d */
/* loaded from: classes18.dex */
public final class C69526d implements InterfaceC3639m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C42767p target;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC69527e desiredPosition;

    /* compiled from: CoachMarkPopupPositionProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sp1.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f278675a;

        static {
            int[] iArr = new int[EnumC69527e.values().length];
            try {
                iArr[EnumC69527e.f278676d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC69527e.f278677e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f278675a = iArr;
        }
    }

    public C69526d(@NotNull C42767p target, @NotNull EnumC69527e desiredPosition) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(desiredPosition, "desiredPosition");
        this.target = target;
        this.desiredPosition = desiredPosition;
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3639m
    /* renamed from: a */
    public long mo10126a(@NotNull C42767p anchorBounds, long windowSize, @NotNull EnumC42771t layoutDirection, long popupContentSize) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int i14 = a.f278675a[this.desiredPosition.ordinal()];
        if (i14 == 1) {
            return C42765n.m134813m(this.target.m134833k(), C42766o.m134819a(0, C42769r.m134845f(popupContentSize)));
        }
        if (i14 == 2) {
            return this.target.m134827e();
        }
        throw new NoWhenBranchMatchedException();
    }
}
