package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p501p1.C59297r0;
import p501p1.InterfaceC59308x;

/* compiled from: ApproachLayoutModifierNode.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0016\u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ#\u0010 \u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010\u001dJ#\u0010!\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/layout/e;", "Lp1/x;", "Ll2/r;", "lookaheadSize", "", "Z0", "(J)Z", "Landroidx/compose/ui/layout/c1$a;", "Landroidx/compose/ui/layout/w;", "lookaheadCoordinates", "F1", "(Landroidx/compose/ui/layout/c1$a;Landroidx/compose/ui/layout/w;)Z", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/g;", "O", "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/c;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "W0", "(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/r;I)I", OTUXParamsKeys.OT_UX_WIDTH, "p0", "i0", "k0", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.e */
/* loaded from: classes.dex */
public interface InterfaceC3302e extends InterfaceC59308x {

    /* compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/j0;", "intrinsicMeasurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.e$a */
    public static final class a implements C59297r0.a {
        public a() {
        }

        @Override // p501p1.C59297r0.a
        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 mo14039a(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            return InterfaceC3302e.this.mo6399O(interfaceC3308g, interfaceC3318j0, j14);
        }
    }

    /* compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/j0;", "intrinsicMeasurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.e$b */
    public static final class b implements C59297r0.a {
        public b() {
        }

        @Override // p501p1.C59297r0.a
        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 mo14039a(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            return InterfaceC3302e.this.mo6399O(interfaceC3308g, interfaceC3318j0, j14);
        }
    }

    /* compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.e$c */
    public static final class c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f18808d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f18808d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m14040a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f18808d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m14040a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/j0;", "intrinsicMeasurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.e$d */
    public static final class d implements C59297r0.a {
        public d() {
        }

        @Override // p501p1.C59297r0.a
        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 mo14039a(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            return InterfaceC3302e.this.mo6399O(interfaceC3308g, interfaceC3318j0, j14);
        }
    }

    /* compiled from: ApproachLayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/j0;", "intrinsicMeasurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.e$e */
    public static final class e implements C59297r0.a {
        public e() {
        }

        @Override // p501p1.C59297r0.a
        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 mo14039a(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
            return InterfaceC3302e.this.mo6399O(interfaceC3308g, interfaceC3318j0, j14);
        }
    }

    /* renamed from: F1 */
    default boolean mo14034F1(@NotNull AbstractC3298c1.a aVar, @NotNull InterfaceC3348w interfaceC3348w) {
        return false;
    }

    @NotNull
    /* renamed from: O */
    InterfaceC3324l0 mo6399O(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14);

    /* renamed from: W0 */
    default int m14035W0(@NotNull InterfaceC3296c interfaceC3296c, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C59297r0.f235597a.m185430g(new e(), interfaceC3296c, interfaceC3338r, i14);
    }

    /* renamed from: Z0 */
    boolean mo6407Z0(long lookaheadSize);

    /* renamed from: i0 */
    default int m14036i0(@NotNull InterfaceC3296c interfaceC3296c, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C59297r0.f235597a.m185426c(new b(), interfaceC3296c, interfaceC3338r, i14);
    }

    /* renamed from: k0 */
    default int m14037k0(@NotNull InterfaceC3296c interfaceC3296c, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C59297r0.f235597a.m185424a(new a(), interfaceC3296c, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    default InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new c(abstractC3298c1Mo14089Y0), 4, null);
    }

    /* renamed from: p0 */
    default int m14038p0(@NotNull InterfaceC3296c interfaceC3296c, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C59297r0.f235597a.m185428e(new d(), interfaceC3296c, interfaceC3338r, i14);
    }
}
