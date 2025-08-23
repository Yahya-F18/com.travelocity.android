package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.C2368b0;
import androidx.compose.foundation.text.selection.InterfaceC2636w;
import androidx.compose.foundation.text.selection.Selection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectionAdjustment.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/w;", "", "Landroidx/compose/foundation/text/selection/d0;", "layout", "Landroidx/compose/foundation/text/selection/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/d0;)Landroidx/compose/foundation/text/selection/q;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.w */
/* loaded from: classes.dex */
public interface InterfaceC2636w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f13577a;

    /* compiled from: SelectionAdjustment.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/w$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/selection/w;", "b", "Landroidx/compose/foundation/text/selection/w;", "m", "()Landroidx/compose/foundation/text/selection/w;", "None", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "Character", "d", "o", "Word", "e", "n", "Paragraph", PhoneLaunchActivity.TAG, "l", "CharacterWithWordAccelerate", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.w$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f13577a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC2636w None = new InterfaceC2636w() { // from class: androidx.compose.foundation.text.selection.r
            @Override // androidx.compose.foundation.text.selection.InterfaceC2636w
            /* renamed from: a */
            public final Selection mo10307a(InterfaceC2599d0 interfaceC2599d0) {
                return InterfaceC2636w.Companion.m10338h(interfaceC2599d0);
            }
        };

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC2636w Character = new InterfaceC2636w() { // from class: androidx.compose.foundation.text.selection.s
            @Override // androidx.compose.foundation.text.selection.InterfaceC2636w
            /* renamed from: a */
            public final Selection mo10307a(InterfaceC2599d0 interfaceC2599d0) {
                return InterfaceC2636w.Companion.m10336f(interfaceC2599d0);
            }
        };

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC2636w Word = new InterfaceC2636w() { // from class: androidx.compose.foundation.text.selection.t
            @Override // androidx.compose.foundation.text.selection.InterfaceC2636w
            /* renamed from: a */
            public final Selection mo10307a(InterfaceC2599d0 interfaceC2599d0) {
                return InterfaceC2636w.Companion.m10340j(interfaceC2599d0);
            }
        };

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC2636w Paragraph = new InterfaceC2636w() { // from class: androidx.compose.foundation.text.selection.u
            @Override // androidx.compose.foundation.text.selection.InterfaceC2636w
            /* renamed from: a */
            public final Selection mo10307a(InterfaceC2599d0 interfaceC2599d0) {
                return InterfaceC2636w.Companion.m10339i(interfaceC2599d0);
            }
        };

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC2636w CharacterWithWordAccelerate = new InterfaceC2636w() { // from class: androidx.compose.foundation.text.selection.v
            @Override // androidx.compose.foundation.text.selection.InterfaceC2636w
            /* renamed from: a */
            public final Selection mo10307a(InterfaceC2599d0 interfaceC2599d0) {
                return InterfaceC2636w.Companion.m10337g(interfaceC2599d0);
            }
        };

        /* compiled from: SelectionAdjustment.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p;", "", "it", "Lx1/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p;I)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.w$a$a, reason: collision with other inner class name */
        public static final class C89149a implements InterfaceC2596c {

            /* renamed from: a */
            public static final C89149a f13583a = new C89149a();

            @Override // androidx.compose.foundation.text.selection.InterfaceC2596c
            /* renamed from: a */
            public final long mo9980a(@NotNull C2622p c2622p, int i14) {
                return C2368b0.m8908c(c2622p.m10210c(), i14);
            }
        }

        /* compiled from: SelectionAdjustment.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p;", "", "it", "Lx1/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p;I)J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.w$a$b */
        public static final class b implements InterfaceC2596c {

            /* renamed from: a */
            public static final b f13584a = new b();

            @Override // androidx.compose.foundation.text.selection.InterfaceC2596c
            /* renamed from: a */
            public final long mo9980a(@NotNull C2622p c2622p, int i14) {
                return c2622p.getTextLayoutResult().m257689C(i14);
            }
        }

        /* renamed from: f */
        public static final Selection m10336f(InterfaceC2599d0 interfaceC2599d0) {
            return C2637x.m10353h(None.mo10307a(interfaceC2599d0), interfaceC2599d0);
        }

        /* renamed from: g */
        public static final Selection m10337g(InterfaceC2599d0 interfaceC2599d0) {
            Selection.AnchorInfo end;
            Selection.AnchorInfo anchorInfoM10357l;
            Selection.AnchorInfo start;
            Selection.AnchorInfo end2;
            Selection selectionMo9994d = interfaceC2599d0.mo9994d();
            if (selectionMo9994d == null) {
                return Word.mo10307a(interfaceC2599d0);
            }
            if (interfaceC2599d0.mo9991a()) {
                end = selectionMo9994d.getStart();
                anchorInfoM10357l = C2637x.m10357l(interfaceC2599d0, interfaceC2599d0.mo9997g(), end);
                end2 = selectionMo9994d.getEnd();
                start = anchorInfoM10357l;
            } else {
                end = selectionMo9994d.getEnd();
                anchorInfoM10357l = C2637x.m10357l(interfaceC2599d0, interfaceC2599d0.mo9996f(), end);
                start = selectionMo9994d.getStart();
                end2 = anchorInfoM10357l;
            }
            if (Intrinsics.m123810e(anchorInfoM10357l, end)) {
                return selectionMo9994d;
            }
            return C2637x.m10353h(new Selection(start, end2, interfaceC2599d0.mo9993c() == EnumC2600e.CROSSED || (interfaceC2599d0.mo9993c() == EnumC2600e.COLLAPSED && start.getOffset() > end2.getOffset())), interfaceC2599d0);
        }

        /* renamed from: h */
        public static final Selection m10338h(InterfaceC2599d0 interfaceC2599d0) {
            return new Selection(interfaceC2599d0.mo9997g().m10208a(interfaceC2599d0.mo9997g().getRawStartHandleOffset()), interfaceC2599d0.mo9996f().m10208a(interfaceC2599d0.mo9996f().getRawEndHandleOffset()), interfaceC2599d0.mo9993c() == EnumC2600e.CROSSED);
        }

        /* renamed from: i */
        public static final Selection m10339i(InterfaceC2599d0 interfaceC2599d0) {
            return C2637x.m10350e(interfaceC2599d0, C89149a.f13583a);
        }

        /* renamed from: j */
        public static final Selection m10340j(InterfaceC2599d0 interfaceC2599d0) {
            return C2637x.m10350e(interfaceC2599d0, b.f13584a);
        }

        @NotNull
        /* renamed from: k */
        public final InterfaceC2636w m10341k() {
            return Character;
        }

        @NotNull
        /* renamed from: l */
        public final InterfaceC2636w m10342l() {
            return CharacterWithWordAccelerate;
        }

        @NotNull
        /* renamed from: m */
        public final InterfaceC2636w m10343m() {
            return None;
        }

        @NotNull
        /* renamed from: n */
        public final InterfaceC2636w m10344n() {
            return Paragraph;
        }

        @NotNull
        /* renamed from: o */
        public final InterfaceC2636w m10345o() {
            return Word;
        }
    }

    @NotNull
    /* renamed from: a */
    Selection mo10307a(@NotNull InterfaceC2599d0 layout);
}
