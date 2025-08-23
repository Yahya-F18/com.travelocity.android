package sp1;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: CoachMarkView.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lsp1/s;", "Landroidx/compose/ui/graphics/f2;", "Lsp1/e;", "coachMarkPosition", "<init>", "(Lsp1/e;)V", "Ld1/m;", "size", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/h1$a;", "b", "(JLl2/t;Ll2/d;)Landroidx/compose/ui/graphics/h1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsp1/e;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sp1.s */
/* loaded from: classes18.dex */
public final class C69541s implements InterfaceC3172f2 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC69527e coachMarkPosition;

    /* compiled from: CoachMarkView.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lsp1/s$a;", "", "<init>", "()V", "Ld1/m;", "size", "Lsp1/e;", "coachMarkPosition", "Landroidx/compose/ui/graphics/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLsp1/e;)Landroidx/compose/ui/graphics/l1;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sp1.s$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: CoachMarkView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sp1.s$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90136a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f278716a;

            static {
                int[] iArr = new int[EnumC69527e.values().length];
                try {
                    iArr[EnumC69527e.f278677e.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC69527e.f278676d.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f278716a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3195l1 m217188a(long size, @NotNull EnumC69527e coachMarkPosition) {
            Intrinsics.checkNotNullParameter(coachMarkPosition, "coachMarkPosition");
            float fM61968i = C21067m.m61968i(size);
            float fM61966g = C21067m.m61966g(size);
            int i14 = C90136a.f278716a[coachMarkPosition.ordinal()];
            if (i14 == 1) {
                InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
                interfaceC3195l1M13537a.mo13464a(0.0f, fM61966g);
                interfaceC3195l1M13537a.mo13465b(fM61968i, fM61966g);
                interfaceC3195l1M13537a.mo13465b(fM61968i / 2, 0.0f);
                interfaceC3195l1M13537a.close();
                return interfaceC3195l1M13537a;
            }
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC3195l1 interfaceC3195l1M13537a2 = C3213q.m13537a();
            interfaceC3195l1M13537a2.mo13464a(0.0f, 0.0f);
            interfaceC3195l1M13537a2.mo13465b(fM61968i, 0.0f);
            interfaceC3195l1M13537a2.mo13465b(fM61968i / 2, fM61966g);
            interfaceC3195l1M13537a2.close();
            return interfaceC3195l1M13537a2;
        }

        public Companion() {
        }
    }

    public C69541s(@NotNull EnumC69527e coachMarkPosition) {
        Intrinsics.checkNotNullParameter(coachMarkPosition, "coachMarkPosition");
        this.coachMarkPosition = coachMarkPosition;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3172f2
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC3179h1.a mo8675a(long size, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        return new AbstractC3179h1.a(INSTANCE.m217188a(size, this.coachMarkPosition));
    }
}
